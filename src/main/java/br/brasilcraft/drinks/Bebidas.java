package br.brasilcraft.drinks;

import br.brasilcraft.BrasilCraft;
import br.brasilcraft.blocks.Blocos;
import br.brasilcraft.food.Comidas;
import br.brasilcraft.mobs.Mobs;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumables;

/** Bebidas do mod: usam a animação de beber e devolvem a garrafa. */
public final class Bebidas {
    private static final List<Item> TODAS = new ArrayList<>();

    public static final Item GUARANA = bebida("guarana", 3, 0.3f);
    public static final Item SUCO_DE_MARACUJA = bebida("suco_de_maracuja", 4, 0.3f);
    public static final Item SUCO_DE_CAJU = bebida("suco_de_caju", 4, 0.3f);
    public static final Item SUCO_DE_ACEROLA = bebida("suco_de_acerola", 4, 0.3f);
    public static final Item CALDO_DE_CANA = bebida("caldo_de_cana", 5, 0.4f);
    public static final Item AGUA_DE_COCO = bebida("agua_de_coco", 3, 0.4f);

    private static Item bebida(String nome, int fome, float saturacao) {
        ResourceKey<Item> chave = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(BrasilCraft.MOD_ID, nome));
        FoodProperties comida = new FoodProperties.Builder()
                .nutrition(fome).saturationModifier(saturacao).alwaysEdible().build();
        Item item = new Item(new Item.Properties()
                .setId(chave)
                .stacksTo(16)
                .food(comida, Consumables.DEFAULT_DRINK)
                .usingConvertsTo(Items.GLASS_BOTTLE));
        TODAS.add(item);
        return Registry.register(BuiltInRegistries.ITEM, chave, item);
    }

    public static void registrar() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(BrasilCraft.MOD_ID, "geral"),
                FabricItemGroup.builder()
                        .title(Component.translatable("itemGroup.brasilcraft"))
                        .icon(() -> new ItemStack(GUARANA))
                        .displayItems((parametros, saida) -> {
                            TODAS.forEach(saida::accept);
                            Comidas.ITENS.forEach(saida::accept);
                            Blocos.ITENS.forEach(saida::accept);
                            saida.accept(Mobs.ovo);
                        })
                        .build());
    }
}
