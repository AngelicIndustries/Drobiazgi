package org.fentanylsolutions.drobiazgi.core;

import com.gtnewhorizon.gtnhmixins.builders.ITargetMod;
import com.gtnewhorizon.gtnhmixins.builders.TargetModBuilder;

/** Optional targets of the late mixins. */
public enum TargetMod implements ITargetMod {

    CUSTOM_NPCS(new TargetModBuilder().setModId("customnpcs")),
    DOGGY_TALENTS(new TargetModBuilder().setModId("doggytalents")),
    LOTR(new TargetModBuilder().setModId("lotr")),
    MO_CREATURES(new TargetModBuilder().setModId("MoCreatures")),
    OCEANCRAFT(new TargetModBuilder().setModId("Oceancraft"));

    private final TargetModBuilder builder;

    TargetMod(TargetModBuilder builder) {
        this.builder = builder;
    }

    @Override
    public TargetModBuilder getBuilder() {
        return builder;
    }
}
