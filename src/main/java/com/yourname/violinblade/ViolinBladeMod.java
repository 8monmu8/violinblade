package com.yourname.violinblade;

import com.yourname.violinblade.registry.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ViolinBladeMod.MODID)
public class ViolinBladeMod {
    public static final String MODID = "violinblade";

    public ViolinBladeMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
        bus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent e) {
        if (e.getTabKey() == CreativeModeTabs.COMBAT) {
            e.accept(ModItems.SWIFT_SWORD);
            e.accept(ModItems.VIOLIN);
        }
    }
}
