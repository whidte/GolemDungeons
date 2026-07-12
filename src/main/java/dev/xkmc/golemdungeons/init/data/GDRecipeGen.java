package dev.xkmc.golemdungeons.init.data;

import com.tterrag.registrate.providers.generators.RegistrateRecipeProvider;
import com.tterrag.registrate.util.DataIngredient;
import dev.xkmc.golemdungeons.init.reg.GDItems;
import dev.xkmc.golemdungeons.init.reg.GDModifiers;
import dev.xkmc.modulargolems.init.registrate.GolemItems;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.function.BiFunction;

public class GDRecipeGen {

	public static void genRecipe(RegistrateRecipeProvider pvd) {

		var ri = pvd.registries().lookupOrThrow(Registries.ITEM);

		pvd.storage(() -> Items.EXPERIENCE_BOTTLE, RecipeCategory.MISC, GDItems.XP_PILL);
		pvd.storage(GDItems.XP_PILL, RecipeCategory.MISC, GDItems.XP_CAPSULE);
		pvd.storage(GDItems.XP_CAPSULE, RecipeCategory.MISC, GDItems.XP_BUNDLE);

		unlock(pvd, ShapedRecipeBuilder.shaped(ri, RecipeCategory.MISC, GDItems.EYE_OF_ANCIENT_FACTORY.get())::unlockedBy, GolemItems.GOLEM_TEMPLATE.get())
				.pattern(" A ").pattern("BEB").pattern(" B ")
				.define('A', GolemItems.GOLEM_TEMPLATE)
				.define('E', Items.ENDER_EYE)
				.define('B', Items.RAW_COPPER)
				.save(pvd);

		unlock(pvd, ShapedRecipeBuilder.shaped(ri, RecipeCategory.MISC, GDItems.EYE_OF_CRIMSON_FACTORY.get())::unlockedBy, GDItems.MEDAL_OF_CONQUEROR.get())
				.pattern(" A ").pattern("BEB").pattern(" C ")
				.define('A', GDItems.MEDAL_OF_CONQUEROR)
				.define('E', Items.ENDER_EYE)
				.define('B', Items.BLAZE_POWDER)
				.define('C', Items.NETHERITE_SCRAP)
				.save(pvd);

		unlock(pvd, ShapedRecipeBuilder.shaped(ri, RecipeCategory.MISC, GDItems.EYE_OF_SCULK_FACTORY.get())::unlockedBy, GDItems.MEDAL_OF_CONQUEROR.get())
				.pattern(" A ").pattern("BEB").pattern(" C ")
				.define('A', GDItems.MEDAL_OF_CONQUEROR)
				.define('E', Items.ENDER_EYE)
				.define('B', Items.SCULK)
				.define('C', Items.DIAMOND)
				.save(pvd);

		unlock(pvd, ShapedRecipeBuilder.shaped(ri, RecipeCategory.MISC, GDItems.TRIAL_MEDAL.get())::unlockedBy, GDItems.MEDAL_OF_CONQUEROR.get())
				.pattern("DAD").pattern("ARA").pattern("DAD")
				.define('A', GDItems.MEDAL_OF_CONQUEROR)
				.define('R', Items.REDSTONE_BLOCK)
				.define('D', Items.DIAMOND)
				.save(pvd);

		unlock(pvd, ShapedRecipeBuilder.shaped(ri, RecipeCategory.MISC, GDItems.FLAME_CORE.get())::unlockedBy, GDItems.FLAME_SWORD.get())
				.pattern(" B ").pattern("BEB").pattern(" C ")
				.define('E', GDItems.FLAME_SWORD)
				.define('B', Items.BLAZE_POWDER)
				.define('C', Items.LAVA_BUCKET)
				.save(pvd);


		unlock(pvd, ShapedRecipeBuilder.shaped(ri, RecipeCategory.MISC, GDModifiers.ITEM_REFORGE.get())::unlockedBy, GDItems.FLAME_SWORD.get())
				.pattern(" I ").pattern("BEB").pattern(" C ")
				.define('E', GolemItems.EMPTY_UPGRADE)
				.define('B', GDItems.FLAME_CORE)
				.define('C', Blocks.ANVIL)
				.define('I', Blocks.BLAST_FURNACE)
				.save(pvd);

		//TODO compat
		/*
		if (ModList.get().isLoaded(CataDispatch.MODID)) {
			CataclysmCompatData.genRecipe(pvd);
		}
		if (ModList.get().isLoaded(TFDispatch.MODID)) {
			TwilightCompatData.genRecipe(pvd);
		}

		 */

	}

	public static <T> T unlock(RegistrateRecipeProvider pvd, BiFunction<String, Criterion<InventoryChangeTrigger.TriggerInstance>, T> func, Item item) {
		return func.apply("has_" + pvd.safeName(item), DataIngredient.items(item).getCriterion(pvd));
	}


}
