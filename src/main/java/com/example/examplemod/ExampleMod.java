package com.example.examplemod;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@Mod(ExampleMod.MODID)
public class ExampleMod {
    public static final String MODID = "jumpreset";
    
    private float lastHealth = 20.0f;

    public ExampleMod(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(this::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(this::onPlayerJoin);
    }

    private void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            player.displayClientMessage(Component.literal("§a[跳跃重置] Mod 加载成功！"), false);
        }
    }

    private void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        
        // 如果是服务端玩家，并且血量下降了（代表受伤了）
        if (player instanceof ServerPlayer serverPlayer) {
            if (player.getHealth() < lastHealth) {
                // 触发提示
                serverPlayer.displayClientMessage(Component.literal("§c[跳跃重置] 检测到掉血！"), true);
                serverPlayer.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
                
                // 直接给个向上的速度（强制起跳）
                if (player.onGround()) {
                    player.setDeltaMovement(player.getDeltaMovement().x, 0.42, player.getDeltaMovement().z);
                    player.hasImpulse = true;
                }
            }
            lastHealth = player.getHealth();
        }
    }
}
