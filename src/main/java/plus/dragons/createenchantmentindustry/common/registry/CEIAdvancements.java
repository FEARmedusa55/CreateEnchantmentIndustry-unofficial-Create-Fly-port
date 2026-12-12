/*
 * Copyright (C) 2025  DragonsPlus
 * SPDX-License-Identifier: LGPL-3.0-or-later
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package plus.dragons.createenchantmentindustry.common.registry;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import plus.dragons.createenchantmentindustry.util.CEIAdvancement;

/**
 * Runtime advancement handles for the complete core tree.
 */
public final class CEIAdvancements {
    public static final List<CEIAdvancement> ENTRIES = new ArrayList<>();
    public static final CEIAdvancement START = null;

    public static final CEIAdvancement ROOT = entry(
            "root", "Welcome to Create: Enchantment Industry", "Road to master enchanting begins");
    public static final CEIAdvancement EXPERIENCED_ENGINEER = entry(
            "experienced_engineer", "Experienced Engineer", "Obtain some Nuggets of Experience");
    public static final CEIAdvancement SPIRIT_TAKING = entry(
            "spirit_taking", "Spirit-Taking", "Store your experience using an Experience Hatch");
    public static final CEIAdvancement SPIRITUAL_RETURN = entry(
            "spiritual_return", "Spiritual Return", "Retrieve some experience using an Experience Hatch");
    public static final CEIAdvancement A_SHOWER_EXPERIENCE = entry(
            "a_shower_experience", "A Shower \"Experience\"", "Break a Fluid Pipe and bathe in the leaked experience");
    public static final CEIAdvancement LUMEN_NEXUS = entry(
            "lumen_nexus", "Lumen Nexus", "Obtain an Experience Lantern");
    public static final CEIAdvancement GONE_WITH_THE_FOIL = entry(
            "gone_with_the_foil", "Gone with the Foil", "Watch an enchanted item be disenchanted by a Mechanical Grindstone");
    public static final CEIAdvancement GRIND_TO_POLISH = entry(
            "grind_to_polish", "Grind to Polish", "Sandpaper? I've got a better one");
    public static final CEIAdvancement EXPERIENCED_RECYCLER = entry(
            "experienced_recycler", "Experienced Recycler", "Obtain 1,000,000 mB of Liquid Experience from Mechanical Grindstones");
    public static final CEIAdvancement BLAZE_ENCHANTERY = entry(
            "blaze_enchantery", "Blaze Enchantry", "Blazes can do more than boil water. Obtain a Blaze Enchanter");
    public static final CEIAdvancement BLAZING_ENCHANTMENT = entry(
            "blazing_enchantment", "Blazing Enchantment", "Enchant an unenchanted item using a Blaze Enchanter");
    public static final CEIAdvancement SIGIL_FORGING = entry(
            "sigil_forging", "Sigil Forging", "Add a new enchantment to an Enchanting Template using a Blaze Enchanter");
    public static final CEIAdvancement THOUSAND_RUNES = entry(
            "thousand_runes", "Thousand Runes", "Use a Blaze Enchanter 1,000 times");
    public static final CEIAdvancement LEGACY_IGNITION = entry(
            "legacy_ignition", "Legacy Ignition", "It's from the last era. Obtain a Classic Blaze Enchanter");
    public static final CEIAdvancement THOUSANDFOLD_EVERCHANT = entry(
            "thousandfold_everchant", "Thousandfold Everchant", "Classic Blaze Enchanter enchants 1,000 times");
    public static final CEIAdvancement BORN_TALENT_OF_FIRE = entry(
            "born_talent_of_fire", "Born Talent of Fire", "Blazes were born for this. Obtain a Blaze Forger");
    public static final CEIAdvancement BLAZING_FUSION = entry(
            "blazing_fusion", "Blazing Fusion", "Merge two of the same item using a Blaze Forger");
    public static final CEIAdvancement SIGIL_CASTING = entry(
            "sigil_casting", "Sigil Casting", "Apply an Enchanting Template using a Blaze Forger");
    public static final CEIAdvancement MAGIC_UNBINDING = entry(
            "magic_unbinding", "Magic Unbinding", "Strip an item's enchantment off using a Blaze Forger");
    public static final CEIAdvancement BLAZING_CENTURION = entry(
            "blazing_centurion", "Blazing Centurion", "Use a Blaze Forger 1,000 times");
    public static final CEIAdvancement LIGHTNING_CATALYSIS = entry(
            "lightning_catalysis", "Lightning Catalysis", "Obtain Super Experience");
    public static final CEIAdvancement PROBABILITY_SPIKE = entry(
            "probability_spike", "Probability Spike", "How did all these treasures get here?");
    public static final CEIAdvancement TRANSCENDENT_OVERCLOCK = entry(
            "transcendent_overclock", "Transcendent Overclock", "How is this possible? Enchantment level caps don't exist?");
    public static final CEIAdvancement PARADOX_FUSION = entry(
            "paradox_fusion", "Paradox Fusion", "How is this possible? They shouldn't appear at the same time!");
    public static final CEIAdvancement OSHA_VIOLATION = entry(
            "osha_violation", "OSHA Violation", "You should NOT have let this happen!!!");
    public static final CEIAdvancement OMNI_ENCHANTER = entry(
            "omni_enchanter", "Omni-Enchanter", "Unbelievable! You've Super Enchanted 1,000 times! Now the number speaks for itself");
    public static final CEIAdvancement COPIABLE_MASTERPIECE = entry(
            "copiable_masterpiece", "Copiable Masterpiece", "Copy a Written Book using a Printer");
    public static final CEIAdvancement COPIABLE_MYSTERY = entry(
            "copiable_mystery", "Copiable Mystery", "Copy an Enchanted Book using a Printer");
    public static final CEIAdvancement BRAND_REGISTRY = entry(
            "brand_registry", "Brand Registry", "Use a Printer to rename an item");
    public static final CEIAdvancement SUPPLY_CHAIN_REFACTOR = entry(
            "supply_chain_refactor", "Supply Chain Refactor", "Use a Printer to change a package's address");
    public static final CEIAdvancement ASSEMBLY_AESTHETICS = entry(
            "assembly_aesthetics", "Assembly Aesthetics", "Use a Printer to change a package's pattern");
    public static final CEIAdvancement GREAT_PUBLISHER = entry(
            "great_publisher", "Great Publisher", "Use a Printer 1,000 times");

    private static boolean registered;

    private CEIAdvancements() {}

    private static CEIAdvancement entry(String id, String title, String description) {
        CEIAdvancement advancement = new CEIAdvancement(id, title, description);
        ENTRIES.add(advancement);
        return advancement;
    }

    public static synchronized void register() {
        if (registered) {
            return;
        }
        registered = true;
        for (CEIAdvancement advancement : ENTRIES) {
            Registry.register(BuiltInRegistries.TRIGGER_TYPES, advancement.id(), advancement.builtinTrigger());
        }
    }

    public static void provideLang(BiConsumer<String, String> consumer) {
        ENTRIES.forEach(advancement -> advancement.provideLang(consumer));
    }
}
