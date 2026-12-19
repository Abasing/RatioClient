/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.agC;
import net.badlion.a.agO;
import net.badlion.a.agf;
import net.badlion.a.ahE;
import net.badlion.a.ahH;
import net.badlion.a.aio;

public class age {
    private aio bdr;
    private Map<String, ahH> bds;
    private List<agO> ajg;
    private agC bdt;
    private String bdu;

    public age(aio aio2, Map<String, ahH> map, List<agO> list) {
        this.bdr = aio2;
        this.bds = map;
        this.ajg = list;
        if (this.ajg == null) {
            this.ajg = new ArrayList<agO>();
        }
        if (this.bds == null) {
            this.bds = new LinkedHashMap<String, ahH>();
        }
        String string = "";
        this.gb(string);
        ahH ahH2 = this.bds.get(string);
        if (ahH2 == null) {
            agC agC2 = agf.bdz.aAu();
            this.a(agC2);
            return;
        }
        this.a((agC)ahH2);
    }

    public aio azi() {
        return this.bdr;
    }

    public Map<String, ahH> azj() {
        return this.bds;
    }

    public List<agO> azk() {
        return this.ajg;
    }

    public agC azl() {
        return this.bdt;
    }

    public void a(agC agC2) {
        this.bdt = agC2;
        for (ahE ahE2 : this.bdt.getPaths()) {
            ahE2.aAZ();
        }
        this.bds.put(this.bdu, agC2);
    }

    public String azm() {
        return this.bdu;
    }

    public void gb(String string) {
        this.bdu = string;
    }

    public agC gc(String string) {
        return (agC)this.bds.get(string);
    }
}

