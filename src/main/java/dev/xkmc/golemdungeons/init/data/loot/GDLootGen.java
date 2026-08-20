package dev.xkmc.golemdungeons.init.data.loot;

import com.tterrag.registrate.providers.loot.RegistrateLootTableProvider;
import dev.xkmc.golemdungeons.init.GolemDungeons;
import dev.xkmc.golemdungeons.init.data.spawn.FactoryGolemSpawn;
import dev.xkmc.golemdungeons.init.data.spawn.PiglinGolemSpawn;
import dev.xkmc.golemdungeons.init.data.spawn.SculkGolemSpawn;
import dev.xkmc.golemdungeons.init.reg.GDItems;
import dev.xkmc.l2core.serial.loot.LootTableTemplate;
import dev.xkmc.modulargolems.init.registrate.GolemItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

public class GDLootGen {

	public static final ResourceKey<LootTable> FACTORY = ResourceKey.create(Registries.LOOT_TABLE, FactoryGolemSpawn.FACTORY_ALL.withPrefix("trial_reward/"));
	public static final ResourceKey<LootTable> PIGLIN = ResourceKey.create(Registries.LOOT_TABLE, PiglinGolemSpawn.PIGLIN_ALL.withPrefix("trial_reward/"));
	public static final ResourceKey<LootTable> SCULK = ResourceKey.create(Registries.LOOT_TABLE, SculkGolemSpawn.SCULK_ALL.withPrefix("trial_reward/"));

	public static final ResourceKey<LootTable> SCULK_ROOT = loc("sculk_factory/root");
	public static final ResourceKey<LootTable> SCULK_CRANE = loc("sculk_factory/crane");
	public static final ResourceKey<LootTable> SCULK_HEART_CHEST = loc("sculk_factory/heart_chest");
	public static final ResourceKey<LootTable> SCULK_HEART_BARREL = loc("sculk_factory/heart_barrel");

	public static final ResourceKey<LootTable> PIGLIN_CHEST = loc("piglin_factory/root");

	public static final ResourceKey<LootTable> FACTORY_ROOM_CHEST = loc("abandoned_factory/room_chest");
	public static final ResourceKey<LootTable> FACTORY_ROOM_BARREL = loc("abandoned_factory/room_barrel");
	public static final ResourceKey<LootTable> FACTORY_ROOM_GRAVEL = loc("abandoned_factory/room_gravel");
	public static final ResourceKey<LootTable> FACTORY_END_CHEST = loc("abandoned_factory/end_chest");
	public static final ResourceKey<LootTable> FACTORY_END_GRAVEL = loc("abandoned_factory/end_gravel");

	public static ResourceKey<LootTable> loc(String id) {
		return ResourceKey.create(Registries.LOOT_TABLE, GolemDungeons.loc(id));
	}

