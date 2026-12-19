/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.Yl;
import net.badlion.a.Yq;
import net.badlion.a.Ys;
import net.badlion.a.ZS;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.gb;
import net.badlion.a.h;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.clientcommon.mods.render.aO;
import net.badlion.clientcommon.mods.render.bF;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aac
implements ZS {
    private static final Logger LOGGER = LogManager.getLogger(aac.class);

    @Override
    public Yl r(Yl yl2) {
        Object object2;
        yl2.registerMods();
        yl2.clearBoxes();
        int n2 = yl2.getLastDisplayWidth();
        int n3 = yl2.getLastDisplayHeight();
        db.getInstance().getModProfileManager().aon().j(n2, n3);
        ArrayList<ArrayList<bF>> arrayList = new ArrayList<ArrayList<bF>>();
        ArrayList<Object> arrayList2 = new ArrayList<Object>();
        for (Yq object22 : yl2.getAllMods()) {
            if (object22.getName().isEmpty()) continue;
            if (object22 instanceof aO) {
                object2 = (aO)object22;
                if (((aO)object2).isLocked()) {
                    arrayList.add((ArrayList<bF>)object2);
                    continue;
                }
                arrayList2.addAll(((aO)object2).getChildMods());
                continue;
            }
            if (!(object22 instanceof bF)) continue;
            arrayList2.add((bF)object22);
        }
        for (aO aO2 : arrayList) {
            object2 = new ArrayList();
            try {
                Field bF3 = Ys.class.getDeclaredField("enabled");
                if (!bF3.isAccessible()) {
                    bF3.setAccessible(true);
                }
                for (bF bF2 : aO2.getChildMods()) {
                    if (!bF3.getBoolean(bF2)) continue;
                    object2.add(bF2);
                }
                if (object2.size() <= 0) continue;
                h h2 = this.a((List<? extends bF>)object2, (List<String>)new ArrayList<String>(), n2, n3);
                h2.setIdentifier(aO2.getName());
                h2.setEditable(false);
                yl2.addBox(h2);
            }
            catch (Exception exception) {
                LOGGER.error((Object)exception);
            }
        }
        HashMap hashMap = new HashMap();
        for (Object object2 : arrayList2) {
            if (((bF)object2).mz() != null || ((bF)object2).bfu() == null || ((bF)object2).bfv() == null) continue;
            int n4 = (int)Math.round(((bF)object2).gW(n2));
            int n5 = (int)Math.round(((bF)object2).gX(n3));
            int n6 = (int)Math.round(((bF)object2).gY(n2));
            int n7 = (int)Math.round(((bF)object2).gZ(n3));
            if (n4 + n6 > yl2.getLastDisplayWidth() || n5 + n7 > yl2.getLastDisplayHeight()) continue;
            if (((bF)object2).bfw().nd().size() == 0 || !((bF)object2).apI()) {
                this.a(yl2, (bF)object2, n2, n3);
                continue;
            }
            hashMap.put(((Ys)object2).getName(), object2);
        }
        ArrayList<String> arrayList3 = new ArrayList<String>(hashMap.keySet());
        while (!arrayList3.isEmpty()) {
            object2 = new ArrayList<bF>();
            bF bF3 = (bF)hashMap.get(arrayList3.get(0));
            arrayList3.remove(bF3.getName());
            this.a((List<bF>)object2, hashMap, bF3);
            if (object2.size() > 1) {
                h h3 = this.a((List<? extends bF>)object2, (List<String>)arrayList3, n2, n3);
                yl2.addBox(h3);
                continue;
            }
            if (object2.size() != 1) continue;
            this.a(yl2, (bF)object2.get(0), n2, n3);
        }
        return yl2;
    }

    private void a(Yl yl2, bF bF2, int n2, int n3) {
        int n4 = (int)Math.round(bF2.gW(n2));
        int n5 = (int)Math.round(bF2.gX(n3));
        int n6 = (int)Math.round(bF2.gY(n2));
        int n7 = (int)Math.round(bF2.gZ(n3));
        l l2 = l.fromDisplay((double)n4 + (double)n6 / 2.0, (double)n5 + (double)n7 / 2.0);
        float f2 = l2.getRelativeX(n4, n6);
        float f3 = l2.getRelativeY(n5, n7);
        LOGGER.debug("Old Width: " + bF2.gY(n2) + " Old Height: " + bF2.gZ(n3) + " screenWidth: " + n2 + " screenHeight: " + n3);
        LOGGER.debug("Moving " + bF2.getName() + " Quadrant: " + l2.name() + " x: " + n4 + " y: " + n5 + " width: " + n6 + " height: " + n7 + " xPos: " + f2 + " yPos: " + f3);
        b b2 = new b(l2, f2, f3, n6, n7, n2, n3);
        b2.setSize(this.a(bF2, n7, n6), n7);
        b2.setIdentifier(bF2.getName());
        bF2.g(b2);
        yl2.addBox(b2);
    }

    private void a(List<bF> list, Map<String, bF> map, bF bF2) {
        list.add(bF2);
        for (String string : bF2.bfw().nd().keySet()) {
            bF bF3;
            if (string.equals("ItemInfo")) {
                string = "Item Info";
            }
            if ((bF3 = map.get(string)) == null || !bF3.apI() || list.contains(bF3)) continue;
            this.a(list, map, bF3);
        }
    }

    private h a(List<? extends bF> list, List<String> list2, int n2, int n3) {
        int n4;
        int n5;
        int n6 = Integer.MAX_VALUE;
        int n7 = Integer.MIN_VALUE;
        int n8 = Integer.MAX_VALUE;
        int n9 = Integer.MIN_VALUE;
        for (bF bF2 : list) {
            n5 = (int)Math.round(bF2.gW(n2));
            n4 = (int)Math.round(bF2.gX(n3));
            int n10 = (int)Math.round(bF2.gY(n2));
            int n11 = (int)Math.round(bF2.gZ(n3));
            n10 = this.a(bF2, n11, n10);
            n6 = Math.min(n6, n5);
            n8 = Math.min(n8, n4);
            n7 = Math.max(n7, n5 + n10);
            n9 = Math.max(n9, n4 + n11);
            list2.remove(bF2.getName());
        }
        int n12 = n7 - n6;
        int n13 = n9 - n8;
        n5 = n6 + n12 / 2;
        n4 = n8 + n13 / 2;
        ArrayList<i> arrayList = new ArrayList<i>();
        for (bF bF3 : list) {
            double d2 = bF3.gW(n2) - (double)n6;
            double d3 = bF3.gX(n3) - (double)n8;
            int n14 = (int)Math.round(bF3.gZ(n3));
            int n15 = (int)Math.round(bF3.gY(n2));
            n15 = this.a(bF3, n14, n15);
            float f2 = (float)d2 / (float)n12;
            float f3 = (float)d3 / (float)n13;
            float f4 = (float)n15 / (float)n12;
            float f5 = (float)n14 / (float)n13;
            i i2 = new i(f2, f3, f4, f5);
            arrayList.add(i2);
            i2.setIdentifier(bF3.getName());
            LOGGER.debug("Moving " + bF3.getName() + " Grouped x: " + f2 + " y: " + f3 + " width: " + f4 + " height: " + f5);
        }
        l l2 = l.fromDisplay(n5, n4);
        float f6 = l2.getRelativeX(n6, n12);
        float f7 = l2.getRelativeY(n8, n13);
        LOGGER.debug("Moving Grouped Quadrant: " + l2.name() + " minX: " + n6 + " minY: " + n8 + " x: " + f6 + " y: " + f7);
        return new h(arrayList, l2, f6, f7, n12, n13, n2, n3);
    }

    private int a(bF bF2, int n2, int n3) {
        if (bF2.bfB() == gb.TEXT && bF2.aSu().size() == 2) {
            bF2.aSw();
            f f2 = bF2.aDS();
            double d2 = (double)f2.getWidth() / (double)f2.getHeight();
            return (int)Math.round((double)n2 * d2);
        }
        return n3;
    }
}

