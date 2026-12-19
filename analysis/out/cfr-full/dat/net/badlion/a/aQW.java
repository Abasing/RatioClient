/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.Nf;
import net.badlion.a.aqg;
import net.badlion.a.aqh;
import net.badlion.a.aqi;
import net.badlion.a.aqx;

public class aqw
extends aqh {
    private final Map<String, Map<String, aqx>> bOA = new HashMap<String, Map<String, aqx>>();
    private int bOB = 0;
    private Set<String> bOC = new HashSet<String>();
    private String bOD = null;

    public aqw(aqg aqg2) {
        super(aqg2);
    }

    @Override
    public void start() {
        this.bOB = 0;
        this.bOC.clear();
    }

    @Override
    public void end() {
        Map<String, aqx> map = this.bOA.get(this.aWh());
        if (map == null) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : map.keySet()) {
            if (this.bOC.contains(string)) continue;
            arrayList.add(string);
        }
        for (String string : arrayList) {
            map.remove(string).delete();
        }
    }

    public void jp(String string) {
        Map<String, aqx> map = this.bOA.get(string);
        if (map != null) {
            for (aqx aqx2 : map.values()) {
                aqx2.delete();
            }
        }
        this.bOA.remove(string);
    }

    public void R(String string, String string2) {
        aqx aqx2;
        Map<String, aqx> map = this.bOA.get(string);
        if (map != null && (aqx2 = map.get(string2)) != null) {
            aqx2.delete();
            map.remove(string);
        }
    }

    public aqx jq(String string) {
        Map<String, aqx> map = this.bOA.get(this.aWh());
        if (map == null) {
            map = new HashMap<String, aqx>();
            this.bOA.put(this.aWh(), map);
        }
        return map.get(string);
    }

    private aqx a(String string, int n2, int n3, aqw aqw2) {
        aqx aqx2;
        this.bOC.add(string);
        Map<String, aqx> map = this.bOA.get(this.aWh());
        if (map == null) {
            map = new HashMap<String, aqx>();
            this.bOA.put(this.aWh(), map);
        }
        if ((aqx2 = map.get(string)) == null) {
            aqx2 = new aqx(string, n2, n3, aqw2);
            map.put(string, aqx2);
        }
        return aqx2;
    }

    public void c(String string, int n2, int n3, int n4, int n5) {
        if (!this.isSupported()) {
            return;
        }
        if (this.aWj().G(n2, n3, n4, n5)) {
            return;
        }
        this.bOD = string;
        if (this.bOB++ > 1) {
            return;
        }
        aqx aqx2 = this.a(string, n4, n5, this);
        aqx2.F(n2, n3, n4, n5);
        this.bNS.pushState();
        if (!aqx2.bOK) {
            this.bNS.fW(false);
            return;
        }
        this.aWj().update();
        aqx2.aWD();
        this.bNS.fX(false);
    }

    private boolean isSupported() {
        return Nf.isSupported();
    }

    public void jl(String string) {
        if (!this.isSupported()) {
            return;
        }
        if (!string.equals(this.bOD)) {
            return;
        }
        this.bOD = null;
        if (this.bOB-- > 1) {
            return;
        }
        aqx aqx2 = this.jq(string);
        if (aqx2.bOK) {
            aqx2.aWE();
            aqx2.bOK = false;
        }
        this.bNS.aWe();
        aqx2.render();
    }

    public void U(String string, String string2) {
        aqx aqx2;
        Map<String, aqx> map = this.bOA.get(string);
        if (map != null && (aqx2 = map.get(string2)) != null) {
            aqx2.bOK = true;
        }
    }

    public void jm(String string) {
        aqx aqx2 = this.jq(string);
        if (aqx2 != null) {
            aqx2.bOK = true;
        }
    }

    public int aWB() {
        return this.bOB;
    }

    public aqi aWC() {
        return this.aWd();
    }
}

