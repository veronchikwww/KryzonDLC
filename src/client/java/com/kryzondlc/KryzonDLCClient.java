package com.kryzondlc;

import net.fabricmc.api.ClientModInitializer;

public class KryzonDLCClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Место для интеграции собственных рендереров. 
        // Стандартный рендер майнкрафта не вызывается и не переопределяется здесь.
        KryzonDLC.LOGGER.info("KryzonDLC Client initialized. Preparing custom render engine...");
    }
}
