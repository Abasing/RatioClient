/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.badlion.a.amg;
import net.badlion.a.amh;
import net.badlion.a.aml;
import net.badlion.a.amp;
import net.badlion.a.amq;
import net.badlion.a.amu;
import net.badlion.clientcommon.util.Pair;

public class amb {
    private List<amh> aaB = new ArrayList<amh>();
    private amg requirements = amg.bxj;
    private amp meta = new amp();
    private List<amq> sectionMetas = new ArrayList<amq>();
    private String name = "An unnamed route";
    private String bwK = "An Unknown Player";
    private String bwL = "An unnamed route";

    public amb() {
    }

    public amb(amb amb2) {
        this.aaB = amb2.aaB.stream().map(amh2 -> new amh((amh)amh2, this)).collect(Collectors.toList());
        this.requirements = amb2.requirements;
        this.meta = new amp(amb2.meta);
        this.sectionMetas = amb2.sectionMetas.stream().map(amq::new).collect(Collectors.toList());
        this.name = amb2.name;
        this.bwK = amb2.bwK;
        this.bwL = amb2.bwL;
    }

    public boolean a(amg amg2) {
        return this.requirements.c(amg2);
    }

    public amh aMe() {
        if (this.aaB.isEmpty()) {
            this.aMg();
        }
        return this.aaB.get(this.aaB.size() - 1);
    }

    public amh aMf() {
        if (this.aaB.isEmpty()) {
            this.aMg();
        }
        return this.aaB.get(0);
    }

    public void aMg() {
        this.aaB.add(new amh(this));
    }

    public List<amh> aMh() {
        return this.aaB;
    }

    public void a(amu amu2) {
        this.requirements = this.requirements.b(amu2);
    }

    public void aMi() {
        this.requirements = this.requirements.fw(true);
    }

    public void aMj() {
        this.requirements = this.requirements.fx(true);
    }

    public void aMk() {
        this.requirements = this.requirements.fy(true);
    }

    public amg aMl() {
        return this.requirements;
    }

    public void setName(String string) {
        this.bwL = string;
        String[] stringArray = string.split("-");
        this.bwK = stringArray[0];
        if (stringArray.length > 1) {
            this.name = stringArray[1];
        }
    }

    public String aMm() {
        return this.bwL;
    }

    public String getName() {
        return this.name;
    }

    public String aMn() {
        return this.bwK;
    }

    public void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeInt(this.aaB.size());
        for (amh amh2 : this.aaB) {
            amh2.a(dataOutputStream);
        }
    }

    public static amb e(DataInputStream dataInputStream) {
        amb amb2 = new amb();
        int n2 = dataInputStream.readInt();
        for (int i2 = 0; i2 < n2; ++i2) {
            amh amh2 = amh.a(dataInputStream, amb2);
            if (!amb.a(amh2)) {
                amb2.aaB.add(amh2);
                continue;
            }
            List<amh> list = amb.a(amh2, amb2);
            amb2.aaB.addAll(list);
        }
        return amb2;
    }

    private static List<amh> a(amh amh2, amb amb2) {
        ArrayList<amh> arrayList = new ArrayList<amh>();
        amh amh3 = new amh(amb2);
        int n2 = 0;
        for (Pair<aml, int[]> pair : amh2.aMV()) {
            int n3;
            amh3.a(pair.getA(), pair.getB());
            if (pair.getA() != aml.ITEM_DROP || pair.equals(amh2.aMV().get(amh2.aMV().size() - 1))) continue;
            double d2 = 10000.0;
            int n4 = 0;
            for (n3 = n2; n3 < amh2.aMU().size(); ++n3) {
                int[] nArray = amh2.aMU().get(n3);
                double d3 = Math.pow(nArray[0] - pair.getB()[0], 2.0) + Math.pow(nArray[1] - pair.getB()[1], 2.0) + Math.pow(nArray[2] - pair.getB()[2], 2.0);
                if (!(d3 < d2)) continue;
                n4 = n3;
                d2 = d3;
            }
            if (d2 > 100.0) continue;
            for (n3 = n2; n3 < n4; ++n3) {
                amh3.n(amh2.aMU().get(n3));
            }
            n2 = n4;
            arrayList.add(amh3);
            amh3 = new amh(amb2);
        }
        for (int i2 = n2; i2 < amh2.aMU().size(); ++i2) {
            amh3.n(amh2.aMU().get(i2));
        }
        arrayList.add(amh3);
        return arrayList;
    }

    private static boolean a(amh amh2) {
        for (Pair<aml, int[]> pair : amh2.aMV()) {
            if (pair.equals(amh2.aMV().get(amh2.aMV().size() - 1))) {
                return false;
            }
            if (pair.getA() != aml.ITEM_DROP) continue;
            return true;
        }
        return false;
    }

    public void b(amg amg2) {
        this.requirements = amg2;
    }

    public amp aMo() {
        return this.meta;
    }

    public List<amq> aMp() {
        return this.sectionMetas;
    }

    public void a(amp amp2) {
        if (amp2 == null) {
            amp2 = new amp();
        }
        this.meta = amp2;
    }

    public void ag(List<amq> list) {
        if (list == null) {
            list = new ArrayList<amq>();
        }
        this.sectionMetas = list;
    }

    public amq b(amh amh2) {
        int n2 = this.aaB.indexOf(amh2);
        if (n2 == -1) {
            return amq.EMPTY;
        }
        while (n2 >= this.sectionMetas.size()) {
            this.sectionMetas.add(new amq());
        }
        return this.sectionMetas.get(n2);
    }
}

