package dev.xkmc.golemdungeons.content.structure;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.xkmc.golemdungeons.init.reg.GDWorldGen;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElementType;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.Optional;

public class GDCustomPiece extends GDSimplePiece {

	public static final MapCodec<GDCustomPiece> CODEC = RecordCodecBuilder.mapCodec((i) -> i.group(
			templateCodec(),
			processorsCodec(),
			projectionCodec(),
			TerrainAdjustment.CODEC.fieldOf("terrain_adjustment").forGetter(e -> e.adj),
			Codec.INT.fieldOf("horizontal_expansion").forGetter(e -> e.xzMargin),
			Codec.INT.optionalFieldOf("thickness").forGetter(e -> e.fixHeight == 0 ? Optional.empty() : Optional.of(e.fixHeight))
	).apply(i, GDCustomPiece::new));


	private final TerrainAdjustment adj;
	private final int xzMargin, fixHeight;

	protected GDCustomPiece(
			Either<Identifier, StructureTemplate> id,
			Holder<StructureProcessorList> list,
			StructureTemplatePool.Projection proj,
			TerrainAdjustment adj, int xz, Optional<Integer> fixHeight) {
		super(id, list, proj);
		this.adj = adj;
		this.xzMargin = xz;
		this.fixHeight = fixHeight.orElse(0);
	}

	public GDCustomPiece(
			Identifier template,
			Holder<StructureProcessorList> list,
			StructureTemplatePool.Projection proj,
			TerrainAdjustment adj, int xz, int fixHeight
	) {
		this(Either.left(template), list, proj, adj, xz, Optional.of(fixHeight));
	}

	public StructurePoolElementType<?> getType() {
		return GDWorldGen.CUSTOM.get();
	}

	public BoundingBox getBeardifierBox(StructurePiece piece) {
		var box = piece.getBoundingBox();
		return new BoundingBox(
				box.minX() - xzMargin, box.minY(), box.minZ() - xzMargin,
				box.maxX() + xzMargin, Math.max(box.minY() + fixHeight, box.maxY()), box.maxZ() + xzMargin
		);
	}

	public TerrainAdjustment getTerrainAdjustment() {
		return adj;
	}

}