	@SuppressWarnings("deprecation")
	public static void genLoot(RegistrateLootTableProvider pvd) {
		{

			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(FACTORY,
					LootTable.lootTable()
							.withPool(LootPool.lootPool()
									.add(LootItem.lootTableItem(GolemItems.SIZE_UPGRADE))
									.add(LootItem.lootTableItem(GolemItems.RECYCLE))
									.add(LootItem.lootTableItem(GolemItems.GOLD))
									.add(LootItem.lootTableItem(GolemItems.SWIM))
									.add(LootItem.lootTableItem(GolemItems.DIAMOND))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.GUNPOWDER, 16, 24))
									.add(LootTableTemplate.getItem(Items.COAL, 16, 24))
									.add(LootTableTemplate.getItem(Items.ENDER_PEARL, 8, 12))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.REDSTONE, 16, 24))
									.add(LootTableTemplate.getItem(Items.LAPIS_LAZULI, 16, 24))
									.add(LootTableTemplate.getItem(Items.AMETHYST_SHARD, 16, 24))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.EMERALD, 4, 8))
									.add(LootTableTemplate.getItem(Items.DIAMOND, 3, 6))
							)
							.withPool(LootPool.lootPool()
									.add(LootItem.lootTableItem(GDItems.MEDAL_OF_CONQUEROR))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(GDItems.XP_CAPSULE.get(), 3, 5))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.GOLD_INGOT, 12, 16))
									.add(LootTableTemplate.getItem(Items.GOLDEN_APPLE, 4, 6))
									.add(LootTableTemplate.getItem(Items.ENCHANTED_GOLDEN_APPLE, 1))
									.add(LootTableTemplate.getItem(GDItems.TRIAL_MEDAL.get(), 1))
							)
			));
		}

		{
			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(PIGLIN,
					LootTable.lootTable()
							.withPool(LootPool.lootPool()
									.add(LootItem.lootTableItem(GolemItems.RECYCLE))
									.add(LootItem.lootTableItem(GolemItems.NETHERITE))
									.add(LootItem.lootTableItem(GolemItems.ENCHANTED_GOLD))
									.add(LootItem.lootTableItem(GolemItems.ADD_DIAMOND))
									.add(LootItem.lootTableItem(GolemItems.ADD_NETHERITE))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.GHAST_TEAR, 12, 16))
									.add(LootTableTemplate.getItem(Items.BLAZE_ROD, 12, 16))
									.add(LootTableTemplate.getItem(Items.ENDER_PEARL, 12, 16))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.OBSIDIAN, 16, 24))
									.add(LootTableTemplate.getItem(Items.CRYING_OBSIDIAN, 16, 24))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, 3, 6))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(GDItems.XP_CAPSULE.get(), 6, 8))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.WITHER_SKELETON_SKULL, 4, 8))
									.add(LootTableTemplate.getItem(Items.NETHER_STAR, 1))
									.add(LootTableTemplate.getItem(GDItems.TRIAL_MEDAL.get(), 1))
							)
			));
		}

		{
			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(SCULK,
					LootTable.lootTable()
							.withPool(LootTableTemplate.getPool(3, 1)
									.add(LootItem.lootTableItem(GolemItems.RECYCLE))
									.add(LootItem.lootTableItem(GolemItems.ENCHANTED_GOLD))
									.add(LootItem.lootTableItem(GolemItems.ADD_DIAMOND))
									.add(LootItem.lootTableItem(GolemItems.CAULDRON))
									.add(LootItem.lootTableItem(GolemItems.TALENTED))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.ECHO_SHARD, 12, 18))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(GDItems.XP_CAPSULE.get(), 6, 8))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.ENCHANTED_GOLDEN_APPLE, 3, 6))
									.add(LootTableTemplate.getItem(GDItems.TRIAL_MEDAL.get(), 1))
							)
			));
		}

		{
			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(SCULK_ROOT,
					LootTable.lootTable()
							.withPool(LootTableTemplate.getPool(3, 1)
									.add(LootTableTemplate.getItem(GolemItems.GOLEM_TEMPLATE.get(), 4, 8))
									.add(LootTableTemplate.getItem(GolemItems.EMPTY_UPGRADE.get(), 4, 8))
							)
							.withPool(LootTableTemplate.getPool(3, 1)
									.add(LootTableTemplate.getItem(Items.COAL, 8, 16))
									.add(LootTableTemplate.getItem(Items.AMETHYST_SHARD, 8, 16))
									.add(LootTableTemplate.getItem(Items.LAPIS_LAZULI, 8, 16))
									.add(LootTableTemplate.getItem(Items.REDSTONE, 8, 16))
									.add(LootTableTemplate.getItem(GDItems.XP_PILL.get(), 8, 16))
							)
							.withPool(LootTableTemplate.getPool(2, 1)
									.add(LootTableTemplate.getItem(Items.IRON_INGOT, 4, 8))
									.add(LootTableTemplate.getItem(Items.COPPER_INGOT, 4, 8))
									.add(LootTableTemplate.getItem(Items.GOLD_INGOT, 2, 4))
									.add(LootTableTemplate.getItem(Items.DIAMOND, 1, 3))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.ECHO_SHARD, 1, 3))
							)
			));

			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(SCULK_CRANE,
					LootTable.lootTable()
							.withPool(LootTableTemplate.getPool(2, 1)
									.add(LootTableTemplate.getItem(Items.ANVIL, 4, 8))
									.add(LootTableTemplate.getItem(Items.IRON_BLOCK, 4, 8))
									.add(LootTableTemplate.getItem(Items.IRON_INGOT, 16, 32))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.ECHO_SHARD, 1, 3))
							)
			));

			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(SCULK_HEART_BARREL,
					LootTable.lootTable()
							.withPool(LootTableTemplate.getPool(3, 1)
									.add(LootTableTemplate.getItem(GolemItems.GOLEM_TEMPLATE.get(), 4, 8))
									.add(LootTableTemplate.getItem(GolemItems.EMPTY_UPGRADE.get(), 4, 8))
							)
							.withPool(LootTableTemplate.getPool(4, 1)
									.add(LootTableTemplate.getItem(Items.AMETHYST_SHARD, 8, 16))
									.add(LootTableTemplate.getItem(Items.LAPIS_LAZULI, 8, 16))
									.add(LootTableTemplate.getItem(Items.REDSTONE, 8, 16))
									.add(LootTableTemplate.getItem(Items.IRON_INGOT, 8, 16))
									.add(LootTableTemplate.getItem(Items.GOLD_INGOT, 2, 4))
									.add(LootTableTemplate.getItem(Items.DIAMOND, 1, 3))
									.add(LootTableTemplate.getItem(GDItems.XP_PILL.get(), 8, 16))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.ECHO_SHARD, 4, 6))
							)
			));

			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(SCULK_HEART_CHEST,
					LootTable.lootTable()
							.withPool(LootTableTemplate.getPool(4, 1)
									.add(LootTableTemplate.getItem(Items.AMETHYST_SHARD, 8, 16))
									.add(LootTableTemplate.getItem(Items.IRON_INGOT, 4, 8))
									.add(LootTableTemplate.getItem(Items.DIAMOND, 1, 3))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.ECHO_SHARD, 6, 8))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(GDItems.TRIAL_MEDAL.get(), 1))
							)
			));
		}

		{

			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(PIGLIN_CHEST,
					LootTable.lootTable()
							.withPool(LootTableTemplate.getPool(3, 1)
									.add(LootTableTemplate.getItem(GolemItems.GOLEM_TEMPLATE.get(), 4, 8))
									.add(LootTableTemplate.getItem(GolemItems.EMPTY_UPGRADE.get(), 4, 8))
							)
							.withPool(LootTableTemplate.getPool(3, 1)
									.add(LootTableTemplate.getItem(Items.NETHERITE_INGOT, 1, 2))
									.add(LootTableTemplate.getItem(Items.NETHERITE_SCRAP, 4, 8))
									.add(LootTableTemplate.getItem(Items.ANCIENT_DEBRIS, 4, 8))
									.add(LootTableTemplate.getItem(Items.GOLD_INGOT, 16, 24))
									.add(LootTableTemplate.getItem(GDItems.XP_CAPSULE.get(), 3, 5))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, 1, 3))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.NETHERITE_INGOT, 1))
									.add(LootTableTemplate.getItem(Items.ENCHANTED_GOLDEN_APPLE, 1))
									.add(LootTableTemplate.getItem(GDItems.TRIAL_MEDAL.get(), 1))
							)
			));
		}

		{

			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(FACTORY_ROOM_CHEST,
					LootTable.lootTable()
							.withPool(LootTableTemplate.getPool(3, 1)
									.add(LootTableTemplate.getItem(GolemItems.GOLEM_TEMPLATE.get(), 4, 8))
									.add(LootTableTemplate.getItem(GolemItems.EMPTY_UPGRADE.get(), 4, 8))
							)
							.withPool(LootTableTemplate.getPool(4, 1)
									.add(LootTableTemplate.getItem(Items.AMETHYST_SHARD, 8, 16))
									.add(LootTableTemplate.getItem(Items.COPPER_INGOT, 8, 16))
									.add(LootTableTemplate.getItem(Items.IRON_INGOT, 4, 8))
									.add(LootTableTemplate.getItem(GDItems.XP_PILL.get(), 8, 16))
							)
			));

			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(FACTORY_ROOM_BARREL,
					LootTable.lootTable()
							.withPool(LootTableTemplate.getPool(4, 1)
									.add(LootTableTemplate.getItem(Items.CLAY_BALL, 4, 8))
									.add(LootTableTemplate.getItem(Items.COAL, 4, 8))
									.add(LootTableTemplate.getItem(Items.FLINT, 4, 8))
									.add(LootTableTemplate.getItem(GDItems.XP_PILL.get(), 4, 8))
							)
							.withPool(LootPool.lootPool()
									.add(LootTableTemplate.getItem(Items.COBWEB, 6, 12))
							)
			));

			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(FACTORY_END_CHEST,
					LootTable.lootTable()
							.withPool(LootTableTemplate.getPool(4, 1)
									.add(LootTableTemplate.getItem(Items.CLAY_BALL, 4, 8))
									.add(LootTableTemplate.getItem(Items.COAL, 4, 8))
									.add(LootTableTemplate.getItem(Items.FLINT, 4, 8))
									.add(LootTableTemplate.getItem(GDItems.XP_PILL.get(), 4, 8))
							)
							.withPool(LootTableTemplate.getPool(2, 1)
									.add(LootTableTemplate.getItem(Items.AMETHYST_SHARD, 6, 12))
									.add(LootTableTemplate.getItem(Items.COPPER_INGOT, 6, 12))
									.add(LootTableTemplate.getItem(Items.IRON_INGOT, 3, 6))
							)
			));

			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(FACTORY_ROOM_GRAVEL,
					LootTable.lootTable()
							.withPool(LootPool.lootPool()
									.add(LootItem.lootTableItem(Items.AMETHYST_SHARD))
									.add(LootItem.lootTableItem(Items.GOLD_INGOT))
									.add(LootItem.lootTableItem(Items.IRON_INGOT))
									.add(LootItem.lootTableItem(Items.COPPER_INGOT))
									.add(LootItem.lootTableItem(Items.CLAY_BALL))
									.add(LootItem.lootTableItem(Items.ENCHANTED_GOLDEN_APPLE))
									.add(LootItem.lootTableItem(Items.GOLDEN_APPLE))
									.add(LootItem.lootTableItem(Items.DIAMOND))
									.add(LootItem.lootTableItem(Items.EMERALD))
									.add(LootItem.lootTableItem(Items.TORCHFLOWER_SEEDS))
									.add(LootItem.lootTableItem(Items.PITCHER_POD))
									.add(LootItem.lootTableItem(GDItems.XP_CAPSULE.get()))
							)
			));

			pvd.addLootAction(LootContextParamSets.CHEST, sub -> sub.accept(FACTORY_END_GRAVEL,
					LootTable.lootTable()
							.withPool(LootPool.lootPool()
									.add(LootItem.lootTableItem(Items.AMETHYST_SHARD))
									.add(LootItem.lootTableItem(Items.GOLD_INGOT))
									.add(LootItem.lootTableItem(Items.IRON_INGOT))
									.add(LootItem.lootTableItem(Items.COPPER_INGOT))
									.add(LootItem.lootTableItem(Items.CLAY_BALL))
									.add(LootItem.lootTableItem(Items.TORCHFLOWER_SEEDS))
									.add(LootItem.lootTableItem(Items.PITCHER_POD))
									.add(LootItem.lootTableItem(GDItems.XP_CAPSULE.get()))
							)
			));
		}

		//TODO TF compat
		//if (ModList.get().isLoaded(TFDispatch.MODID)) TwilightCompatData.genLoot(pvd);

	}

}
