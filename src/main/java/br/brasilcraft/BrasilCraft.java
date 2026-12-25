package br.brasilcraft;

import br.brasilcraft.blocks.Blocos;
import br.brasilcraft.drinks.Bebidas;
import br.brasilcraft.food.Comidas;
import br.brasilcraft.mobs.Mobs;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Ponto de entrada: apenas inicializa os módulos. */
public final class BrasilCraft implements ModInitializer {
    public static final String MOD_ID = "brasilcraft";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        Blocos.registrar();
        Mobs.registrar();
        Comidas.registrar();
        Bebidas.registrar();
        LOGGER.info("BrasilCraft carregado");
    }
}
