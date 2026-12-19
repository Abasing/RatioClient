/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.UI;
import net.badlion.a.Vg;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asA;
import net.badlion.a.db;
import net.badlion.a.eK;
import net.badlion.a.eX;
import net.badlion.a.fT;

public class ao
extends aiP {
    private final Set<UUID> bKv = new HashSet<UUID>();
    private final Set<UUID> bKw = new HashSet<UUID>();
    private final Map<String, Integer> bKx = new HashMap<String, Integer>();
    private int adj = 0;

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && aiP.getSkyblockAddons().showSwordKills.isTrue();
    }

    @aiG
    private void a(eK eK2) {
        this.bKv.add(eK2.kw().WI());
    }

    @aiG
    private void e(fT fT2) {
        if (++this.adj > 60) {
            this.adj = 0;
            this.bKv.removeAll(this.bKw);
            this.bKw.clear();
        }
    }

    @aiG
    private void a(eX eX2) {
        UI uI2 = eX2.kw();
        if (!this.bKv.contains(uI2.WI()) || this.bKw.contains(uI2.WI())) {
            return;
        }
        String string = this.aUI();
        if (string != null && !string.isEmpty()) {
            Integer n2 = ais.bhq.aFe().swordKillsTracker.get(string);
            if (n2 == null || n2 <= 0) {
                ais.bhq.aFe().swordKillsTracker.put(string, 1);
            } else {
                n2 = n2 + 1;
                ais.bhq.aFe().swordKillsTracker.put(string, n2);
            }
            ais.bhq.save();
        }
        this.bKx.put(string, ais.bhq.aFe().swordKillsTracker.get(string));
        this.bKw.add(uI2.WI());
        this.adj = 0;
    }

    public int iU(String string) {
        Integer n2 = ais.bhq.aFe().swordKillsTracker.get(string);
        if (n2 != null) {
            return n2;
        }
        return 0;
    }

    private String aUI() {
        Vg vg2 = db.minecraft.UP().YD();
        if (!vg2.isEmpty()) {
            return asA.ag(vg2);
        }
        return null;
    }

    public Map<String, Integer> aUJ() {
        return this.bKx;
    }
}

