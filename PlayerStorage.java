package com.mythos.core.storage;

import com.mythos.core.MythosCore;
import com.mythos.core.profile.PlayerProfile;
import java.sql.*;
import java.io.File;

public class PlayerStorage {
    private final MythosCore plugin;
    private Connection connection;
    public PlayerStorage(MythosCore plugin){this.plugin=plugin;}
    public void initialize() throws SQLException {
        File db=new File(plugin.getDataFolder(),plugin.getConfig().getString("storage.file","players.db"));
        plugin.getDataFolder().mkdirs();
        connection=DriverManager.getConnection("jdbc:sqlite:"+db.getAbsolutePath());
        try(Statement s=connection.createStatement()){
            s.executeUpdate("CREATE TABLE IF NOT EXISTS player_data (uuid TEXT PRIMARY KEY, level INTEGER, exp INTEGER, stat_points INTEGER, skill_points INTEGER, str INTEGER, int_stat INTEGER, agi INTEGER, vit INTEGER)");
        }
    }
    public synchronized PlayerProfile load(java.util.UUID uuid) throws SQLException {
        try(PreparedStatement p=connection.prepareStatement("SELECT * FROM player_data WHERE uuid=?")){
            p.setString(1,uuid.toString());
            try(ResultSet r=p.executeQuery()){
                if(r.next()) return new PlayerProfile(uuid,r.getInt("level"),r.getInt("exp"),r.getInt("stat_points"),r.getInt("skill_points"),r.getInt("str"),r.getInt("int_stat"),r.getInt("agi"),r.getInt("vit"));
            }
        }
        PlayerProfile fresh=PlayerProfile.fresh(uuid); save(fresh); return fresh;
    }
    public synchronized void save(PlayerProfile profile) throws SQLException {
        try(PreparedStatement p=connection.prepareStatement("INSERT INTO player_data(uuid,level,exp,stat_points,skill_points,str,int_stat,agi,vit) VALUES(?,?,?,?,?,?,?,?,?) ON CONFLICT(uuid) DO UPDATE SET level=excluded.level,exp=excluded.exp,stat_points=excluded.stat_points,skill_points=excluded.skill_points,str=excluded.str,int_stat=excluded.int_stat,agi=excluded.agi,vit=excluded.vit")){
            p.setString(1,profile.uuid().toString());p.setInt(2,profile.level());p.setInt(3,profile.exp());p.setInt(4,profile.statPoints());p.setInt(5,profile.skillPoints());p.setInt(6,profile.str());p.setInt(7,profile.intel());p.setInt(8,profile.agi());p.setInt(9,profile.vit());p.executeUpdate();
        }
    }
    public void close(){try{if(connection!=null)connection.close();}catch(SQLException ignored){}}
}
