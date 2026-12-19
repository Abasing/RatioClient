/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public final class agO {
    private String name = "";
    private int time;
    private double x;
    private double y;
    private double z;
    private float dQ;
    private float pitch;
    private float bej;
    private float anP;

    public String getName() {
        return this.name;
    }

    public void setName(String string) {
        this.name = string;
    }

    public int getTime() {
        return this.time;
    }

    public void eW(int n2) {
        this.time = n2;
    }

    public double getX() {
        return this.x;
    }

    public void B(double d2) {
        this.x = d2;
    }

    public double getY() {
        return this.y;
    }

    public void C(double d2) {
        this.y = d2;
    }

    public double lg() {
        return this.z;
    }

    public void D(double d2) {
        this.z = d2;
    }

    public float getYaw() {
        return this.dQ;
    }

    public void cQ(float f2) {
        this.dQ = f2;
    }

    public float getPitch() {
        return this.pitch;
    }

    public void setPitch(float f2) {
        this.pitch = f2;
    }

    public float aAz() {
        return this.bej;
    }

    public void cR(float f2) {
        this.bej = f2;
    }

    public float aAA() {
        return this.anP;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof agO)) {
            return false;
        }
        agO agO2 = (agO)object;
        if (this.time != agO2.time) {
            return false;
        }
        if (Double.compare(agO2.x, this.x) != 0) {
            return false;
        }
        if (Double.compare(agO2.y, this.y) != 0) {
            return false;
        }
        if (Double.compare(agO2.z, this.z) != 0) {
            return false;
        }
        if (Float.compare(agO2.dQ, this.dQ) != 0) {
            return false;
        }
        if (Float.compare(agO2.pitch, this.pitch) != 0) {
            return false;
        }
        if (Float.compare(agO2.bej, this.bej) != 0) {
            return false;
        }
        return !(this.name == null ? agO2.name != null : !this.name.equals(agO2.name));
    }

    public int hashCode() {
        int n2 = this.name != null ? this.name.hashCode() : 0;
        n2 = 31 * n2 + this.time;
        long l2 = Double.doubleToLongBits(this.x);
        n2 = 31 * n2 + (int)(l2 ^ l2 >>> 32);
        l2 = Double.doubleToLongBits(this.y);
        n2 = 31 * n2 + (int)(l2 ^ l2 >>> 32);
        l2 = Double.doubleToLongBits(this.z);
        n2 = 31 * n2 + (int)(l2 ^ l2 >>> 32);
        n2 = 31 * n2 + (this.dQ != 0.0f ? Float.floatToIntBits(this.dQ) : 0);
        n2 = 31 * n2 + (this.pitch != 0.0f ? Float.floatToIntBits(this.pitch) : 0);
        n2 = 31 * n2 + (this.bej != 0.0f ? Float.floatToIntBits(this.bej) : 0);
        return n2;
    }

    public String toString() {
        return "Marker{name='" + this.name + '\'' + ", time=" + this.time + ", x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", yaw=" + this.dQ + ", pitch=" + this.pitch + ", roll=" + this.bej + '}';
    }
}

