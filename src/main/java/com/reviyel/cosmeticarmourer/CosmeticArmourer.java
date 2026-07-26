package com.reviyel.cosmeticarmourer;

import com.reviyel.cosmeticarmourer.events.ModEvents;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = CosmeticArmourer.MODID, name = CosmeticArmourer.NAME, version = CosmeticArmourer.VERSION, clientSideOnly = true)
public class CosmeticArmourer {

    public static final String MODID = "cosmeticarmourer";
    public static final String NAME = "CosmeticArmourer's";
    public static final String VERSION = "1.0.0";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new ModEvents());
    }
}


