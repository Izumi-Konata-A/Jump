package com.example.examplemod;

import net.minecraft.client.player.LocalPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@Mod(ExampleMod.MODID)
public class ExampleMod {
    public static final String MODID = "jumpreset";

    public ExampleMod(IEventBus modEventBus) {
        // 直接监听伤害事件
        NeoForge.EVENT_BUS.addListener(this::onPlayerHurt);
    }

    private void onPlayerHurt(LivingIncomingDamageEvent event) {
        // 仅在客户端运行
        if (event.getEntity() instanceof LocalPlayer player && player.level().isClientSide()) {
            
            // 如果在地面上，立刻起飞！没有任何提示，没有任何延迟！
            if (player.onGround() && player.isAlive()) {
                player.jumpFromGround();
            }
        }
    }
}
