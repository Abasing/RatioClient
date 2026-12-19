/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public class aeu {
    int aYV = 0;
    int aYW = 0;
    int aYX = 0;
    int aYY = 0;
    int aYZ = 0;
    int aZa = 0;
    int aZb = 0;
    int aZc = 0;
    int aZd = 0;
    int aZe = 0;
    int aZf = 0;
    int aZg = 0;
    int aZh = 0;
    int aZi = 0;
    int aZj = 0;
    int aZk = 0;
    int aZl = 0;
    int aZm = 0;

    public void e(byte by2) {
        int n2 = by2 & 0xF;
        int n3 = (by2 & 0xF0) >> 4;
        this.aYV += n2;
        this.aYW += n3;
        ++this.aYX;
    }

    public void f(byte by2) {
        int n2 = by2 & 0xF;
        int n3 = (by2 & 0xF0) >> 4;
        this.aYY += n2;
        this.aYZ += n3;
        ++this.aZa;
    }

    public void g(byte by2) {
        int n2 = by2 & 0xF;
        int n3 = (by2 & 0xF0) >> 4;
        this.aZb += n2;
        this.aZc += n3;
        ++this.aZd;
    }

    public void h(byte by2) {
        int n2 = by2 & 0xF;
        int n3 = (by2 & 0xF0) >> 4;
        this.aZe += n2;
        this.aZf += n3;
        ++this.aZg;
    }

    public void i(byte by2) {
        int n2 = by2 & 0xF;
        int n3 = (by2 & 0xF0) >> 4;
        this.aZh += n2;
        this.aZi += n3;
        ++this.aZj;
    }

    public void j(byte by2) {
        int n2 = by2 & 0xF;
        int n3 = (by2 & 0xF0) >> 4;
        this.aZk += n2;
        this.aZl += n3;
        ++this.aZm;
    }

    public byte avf() {
        if (this.aYX == 0) {
            return -16;
        }
        int n2 = this.aYW / this.aYX;
        int n3 = this.aYV / this.aYX;
        return (byte)((n2 & 0xF) << 4 | n3 & 0xF);
    }

    public byte avg() {
        if (this.aZa == 0) {
            return -16;
        }
        int n2 = this.aYZ / this.aZa;
        int n3 = this.aYY / this.aZa;
        return (byte)((n2 & 0xF) << 4 | n3 & 0xF);
    }

    public byte avh() {
        if (this.aZd == 0) {
            return -16;
        }
        int n2 = this.aZc / this.aZd;
        int n3 = this.aZb / this.aZd;
        return (byte)((n2 & 0xF) << 4 | n3 & 0xF);
    }

    public byte avi() {
        if (this.aZg == 0) {
            return -16;
        }
        int n2 = this.aZf / this.aZg;
        int n3 = this.aZe / this.aZg;
        return (byte)((n2 & 0xF) << 4 | n3 & 0xF);
    }

    public byte avj() {
        if (this.aZj == 0) {
            return -16;
        }
        int n2 = this.aZi / this.aZj;
        int n3 = this.aZh / this.aZj;
        return (byte)((n2 & 0xF) << 4 | n3 & 0xF);
    }

    public byte avk() {
        if (this.aZm == 0) {
            return -16;
        }
        int n2 = this.aZl / this.aZm;
        int n3 = this.aZk / this.aZm;
        return (byte)((n2 & 0xF) << 4 | n3 & 0xF);
    }

    public void reset() {
        this.aYV = 0;
        this.aYW = 0;
        this.aYX = 0;
        this.aYY = 0;
        this.aYZ = 0;
        this.aZa = 0;
        this.aZb = 0;
        this.aZc = 0;
        this.aZd = 0;
        this.aZe = 0;
        this.aZf = 0;
        this.aZg = 0;
        this.aZh = 0;
        this.aZi = 0;
        this.aZj = 0;
        this.aZk = 0;
        this.aZl = 0;
        this.aZm = 0;
    }
}

