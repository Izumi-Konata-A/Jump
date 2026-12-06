package com.example.examplemod;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@Mod(ExampleMod.MODID)
public class ExampleMod {
    public static final String MODID = "jumpreset";

    public ExampleMod(IEventBus modEventBus) {
        // 注册进入游戏事件
        NeoForge.EVENT_BUS.addListener(this::onPlayerJoin);
        // 注册受到伤害事件
        NeoForge.EVENT_BUS.addListener(this::onPlayerHurt);
    }

    // 玩家进游戏时的提示
    private void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            // 在聊天框发送绿字
            player.sendSystemMessage(Component.literal("§a[跳跃重置] Mod 已成功加载！"));
        }
    }

    // 玩家受击时的提示和跳跃
    private void onPlayerHurt(LivingIncomingDamageEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            // 在聊天框发送红字
            player.sendSystemMessage(Component.literal("§c[跳跃重置] 检测到受击！"));
            
            // 播放音效 (音量1.0, 音调1.0)
            player.playNotifySound(SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 1.0F, 1.0F);
            
            // 保守的跳跃方式：如果在地面上，就给一个向上的速度
            if (player.onGround()) {
                player.setDeltaMovement(player.getDeltaMovement().x, 0.42, player.getDeltaMovement().z);
                player.hasImpulse = true;
            }
        }
    }
}
