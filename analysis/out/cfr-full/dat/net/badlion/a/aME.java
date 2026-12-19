/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.UP;
import net.badlion.a.ais;
import net.badlion.a.alH;
import net.badlion.a.amb;
import net.badlion.a.amd;
import net.badlion.a.amh;
import net.badlion.a.aml;
import net.badlion.a.amu;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.Nullable;

public class ame {
    private final amd bxb;
    private final Map<String, Pair<int[], amu>> bxc = new HashMap<String, Pair<int[], amu>>();
    @Nullable
    private amb bxd = null;

    public ame(amd amd2) {
        this.bxb = amd2;
    }

    public void startRecording() {
        this.bxd = new amb();
        this.bxc.clear();
    }

    public void aMK() {
        this.bxd = null;
        this.bxc.clear();
    }

    public Optional<amb> J(String string, String string2) {
        Optional<amb> optional = Optional.ofNullable(this.bxd);
        if (this.bxd != null) {
            this.bxd.a(this.aML());
            ais.biq.a(this.bxd, string, string2);
            this.bxd = null;
            this.bxc.clear();
        }
        return optional;
    }

    private amu aML() {
        amu amu2 = amu.NONE;
        for (Pair<int[], amu> pair : this.bxc.values()) {
            int[] nArray = pair.getA();
            amu amu3 = pair.getB();
            if (amu3 != amu.NONE && amu2 == amu.NONE) {
                amu2 = amu.ANY;
            }
            if (amu3.ordinal() <= amu2.ordinal() || !this.bxc.containsKey(nArray[0] + 1 + "," + nArray[1] + "," + nArray[2]) && !this.bxc.containsKey(nArray[0] - 1 + "," + nArray[1] + "," + nArray[2]) && !this.bxc.containsKey(nArray[0] + "," + (nArray[1] + 1) + "," + nArray[2]) && !this.bxc.containsKey(nArray[0] + "," + (nArray[1] - 1) + "," + nArray[2]) && !this.bxc.containsKey(nArray[0] + "," + nArray[1] + "," + (nArray[2] + 1)) && !this.bxc.containsKey(nArray[0] + "," + nArray[1] + "," + (nArray[2] - 1))) continue;
            amu2 = amu3;
        }
        return amu2;
    }

    public void a(int[] nArray, aml aml2) {
        if (this.bxd == null) {
            return;
        }
        amh amh2 = this.bxd.aMe();
        this.a(nArray, aml2, amh2);
    }

    public void a(int[] nArray, aml aml2, amh amh2) {
        if (this.bxd == null) {
            return;
        }
        Optional<alH> optional = this.bxb.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            return;
        }
        int[] nArray2 = optional.get().i(nArray);
        if (amh2.b(aml2, nArray2)) {
            return;
        }
        amh2.a(aml2, nArray2);
        if (aml2.isSectionSeporator()) {
            this.bxd.aMg();
        }
        if (aml2 == aml.ETHERWARP) {
            this.bxd.aMi();
        }
    }

    public void a(amu amu2, int[] nArray) {
        if (this.bxd == null) {
            return;
        }
        this.bxc.put(nArray[0] + "," + nArray[1] + "," + nArray[2], Pair.of(nArray, amu2));
    }

    public void aMM() {
        if (this.bxd == null) {
            return;
        }
        this.bxd.aMj();
    }

    public void aMN() {
        if (this.bxd == null) {
            return;
        }
        this.bxd.aMk();
    }

    public void KO() {
        UP uP2 = db.minecraft.UP();
        if (this.bxd == null || uP2 == null) {
            return;
        }
        Optional<alH> optional = this.bxb.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            return;
        }
        int[] nArray = new int[]{(int)Math.floor(uP2.lO()), (int)uP2.lP(), (int)Math.floor(uP2.lQ())};
        int[] nArray2 = optional.get().i(nArray);
        this.bxd.aMe().n(nArray2);
    }

    public Optional<amb> aMO() {
        return Optional.ofNullable(this.bxd);
    }

    public boolean aMP() {
        return this.bxd != null;
    }

    public Optional<amh> aMQ() {
        return this.aMO().map(amb::aMe);
    }
}

