/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.asC;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eV;
import net.badlion.a.fT;
import net.badlion.a.fX;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.ci;
import net.badlion.clientcommon.util.ct;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class arz
extends aiP {
    private final transient List<a> bIN = new ArrayList<a>();
    private final transient asC<UI> bTO = new asC(1);
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);

    public arz() {
        super(aiO.MINING_OTHER);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("(Approximate) Key Guardian Timer", new Object[0]), this.enabled);
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.isTrue() && asw.getCurrentLocation() != null && asw.getCurrentLocation().isCrystalHollows();
    }

    @aiG
    private void e(eV eV2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null || !eV2.kw().WL() || eV2.kw().f(uP2) > 225.0) {
            return;
        }
        this.bTO.add(eV2.kw());
    }

    @aiG
    private void f(fT fT2) {
        for (UI uI2 : this.bTO.bbf()) {
            if (!uI2.WM() || !WY.getTextWithoutFormattingCodes(uI2.WN()).contains("Key Guardian")) {
                return;
            }
            this.d(new Vector3i((int)uI2.lO(), (int)uI2.lP(), (int)uI2.lQ())).aZo();
        }
    }

    @aiG
    private void d(fY fY2) {
        this.bIN.forEach(a2 -> a2.cM(fY2.lY()));
    }

    private a d(Vector3i vector3i) {
        for (a a2 : this.bIN) {
            if (!a2.e(vector3i)) continue;
            a2.f(vector3i);
            return a2;
        }
        a a3 = new a(vector3i);
        this.bIN.add(a3);
        return a3;
    }

    @aiG
    private void f(fX fX2) {
        this.bTO.clear();
        this.bIN.clear();
    }

    @aiK(aDT=20)
    private void NL() {
        long l2 = System.currentTimeMillis();
        this.bIN.removeIf(a2 -> a2.aj(l2));
    }

    private static class a {
        private Vector3i bTP;
        private long bTQ;

        public a(Vector3i vector3i) {
            this.bTP = vector3i;
        }

        public void aZo() {
            if (System.currentTimeMillis() - this.bTQ < 10000L) {
                return;
            }
            this.bTQ = System.currentTimeMillis();
        }

        private long aZp() {
            return this.bTQ + 110000L;
        }

        public boolean aj(long l2) {
            return this.bTQ + 300000L < l2;
        }

        public void cM(float f2) {
            ci.a((double)this.bTP.x() + 0.5, (double)this.bTP.y(), (double)this.bTP.z() + 0.5, this.ak(this.aZp()), false, true, false, f2);
        }

        private String ak(long l2) {
            long l3 = System.currentTimeMillis();
            if (l3 > l2) {
                return (Object)((Object)WY.GREEN) + "READY! (Approx)";
            }
            return (Object)((Object)WY.YELLOW) + ct.formatTime(l2 - l3);
        }

        public boolean e(Vector3i vector3i) {
            return this.bTP.distanceSquared((Vector3ic)vector3i) < 100L;
        }

        public void f(Vector3i vector3i) {
            this.bTP = vector3i;
        }
    }
}

