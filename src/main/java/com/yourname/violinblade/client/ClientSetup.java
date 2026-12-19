package com.yourname.violinblade.client;

import com.yourname.violinblade.ViolinBladeMod;
import com.yourname.violinblade.item.ViolinItem;
import com.yourname.violinblade.registry.ModItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = ViolinBladeMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() ->
            ItemProperties.register(ModItems.SWIFT_SWORD.get(),
                new ResourceLocation(ViolinBladeMod.MODID, "violin_pair"),
                (stack, level, entity, seed) -> isBowMode(stack, entity) ? 1.0F : 0.0F));
    }

    /**
     * เป็นคันชักเมื่อ: ดาบอยู่ "มือรอง" และ "มือหลัก" ถือไวโอลินเท่านั้น
     * ถ้าเก็บอยู่ในช่องเก็บของ (entity == null) จะเป็นดาบปกติ
     */
    private static boolean isBowMode(ItemStack stack, LivingEntity entity) {
        if (entity == null) return false;
        boolean inOffhand = entity.getOffhandItem() == stack;
        boolean mainIsViolin = entity.getMainHandItem().getItem() instanceof ViolinItem;
        return inOffhand && mainIsViolin;
    }
}
