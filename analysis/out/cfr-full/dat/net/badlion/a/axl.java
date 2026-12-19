/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.alo;
import net.badlion.a.axh;
import net.badlion.a.db;
import net.badlion.a.l;
import net.badlion.clientcommon.util.bU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class axl
extends axh {
    @aBP
    private final aCN rtaColor = new aCN(-11011336);
    @aBP
    private final aCN igtColor = new aCN(-382);
    @aBP
    private final MutableBoolean prefixes = new MutableBoolean(true);
    private final transient bU clE = new bU(4);
    private transient long mC = -1L;
    private transient long time;

    public axl() {
        super("Timer", l.TOP_RIGHT, 1910, 10, 149, 43);
    }

    @Override
    protected void a(alo<?> alo2) {
        alo2.b(new Zj(LC.b("Real Time Text", new Object[0]), this.rtaColor).eA(true), new Zj(LC.b("In-Game Time Text", new Object[0]), this.igtColor).eA(true), new Zh(LC.b("Show Prefixes", new Object[0]), this.prefixes));
    }

    @Override
    public void reset() {
        super.reset();
        this.rtaColor.setColor(-11011336);
        this.igtColor.setColor(-382);
        this.prefixes.setTrue();
    }

    @Override
    protected void eF(boolean bl2) {
        if (this.blf().isRunning()) {
            if (!db.minecraft.Vs() && db.minecraft.kA() != null && db.minecraft.UP() != null) {
                if (this.mC == -1L) {
                    this.mC = System.currentTimeMillis();
                } else {
                    long l2 = System.currentTimeMillis();
                    this.time += l2 - this.mC;
                    this.mC = l2;
                }
            } else {
                this.mC = -1L;
            }
        }
        int n2 = 2;
        int n3 = 2;
        long l3 = this.bll();
        long l4 = this.blm();
        if (!this.blf().isRunning() && this.blf().blc() == -1L) {
            l4 = -1L;
            l3 = -1L;
        }
        if (this.rtaColor.isEnabled()) {
            if (this.prefixes.isTrue()) {
                this.a(this.clE.iC(0), (float)n2, (float)n3, "RTA:", this.rtaColor);
                n2 += 24;
            }
            this.a(this.clE.iC(1), (float)n2, (float)n3, this.formatTime(l3), this.rtaColor);
            n2 = 2;
            n3 += 10;
        }
        if (this.igtColor.isEnabled()) {
            if (this.prefixes.isTrue()) {
                this.a(this.clE.iC(2), (float)n2, (float)n3, "IGT:", this.igtColor);
                n2 += 24;
            }
            this.a(this.clE.iC(3), (float)n2, (float)n3, this.formatTime(l4), this.igtColor);
            n3 += 10;
        }
        this.clC = this.prefixes.isTrue() ? 149 : 100;
        this.clD = n3 * 2;
    }

    public void blk() {
        this.mC = -1L;
        this.time = 0L;
    }

    public String formatTime(long l2) {
        if (l2 == -1L) {
            return "xx:xx.xxx";
        }
        long l3 = l2 / 60000L % 60L;
        long l4 = l2 / 1000L % 60L;
        long l5 = l2 % 1000L;
        return String.format("%02d:%02d.%03d", l3, l4, l5);
    }

    public long bll() {
        if (this.blf().blc() != -1L) {
            return this.blf().blc();
        }
        return System.currentTimeMillis() - this.blf().blb();
    }

    public long blm() {
        return this.time;
    }
}

