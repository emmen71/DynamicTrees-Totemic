package maxhyper.dynamictreestotemic;

import com.ferreusveritas.dynamictrees.api.registry.RegistryHandler;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.common.Mod;

@Mod(DynamicTreesTotemic.MOD_ID)
public class DynamicTreesTotemic {

    public static final String MOD_ID = "dttotemic";

    public DynamicTreesTotemic() {
        RegistryHandler.setup(MOD_ID);
    }

    public static ResourceLocation location(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
