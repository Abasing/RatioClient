/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.aBN;
import net.badlion.a.asw;
import net.badlion.a.axP;
import net.badlion.a.axR;
import net.badlion.a.axS;
import net.badlion.a.axT;
import net.badlion.a.aym;
import net.badlion.a.ayv;
import net.badlion.a.db;

public class ayl
extends axT {
    public ayl(String string) {
        super(string);
    }

    protected Collection<a> bmK() {
        Map map = (Map)db.iR.fromJson(this.data, new aym(this).getType());
        return map.values();
    }

    @Override
    protected Collection<axS> bmA() {
        HashMap<String, axS> hashMap = new HashMap<String, axS>();
        for (a a2 : this.bmK()) {
            String string2 = a2.area == null || a2.area.isEmpty() ? "Imported Waypoints" : a2.area;
            axS axS2 = hashMap.computeIfAbsent(string2, string -> {
                axS axS2 = new axS();
                axS2.lc((String)string);
                axP axP2 = axS2.bmx();
                asw.b b2 = null;
                for (asw.b b3 : asw.b.values()) {
                    if (!b3.matches((String)string)) continue;
                    b2 = b3;
                    break;
                }
                if (b2 != null) {
                    axP2.a(b2);
                } else {
                    axP2.b(ayv.TYPE).setValue(false);
                }
                return axS2;
            });
            axR axR2 = new axR();
            axR2.B(a2.x.intValue());
            axR2.C(a2.y.intValue());
            axR2.D(a2.z.intValue());
            axR2.setName(a2.options.name);
            axS2.a(axR2);
        }
        return hashMap.values();
    }

    @aBN
    protected static class b {
        public String name;

        protected b() {
        }
    }

    @aBN
    protected static class a {
        public Integer x;
        public Integer y;
        public Integer z;
        public String area;
        public b options;

        protected a() {
        }
    }
}

