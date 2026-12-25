package br.brasilcraft.client;

import br.brasilcraft.BrasilCraft;
import br.brasilcraft.mobs.Capivara;
import br.brasilcraft.mobs.Mobs;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public final class BrasilCraftClient implements ClientModInitializer {
    private static final ModelLayerLocation CAMADA = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(BrasilCraft.MOD_ID, "capivara"), "main");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(CAMADA, CapivaraModel::criar);
        EntityRendererRegistry.register(Mobs.CAPIVARA, Renderizador::new);
    }

    private static final class Renderizador
            extends MobRenderer<Capivara, LivingEntityRenderState, CapivaraModel> {
        private static final Identifier TEXTURA = Identifier.fromNamespaceAndPath(
                BrasilCraft.MOD_ID, "textures/entity/capivara.png");

        Renderizador(EntityRendererProvider.Context contexto) {
            super(contexto, new CapivaraModel(contexto.bakeLayer(CAMADA)), 0.5f);
        }

        @Override
        public LivingEntityRenderState createRenderState() {
            return new LivingEntityRenderState();
        }

        @Override
        public Identifier getTextureLocation(LivingEntityRenderState estado) {
            return TEXTURA;
        }

        @Override
        protected void scale(LivingEntityRenderState estado, PoseStack pose) {
            if (estado.isBaby) pose.scale(0.5f, 0.5f, 0.5f);
        }
    }
}
