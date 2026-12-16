package org.fentanylsolutions.drobiazgi.core;

import com.gtnewhorizon.gtnhmixins.builders.IBaseTransformer.Phase;
import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

public enum Mixins implements IMixins {

    BIOME_DICTIONARY(
        new MixinBuilder("Biome dictionary tags for biomes with local IDs, such as LOTR").setPhase(Phase.EARLY)
            .addCommonMixins("minecraftforge.MixinBiomeDictionary")),
    COMPASS(new MixinBuilder("Compass target").setPhase(Phase.EARLY)
        .addClientMixins("minecraft.MixinTextureCompass")),
    DOGGY_TALENTS(new MixinBuilder("Doggy Talents' fetching and throws").setPhase(Phase.LATE)
        .addRequiredMod(TargetMod.DOGGY_TALENTS)
        .addCommonMixins("doggytalents.MixinEntityAIFetch", "doggytalents.MixinItemThrowBone")),
    CUSTOM_NPCS(new MixinBuilder("Drobiazgi spawning in place of CustomNPCs' natural spawning").setPhase(Phase.LATE)
        .addRequiredMod(TargetMod.CUSTOM_NPCS)
        .addCommonMixins("customnpcs.MixinNPCSpawning")),
    LOTR(new MixinBuilder("LOTR's mugs, territorial bears and lions, and spawner previews").setPhase(Phase.LATE)
        .addRequiredMod(TargetMod.LOTR)
        .addCommonMixins("lotr.MixinLOTRItemMug", "lotr.MixinLOTREntityBear", "lotr.MixinLOTREntityLion")
        .addClientMixins("lotr.MixinLOTRTileEntityMobSpawnerRenderer")),
    MO_CREATURES(new MixinBuilder("Territorial Mo' Creatures animals").setPhase(Phase.LATE)
        .addRequiredMod(TargetMod.MO_CREATURES)
        .addCommonMixins("MoCreatures.MixinMoCEntityAnimal")),
    OCEANCRAFT(new MixinBuilder("OceanCraft's whale variants, sand, shells and events").setPhase(Phase.LATE)
        .addRequiredMod(TargetMod.OCEANCRAFT)
        .addCommonMixins(
            "Oceancraft.MixinEntityRegisterOceancraft",
            "Oceancraft.MixinEntityWhaleItem",
            "Oceancraft.MixinWorldGenShells",
            "Oceancraft.MixinWorldGenQuickSand",
            "Oceancraft.MixinBlockQuickSand",
            "Oceancraft.MixinBlockShells",
            "Oceancraft.MixinItemShells",
            "Oceancraft.MixinWorldGenPillarHouse",
            "Oceancraft.MixinOceancraftGoDeepEvent")
        .addClientMixins("Oceancraft.MixinClientProxyOceancraft"));

    private final MixinBuilder builder;

    Mixins(MixinBuilder builder) {
        this.builder = builder;
    }

    @Override
    public MixinBuilder getBuilder() {
        return builder;
    }
}
