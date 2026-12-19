/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aeg;
import net.badlion.a.aej;

public class aem
extends aeg {
    public aem() {
    }

    public aem(int n2) {
        super(n2);
    }

    public aem(aej aej2) {
        super(aej2);
    }

    public aem(int n2, aej aej2) {
        super(n2, aej2);
    }

    public aem auY() {
        int n2 = this.getCapacity();
        for (int i2 = 0; i2 < n2; ++i2) {
            this.put(i2, 0);
        }
        return this;
    }

    @Override
    public void put(int n2, int n3) {
        aej aej2 = aej.minUnsignedContaining(n3);
        if (aej2.ordinal() > this.aYu.ordinal()) {
            this.a(aej2, this.getCapacity());
        }
        int n4 = this.aYu == aej.INTEGER ? 0 : this.aYu.unsignedOffset();
        super.put(n2, n3 + n4);
    }

    @Override
    public int get(int n2) {
        int n3 = this.aYu == aej.INTEGER ? 0 : this.aYu.unsignedOffset();
        return super.get(n2) - n3;
    }

    @Override
    protected byte a(short s2) {
        return (byte)(s2 - aej.SHORT.unsignedOffset() + aej.BYTE.unsignedOffset());
    }

    @Override
    protected byte ey(int n2) {
        return (byte)(n2 + aej.BYTE.unsignedOffset());
    }

    @Override
    protected short d(byte by2) {
        return (short)(by2 - aej.BYTE.unsignedOffset() + aej.SHORT.unsignedOffset());
    }

    @Override
    protected short ez(int n2) {
        return (short)(n2 + aej.SHORT.unsignedOffset());
    }

    @Override
    protected int toInt(byte by2) {
        return by2 - aej.BYTE.unsignedOffset();
    }

    @Override
    protected int b(short s2) {
        return s2 - aej.SHORT.unsignedOffset();
    }

    public int eA(int n2) {
        return super.get(n2);
    }

    public void bi(int n2, int n3) {
        super.put(n2, n3);
    }
}

