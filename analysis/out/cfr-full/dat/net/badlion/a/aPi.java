/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.MT;
import net.badlion.a.UU;
import net.badlion.a.VH;
import net.badlion.a.WP;
import net.badlion.a.WY;
import net.badlion.a.Wo;
import net.badlion.a.Xl;
import net.badlion.a.Ys;
import net.badlion.a.abF;
import net.badlion.a.ais;
import net.badlion.a.apf;
import net.badlion.a.apg;
import net.badlion.a.aph;
import net.badlion.a.apj;
import net.badlion.a.apk;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.cb;
import org.apache.commons.lang3.mutable.MutableInt;

public class api {
    public static final int bFk = 25;
    private static final int bFl = 9;
    private static final int bFm = 3;
    private static final int bFn = 6;
    private List<MutableInt> XI = new ArrayList<MutableInt>();
    private int bFo = 0;

    /*
     * WARNING - void declaration
     */
    public boolean apN() {
        void var5_10;
        int n2;
        Object object;
        Iterator iterator;
        Iterable<Xl.a> iterable;
        if (!ais.bhA.isEnabled()) {
            return false;
        }
        List<apf> list = ais.bhA.aSB();
        if (list == null) {
            return false;
        }
        abF abF2 = db.getInstance().getWrapper().getActiveModProfile().getPlayerList();
        int n22 = 0;
        for (apf object3 : list) {
            n22 = Math.max(n22, object3.aSy().size());
        }
        int n3 = 0;
        for (apf apf2 : list) {
            n3 += apf2.getMaxWidth() + 6;
        }
        n3 -= 6;
        int n4 = n22 * 9;
        Wo wo2 = db.minecraft.UT().afv();
        ArrayList<String> arrayList = null;
        if (!abF2.arL() && (iterable = wo2.afA()) != null) {
            arrayList = new ArrayList<String>(Arrays.asList(((Xl)iterable).ajq().split("\n")));
            iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                object = (String)iterator.next();
                if (((String)object).contains("HYPIXEL.NET")) continue;
                iterator.remove();
            }
            n2 = n4 + (arrayList.size() * 9 + 3);
        }
        iterable = null;
        if (!abF2.arM() && (iterator = wo2.afB()) != null) {
            iterable = new ArrayList<String>(Arrays.asList(((Xl)((Object)iterator)).ajq().split("\n")));
            object = iterable.iterator();
            while (object.hasNext()) {
                String string = (String)object.next();
                if (string.contains("HYPIXEL.NET")) continue;
                object.remove();
            }
            var5_10 = n2 + (iterable.size() * 9 + 3);
        }
        iterator = new cb();
        int n5 = ((cb)((Object)iterator)).bCO() / 2;
        if (abF2.arI() != abF.a.AUTO) {
            n5 = (int)((float)(db.minecraft.UH() / abF2.arI().getScaleFactor()) / 2.0f);
            float f2 = 1.0f / (float)cb.bCT() * (float)abF2.arI().getScaleFactor();
            aF.glPushMatrix();
            aF.glScalef(f2, f2, 1.0f);
        }
        this.bFo = 0;
        int n6 = n5 - n3 / 2;
        int n7 = 10;
        db.iY.f(n6 - 6, n7 - 3, n5 + n3 / 2 + 6, 10 + var5_10 + 3, abF2.arB());
        int n8 = n7;
        if (arrayList != null) {
            for (String string : arrayList) {
                this.a(string, (float)n6 + (float)n3 / 2.0f - this.iC(string) / 2.0f, n8, abF2.arV());
                n8 += 9;
            }
            n8 += 3;
        }
        Object object2 = null;
        if (abF2.arH()) {
            block10: for (apf apf3 : list) {
                for (apg apg2 : apf3.aSy()) {
                    VH vH2;
                    aph.a a2;
                    if (apg2.aSA() != apk.PLAYER || (a2 = aph.iB(WY.getTextWithoutFormattingCodes(apg2.getText()))) == null || a2.getPlayerName() == null || (vH2 = db.minecraft.UY().eb(a2.getPlayerName())) == null || !vH2.getId().equals(db.minecraft.UP().WI())) continue;
                    object2 = apg2;
                    break block10;
                }
            }
        }
        int n9 = n6;
        for (apf apf4 : list) {
            void var15_28;
            List<apg> list2 = apf4.aSy();
            if (object2 != null) {
                list2.remove(object2);
            }
            if (object2 != null && list.indexOf(apf4) == 0) {
                int n10 = 0;
                int n11 = 0;
                for (apg apg3 : list2) {
                    if (apg3.aSA() == apk.PLAYER) {
                        n11 = n10;
                        break;
                    }
                    ++n10;
                }
                list2.add(n11, (apg)object2);
            }
            int n12 = n8;
            int n13 = apf4.getMaxWidth();
            db.iY.f((int)(var15_28 - 3 + true), n12 - 3 + 1, (int)(var15_28 + n13 + 3 - 2), n12 + apf4.aSy().size() * 9 + 3 - 2, abF2.arF());
            for (apg apg3 : list2) {
                Object object3;
                Object object4;
                Object object5;
                void var23_50 = var15_28;
                int n14 = 0;
                if (apg3.aSA() == apk.PLAYER && (object5 = aph.iB(WY.getTextWithoutFormattingCodes(apg3.getText()))) != null && ((aph.a)object5).getPlayerName() != null) {
                    VH vH3 = db.minecraft.UY().eb(((aph.a)object5).getPlayerName());
                    Object object6 = object4 = abF2.arR() ? abF2.arS() : null;
                    if (object4 == abF.b.BEFORE_HEAD_COMPACT && vH3 == null) {
                        object4 = null;
                    }
                    if (object4 != null && object4 != abF.b.BEFORE_PING) {
                        n14 += abF2.arN() ? 9 : 10;
                    }
                    if (vH3 != null) {
                        object3 = db.minecraft.kA().q(vH3.getId());
                        if (abF2.arY() && vH3.getId().equals(db.minecraft.UP().WI())) {
                            db.iY.f((int)(var15_28 - 3 + true), n12, (int)(var15_28 + n13 + 3 - 2), n12 + 9 - 1, abF2.arZ());
                        }
                        if (object4 != null) {
                            void var29_57 = var15_28 + 8;
                            if (!abF2.arN() && object4 != abF.b.BEFORE_PING) {
                                var29_57 += 2;
                            }
                            switch (apj.bFp[((Enum)object4).ordinal()]) {
                                case 1: {
                                    db.getInstance().eY().a(vH3, (int)(var29_57 - n14), n12);
                                    break;
                                }
                                case 2: {
                                    if (db.getInstance().eY().a(vH3, (int)(var29_57 - n14), n12)) break;
                                    n14 = 0;
                                    break;
                                }
                                case 3: {
                                    db.getInstance().eY().a(vH3, (int)(var29_57 + n13 - 16), n12);
                                }
                            }
                        }
                        if (!abF2.arN()) {
                            db.minecraft.UM().q(vH3.acZ());
                            db.iW.adT();
                            db.iW.adZ();
                            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                            db.iY.b((int)(var15_28 + n14), n12, 8.0f, 8.0f, 8, 8, 8, 8, 64.0f, 64.0f);
                            if (object3 != null && object3.a(UU.HAT)) {
                                db.iY.b((int)(var15_28 + n14), n12, 40.0f, 8.0f, 8, 8, 8, 8, 64.0f, 64.0f);
                            }
                        }
                    }
                    if (!abF2.arN()) {
                        var15_28 += 10;
                    }
                }
                if (apg3.aSA() == apk.TITLE) {
                    this.a(apg3.getText(), (int)((float)var15_28 + (float)n13 / 2.0f - (float)apg3.getWidth() / 2.0f), n12, abF2.arT());
                } else {
                    object5 = apg3.getText();
                    boolean bl2 = ((String)object5).contains("|");
                    object4 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                    if (bl2 && ((Ys)object4).isEnabled() && ((ais)object4).compactTabList.booleanValue() && ((ais)object4).fancyFont.booleanValue()) {
                        object3 = ((String)object5).split(" ");
                        String string = "";
                        float f3 = (float)(var15_28 + n14 + 2);
                        for (String string2 : object3) {
                            boolean bl3 = string2.contains("|");
                            if (bl3) {
                                this.a(string2, f3, (float)n12 + 2.5f, abF2.arT(), true);
                                f3 = (float)((double)f3 + (double)db.minecraft.UO().cq(string2) * 1.1);
                            } else {
                                this.a(string2, f3, n12, abF2.arT());
                                f3 = (float)((double)f3 + (double)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 32.0f, string) * 4.5);
                            }
                            string = string + string2 + " ";
                        }
                    } else {
                        this.a(apg3.getText(), (float)(var15_28 + n14), n12, abF2.arT());
                    }
                }
                n12 += 9;
                var15_28 = var23_50;
            }
            var15_28 += n13 + 6;
        }
        if (iterable != null) {
            int n15 = n7 + var5_10 - iterable.size() * 9;
            for (String string : iterable) {
                void var16_32;
                this.a(string, (float)n6 + (float)n3 / 2.0f - this.iC(string) / 2.0f, (float)var16_32, abF2.arV());
                var16_32 += 9;
            }
        }
        if (abF2.isEnabled() && abF2.arD().isEnabled()) {
            db.iY.e(n6 - 6, n7 - 3, n5 + n3 / 2 + 6, 10 + var5_10 + 3, abF2.arE().floatValue(), abF2.arD());
        }
        if (abF2.arI() != abF.a.AUTO) {
            aF.glPopMatrix();
        }
        return true;
    }

    private void a(String string, float f2, float f3, boolean bl2) {
        this.a(string, f2, f3, bl2, false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(String string, float f2, float f3, boolean bl2, boolean bl3) {
        boolean bl4;
        abF abF2 = db.getInstance().getWrapper().getActiveModProfile().getPlayerList();
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        boolean bl5 = bl4 = !bl3 && (abF2.arJ() || ais2.fancyFont.booleanValue() && ais2.compactTabList.booleanValue());
        if (bl4) {
            aF.glPushMatrix();
            aF.glTranslatef(f2, f3, 0.0f);
            aF.glScalef(0.25f, 0.25f, 1.0f);
            db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string, 255, 255, 255, 255, bl2);
            aF.glPopMatrix();
        } else {
            boolean bl6 = db.minecraft.UO().ace();
            boolean bl7 = abF2.arK();
            db.minecraft.UO().dF(bl7);
            try {
                if (db.jn.Mm()) {
                    MutableInt mutableInt;
                    if (this.bFo >= this.XI.size()) {
                        mutableInt = new MutableInt(-1);
                        this.XI.add(mutableInt);
                    } else {
                        mutableInt = this.XI.get(this.bFo);
                    }
                    db.jn.a(bl7 ? bk.b.POST_HUD_VANILLA : bk.b.POST_HUD, mutableInt, string, (int)f2, (int)f3, -1, bl2);
                } else {
                    db.minecraft.UO().c(string, f2, f3, -1, bl2);
                }
            }
            finally {
                db.minecraft.UO().dF(bl6);
            }
        }
        ++this.bFo;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public float iC(String string) {
        if (db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arJ()) {
            return db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 32.0f, string) * 0.25f;
        }
        boolean bl2 = db.minecraft.UO().ace();
        boolean bl3 = db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arK();
        db.minecraft.UO().dF(bl3);
        try {
            float f2 = db.minecraft.UO().cq(string);
            return f2;
        }
        finally {
            db.minecraft.UO().dF(bl2);
        }
    }

    public static String iD(String string) {
        return WP.ey(string).replaceAll("[^a-zA-Z\\d_]+", "");
    }
}

