// SPDX-FileCopyrightText: PadjokeJ
// SPDX-FileContributor: PadjokeJ
//
// SPDX-License-Identifier: AGPL-3.0-or-later
package org.silkcraft.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import org.silkcraft.SilkCraft;
import org.silkcraft.item.Items;

public class ModelProvider extends FabricModelProvider {
    public ModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(Items.MEMORY_LOCKET, ModelTemplates.FLAT_ITEM);
    }

    @Override
    public String getName() {
        return SilkCraft.class.getName() + this.getClass().getName();
    }
}
