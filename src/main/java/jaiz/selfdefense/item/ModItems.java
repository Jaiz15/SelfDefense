package jaiz.selfdefense.item;


import jaiz.selfdefense.SelfDefense;
import jaiz.selfdefense.item.custom.*;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(SelfDefense.MOD_ID, name), item);
    }

    public static final Item MAGIC_BOOK = registerItem("magic_book",
            new MagicBookItem(new FabricItemSettings().maxCount(1)));

    public static final Item CLAYMORE = registerItem("claymore",
            new ClaymoreItem(ToolMaterials.DIAMOND, 4, -2.8F, new Item.Settings()
                    .maxCount(1)));

    public static final Item BOOM_STICK = registerItem("boom_stick",
            new BoomStickItem(new FabricItemSettings().maxCount(1)));

    public static final Item ICE_SHIELD = registerItem("ice_shield",
            new IceShieldItem(new FabricItemSettings().maxCount(1)));

    public static final Item MAGIC_BOOK_PROJECTILE = registerItem("magic_book_projectile",
            new Item(new FabricItemSettings()));

    public static final Item AIR_RAID = registerItem("air_raid",
            new AirRaidItem(new FabricItemSettings()));

    public static final Item NUKE = registerItem("nuke",
            new Item(new FabricItemSettings()));

    public static final Item BOOM_STICK_PROJECTILE = registerItem("boom_stick_projectile",
            new Item(new FabricItemSettings()));



    public static void registerModItems() {
        SelfDefense.LOGGER.info("registering Mod Items for " +  SelfDefense.MOD_ID);
    }
}

