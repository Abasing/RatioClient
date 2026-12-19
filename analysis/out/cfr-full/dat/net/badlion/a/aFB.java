/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.LC;
import org.jetbrains.annotations.Nullable;

public enum afB {
    ARROW(LC.cW("Bow"), null),
    MELEE(LC.cW("Melee"), null),
    ROD(LC.cW("Rod"), null),
    THROWABLE(LC.cW("Projectile"), null),
    PLAYER_KILL(LC.cW("Player Kill"), LC.cW("Triggered by a generic kill message from chat \"{player} killed/slain by {your name}.\"\nOverrides the other kill sounds!")),
    BEDWARS_WIN(LC.cW("Bedwars Victory"), LC.cW("Triggered by a Hypixel Bedwars win"));

    private final String displayName;
    private final String description;

    private afB(String string2, String string3) {
        this.displayName = string2;
        this.description = string3;
    }

    public String getDisplayName() {
        return LC.translate(this.displayName, new Object[0]);
    }

    @Nullable
    public String getDescription() {
        if (this.description == null) {
            return null;
        }
        return LC.translate(this.description, new Object[0]);
    }
}

