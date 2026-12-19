/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ep
 *  ff
 */
package net.badlion.a;

public class cj<H extends ep>
implements Runnable {
    private final ff<H> fd;
    private final H gW;

    public cj(ff<H> ff2, H h2) {
        this.fd = ff2;
        this.gW = h2;
    }

    @Override
    public void run() {
        this.fd.a(this.gW);
    }
}

