/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import net.badlion.a.LC;
import net.badlion.a.db;

public enum oV {
    ALL(LC.cW("All"), new String[0]),
    SKYBLOCK(LC.cW("Skyblock"), new String[0]),
    DEFAULT(LC.cW("Default"), new String[0]),
    DUNGEON(LC.cW("Dungeons"), LC.cW("Dungeons"), LC.cW("Dungeon Map"), LC.cW("Secrets Guide"), LC.cW("Profit Calculator"), LC.cW("Solvers")),
    SKILLS(LC.cW("Skills"), LC.cW("Skills"), LC.cW("Farming"), LC.cW("Fishing"), LC.cW("Combat"), LC.cW("Mining")),
    MISC(LC.cW("Misc"), LC.cW("Events"), LC.cW("Auctions / Bazaar"), LC.cW("Enchant Colors"), LC.cW("Fairy Souls"), LC.cW("Items / Inventory"), LC.cW("Other"), LC.cW("Player Stats"), LC.cW("QoL"), LC.cW("Slayer"), LC.cW("The End"), LC.cW("Crimson Isle"), LC.cW("Rift"), LC.cW("Dev"), LC.cW("HUD")),
    NONE(LC.cW("None"), new String[0]);

    private static final oV[] validFilters;
    private final String name;
    private final List<String> categoriesToInclude;
    private String lastRegeneratedLocale = null;
    private Set<String> translatedCategoriesToInclude;
    private String translatedName;

    private oV(String string2, String ... stringArray) {
        this.name = string2;
        this.categoriesToInclude = Arrays.asList(stringArray);
        this.regenerateTranslations();
    }

    private void regenerateTranslations() {
        if (Objects.equals(this.lastRegeneratedLocale, db.jM.Mi())) {
            return;
        }
        this.lastRegeneratedLocale = db.jM.Mi();
        this.translatedName = LC.translate(this.name, new Object[0]);
        this.translatedCategoriesToInclude = new HashSet<String>(LC.u(this.categoriesToInclude));
    }

    public String getName() {
        this.regenerateTranslations();
        return this.translatedName;
    }

    public boolean shouldInclude(String string) {
        if (this == SKYBLOCK || this == ALL) {
            return true;
        }
        this.regenerateTranslations();
        return this.translatedCategoriesToInclude.contains(string);
    }

    public static oV[] getFilters() {
        return validFilters;
    }

    static {
        validFilters = new oV[]{ALL, SKYBLOCK, DEFAULT, DUNGEON, SKILLS, MISC};
    }
}

