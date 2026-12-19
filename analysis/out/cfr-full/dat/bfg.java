/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 */
import net.badlion.a.cM;

public class bfg {
    private final bfd[] a = new bfd[adf.values().length];

    public bfg() {
        this.a[adf.a.ordinal()] = new cM(0x200000);
        this.a[adf.c.ordinal()] = new cM(131072);
        this.a[adf.b.ordinal()] = new cM(131072);
        this.a[adf.d.ordinal()] = new bfd(0x200000);
    }

    public bfd a(adf adf2) {
        return this.a[adf2.ordinal()];
    }

    public bfd a(int n2) {
        return this.a[n2];
    }
}

