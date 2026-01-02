package jaiz.selfdefense.item;

import jaiz.selfdefense.SelfDefense;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup GROUP = Registry.register(Registries.ITEM_GROUP, Identifier.of(SelfDefense.MOD_ID, "selfdefense"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.selfdefense"))
                    .icon(() -> new ItemStack(ModItems.MAGIC_BOOK.asItem())).entries((displayContext, entries) -> {
                        // things go here
                        entries.add(ModItems.MAGIC_BOOK);
                        entries.add(ModItems.CLAYMORE);
                        entries.add(ModItems.ICE_SHIELD);
                        entries.add(ModItems.BOOM_STICK);
                        entries.add(ModItems.AIR_RAID);
                    }).build());

    public static void registerItemGroups() {
         SelfDefense.LOGGER.info("Registering Item Groups");
    }
}
