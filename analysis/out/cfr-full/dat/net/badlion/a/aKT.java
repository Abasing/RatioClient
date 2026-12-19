/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import net.badlion.a.UI;
import net.badlion.a.WY;
import net.badlion.a.XW;
import net.badlion.a.Xk;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.akn;
import net.badlion.a.akp;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.cJ;
import net.badlion.clientcommon.util.ci;

public class akt
extends akn {
    private static final Pattern brw = Pattern.compile("\\d:\\d\\d\\d");
    private static final aCN bro = new aCN(1.0f, 0.0f, 0.0f, 1.0f);
    private static final aCN brx = new aCN(0.39215687f, 0.39215687f, 0.39215687f, 1.0f);
    private static final aCN brp = new aCN(0.0f, 1.0f, 0.0f, 1.0f);
    private List<a> boB = new ArrayList<a>();
    private Xk lastPos = null;
    private WeakHashMap<UI, a> bry = new WeakHashMap();
    private boolean enabled = false;

    public akt() {
        super(akp.MASTERY);
    }

    @Override
    public void aIo() {
        this.enabled = true;
    }

    @Override
    public void aIp() {
        this.boB.clear();
        this.bry.clear();
        this.lastPos = null;
        this.enabled = false;
    }

    @Override
    public void KO() {
        Xk xk2;
        for (UI object : db.minecraft.kA().getEntities()) {
            if (!object.WL() || this.bry.containsKey(object) || !brw.matcher(WY.getTextWithoutFormattingCodes(object.getName()).trim()).matches()) continue;
            xk2 = db.minecraft.Vr().T((int)object.lO(), (int)object.lP() + 3, (int)object.lQ());
            boolean bl2 = false;
            for (a a2 : this.boB) {
                if (!a2.kB().equals(xk2)) continue;
                bl2 = true;
                a2.y(object);
                this.bry.put(object, a2);
            }
            if (bl2) continue;
            a a3 = new a(xk2, object);
            this.boB.add(a3);
            this.bry.put(object, a3);
        }
        Iterator<Object> iterator = this.boB.iterator();
        while (iterator.hasNext()) {
            a a4 = (a)iterator.next();
            if (a4.aIr()) continue;
            iterator.remove();
            xk2 = a4.aIs();
            if (xk2 == null) continue;
            this.lastPos = xk2;
        }
    }

    @Override
    public void cM(float f2) {
        a object2 = null;
        long l2 = 10000L;
        a object3 = null;
        long l3 = 10000L;
        for (a object4 : this.boB) {
            long bl2 = object4.aIt();
            if (bl2 < l2) {
                l3 = l2;
                l2 = bl2;
                object3 = object2;
                object2 = object4;
                continue;
            }
            if (bl2 >= l3) continue;
            l3 = bl2;
            object3 = object4;
        }
        if (object2 == null) {
            return;
        }
        Xk xk2 = object2.aIs();
        if (xk2 == null) {
            return;
        }
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        boolean bl2 = ais2.dojoMasteryHelperGreen.isTrue() && (long)(cJ.bgo() + 200) > l2;
        ci.a(xk2, bl2 ? brp : bro, 2.0f, false, false, f2);
        ci.a((double)xk2.getX() + 0.5, (double)xk2.getY() - 0.5, (double)xk2.getZ() + 0.5, (Object)((Object)(bl2 ? WY.GREEN : WY.RED)) + object2.aIu(), false, true, false, false, 3.0f, f2);
        if (this.lastPos != null) {
            ci.a((double)xk2.getX() + 0.5, (double)xk2.getY(), (double)xk2.getZ() + 0.5, (double)this.lastPos.getX() + 0.5, (double)this.lastPos.getY(), (double)this.lastPos.getZ() + 0.5, brx, 2.0f, false, f2);
        }
        if (object3 == null) {
            return;
        }
        Xk xk3 = object3.aIs();
        if (xk3 == null) {
            return;
        }
        ci.a((double)xk2.getX() + 0.5, (double)xk2.getY(), (double)xk2.getZ() + 0.5, (double)xk3.getX() + 0.5, (double)xk3.getY(), (double)xk3.getZ() + 0.5, bro, 2.0f, false, f2);
        ci.a((double)xk3.getX() + 0.5, (double)xk3.getY() - 0.5, (double)xk3.getZ() + 0.5, (Object)((Object)WY.GRAY) + object3.aIu(), false, true, false, false, 3.0f, f2);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return ais2.dojoMasteryHelper.isTrue();
    }

    @Override
    public boolean x(UI uI2) {
        return this.enabled && uI2.WL();
    }

    public class a {
        private Xk qx;
        private Xk brz;
        private UI qw;

        public a(Xk xk2, UI uI2) {
            this.qx = xk2;
            this.qw = uI2;
            for (int i2 = 0; i2 < 5; ++i2) {
                for (int i3 = 0; i3 < 5; ++i3) {
                    Xk xk3 = db.minecraft.Vr().T(xk2.getX() - (i2 - 2), xk2.getY(), xk2.getZ() - (i3 - 2));
                    XW xW2 = db.minecraft.kA().k(xk3).alW();
                    if (xW2.akK() || xW2.akp()) continue;
                    this.brz = xk3;
                }
            }
        }

        public boolean aIr() {
            if (this.brz == null) {
                return false;
            }
            XW xW2 = db.minecraft.kA().k(this.brz).alW();
            return !xW2.akK();
        }

        public Xk kB() {
            return this.qx;
        }

        public Xk aIs() {
            return this.brz;
        }

        public long aIt() {
            String string = this.qw.WN();
            long l2 = 0L;
            if (string.contains("a")) {
                l2 = 3000L;
            }
            if (string.contains("c")) {
                l2 = -500L;
            }
            String[] stringArray = WY.getTextWithoutFormattingCodes(string).trim().split(":");
            long l3 = 10000L;
            try {
                l3 = Long.parseLong(stringArray[0]) * 1000L + (long)Integer.parseInt(stringArray[1]);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            return l2 + l3;
        }

        public String aIu() {
            long l2 = this.aIt();
            if (l2 < 0L) {
                return "0.00";
            }
            int n2 = (int)(l2 % 1000L) / 10;
            String string = n2 + "";
            if (n2 < 10) {
                string = "0" + string;
            }
            return (int)(l2 / 1000L) + "." + string;
        }

        public void y(UI uI2) {
            this.qw = uI2;
        }
    }
}

