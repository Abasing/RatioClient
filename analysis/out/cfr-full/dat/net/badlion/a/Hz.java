/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.WK;

public class Hz {
    private final List<Hz> ajs = new ArrayList<Hz>();
    private final List<WK> ajt = new ArrayList<WK>();
    private final File file;
    private boolean sz;

    public Hz(File file) {
        this.file = file;
    }

    public boolean isOpen() {
        return this.sz;
    }

    public void bX(boolean bl2) {
        this.sz = bl2;
    }

    public File getFile() {
        return this.file;
    }

    public boolean equals(Object object) {
        return object instanceof Hz && ((Hz)object).getFile().equals(this.getFile());
    }

    public int hashCode() {
        return this.getFile().hashCode();
    }

    public List<Hz> FP() {
        return this.ajs;
    }

    public List<WK> FQ() {
        return this.ajt;
    }
}

