package org.fentanylsolutions.drobiazgi.core;

import java.util.List;
import java.util.Set;

import org.fentanylsolutions.drobiazgi.Drobiazgi;
import org.fentanylsolutions.fentlib.core.FentEarlyMixinLoader;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;

import cpw.mods.fml.relauncher.IFMLLoadingPlugin;

@SuppressWarnings("unused")
@IFMLLoadingPlugin.MCVersion("1.7.10")
public class EarlyMixinLoader extends FentEarlyMixinLoader {

    @Override
    public String getMixinConfig() {
        return "mixins." + Drobiazgi.MODID + ".early.json";
    }

    @Override
    public List<String> getMixins(Set<String> loadedCoreMods) {
        return IMixins.getEarlyMixins(Mixins.class, loadedCoreMods);
    }
}
