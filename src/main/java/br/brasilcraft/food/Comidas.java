package br.brasilcraft.food;

import br.brasilcraft.BrasilCraft;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

/** Comidas brasileiras. O açaí dá velocidade e devolve a tigela. */
public final class Comidas {
    public static final List<Item> ITENS = new ArrayList<>();

    public static void registrar() {
        Consumable energia = Consumables.defaultFood()
                .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 600)))
                .build();
        ResourceKey<Item> chave = chave("acai");
        adicionar(chave, new Item.Properties().setId(chave)
                .food(valores(6, 0.6f), energia).usingConvertsTo(Items.BOWL));
        comida("tapioca", 5, 0.6f);
        comida("pao_de_queijo", 5, 0.6f);
        comida("coxinha", 7, 0.7f);
        comida("pastel", 7, 0.6f);
        comida("brigadeiro", 3, 0.3f);
        comida("acaraje", 8, 0.7f);
        comida("pamonha", 6, 0.6f);
        comida("milho_cozido", 5, 0.6f);
    }

    private static void comida(String nome, int fome, float saturacao) {
        ResourceKey<Item> chave = chave(nome);
        adicionar(chave, new Item.Properties().setId(chave).food(valores(fome, saturacao)));
    }

    private static FoodProperties valores(int fome, float saturacao) {
        return new FoodProperties.Builder().nutrition(fome).saturationModifier(saturacao).build();
    }

    private static ResourceKey<Item> chave(String nome) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BrasilCraft.MOD_ID, nome));
    }

    private static void adicionar(ResourceKey<Item> chave, Item.Properties propriedades) {
        ITENS.add(Registry.register(BuiltInRegistries.ITEM, chave, new Item(propriedades)));
    }
}
