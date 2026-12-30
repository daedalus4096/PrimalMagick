package com.verdantartifice.primalmagick.client.renderers.entity.model;

import com.verdantartifice.primalmagick.client.renderers.entity.state.SpellPylonRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import org.jetbrains.annotations.NotNull;

public class HeavenlySpellPylonModel extends EntityModel<SpellPylonRenderState> {
    // Made with Blockbench 5.2.4
    // Exported for Minecraft version 1.17 or later with Mojang mappings
    private final ModelPart core;
    private final ModelPart rods;
    private final ModelPart rod1;
    private final ModelPart rod2;
    private final ModelPart rod3;
    private final ModelPart base;
    private final ModelPart spike1;
    private final ModelPart spike2;
    private final ModelPart spike3;
    private final ModelPart spike4;

    public HeavenlySpellPylonModel(ModelPart root) {
        super(root);
        this.core = root.getChild("core");
        this.rods = root.getChild("rods");
        this.rod1 = this.rods.getChild("rod1");
        this.rod2 = this.rods.getChild("rod2");
        this.rod3 = this.rods.getChild("rod3");
        this.base = root.getChild("base");
        this.spike1 = this.base.getChild("spike1");
        this.spike2 = this.base.getChild("spike2");
        this.spike3 = this.base.getChild("spike3");
        this.spike4 = this.base.getChild("spike4");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition core = partdefinition.addOrReplaceChild("core", CubeListBuilder.create().texOffs(16, 14).addBox(-1.5F, -3.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(8, 20).addBox(-1.5F, -5.0F, -0.5F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(18, 23).addBox(-0.5F, -7.0F, -0.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(8, 24).addBox(-1.5F, -4.0F, -1.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(14, 24).addBox(-0.5F, -5.0F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(24, 23).addBox(-1.5F, -6.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(24, 25).addBox(0.5F, -6.0F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(8, 26).addBox(-0.5F, -8.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.0F, 0.0F));

        PartDefinition rods = partdefinition.addOrReplaceChild("rods", CubeListBuilder.create(), PartPose.offset(0.0F, 12.0F, 0.0F));

        PartDefinition rod1 = rods.addOrReplaceChild("rod1", CubeListBuilder.create().texOffs(0, 19).addBox(-1.0F, -8.0F, 5.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition rod2 = rods.addOrReplaceChild("rod2", CubeListBuilder.create().texOffs(0, 19).addBox(-1.0F, -8.0F, 5.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.0944F, 0.0F));

        PartDefinition rod3 = rods.addOrReplaceChild("rod3", CubeListBuilder.create().texOffs(0, 19).addBox(-1.0F, -8.0F, 5.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.0944F, 0.0F));

        PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -2.0F, -6.0F, 12.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition spike1 = base.addOrReplaceChild("spike1", CubeListBuilder.create().texOffs(0, 14).addBox(2.0F, -3.0F, -6.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(28, 14).addBox(3.0F, -4.0F, -5.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition spike2 = base.addOrReplaceChild("spike2", CubeListBuilder.create().texOffs(0, 14).addBox(2.0F, -3.0F, -6.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(28, 14).addBox(3.0F, -4.0F, -5.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, 0.0F, 0.0F));

        PartDefinition spike3 = base.addOrReplaceChild("spike3", CubeListBuilder.create().texOffs(0, 14).addBox(2.0F, -3.0F, -6.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(28, 14).addBox(3.0F, -4.0F, -5.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 8.0F));

        PartDefinition spike4 = base.addOrReplaceChild("spike4", CubeListBuilder.create().texOffs(0, 14).addBox(2.0F, -3.0F, -6.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(28, 14).addBox(3.0F, -4.0F, -5.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, 0.0F, 8.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(@NotNull SpellPylonRenderState state) {
        // TODO Animations
    }
}
