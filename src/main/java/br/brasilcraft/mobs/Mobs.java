package br.brasilcraft.mobs;

import br.brasilcraft.BrasilCraft;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public final class Mobs {
    private static final Identifier ID = Identifier.fromNamespaceAndPath(BrasilCraft.MOD_ID, "capivara");
    private static final ResourceKey<EntityType<?>> CHAVE = ResourceKey.create(Registries.ENTITY_TYPE, ID);

    public static final EntityType<Capivara> CAPIVARA = Registry.register(BuiltInRegistries.ENTITY_TYPE, CHAVE,
            EntityType.Builder.of(Capivara::new, MobCategory.CREATURE).sized(0.9f, 0.9f).build(CHAVE));

    public static Item ovo;

    public static void registrar() {
        FabricDefaultAttributeRegistry.register(CAPIVARA, Animal.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.22));
        SpawnPlacements.register(CAPIVARA, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        ResourceKey<Item> chaveOvo = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(BrasilCraft.MOD_ID, "capivara_spawn_egg"));
        ovo = Registry.register(BuiltInRegistries.ITEM, chaveOvo,
                new SpawnEggItem(new Item.Properties().setId(chaveOvo).spawnEgg(CAPIVARA)));
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.PLAINS, Biomes.SAVANNA),
                MobCategory.CREATURE, CAPIVARA, 6, 2, 4);
    }
}
