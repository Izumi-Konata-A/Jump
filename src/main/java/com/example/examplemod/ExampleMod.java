package com.example.examplemod;

import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@Mod(ExampleMod.MODID)
public class ExampleMod {
    public static final String MODID = "jumpreset";

    public ExampleMod(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(this::onPlayerHurt);
    }

    private void onPlayerHurt(LivingIncomingDamageEvent event) {
        if (event.getEntity() instanceof Player player) {
            if (player.onGround()) {
                // 触发强制跳跃
                player.jumpFromGround();
                
                // 1. 发送物品栏上方的文字提示 (true表示显示在动作栏)
                player.displayClientMessage(Component.literal("§a[跳跃重置] 触发！"), true);
                
                // 2. 播放经验球拾取的清脆音效
                player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
            }
        }
    }
}
