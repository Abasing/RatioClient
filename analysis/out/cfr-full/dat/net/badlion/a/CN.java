/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jy
 */
package net.badlion.a;

import java.io.InputStream;
import java.io.Reader;

public class cn {
    private final bna hg;

    public cn(bna bna2) {
        this.hg = bna2;
    }

    public InputStream e(Object object) {
        return this.hg.getInputStreamIfExists((jy)object);
    }

    public Object b(Reader reader) {
        return bgm.a(reader);
    }

    public Object c(Reader reader) {
        return bgl.a(reader);
    }
}

