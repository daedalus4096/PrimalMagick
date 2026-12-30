package com.verdantartifice.primalmagick.client.renderers.entity.model;

import com.verdantartifice.primalmagick.client.renderers.entity.state.SpellPylonRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import org.jetbrains.annotations.NotNull;

public class AbstractSpellPylonModel extends EntityModel<SpellPylonRenderState> {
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

    public AbstractSpellPylonModel(ModelPart root) {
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

    @Override
    public void setupAnim(@NotNull SpellPylonRenderState state) {
        // TODO Animations
    }
}
