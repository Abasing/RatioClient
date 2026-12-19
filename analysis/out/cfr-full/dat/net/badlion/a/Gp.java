/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.LC;
import org.apache.commons.lang3.mutable.MutableInt;

public class gp {
    private String prefix;
    private boolean sa;
    private final MutableInt[] sb;
    private String value;

    public gp(String string) {
        this(string, false);
    }

    public gp(String string, boolean bl2) {
        this.prefix = string;
        this.sa = bl2;
        this.sb = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
        this.value = "";
    }

    public String getPrefix() {
        if (this.sa) {
            return LC.translate(this.prefix, new Object[0]);
        }
        return this.prefix;
    }

    public void setPrefix(String string) {
        this.e(string, false);
    }

    public void e(String string, boolean bl2) {
        this.prefix = string;
        this.sa = bl2;
    }

    public MutableInt[] my() {
        return this.sb;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String string) {
        this.value = string;
    }
}

