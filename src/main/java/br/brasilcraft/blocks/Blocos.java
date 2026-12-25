package br.brasilcraft.blocks;

import br.brasilcraft.BrasilCraft;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Objetos decorativos com modelos 3D próprios. */
public final class Blocos {
    public static final List<Item> ITENS = new ArrayList<>();

    public static final Block MESA_DE_BAR = bloco("mesa_de_bar", 0, BlocoDecorativo.MESA_DE_BAR);
    public static final Block BANCO_DE_BAR = bloco("banco_de_bar", 0, BlocoDecorativo.BANCO_DE_BAR);
    public static final Block CAIXA_DAGUA = bloco("caixa_dagua", 0, BlocoDecorativo.CAIXA_DAGUA);
    public static final Block POSTE_DE_RUA = bloco("poste_de_rua", 14, BlocoDecorativo.POSTE_DE_RUA);

    private static Block bloco(String nome, int luz, VoxelShape forma) {
        Identifier id = Identifier.fromNamespaceAndPath(BrasilCraft.MOD_ID, nome);
        ResourceKey<Block> chave = ResourceKey.create(Registries.BLOCK, id);
        Block bloco = Registry.register(BuiltInRegistries.BLOCK, chave, new BlocoDecorativo(
                BlockBehaviour.Properties.of().setId(chave).strength(1.0f).noOcclusion()
                        .lightLevel(estado -> luz), forma));
        ResourceKey<Item> chaveItem = ResourceKey.create(Registries.ITEM, id);
        ITENS.add(Registry.register(BuiltInRegistries.ITEM, chaveItem, new BlockItem(bloco,
                new Item.Properties().setId(chaveItem).useBlockDescriptionPrefix())));
        return bloco;
    }

    public static void registrar() {
        // A chamada carrega a classe e registra os blocos.
    }
}
