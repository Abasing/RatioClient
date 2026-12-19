/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.WY;
import net.badlion.a.aqg;
import net.badlion.a.aqh;
import net.badlion.a.aqk;
import net.badlion.a.aql;
import net.badlion.a.aqo;
import org.jetbrains.annotations.NotNull;

public class aqu
extends aqh {
    private final Map<String, Map<String, aqk>> bOw = new HashMap<String, Map<String, aqk>>();
    private long bOx = 0L;

    public aqu(aqg aqg2) {
        super(aqg2);
    }

    public void aWA() {
        Map<String, aqk> map = this.bOw.get(this.aWh());
        if (map != null) {
            for (aqk aqk2 : map.values()) {
                if (!aqk2.selected) continue;
                aqk2.bOd = true;
            }
        }
    }

    public boolean S(String string, String string2) {
        return this.V((String)string, (String)string2).selected;
    }

    public void T(String string, String string2) {
        this.V((String)string, (String)string2).selected = true;
    }

    public boolean jo(String string) {
        Map<String, aqk> map = this.bOw.get(string);
        if (map != null) {
            for (aqk aqk2 : map.values()) {
                if (!aqk2.selected) continue;
                return true;
            }
        }
        return false;
    }

    public void ji(String string) {
        this.bOw.remove(string);
    }

    public String a(String string, int n2, int n3, int n4, int n5, String string2, boolean bl2) {
        aqk aqk2 = this.V("textinput", string);
        aqk2.width = n4;
        aqk2.height = n5;
        int n6 = bl2 ? 2 : 1;
        this.a(n2, n3, n4, n5, aqk2, n6);
        if (aqk2.selected) {
            this.a(aqk2);
        }
        boolean bl3 = (System.currentTimeMillis() - this.bOx) % 650L < 325L;
        boolean bl4 = (aqk2.bOh < aqk2.text.length() || aqk2.text.length() >= aqk2.bOe) && aqk2.selected;
        String string3 = this.a(string2, aqk2, bl3, bl4);
        if (this.aWd().bNY) {
            this.a(n2, n3, n4, n5, bl2, aqk2, bl3, bl4, string3);
        }
        if (aqk2.bOd) {
            aqk2.selected = false;
            aqk2.bOd = false;
        }
        if (this.bNS.D(n2 - 4 * n6, n3 - 4 * n6, n4 + 8 * n6, n5 + 8 * n6)) {
            this.aWk().au(null);
        }
        return aqk2.text;
    }

    private void a(int n2, int n3, int n4, int n5, boolean bl2, aqk aqk2, boolean bl3, boolean bl4, String string) {
        if (bl2) {
            this.bNS.z(n2 - 2, n3 - 2, n4 + 4, n5 + 4);
        }
        this.bNS.A(n2, n3, n4, n5);
        double d2 = (double)n5 / 10.0;
        this.bNS.pushState();
        this.bNS.w(n2, n3, n4, n5);
        int n6 = (int)((double)n2 + (double)this.bNS.cq(aqk2.text.substring(aqk2.bOf, Math.max(aqk2.bOf, aqk2.bOh))) * d2);
        if (aqk2.selected && aqk2.bOg != aqk2.bOh) {
            int n7 = (int)((double)n2 + (double)this.bNS.cq(aqk2.text.substring(aqk2.bOf, Math.max(aqk2.bOf, aqk2.bOg))) * d2);
            this.bNS.f(n7 + 1, n3, n6 - n7, n5, -865704193);
        }
        this.bNS.b(string, n2 + 1, n3 + 1, !aqk2.text.equals("") || aqk2.selected, (float)d2);
        this.bNS.aWe();
        if (bl3 && bl4) {
            this.bNS.f(n6, n3, 1, n5, -3750202);
        }
    }

    @NotNull
    private String a(String string, aqk aqk2, boolean bl2, boolean bl3) {
        String string2 = aqk2.text;
        if (string2.equals("") && !aqk2.selected) {
            string2 = (Object)((Object)WY.GRAY) + string;
        } else if (aqk2.selected) {
            string2 = aqk2.bOg != aqk2.bOh ? aqk2.text.substring(aqk2.bOf, Math.max(aqk2.bOf, Math.min(aqk2.bOh, aqk2.bOg))) + (Object)((Object)WY.BLUE) + aqk2.text.substring(Math.min(aqk2.bOh, aqk2.bOg), Math.max(aqk2.bOh, aqk2.bOg)) + (Object)((Object)WY.RESET) + aqk2.text.substring(Math.max(aqk2.bOh, aqk2.bOg)) : aqk2.text.substring(aqk2.bOf);
            if (bl2 && !bl3) {
                string2 = string2 + "_";
            }
        }
        return string2;
    }

    private void a(aqk aqk2) {
        for (aql aql2 : this.aWs().aWw()) {
            if (!aql2.bOi) continue;
            if (aql2.key == 1) {
                aqk2.selected = false;
            }
            this.bNS.aWf().handleKeyPressOnState(aqk2, aql2.azr, aql2.key);
            this.bOx = System.currentTimeMillis();
        }
        this.aWs().aWw().clear();
    }

    private void a(int n2, int n3, int n4, int n5, aqk aqk2, int n6) {
        aqo aqo2 = this.bNS.B(n2 - 4 * n6, n3 - 4 * n6, n4 + 8 * n6, n5 + 8 * n6);
        if (aqo2 != null) {
            if (aqk2.selected) {
                this.bNS.aWf().handleMousePressOnState(aqk2, aqo2.getButton(), aqo2.x - n2 + 6, aqo2.y - n3);
            }
            aqk2.selected = true;
            aqk2.bOd = false;
            this.bOx = System.currentTimeMillis();
        }
    }

    private aqk V(String string, String string2) {
        aqk aqk2;
        Map<String, aqk> map = this.bOw.get(this.aWh());
        if (map == null) {
            map = new HashMap<String, aqk>();
            this.bOw.put(this.aWh(), map);
        }
        if ((aqk2 = map.get(string + "-" + string2)) == null) {
            aqk2 = new aqk(0, 0, 1000);
            map.put(string + "-" + string2, aqk2);
        }
        return aqk2;
    }
}

