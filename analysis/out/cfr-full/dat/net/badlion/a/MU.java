/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedHashSet;
import java.util.Set;
import net.badlion.a.Mt;
import net.badlion.a.Nf;
import net.badlion.a.Py;
import net.badlion.a.Yl;
import net.badlion.a.db;

public class Mu {
    public static final Mu awC = new Mu();
    private final Set<Mt> awD = new LinkedHashSet<Mt>();
    private final Py awA = new Py();

    private Mu() {
    }

    void a(Mt mt2) {
        this.awD.add(mt2);
    }

    void b(Mt mt2) {
        this.awD.remove(mt2);
    }

    Py NZ() {
        return this.awA;
    }

    public void resize(int n2, int n3) {
        for (Mt mt2 : this.awD) {
            mt2.resize(n2, n3);
        }
    }

    public void cleanUp() {
        for (Mt mt2 : this.awD) {
            mt2.cleanUp();
        }
        this.awD.clear();
    }

    public boolean isEnabled() {
        Yl yl2 = db.getInstance().getActiveModProfile();
        boolean bl2 = yl2 != null && yl2.getBetterframesConfig().getGuiPreRender().booleanValue();
        return bl2 && Nf.isSupported();
    }
}

