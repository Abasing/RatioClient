/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public final class ain
implements Cloneable {
    private final long time;
    private byte[] bgM;

    public ain(long l2, byte[] byArray) {
        this.time = l2;
        this.bgM = byArray;
    }

    public long getTime() {
        return this.time;
    }

    public byte[] getPacketData() {
        return this.bgM;
    }

    public void d(byte[] byArray) {
        this.bgM = byArray;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof ain)) {
            return false;
        }
        ain ain2 = (ain)object;
        if (this.time != ain2.time) {
            return false;
        }
        return ain2.getPacketData().length == this.bgM.length;
    }

    public int hashCode() {
        int n2 = 1;
        n2 = n2 * 59 + (int)(this.time >>> 32 ^ this.time);
        n2 = n2 * 59 + this.bgM.length;
        return n2;
    }

    public String toString() {
        return "PacketData(time=" + this.time + ", packetData=" + this.bgM.length + ")";
    }
}

