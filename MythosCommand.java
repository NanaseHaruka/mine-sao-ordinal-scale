package com.mythos.core.commands;

import com.mythos.core.MythosCore;
import com.mythos.core.profile.ProfileManager;
import com.mythos.core.profile.PlayerProfile;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import java.util.*;

public class MythosCommand implements CommandExecutor, TabCompleter {
    private final MythosCore plugin; private final ProfileManager profiles;
    public MythosCommand(MythosCore plugin,ProfileManager profiles){this.plugin=plugin;this.profiles=profiles;}
    public boolean onCommand(CommandSender sender,Command command,String label,String[] args){
        if(args.length==0){sender.sendMessage(ProfileManager.color("&6MythosCore &eV1.0"));sender.sendMessage("/mythos info | exp <player> <amount>");return true;}
        if(args[0].equalsIgnoreCase("info")&&sender instanceof Player player){
            PlayerProfile p=profiles.get(player);if(p==null){player.sendMessage("&cProfile not loaded");return true;}
            player.sendMessage(ProfileManager.color("&6Level: &f"+p.level()+" &7EXP: &f"+p.exp()+" / "+profiles.expToNext(p)));
            player.sendMessage(ProfileManager.color("&6STR &f"+p.str()+" &6INT &f"+p.intel()+" &6AGI &f"+p.agi()+" &6VIT &f"+p.vit()));
            player.sendMessage(ProfileManager.color("&6Stat Points: &f"+p.statPoints()+" &6Skill Points: &f"+p.skillPoints()));return true;
        }
        if(args[0].equalsIgnoreCase("exp")&&args.length==3&&sender.hasPermission("mythos.admin")){
            Player target=plugin.getServer().getPlayer(args[1]);if(target==null){sender.sendMessage("Player not online.");return true;}
            try{int amount=Integer.parseInt(args[2]);profiles.giveExp(target,amount);sender.sendMessage("EXP granted.");}
            catch(NumberFormatException ex){sender.sendMessage("Amount must be an integer.");}return true;
        }
        sender.sendMessage("/mythos info | exp <player> <amount>");return true;
    }
    public List<String> onTabComplete(CommandSender sender,Command command,String alias,String[] args){
        if(args.length==1)return List.of("info","exp");
        if(args.length==2&&args[0].equalsIgnoreCase("exp"))return plugin.getServer().getOnlinePlayers().stream().map(Player::getName).toList();
        return Collections.emptyList();
    }
}
