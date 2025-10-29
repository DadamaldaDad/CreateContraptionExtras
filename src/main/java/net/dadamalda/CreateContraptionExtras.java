package net.dadamalda;
/*? if fabric {*/
import net.fabricmc.api.ModInitializer;
/*?}*/

/*? if forge {*/
/*import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
*/
/*?}*/

/*? if neoforge {*/
/*import net.neoforged.fml.ModContainer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
*/
/*?}*/

/*? if forgeLike {*/
/*@Mod("create_contraption_extras")
public class CreateContraptionExtras {*/
/*?}*/

/*? if fabric {*/
public class CreateContraptionExtras implements ModInitializer {
/*?}*/

    /*? if forge {*/
    /*public CreateContraptionExtras(final FMLJavaModLoadingContext context) {}*/
    /*?}*/

    /*? if neoforge {*/
    /*public CreateContraptionExtras(IEventBus modEventBus, ModContainer modContainer) {}*/
    /*?}*/

    /*? if fabric {*/
    @Override
    public void onInitialize() {}
    /*?}*/
}
