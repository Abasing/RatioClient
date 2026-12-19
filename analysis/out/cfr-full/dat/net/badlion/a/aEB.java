/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.function.Consumer;
import net.badlion.a.adZ;
import net.badlion.a.aef;
import net.badlion.a.aej;
import net.badlion.a.aem;

public class aeb {
    private final short y;
    private final int width;
    private final int aYa;
    private final aem aYb = new aem(0);
    private final aef aYc = new aef();
    private final aem aYd;
    private int aYe;

    public aeb(int n2, short s2) {
        this.y = s2;
        this.width = 64 / n2;
        this.aYa = 31 - Integer.numberOfLeadingZeros(this.width);
        int n3 = this.width * this.width;
        this.aYd = new aem(n3).auY();
    }

    private int a(byte by2, byte by3) {
        return (by2 & this.width - 1) + (by3 << this.aYa);
    }

    public void a(byte by2, byte by3, byte by4, int n2) {
        int n3 = this.a(by2, by3);
        int n4 = this.a(by4, n2);
        this.aYd.put(n3, n4);
    }

    public boolean b(byte by2, byte by3) {
        return this.aYd.get(this.a(by2, by3)) != 0;
    }

    public void c(Consumer<adZ.a> consumer) {
        adZ.a a2 = new adZ.a();
        a2.y = this.y;
        for (byte by2 = 0; by2 < this.width; by2 = (byte)((byte)(by2 + 1))) {
            for (byte by3 = 0; by3 < this.width; by3 = (byte)(by3 + 1)) {
                int n2 = this.aYd.get(this.a(by3, by2));
                if (n2 == 0) continue;
                a2.aXV = by3;
                a2.aXW = by2;
                a2.colorIndex = this.aYb.get(n2 - 1);
                a2.aXX = this.aYc.get(n2 - 1);
                consumer.accept(a2);
            }
        }
    }

    private int a(byte by2, int n2) {
        for (int i2 = 0; i2 < this.aYe; ++i2) {
            if (this.aYc.get(i2) != by2 || this.aYb.get(i2) != n2) continue;
            return i2 + 1;
        }
        this.aYc.c(by2);
        this.aYb.push(n2);
        return ++this.aYe;
    }

    public void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeShort(this.y);
        dataOutputStream.writeInt(this.aYe);
        aej aej2 = this.aYb.auX();
        aej2.write(dataOutputStream);
        for (int i2 = 0; i2 < this.aYe; ++i2) {
            dataOutputStream.writeByte(this.aYc.get(i2));
            aej2.writeTo(this.aYb.eA(i2), dataOutputStream);
        }
        aej aej3 = this.aYd.auX();
        aej3.write(dataOutputStream);
        int n2 = this.width * this.width;
        for (int i3 = 0; i3 < n2; ++i3) {
            int n3;
            int n4 = this.aYd.get(i3);
            aej3.writeToUnsigned(n4, dataOutputStream);
            if (n4 != 0) continue;
            for (n3 = 1; i3 + 1 < n2 && this.aYd.get(i3 + 1) == 0 && n3 < 126; ++n3) {
                ++i3;
            }
            dataOutputStream.writeByte(n3);
        }
    }

    public static aeb a(DataInputStream dataInputStream, int n2) {
        int n3;
        short s2 = dataInputStream.readShort();
        aeb aeb2 = new aeb(n2, s2);
        aeb2.aYe = dataInputStream.readInt();
        aej aej2 = aej.read(dataInputStream);
        aeb2.aYb.a(aej2, aeb2.aYe);
        for (int i2 = 0; i2 < aeb2.aYe; ++i2) {
            aeb2.aYc.put(i2, dataInputStream.readByte());
            aeb2.aYb.bi(i2, aej2.readFrom(dataInputStream));
        }
        aej aej3 = aej.read(dataInputStream);
        int n4 = aeb2.width * aeb2.width;
        aeb2.aYd.a(aej3, n4);
        for (int i3 = 0; i3 < n4; i3 += n3) {
            int n5 = aej3.readFromUnsigned(dataInputStream);
            n3 = 1;
            if (n5 == 0) {
                n3 = dataInputStream.readByte();
            }
            for (int i4 = 0; i4 < n3; ++i4) {
                aeb2.aYd.put(i3 + i4, n5);
            }
        }
        return aeb2;
    }
}

