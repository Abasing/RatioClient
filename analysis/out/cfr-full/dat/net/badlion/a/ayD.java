/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.axS;
import net.badlion.a.axT;
import net.badlion.a.ayg;
import net.badlion.a.db;

public class ayd
extends axT {
    public ayd(String string) {
        super(string);
    }

    @Override
    protected Collection<axS> bmA() {
        String string = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(this.data))).toString();
        a a2 = (a)db.iR.fromJson(string, a.class);
        ArrayList<axS> arrayList = new ArrayList<axS>();
        for (ayg ayg2 : a2.categories) {
            arrayList.add(ayg2.bmJ());
        }
        return arrayList;
    }

    @aBN
    private static class a {
        public List<ayg> categories;

        private a() {
        }
    }
}

