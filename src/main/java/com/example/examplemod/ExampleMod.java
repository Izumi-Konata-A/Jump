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
            
            if (player.hurtTime == 10) {
                // 15% 失误率，模拟手滑
                if (random.nextInt(100) < 15) {
                    return; 
                }
                isHurt = true;
                // 【核心修改】：1 或 2 个 Tick（50ms 或 100ms）
                jumpTimer = 1 + random.nextInt(2); 
            }

            if (isHurt) {
                if (jumpTimer > 0) {
                    jumpTimer--;
                } else {
                    if (player.onGround() && player.isAlive()) {
                        player.jumpFromGround();
                        // 删除了音效和提示，实战更清爽
                        isHurt = false;
                    } else {
                        isHurt = false; 
                    }
                }
            }
        }
    }
}
