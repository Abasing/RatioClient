/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.Xl;
import net.badlion.a.aIR;
import net.badlion.a.ajE;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ab;

public class ajD
extends ajE {
    public ajD() {
        super("Skill Stats", "pskills", new String[0]);
    }

    @Override
    public void a(List<Xl> list, Pair<String, UUID> pair, aIR aIR2) {
        aIR.x x2 = aIR2.playerSkills;
        list.add(this.a(LC.b("Social", new Object[0]), x2.social));
        list.add(ab.bBa());
        list.add(this.a(LC.b("Rune Crafting", new Object[0]), x2.runecrafting));
        list.add(this.a(LC.b("Combat", new Object[0]), x2.combat));
        list.add(this.a(LC.b("Mining", new Object[0]), x2.mining));
        list.add(this.a(LC.b("Alchemy", new Object[0]), x2.alchemy));
        list.add(this.a(LC.b("Farming", new Object[0]), x2.farming));
        list.add(this.a(LC.b("Taming", new Object[0]), x2.taming));
        list.add(this.a(LC.b("Enchanting", new Object[0]), x2.enchanting));
        list.add(this.a(LC.b("Fishing", new Object[0]), x2.fishing));
        list.add(this.a(LC.b("Foraging", new Object[0]), x2.foraging));
        list.add(this.a(LC.b("Carpentry", new Object[0]), x2.carpentry));
    }
}

