package com.mythos.core.profile;

import java.util.UUID;

public class PlayerProfile {
    private final UUID uuid;
    private int level, exp, statPoints, skillPoints;
    private int str, intel, agi, vit;

    public PlayerProfile(UUID uuid, int level, int exp, int statPoints, int skillPoints,
                        int str, int intel, int agi, int vit) {
        this.uuid = uuid; this.level = level; this.exp = exp;
        this.statPoints = statPoints; this.skillPoints = skillPoints;
        this.str = str; this.intel = intel; this.agi = agi; this.vit = vit;
    }
    public static PlayerProfile fresh(UUID uuid) { return new PlayerProfile(uuid,1,0,0,0,1,1,1,1); }
    public UUID uuid(){return uuid;}
    public int level(){return level;} public int exp(){return exp;}
    public int statPoints(){return statPoints;} public int skillPoints(){return skillPoints;}
    public int str(){return str;} public int intel(){return intel;} public int agi(){return agi;} public int vit(){return vit;}
    public void addExp(int amount){exp=Math.max(0,exp+amount);}
    public void levelUp(){level++;statPoints+=5;skillPoints+=1;}
    public void setExp(int value){exp=value;}
    public void setLevel(int value){level=value;}
    public void setStatPoints(int value){statPoints=value;}
    public void setSkillPoints(int value){skillPoints=value;}
    public void addStat(String stat,int amount){
        switch(stat.toLowerCase()){
            case "str" -> str+=amount;
            case "int" -> intel+=amount;
            case "agi" -> agi+=amount;
            case "vit" -> vit+=amount;
            default -> throw new IllegalArgumentException("Unknown stat");
        }
        statPoints-=amount;
    }
}
