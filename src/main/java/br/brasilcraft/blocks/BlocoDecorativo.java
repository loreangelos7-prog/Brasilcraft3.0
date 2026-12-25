package br.brasilcraft.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Bloco cuja colisão segue o desenho do modelo 3D. */
final class BlocoDecorativo extends Block {
    static final VoxelShape MESA_DE_BAR = Shapes.or(
            Block.box(1, 13, 1, 15, 15, 15),
            Block.box(7, 1, 7, 9, 13, 9),
            Block.box(4, 0, 4, 12, 1, 12));
    static final VoxelShape BANCO_DE_BAR = Shapes.or(
            Block.box(4, 8, 4, 12, 10, 12),
            Block.box(4, 0, 4, 6, 8, 6),
            Block.box(4, 0, 10, 6, 8, 12),
            Block.box(10, 0, 4, 12, 8, 6),
            Block.box(10, 0, 10, 12, 8, 12));
    static final VoxelShape CAIXA_DAGUA = Shapes.or(
            Block.box(2, 2, 2, 14, 13, 14),
            Block.box(1, 13, 1, 15, 15, 15),
            Block.box(3, 0, 3, 5, 2, 5),
            Block.box(3, 0, 11, 5, 2, 13),
            Block.box(11, 0, 3, 13, 2, 5),
            Block.box(11, 0, 11, 13, 2, 13));
    static final VoxelShape POSTE_DE_RUA = Shapes.or(
            Block.box(6, 0, 6, 10, 2, 10),
            Block.box(7, 2, 7, 9, 11, 9),
            Block.box(5, 11, 5, 11, 15, 11),
            Block.box(4, 15, 4, 12, 16, 12));

    private final VoxelShape forma;

    BlocoDecorativo(Properties propriedades, VoxelShape forma) {
        super(propriedades);
        this.forma = forma;
    }

    @Override
    protected VoxelShape getShape(BlockState estado, BlockGetter mundo, BlockPos pos, CollisionContext contexto) {
        return forma;
    }
}
