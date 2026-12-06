package com.example.examplemod;

import net.minecraft.client.player.LocalPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import java.util.Random;

@Mod(ExampleMod.MODID)
public class ExampleMod {
    public static final String MODID = "jumpreset";
    
    // 随机数生成器，用于模拟人类失误和延迟
    private final Random random = new Random();
    private boolean isHurt = false;
    private int jumpTimer = 0;

    public ExampleMod(IEventBus modEventBus) {
        // 监听每一帧的开始
        NeoForge.EVENT_BUS.addListener(this::onPlayerTickPre);
    }

    private void onPlayerTickPre(PlayerTickEvent.Pre event) {
        // 仅在客户端运行
        if (event.getEntity() instanceof LocalPlayer player && player.level().isClientSide()) {
            
            // 1. 检测到刚受击的瞬间
            if (player.hurtTime == 10) {
                int chance = random.nextInt(100);
                
                // 【30% 失误率】：直接放弃，模拟人类手滑
                if (chance < 30) {
                    return; 
                }
                // 【10% 高手反应】：延迟 2 Tick (100ms)
                else if (chance < 40) {
                    isHurt = true;
                    jumpTimer = 2;
                }
                // 【40% 正常反应】：延迟 3 Tick (150ms)
                else if (chance < 80) {
                    isHurt = true;
                    jumpTimer = 3;
                }
                // 【20% 慢半拍】：延迟 4 Tick (200ms)
                else {
                    isHurt = true;
                    jumpTimer = 4;
                }
            }

            // 2. 延迟倒计时与安全起跳
            if (isHurt) {
                if (jumpTimer > 0) {
                    jumpTimer--;
                } else {
                    // 延迟结束，确保玩家踩在地面上且存活
                    if (player.onGround() && player.isAlive()) {
                        // 调用原版起跳（没有任何作弊修改，极其安全）
                        player.jumpFromGround();
                    }
                    isHurt = false; // 重置状态
                }
            }
        }
    }
}
