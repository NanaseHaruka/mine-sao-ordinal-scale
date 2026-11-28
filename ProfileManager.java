package com.mythos.core.profile;

import com.mythos.core.MythosCore;
import com.mythos.core.storage.PlayerStorage;
import org.bukkit.entity.Player;
import java.util.*;
import java.sql.SQLException;

public class ProfileManager {
    private final MythosCore plugin;
    private final PlayerStorage storage;
    private final Map<UUID,PlayerProfile> profiles=new HashMap<>();
    public ProfileManager(MythosCore plugin,PlayerStorage storage){this.plugin=plugin;this.storage=storage;}
    public PlayerProfile get(Player p){return profiles.get(p.getUniqueId());}
    public void load(Player player){
        // V1.0 synchronous SQLite load for simplicity; upgrade to async in later iteration.
        try{profiles.put(player.getUniqueId(),storage.load(player.getUniqueId()));applyVitals(player);}
        catch(SQLException e){plugin.getLogger().warning("Load failed for "+player.getName()+": "+e.getMessage());}
    }
    public void unload(Player player){
        PlayerProfile p=profiles.remove(player.getUniqueId());
        if(p!=null) try{storage.save(p);}catch(SQLException e){plugin.getLogger().warning("Save failed: "+e.getMessage());}
    }
    public void saveAll(){for(PlayerProfile p:profiles.values())try{storage.save(p);}catch(SQLException e){plugin.getLogger().warning("Save failed: "+e.getMessage());}}
    public long expToNext(PlayerProfile p){long l=p.level();return 100L*l*(l+1);}
    public void giveExp(Player player,int amount){
        PlayerProfile p=get(player);if(p==null||amount<=0)return;
        p.addExp(amount);
        while(p.level()<plugin.getConfig().getInt("max-level",1000) && p.exp()>=expToNext(p)){
            p.setExp((int)(p.exp()-expToNext(p)));p.levelUp();
            player.sendMessage(color(plugin.getConfig().getString("messages.prefix"))+color(plugin.getConfig().getString("messages.level-up").replace("%level%",String.valueOf(p.level()))));
        }
        if(p.level()>=plugin.getConfig().getInt("max-level",1000)) p.setExp(0);
        applyVitals(player);
    }
    public void applyVitals(Player player){
        PlayerProfile p=get(player);if(p==null)return;
        double maxHp=100+p.vit()*10+p.level()*5;
        double maxMana=100+p.intel()*8+p.level()*3;
        // V1.0: HP applies via vanilla max-health attribute; Mana is tracked as a profile-derived value only.
        var attr=player.getAttribute(org.bukkit.attribute.Attribute.MAX_HEALTH);
        if(attr!=null){attr.setBaseValue(Math.max(1,maxHp));player.setHealth(Math.min(player.getHealth(),attr.getValue()));}
    }
    public boolean allocate(Player player,String stat,int amount){
        PlayerProfile p=get(player);if(p==null||amount<=0||amount>p.statPoints())return false;
        if(!List.of("str","int","agi","vit").contains(stat.toLowerCase()))return false;
        p.addStat(stat,amount);applyVitals(player);return true;
    }
    public static String color(String s){return org.bukkit.ChatColor.translateAlternateColorCodes('&',s==null?"":s);}
}
