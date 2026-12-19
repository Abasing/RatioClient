/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.zip.GZIPInputStream;
import net.badlion.a.aBN;
import net.badlion.a.axS;
import net.badlion.a.axT;
import net.badlion.a.ayg;
import net.badlion.a.db;

public class aye
extends axT {
    public aye(String string) {
        super(string);
    }

    @Override
    protected Collection<axS> bmA() {
        Object object;
        if (!this.data.startsWith("<Skytils-Waypoint-Data>(V1):")) {
            throw new IOException();
        }
        String string = this.data.replaceFirst("<Skytils-Waypoint-Data>\\(V1\\):", "");
        byte[] byArray = Base64.getDecoder().decode(string);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Object object2 = new GZIPInputStream(new ByteArrayInputStream(byArray));
        Object object3 = null;
        try {
            int n2;
            object = new byte[1024];
            while ((n2 = ((FilterInputStream)object2).read((byte[])object)) > 0) {
                byteArrayOutputStream.write((byte[])object, 0, n2);
            }
        }
        catch (Throwable throwable) {
            object3 = throwable;
            throw throwable;
        }
        finally {
            if (object2 != null) {
                if (object3 != null) {
                    try {
                        ((GZIPInputStream)object2).close();
                    }
                    catch (Throwable throwable) {
                        ((Throwable)object3).addSuppressed(throwable);
                    }
                } else {
                    ((GZIPInputStream)object2).close();
                }
            }
        }
        object2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
        object3 = (a)db.iR.fromJson((String)object2, a.class);
        object = new ArrayList();
        for (ayg ayg2 : ((a)object3).categories) {
            object.add(ayg2.bmJ());
        }
        return object;
    }

    @aBN
    private static class a {
        public List<ayg> categories;

        private a() {
        }
    }
}

