package com.example.examplemod;

import com.mojang.logging.LogUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import org.slf4j.Logger;

@Mod(ExampleMod.MODID)
public class ExampleMod {
    public static final String MODID = "jumpreset";
    private static final Logger LOGGER = LogUtils.getLogger();

    public ExampleMod(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(this::onPlayerHurt);
        NeoForge.EVENT_BUS.addListener(this::onPlayerJoin);
    }

    // 1. 玩家进游戏时的测试
    private void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            player.displayClientMessage(Component.literal("§e[跳跃重置 Mod] 加载成功！"), false);
            LOGGER.info("[跳跃重置] 模组加载成功！");
        }
    }

    // 2. 受伤时的测试
    private void onPlayerHurt(LivingIncomingDamageEvent event) {
        if (event.getEntity() instanceof Player player) {
            // 只要挨打，不管是不是在地面，直接发提示
            if (player instanceof ServerPlayer serverPlayer) {
                serverPlayer.displayClientMessage(Component.literal("§c[跳跃重置] 检测到受击！"), false);
                serverPlayer.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
                
                // 强制往上推（模拟起跳），不再判断 onGround
                player.setDeltaMovement(player.getDeltaMovement().x, 0.42, player.getDeltaMovement().z);
                player.hasImpulse = true; // 告诉游戏这是个突然的冲量
            }
        }
    }
}
