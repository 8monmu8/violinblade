package com.yourname.violinblade.registry;

import com.yourname.violinblade.ViolinBladeMod;
import com.yourname.violinblade.item.SwiftSwordItem;
import com.yourname.violinblade.item.ViolinItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ViolinBladeMod.MODID);

    // ดาบว่องไว: ดาเมจต่ำกว่าดาบเพชรเล็กน้อย แต่ความเร็วโจมตีสูง
    public static final RegistryObject<Item> SWIFT_SWORD = ITEMS.register("swift_sword",
            () -> new SwiftSwordItem(Tiers.DIAMOND, 2, -1.2F, new Item.Properties()));

    // ไวโอลิน: ฟันได้ ช้ากว่าดาบ
    public static final RegistryObject<Item> VIOLIN = ITEMS.register("violin",
            () -> new ViolinItem(Tiers.IRON, 2, -2.4F, new Item.Properties()));
}
