package gay.asoji.dispatch.fabric;

import gay.asoji.stringdispatch.StringDispatch;
import net.fabricmc.api.ModInitializer;

public class StringDispatchFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        StringDispatch.init();
    }
}
