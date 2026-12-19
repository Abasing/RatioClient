/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.aps;

public enum apt {
    PRIVATE_ISLAND("home", LC.cW("Home"), aps.PRIVATE_ISLAND, 0.2f, 0.2f),
    THE_GARDEN("garden", LC.cW("Garden"), aps.THE_GARDEN, 0.1f, 0.15f),
    HUB("hub", LC.cW("Spawn"), aps.HUB, 0.64f, 0.28f),
    CASTLE("castle", LC.cW("Castle"), aps.HUB, true, 0.13f, 0.15f),
    DARK_AUCTION("da", LC.cW("Sirius Shack"), aps.HUB, true, 0.38f, 0.65f),
    CRYPT("crypt", LC.cW("Crypts"), aps.HUB, true, 0.57f, 0.1f),
    MUSEUM("museum", LC.cW("Museum"), aps.HUB, true, 0.3f, 0.3f),
    WIZARD_TOWER("wizard", LC.cW("Wizard Tower"), aps.HUB, true, 0.45f, 0.26f),
    SPIDERS_DEN("spider", LC.cW("Spawn"), aps.SPIDERS_DEN, 0.55f, 0.6f),
    SPIDERS_DEN_NEST("nest", LC.cW("Top of Nest"), aps.SPIDERS_DEN, true, 0.7f, 0.02f),
    ARACHNE_SANCTUARY("arachne", LC.cW("Arachne's Sanctuary"), aps.SPIDERS_DEN, true, 0.2f, 0.3f),
    THE_PARK("park", LC.cW("Spawn"), aps.THE_PARK, 0.65f, 0.7f),
    HOWLING_CAVE("howl", LC.cW("Howling Cave"), aps.THE_PARK, true, 0.6f, 0.4f),
    THE_PARK_JUNGLE("jungle", LC.cW("Jungle"), aps.THE_PARK, true, 0.44f, 0.1f),
    THE_END("end", LC.cW("Spawn"), aps.THE_END, 0.72f, 0.53f),
    DRAGONS_NEST("drag", LC.cW("Dragon's Nest"), aps.THE_END, true, 0.4f, 0.37f),
    VOID_SEPULTURE("void", LC.cW("Void Sepulture"), aps.THE_END, true, 0.6f, 0.32f),
    BLAZING_FORTRESS("nether", LC.cW("Spawn"), aps.CRIMSON_ISLE, 0.1f, 0.68f),
    FORGOTTEN_SKULL("kuudra", LC.cW("Forgotten Skull"), aps.CRIMSON_ISLE, true, 0.6f, 0.2f),
    WASTELAND("wasteland", LC.cW("Wasteland"), aps.CRIMSON_ISLE, true, 0.43f, 0.55f),
    DRAGONTAIL("dragontail", LC.cW("Dragontail"), aps.CRIMSON_ISLE, true, 0.18f, 0.35f),
    SCARLETON("scarleton", LC.cW("Scarleton"), aps.CRIMSON_ISLE, true, 0.75f, 0.65f),
    SMOLDERING_TOMB("smold", LC.cW("Smoldering Tomb"), aps.CRIMSON_ISLE, true, 0.7f, 0.3f),
    THE_BARN("barn", LC.cW("Spawn"), aps.THE_BARN, 0.18f, 0.42f),
    MUSHROOM_DESERT("desert", LC.cW("Spawn"), aps.MUSHROOM_DESERT, 0.35f, 0.63f),
    TRAPPER("trapper", LC.cW("Trapper"), aps.MUSHROOM_DESERT, true, 0.42f, 0.25f),
    GOLD_MINE("gold", LC.cW("Spawn"), aps.GOLD_MINE, 0.2f, 0.6f),
    DEEP_CAVERNS("deep", LC.cW("Spawn"), aps.DEEP_CAVERNS, 0.22f, 0.4f),
    CRYSTAL_HOLLOWS("crystals", LC.cW("Crystal Hollows"), aps.DEEP_CAVERNS, true, 0.55f, 0.2f),
    CRYSTAL_NUCLEUS("nucleus", LC.cW("Crystal Nucleus"), aps.DEEP_CAVERNS, true, 0.8f, 0.5f),
    DWARVEN_MINES("mines", LC.cW("Dwarven Mines"), aps.DEEP_CAVERNS, true, 0.4f, 0.65f),
    FORGE("forge", LC.cW("Forge"), aps.DEEP_CAVERNS, true, 0.65f, 0.8f),
    DWARVEN_BASE("basecamp", LC.cW("Base Camp"), aps.DEEP_CAVERNS, true, 0.05f, 0.75f),
    DUNGEON_HUB("dungeon_hub", LC.cW("Spawn"), aps.DUNGEON_HUB, 0.0f, 0.2f);

    private final String warpName;
    private final String label;
    private final aps island;
    private final boolean advanced;
    private final float x;
    private final float y;

    private apt(String string2, String string3, aps aps2, float f2, float f3) {
        this(string2, string3, aps2, false, f2, f3);
    }

    private apt(String string2, String string3, aps aps2, boolean bl2, float f2, float f3) {
        this.warpName = string2;
        this.label = string3;
        this.island = aps2;
        this.x = f2;
        this.y = f3;
        this.advanced = bl2;
    }

    public static apt fromWarpName(String string) {
        for (apt apt2 : apt.values()) {
            if (!apt2.warpName.equals(string)) continue;
            return apt2;
        }
        return null;
    }

    public String getWarpName() {
        return this.warpName;
    }

    public String getLabel() {
        return LC.translate(this.label, new Object[0]);
    }

    public aps getIsland() {
        return this.island;
    }

    public boolean isAdvanced() {
        return this.advanced;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }
}

