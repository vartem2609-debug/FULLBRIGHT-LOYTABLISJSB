package com.ultradimension;

import com.mojang.logging.LogUtils;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * ULTRA DIMENSION — JJS x TSB Core Mod Entrypoint.
 * Target: Minecraft 1.20.1 | Forge 47.3.0 | Java 17
 */
@Mod(UltraDimension.MOD_ID)
public final class UltraDimension {

    public static final String MOD_ID = "ultradimension";
    public static final Logger LOGGER = LogUtils.getLogger();

    public UltraDimension() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Регистрация фаз жизненного цикла мода
        modEventBus.addListener(this::commonSetup);

        // Регистрация в глобальной шине событий Forge (геймплей, серверные тики)
        MinecraftForge.EVENT_BUS.register(this);

        LOGGER.info("ULTRA DIMENSION — Mod core initialized successfully [1.20.1 Forge]");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            LOGGER.info("ULTRA DIMENSION — Common setup tasks executed.");
        });
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("ULTRA DIMENSION — Dedicated/Integrated server starting.");
    }

    /**
     * Клиентские события инициализации (GUI, рендереры, бинды клавиш)
     */
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                LOGGER.info("ULTRA DIMENSION — Client engine setup completed.");
            });
        }
    }
}
