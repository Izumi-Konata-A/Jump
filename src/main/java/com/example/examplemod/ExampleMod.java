package com.example.examplemod;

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
        NeoForge.EVENT_BUS.addListener(this::onPlayerTick);
    }

    private void onPlayerTick(PlayerTickEvent.Post event) {
        // 仅在客户端运行
        if (event.getEntity() instanceof LocalPlayer player && player.level().isClientSide()) {
            
            // 如果血量突然下降，说明受到了伤害
            if (player.getHealth() < lastHealth && player.isAlive()) {
                
                // 1. 聊天栏提示
                player.displayClientMessage(Component.literal("§c[跳跃重置] 触发！"), false);
                
                // 2. 播放经验球音效
                player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
                
                // 3. 使用原版 API 强制起跳，绝对不会报错
                if (player.onGround()) {
                    player.jumpFromGround();
                }
            }
            
            // 更新血量记录
            lastHealth = player.getHealth();
        }
    }
}
