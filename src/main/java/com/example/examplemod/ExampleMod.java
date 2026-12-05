package com.example.examplemod;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;

@Mod(ExampleMod.MODID)
public class ExampleMod {
    // 恢复模板自带的 MODID 和 LOGGER，解决其他引用报错
    public static final String MODID = "jumpreset";
    private static final Logger LOGGER = LogUtils.getLogger();

    public ExampleMod(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(this::onPlayerHurt);
    }

    private void onPlayerHurt(LivingIncomingDamageEvent event) {
        if (event.getEntity() instanceof Player player) {
            // 1.21.1 正确的重置跳跃冷却方式：将 jumpTriggerTime 设为 0
            player.jumpTriggerTime = 0;
        }
    }
}
