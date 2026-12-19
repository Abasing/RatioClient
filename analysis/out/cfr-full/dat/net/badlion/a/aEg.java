/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aej;

public class aeg {
    protected aej aYu;
    private byte[] aYv;
    private short[] aYw;
    private int[] aYx;
    protected int len;

    public aeg() {
        this(8);
    }

    public aeg(int n2) {
        this(n2, aej.BYTE);
    }

    public aeg(aej aej2) {
        this(8, aej2);
    }

    public aeg(int n2, aej aej2) {
        this.aYu = aej2;
        switch (aej2) {
            case BYTE: {
                this.aYv = new byte[n2];
                break;
            }
            case SHORT: {
                this.aYw = new short[n2];
                break;
            }
            case INTEGER: {
                this.aYx = new int[n2];
            }
        }
    }

    public void put(int n2, int n3) {
        aej aej2;
        int n4 = this.getCapacity();
        if (n2 >= n4) {
            this.resize(Math.max(n2 + 1, Math.max(n4 << 1, 8)));
        }
        if ((aej2 = aej.minContaining(n3)).ordinal() > this.aYu.ordinal()) {
            this.a(aej2, this.getCapacity());
        }
        switch (this.aYu) {
            case BYTE: {
                this.aYv[n2] = (byte)n3;
                break;
            }
            case SHORT: {
                this.aYw[n2] = (short)n3;
                break;
            }
            case INTEGER: {
                this.aYx[n2] = n3;
            }
        }
        if (n2 + 1 > this.len) {
            this.len = n2 + 1;
        }
    }

    public void push(int n2) {
        this.put(this.len, n2);
    }

    protected void resize(int n2) {
        this.a(this.aYu, n2);
    }

    public void a(aej aej2, int n2) {
        switch (aej2) {
            case BYTE: {
                this.ev(n2);
                return;
            }
            case SHORT: {
                this.ew(n2);
                return;
            }
            case INTEGER: {
                this.ex(n2);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private void ev(int n2) {
        byte[] byArray = new byte[n2];
        switch (this.aYu) {
            case BYTE: {
                System.arraycopy(this.aYv, 0, byArray, 0, this.aYv.length);
                break;
            }
            case SHORT: {
                for (int i2 = 0; i2 < this.aYw.length; ++i2) {
                    byArray[i2] = this.a(this.aYw[i2]);
                }
                this.aYw = null;
                break;
            }
            case INTEGER: {
                for (int i3 = 0; i3 < this.aYx.length; ++i3) {
                    byArray[i3] = this.ey(this.aYx[i3]);
                }
                this.aYx = null;
            }
        }
        this.aYv = byArray;
        this.aYu = aej.BYTE;
    }

    private void ew(int n2) {
        short[] sArray = new short[n2];
        switch (this.aYu) {
            case BYTE: {
                for (int i2 = 0; i2 < this.aYv.length; ++i2) {
                    sArray[i2] = this.d(this.aYv[i2]);
                }
                this.aYv = null;
                break;
            }
            case SHORT: {
                System.arraycopy(this.aYw, 0, sArray, 0, this.aYw.length);
                break;
            }
            case INTEGER: {
                for (int i3 = 0; i3 < this.aYx.length; ++i3) {
                    sArray[i3] = this.ez(this.aYx[i3]);
                }
                this.aYx = null;
            }
        }
        this.aYw = sArray;
        this.aYu = aej.SHORT;
    }

    private void ex(int n2) {
        int[] nArray = new int[n2];
        switch (this.aYu) {
            case BYTE: {
                for (int i2 = 0; i2 < this.aYv.length; ++i2) {
                    nArray[i2] = this.toInt(this.aYv[i2]);
                }
                this.aYv = null;
                break;
            }
            case SHORT: {
                for (int i3 = 0; i3 < this.aYw.length; ++i3) {
                    nArray[i3] = this.b(this.aYw[i3]);
                }
                this.aYw = null;
                break;
            }
            case INTEGER: {
                System.arraycopy(this.aYx, 0, nArray, 0, this.aYx.length);
            }
        }
        this.aYx = nArray;
        this.aYu = aej.INTEGER;
    }

    protected int getCapacity() {
        switch (this.aYu) {
            case BYTE: {
                return this.aYv.length;
            }
            case SHORT: {
                return this.aYw.length;
            }
            case INTEGER: {
                return this.aYx.length;
            }
        }
        throw new IllegalStateException();
    }

    public int get(int n2) {
        switch (this.aYu) {
            case BYTE: {
                return this.aYv[n2];
            }
            case SHORT: {
                return this.aYw[n2];
            }
            case INTEGER: {
                return this.aYx[n2];
            }
        }
        throw new IllegalStateException();
    }

    protected byte a(short s2) {
        return (byte)s2;
    }

    protected byte ey(int n2) {
        return (byte)n2;
    }

    protected short d(byte by2) {
        return by2;
    }

    protected short ez(int n2) {
        return (short)n2;
    }

    protected int toInt(byte by2) {
        return by2;
    }

    protected int b(short s2) {
        return s2;
    }

    public aej auX() {
        return this.aYu;
    }

    public int size() {
        return this.len;
    }
}

