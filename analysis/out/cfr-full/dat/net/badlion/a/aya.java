/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.annotations.SerializedName
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.asw;
import net.badlion.a.axP;
import net.badlion.a.axR;
import net.badlion.a.axS;
import net.badlion.a.axT;
import net.badlion.a.ayv;
import net.badlion.a.db;

public class aya
extends axT {
    public aya(String string) {
        super(string);
    }

    @Override
    protected Collection<axS> bmA() {
        String string = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(this.data))).toString();
        b b2 = (b)db.iR.fromJson(string, b.class);
        ArrayList<axS> arrayList = new ArrayList<axS>();
        for (a a2 : b2.data) {
            axS axS2 = new axS();
            axS2.lc(a2.name);
            axP axP2 = axS2.bmx();
            if (a2.location != null) {
                Object object = null;
                for (asw.b b3 : asw.b.values()) {
                    if (!b3.matches(a2.location)) continue;
                    object = b3;
                    break;
                }
                if (object != null) {
                    axP2.a((asw.b)((Object)object));
                } else {
                    axP2.b(ayv.TYPE).setValue(false);
                }
            } else {
                axP2.b(ayv.TYPE).setValue(false);
            }
            for (JsonArray jsonArray : a2.points) {
                axR axR2 = new axR();
                axR2.B(jsonArray.get(0).getAsInt());
                axR2.C(jsonArray.get(1).getAsInt());
                axR2.D(jsonArray.get(2).getAsInt());
                if (jsonArray.size() == 4) {
                    axR2.setName(jsonArray.get(3).getAsString());
                } else {
                    axR2.setName("");
                }
                axS2.a(axR2);
            }
            arrayList.add(axS2);
        }
        return arrayList;
    }

    @aBN
    private static class a {
        @SerializedName(value="package")
        public String name;
        public String location;
        public Boolean active;
        public List<JsonArray> points;

        private a() {
        }
    }

    @aBN
    private static class b {
        public List<a> data;

        private b() {
        }
    }
}

