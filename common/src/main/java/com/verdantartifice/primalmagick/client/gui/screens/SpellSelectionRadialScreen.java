package com.verdantartifice.primalmagick.client.gui.screens;

import com.verdantartifice.primalmagick.client.config.KeyBindings;
import com.verdantartifice.primalmagick.client.events.InputEvents;
import com.verdantartifice.primalmagick.client.gui.radial.GenericRadialMenu;
import com.verdantartifice.primalmagick.client.gui.radial.IRadialMenuHost;
import com.verdantartifice.primalmagick.client.gui.radial.ImageRadialMenuItem;
import com.verdantartifice.primalmagick.client.gui.radial.RadialMenuItem;
import com.verdantartifice.primalmagick.client.gui.radial.SpellPackageRadialMenuItem;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.network.PacketHandler;
import com.verdantartifice.primalmagick.common.network.packets.misc.SetActiveSpellPacket;
import com.verdantartifice.primalmagick.common.spells.SpellManager;
import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import com.verdantartifice.primalmagick.common.wands.IWand;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SpellSelectionRadialScreen extends Screen {
    private ItemStack mainHandStack;
    private ItemStack offHandStack;
    private boolean needsRecheckSpells = true;
    
    private final GenericRadialMenu menu;
    private final List<RadialMenuItem> cachedMenuItems = new ArrayList<>();
    private final ImageRadialMenuItem noSpellMenuItem;

    // FIXME Disable crosshair GUI overlay layer while radial screen is active
    public SpellSelectionRadialScreen() {
        super(Component.empty());
        Minecraft mc = Minecraft.getInstance();
        this.mainHandStack = (mc.player.getMainHandItem().has(DataComponentsPM.SPELL_CONTAINER.get())) ? mc.player.getMainHandItem() : ItemStack.EMPTY;
        this.offHandStack = (mc.player.getOffhandItem().has(DataComponentsPM.SPELL_CONTAINER.get())) ? mc.player.getOffhandItem() : ItemStack.EMPTY;
        this.menu = new GenericRadialMenu(mc, new IRadialMenuHost() {
            @Override
            public void renderTooltip(GuiGraphicsExtractor guiGraphics, ItemStack stack, int mouseX, int mouseY)
            {
                guiGraphics.setTooltipForNextFrame(font, stack, mouseX, mouseY);
            }

            @Override
            public void renderTooltip(GuiGraphicsExtractor guiGraphics, List<Component> textComponents, int mouseX, int mouseY)
            {
                guiGraphics.setTooltipForNextFrame(font, textComponents, Optional.empty(), mouseX, mouseY);
            }

            @Override
            public Screen getScreen()
            {
                return SpellSelectionRadialScreen.this;
            }

            @Override
            public Font getFontRenderer()
            {
                return font;
            }
        })
        {
            @Override
            public void onClickOutside()
            {
                close();
            }
        };
        this.noSpellMenuItem = new ImageRadialMenuItem(this.menu, -1, Identifier.withDefaultNamespace("textures/item/barrier.png"), Component.translatable("tooltip.primalmagick.spells.no_spell_selection")) {
            @Override
            public boolean onClick() {
                return SpellSelectionRadialScreen.this.trySwitch(getSlot());
            }
        };
    }

    @Override
    public void removed() {
        super.removed();
        InputEvents.wipeOpen();
    }

    @Override
    public void tick() {
        super.tick();
        this.menu.tick();
        
        if (this.menu.isClosed()) {
            this.minecraft.setScreen(null);
            InputEvents.wipeOpen();
        }
        if (!this.menu.isReady()) {
            return;
        }
        
        ItemStack inMainHand = this.minecraft.player.getMainHandItem();
        ItemStack inOffHand = this.minecraft.player.getOffhandItem();
        if (!(inMainHand.has(DataComponentsPM.SPELL_CONTAINER.get())) && !(inOffHand.has(DataComponentsPM.SPELL_CONTAINER.get()))) {
            this.mainHandStack = ItemStack.EMPTY;
            this.offHandStack = ItemStack.EMPTY;
        } else {
            if (inMainHand.has(DataComponentsPM.SPELL_CONTAINER.get()) && this.mainHandStack != inMainHand) {  // Reference comparison intended
                this.mainHandStack = inMainHand;
                this.needsRecheckSpells = true;
            }
            if (inOffHand.has(DataComponentsPM.SPELL_CONTAINER.get()) && this.offHandStack != inOffHand) {     // Reference comparison intended
                this.offHandStack = inOffHand;
                this.needsRecheckSpells = true;
            }
        }

        if (this.mainHandStack.isEmpty() && this.offHandStack.isEmpty()) {
            this.minecraft.setScreen(null);
        } else if (!Services.INPUT.isKeyDown(KeyBindings.CHANGE_SPELL_KEY)) {
            if (Services.CONFIG.radialReleaseToSwitch()) {
                this.processClick(false);
            } else {
                this.menu.close();
            }
        }
    }

    @Override
    public boolean mouseReleased(@NotNull MouseButtonEvent event) {
        this.processClick(true);
        return super.mouseReleased(event);
    }
    
    protected void processClick(boolean triggeredByMouse) {
        this.menu.clickItem();
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.pose().pushMatrix();
        super.extractRenderState(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.pose().popMatrix();

        if (this.mainHandStack.has(DataComponentsPM.SPELL_CONTAINER.get()) || this.offHandStack.has(DataComponentsPM.SPELL_CONTAINER.get())) {
            if (this.needsRecheckSpells) {
                // Create and add radial menu items
                this.cachedMenuItems.clear();
                List<SpellPackage> spells = SpellManager.getSpells(this.mainHandStack, this.offHandStack);
                for (int index = 0; index < spells.size(); index++) {
                    SpellPackage spell = spells.get(index);
                    SpellPackageRadialMenuItem item = new SpellPackageRadialMenuItem(menu, index, spell) {
                        @Override
                        public boolean onClick() {
                            return SpellSelectionRadialScreen.this.trySwitch(getSlot());
                        }
                    };
                    item.setVisible(true);
                    this.cachedMenuItems.add(item);
                }

                this.menu.clear();
                this.menu.addAll(this.cachedMenuItems);
                this.noSpellMenuItem.setVisible(true);
                this.menu.add(this.noSpellMenuItem);

                this.needsRecheckSpells = false;
            }

            this.menu.draw(guiGraphics, partialTick, mouseX, mouseY);
        }
    }
    
    private boolean trySwitch(int slotNumber) {
        ItemStack inMainHand = this.minecraft.player.getMainHandItem();
        ItemStack inOffHand = this.minecraft.player.getOffhandItem();
        if (!(inMainHand.has(DataComponentsPM.SPELL_CONTAINER.get())) && !(inOffHand.has(DataComponentsPM.SPELL_CONTAINER.get()))) {
            return false;
        }
        
        // Send packet to server signaling a spell switch
        PacketHandler.sendToServer(new SetActiveSpellPacket(slotNumber));
        
        this.menu.close();
        return true;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    public static boolean canShow(Player player) {
        ItemStack inMainHand = player.getMainHandItem();
        ItemStack inOffHand = player.getOffhandItem();
        return (inMainHand.getItem() instanceof IWand && inMainHand.has(DataComponentsPM.SPELL_CONTAINER.get())) ||
                (inOffHand.getItem() instanceof IWand && inOffHand.has(DataComponentsPM.SPELL_CONTAINER.get()));
    }
}

/*
 Note: This code was adapted from David Quintana's implementation in Tool Belt.
 Below is the copyright notice.
 
 Copyright (c) 2015, David Quintana <gigaherz@gmail.com>
 All rights reserved.

 Redistribution and use in source and binary forms, with or without
 modification, are permitted provided that the following conditions are met:
     * Redistributions of source code must retain the above copyright
       notice, this list of conditions and the following disclaimer.
     * Redistributions in binary form must reproduce the above copyright
       notice, this list of conditions and the following disclaimer in the
       documentation and/or other materials provided with the distribution.
     * Neither the name of the author nor the
       names of the contributors may be used to endorse or promote products
       derived from this software without specific prior written permission.

 THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 DISCLAIMED. IN NO EVENT SHALL THE AUTHOR BE LIABLE FOR ANY
 DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
