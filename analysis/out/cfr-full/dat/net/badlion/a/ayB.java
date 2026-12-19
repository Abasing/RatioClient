/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import net.badlion.a.axS;
import net.badlion.a.axT;
import net.badlion.a.ayc;
import net.badlion.a.ayf;
import net.badlion.a.ayg;
import net.badlion.a.db;

public class ayb
extends axT {
    public ayb(String string) {
        super(string);
    }

    @Override
    protected Collection<axS> bmA() {
        String string2 = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(this.data))).toString();
        List list = (List)db.iR.fromJson(string2, new ayc(this).getType());
        HashMap<String, ayg> hashMap = new HashMap<String, ayg>();
        for (Object object : list) {
            Object object2 = ((ayf)object).bmI() == null ? "Imported Waypoints" : ((ayf)object).bmI();
            ayg ayg2 = hashMap.computeIfAbsent((String)object2, string -> {
                ayg ayg2 = new ayg();
                ayg2.lg((String)string);
                ayg2.setName((String)string);
                return ayg2;
            });
            ayg2.a((ayf)object);
        }
        ArrayList arrayList = new ArrayList();
        for (Object object2 : hashMap.values()) {
            arrayList.add(((ayg)object2).bmJ());
        }
        return arrayList;
    }
}

