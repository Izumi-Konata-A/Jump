package com.example.examplemod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@Mod(ExampleMod.MODID)
public class ExampleMod {
    public static final String MODID = "jumpreset";
    private float lastHealth = 20.0f;

    public ExampleMod(IEventBus modEventBus) {
        // 监听 PlayerTickEvent，这是双端通用的事件
        NeoForge.EVENT_BUS.addListener(this::onPlayerTick);
    }

    private void onPlayerTick(PlayerTickEvent.Post event) {
        // 仅在客户端运行
        if (event.getEntity() instanceof LocalPlayer player && player.level().isClientSide()) {
            
            // 初始化血量
            if (lastHealth == 20.0f && player.getHealth() < 20.0f) {
                lastHealth = player.getHealth();
            }

            // 如果血量突然下降，说明受到了伤害
            if (player.getHealth() < lastHealth && player.isAlive()) {
                
                // 1. 客户端聊天栏提示（绝对能看见）
                player.displayClientMessage(Component.literal("§c[跳跃重置] 客户端检测到受击！"), false);
                
                // 2. 播放经验球音效（只在你电脑上响）
                player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
                
                // 3. 如果站在地上，强行给一个向上的冲量
                if (player.onGround()) {
                    player.setDeltaMovement(player.getDeltaMovement().x, 0.42, player.getDeltaMovement().z);
                    player.hasImpulse = true;
                }
            }
            
            // 更新血量记录
            lastHealth = player.getHealth();
        }
    }
}
