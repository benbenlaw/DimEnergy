package com.benbenlaw.dimenergy;

import com.benbenlaw.dimenergy.screen.ScreenDimEnergy;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

/** Client only. */
public class DimEnergyScreens {

    private static final DependentDeferredRegister.MenuScreen SCREENS =
            DependentDeferredRegister.createMenuScreens(DimEnergy.MOD_ID);

    public static void register(IEventBus eventBus) {
        SCREENS.registerScreen(DimEnergy.DIMENERGY_MENU, ScreenDimEnergy::new);
        // RIFTS DISABLED: register ScreenRiftDimEnergy here as well
        SCREENS.register(eventBus);
    }
}
