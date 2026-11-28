package com.mythos.core.listeners;

import com.mythos.core.profile.ProfileManager;
import org.bukkit.event.*;
import org.bukkit.event.player.*;

public class PlayerListener implements Listener {
    private final ProfileManager profiles;
    public PlayerListener(ProfileManager profiles){this.profiles=profiles;}
    @EventHandler public void onJoin(PlayerJoinEvent e){profiles.load(e.getPlayer());}
    @EventHandler public void onQuit(PlayerQuitEvent e){profiles.unload(e.getPlayer());}
}
