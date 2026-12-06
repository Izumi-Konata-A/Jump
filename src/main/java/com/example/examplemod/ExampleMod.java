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

    public ExampleMod(IEventBus modEventBus) {
        // 监听 Tick 的 Pre 阶段（游戏主循环的最开始）
        NeoForge.EVENT_BUS.addListener(this::onPlayerTickPre);
    }

    private void onPlayerTickPre(PlayerTickEvent.Pre event) {
        if (event.getEntity() instanceof LocalPlayer player && player.level().isClientSide()) {
            
            // hurtTime == 10 代表玩家这一瞬间刚刚受到了伤害（硬直刚触发）
            if (player.hurtTime == 10 && player.isAlive()) {
                
                // 1. 瞬间清除受击硬直（让你立刻能动）
                player.hurtTime = 0;
                
                // 2. 提示与音效
                player.displayClientMessage(Component.literal("§c[跳跃重置] 0延迟触发！"), false);
                player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
                
                // 3. 只要在地面上，就无视一切强行起跳
                if (player.onGround()) {
                    // 调用原版跳跃，同时直接覆写 Y 轴速度，去除服务端的击退影响
                    player.setDeltaMovement(player.getDeltaVelocity().x, 0.42, player.getDeltaVelocity().z);
                }
            }
        }
    }
}
