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
    private final Random random = new Random();
    private boolean isHurt = false;
    private int jumpTimer = 0;

    public ExampleMod(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(this::onPlayerTickPre);
    }

    private void onPlayerTickPre(PlayerTickEvent.Pre event) {
        if (event.getEntity() instanceof LocalPlayer player && player.level().isClientSide()) {
            
            // 1. 刚受到伤害时
            if (player.hurtTime == 10) {
                int chance = random.nextInt(100);
                
                // 【5% 失误】：极小概率模拟手滑，绝对的安全牌
                if (chance < 5) {
                    return; 
                }
                // 【70% 极限瞬发】：1 Tick (50ms) 极速起跳！
                else if (chance < 75) {
                    isHurt = true;
                    jumpTimer = 1;
                }
                // 【25% 掩护延迟】：2 Tick (100ms) 作为掩护
                else {
                    isHurt = true;
                    jumpTimer = 2;
                }
            }

            // 2. 倒计时逻辑
            if (isHurt) {
                if (jumpTimer > 0) {
                    jumpTimer--;
                } else {
                    // 时间到了，如果在地面且存活，直接起跳
                    if (player.onGround() && player.isAlive()) {
                        // 纯原版 API，无任何底层修改，绝对合法
                        player.jumpFromGround();
                    }
                    isHurt = false; 
                }
            }
        }
    }
}
