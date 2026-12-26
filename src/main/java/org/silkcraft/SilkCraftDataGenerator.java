// SPDX-FileCopyrightText: PadjokeJ
// SPDX-FileContributor: PadjokeJ
//
// SPDX-License-Identifier: AGPL-3.0-or-later
package org.silkcraft;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.silkcraft.datagen.ModelProvider;
import org.silkcraft.datagen.languages.EnglishProvider;
import org.silkcraft.datagen.languages.FrenchProvider;

public class SilkCraftDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		
        pack.addProvider(ModelProvider::new);

        pack.addProvider(EnglishProvider::new);
        pack.addProvider(FrenchProvider::new);
    }
}
