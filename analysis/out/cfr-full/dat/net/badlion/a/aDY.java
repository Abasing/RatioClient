/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import net.badlion.a.aBN;

@aBN
public class ady
implements Comparable<ady> {
    private static final DecimalFormat FORMAT = (DecimalFormat)NumberFormat.getInstance(Locale.US);
    private int coinsSent;
    private int coinsReceived;

    public ady(int n2, int n3) {
        this.coinsSent = n2;
        this.coinsReceived = n3;
    }

    public ady(ady ady2) {
        this.coinsSent = ady2.coinsSent;
        this.coinsReceived = ady2.coinsReceived;
    }

    public String atQ() {
        return FORMAT.format(this.atR());
    }

    public int atR() {
        return this.coinsSent + this.coinsReceived;
    }

    public String atS() {
        return FORMAT.format(this.coinsSent);
    }

    public int atT() {
        return this.coinsSent;
    }

    public void ek(int n2) {
        this.coinsSent += n2;
    }

    public String atU() {
        return FORMAT.format(this.coinsReceived);
    }

    public int atV() {
        return this.coinsReceived;
    }

    public void el(int n2) {
        this.coinsReceived += n2;
    }

    public ady a(ady ady2) {
        this.coinsSent += ady2.coinsSent;
        this.coinsReceived += ady2.coinsReceived;
        return this;
    }

    public int b(ady ady2) {
        return Integer.compare(this.atR(), ady2.atR());
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.b((ady)object);
    }
}

