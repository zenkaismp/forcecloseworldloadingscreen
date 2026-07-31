package eu.kennytv.forcecloseloadingscreen;

import net.minecraftforge.fml.common.Mod;

// Client-only mod; all behavior lives in the mixins. This class just gives Forge a mod entrypoint.
@Mod(ForceCloseLoadingScreen.MOD_ID)
public final class ForceCloseLoadingScreen {
    public static final String MOD_ID = "forcecloseworldloadingscreen";

    public ForceCloseLoadingScreen() {
    }
}
