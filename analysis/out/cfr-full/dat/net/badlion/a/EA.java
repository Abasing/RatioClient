/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.eB;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class eA {
    private static final Comparator<eB> pE = Comparator.comparingInt(eB2 -> eB2.index);
    public String name;
    public String action = "";
    public final Map<String, eB> pF = new HashMap<String, eB>();
    public final List<eB> pG = new ArrayList<eB>();
    public Matrix4f[] pH;
    public boolean enabled = false;
    private boolean initialized;

    public eA(String string) {
        this.name = string;
    }

    public void b(eB eB2) {
        this.pF.put(eB2.name, eB2);
        this.pG.add(eB2);
    }

    public void kf() {
        if (!this.initialized) {
            for (eB eB2 : this.pF.values()) {
                if (!eB2.pI.isEmpty()) {
                    eB2.pJ = this.pF.get(eB2.pI);
                    eB2.pP.set((Matrix4fc)eB2.pJ.pN).invert().mul((Matrix4fc)eB2.pN);
                    continue;
                }
                eB2.pP.set((Matrix4fc)eB2.pN);
            }
            this.pG.sort(pE);
            this.pH = new Matrix4f[this.pG.size()];
            this.initialized = true;
        }
    }

    public void kg() {
        for (eB eB2 : this.pG) {
            this.pH[eB2.index] = eB2.kh();
        }
    }
}

