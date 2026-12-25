package br.brasilcraft.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

/** Modelo original da capivara. */
public class CapivaraModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart cabeca;
    private final ModelPart[] pernas = new ModelPart[4];

    public CapivaraModel(ModelPart raiz) {
        super(raiz);
        cabeca = raiz.getChild("cabeca");
        for (int i = 0; i < 4; i++) pernas[i] = raiz.getChild("perna" + i);
    }

    public static LayerDefinition criar() {
        MeshDefinition malha = new MeshDefinition();
        PartDefinition raiz = malha.getRoot();
        raiz.addOrReplaceChild("corpo", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-5, -4, -8, 10, 9, 16), PartPose.offset(0, 15, 0));
        PartDefinition cabeca = raiz.addOrReplaceChild("cabeca", CubeListBuilder.create().texOffs(0, 25)
                .addBox(-3.5f, -5, -8, 7, 7, 9), PartPose.offset(0, 13, -7));
        for (int lado : new int[] {-3, 1}) {
            cabeca.addOrReplaceChild("orelha" + lado, CubeListBuilder.create().texOffs(32, 25)
                    .addBox(lado, -7, -2, 2, 2, 1), PartPose.ZERO);
        }
        for (int i = 0; i < 4; i++) {
            raiz.addOrReplaceChild("perna" + i, CubeListBuilder.create().texOffs(0, 41)
                    .addBox(-1.5f, 0, -1.5f, 3, 5, 3),
                    PartPose.offset(i % 2 == 0 ? -3 : 3, 19, i < 2 ? -5.5f : 5.5f));
        }
        return LayerDefinition.create(malha, 64, 64);
    }

    @Override
    public void setupAnim(LivingEntityRenderState estado) {
        super.setupAnim(estado);
        cabeca.yRot = estado.yRot * ((float) Math.PI / 180);
        cabeca.xRot = estado.xRot * ((float) Math.PI / 180);
        for (int i = 0; i < 4; i++) {
            float fase = (i == 0 || i == 3) ? 0 : (float) Math.PI;
            pernas[i].xRot = (float) Math.cos(estado.walkAnimationPos * 0.6662f + fase)
                    * 1.2f * estado.walkAnimationSpeed;
        }
    }
}
