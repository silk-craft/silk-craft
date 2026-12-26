// SPDX-FileCopyrightText: PadjokeJ
// SPDX-FileContributor: PadjokeJ
//
// SPDX-License-Identifier: AGPL-3.0-or-later
package org.silkcraft.datagen.languages;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import org.silkcraft.item.Items;

import java.util.concurrent.CompletableFuture;

public class FrenchProvider extends FabricLanguageProvider {
    public FrenchProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, "fr_fr", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(Items.MEMORY_LOCKET, "Médaillon de Souvenir");
        translationBuilder.add(Items.STRAIGHT_PIN, "Dardillon");
    }
}
