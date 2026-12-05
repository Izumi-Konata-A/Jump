package com.example.examplemod;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.minecraft.world.entity.player.Player;

@Mod("jumpreset")
public class ExampleMod {
    public ExampleMod(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(this::onPlayerHurt);
    }
    private void onPlayerHurt(LivingIncomingDamageEvent event) {
        if (event.getEntity() instanceof Player player) {
            player.setNoJumpDelay(0); 
        }
    }
}