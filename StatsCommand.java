package com.mythos.core.commands;

import com.mythos.core.MythosCore;
import com.mythos.core.profile.ProfileManager;
import com.mythos.core.profile.PlayerProfile;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import java.util.*;

public class StatsCommand implements CommandExecutor,TabCompleter {
    private final MythosCore plugin;private final ProfileManager profiles;
    public StatsCommand(MythosCore plugin,ProfileManager profiles){this.plugin=plugin;this.profiles=profiles;}
    public boolean onCommand(CommandSender sender,Command cmd,String label,String[] args){
        if(!(sender instanceof Player player)){sender.sendMessage("Players only.");return true;}
        PlayerProfile p=profiles.get(player);if(p==null){player.sendMessage("Profile not loaded.");return true;}
        if(args.length==0){
            player.sendMessage(ProfileManager.color("&6&lMYTHOS &eStats"));
            player.sendMessage(ProfileManager.color("&7STR: &f"+p.str()+" &7INT: &f"+p.intel()+" &7AGI: &f"+p.agi()+" &7VIT: &f"+p.vit()));
            player.sendMessage(ProfileManager.color("&7Level: &f"+p.level()+" &7EXP: &f"+p.exp()+"&7/&f"+profiles.expToNext(p)));
            player.sendMessage(ProfileManager.color("&7Stat Points: &e"+p.statPoints()+" &7Skill Points: &e"+p.skillPoints()));return true;
        }
        if(args.length==2){
            try{int amount=Integer.parseInt(args[1]);if(profiles.allocate(player,args[0],amount)){player.sendMessage(ProfileManager.color("&aAllocated "+amount+" to "+args[0].toUpperCase()));}else player.sendMessage(ProfileManager.color("&cInvalid stat, amount, or insufficient points."));}
            catch(NumberFormatException e){player.sendMessage("Amount must be a number.");}return true;
        }
        player.sendMessage("/stats [str|int|agi|vit] [amount]");return true;
    }
    public List<String> onTabComplete(CommandSender s,Command c,String a,String[] args){if(args.length==1)return List.of("str","int","agi","vit");return Collections.emptyList();}
}
