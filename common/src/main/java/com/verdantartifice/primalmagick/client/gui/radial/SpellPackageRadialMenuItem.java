package com.verdantartifice.primalmagick.client.gui.radial;

import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import net.minecraft.resources.Identifier;

import javax.annotation.Nullable;

public class SpellPackageRadialMenuItem extends ImageRadialMenuItem {
    private final SpellPackage spellPackage;
    
    public SpellPackageRadialMenuItem(GenericRadialMenu owner, int slot, SpellPackage spell) {
        super(owner, slot, getIconTexture(spell), spell.getDisplayName());
        this.spellPackage = spell;
    }

    /**
     * The spell's icon is a GUI sprite location, but this menu item draws a raw texture, so convert it to that
     * texture's path.
     */
    @Nullable
    private static Identifier getIconTexture(SpellPackage spell) {
        Identifier icon = spell.getIcon();
        return icon == null ? null : icon.withPrefix("textures/gui/sprites/").withSuffix(".png");
    }
    
    public SpellPackage getSpellPackage() {
        return this.spellPackage;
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
