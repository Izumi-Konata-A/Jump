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
        NeoForge.EVENT_BUS.addListener(this::onPlayerTickPre);
    }

    private void onPlayerTickPre(PlayerTickEvent.Pre event) {
        if (event.getEntity() instanceof LocalPlayer player && player.level().isClientSide()) {
            
            // hurtTime == 10 就是受击的那一瞬间（原版的硬直最大值）
            if (player.hurtTime == 10 && player.isAlive()) {
                
                // 1. 直接调用原版起跳，不等任何硬直结束！
                if (player.onGround()) {
                    player.jumpFromGround();
                    
                    // 2. 给点提示，告诉你瞬间成功了
                    player.displayClientMessage(Component.literal("§a[跳跃重置] 瞬间触发！"), false);
                    player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
                }
            }
        }
    }
}
