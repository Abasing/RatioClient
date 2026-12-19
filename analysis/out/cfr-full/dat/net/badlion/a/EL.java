/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.eF;
import net.badlion.a.em;

public class el {
    public String name;
    public eF.a oY;
    public List<em> oZ;

    public el(String string, eF.a a2) {
        this.name = string;
        this.oY = a2;
        this.oZ = new ArrayList<em>();
    }

    public void a(eF.a a2) {
        this.oY = a2;
        this.delete();
        this.b(a2);
    }

    public void b(eF.a a2) {
        Map<String, eF.c> map = eF.c(a2);
        ArrayList<em> arrayList = new ArrayList<em>();
        for (Map.Entry<String, eF.c> entry : map.entrySet()) {
            eF.c c2 = entry.getValue();
            em em2 = new em(entry.getKey(), c2);
            if (em2.name.startsWith("prop_")) {
                arrayList.add(em2);
                continue;
            }
            this.oZ.add(em2);
        }
        this.oZ.addAll(arrayList);
        this.oY.release();
    }

    public void delete() {
        for (em em2 : this.oZ) {
            em2.delete();
        }
        this.oZ.clear();
    }
}

