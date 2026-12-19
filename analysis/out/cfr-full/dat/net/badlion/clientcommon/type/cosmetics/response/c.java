/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.type.cosmetics.response;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.aCU;
import net.badlion.a.aNH;

@aBN
public class c {
    private int i;
    private String t;
    private JsonObject o;
    private JsonObject h;
    private List<a> d;

    public boolean bwR() {
        return this.d != null;
    }

    public aCU bwS() {
        return new aCU(this.i, aNH.valueOf(this.t), this.o, this.h);
    }

    public List<aCU> bwT() {
        ArrayList<aCU> arrayList = new ArrayList<aCU>();
        if (!this.bwR()) {
            arrayList.add(this.bwS());
            arrayList.forEach(aCU2 -> aCU2.setActive(true));
            return arrayList;
        }
        if (this.d.isEmpty()) {
            return arrayList;
        }
        for (a a2 : this.d) {
            arrayList.add(a2.bwS());
        }
        arrayList.forEach(aCU2 -> aCU2.setActive(true));
        return arrayList;
    }

    @aBN
    public class a {
        private int i;
        private String t;
        private JsonObject o;
        private JsonObject h;

        public aCU bwS() {
            return new aCU(this.i, aNH.valueOf(this.t), this.o, this.h);
        }
    }
}

