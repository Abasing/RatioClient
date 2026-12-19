/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataOutputStream;
import java.util.BitSet;
import net.badlion.a.ays;

public class ayq {
    private final BitSet cnt = new BitSet();
    private int index = 0;

    public void b(DataOutputStream dataOutputStream) {
        ays.push("RawBoolData");
        byte[] byArray = this.cnt.toByteArray();
        StringBuilder stringBuilder = new StringBuilder();
        for (byte by2 : byArray) {
            stringBuilder.append(String.format("%02X", by2)).append(" ");
        }
        ays.log("//Writing bools: " + byArray.length + " len");
        ays.log("//Values: " + this.cnt);
        ays.hx(32);
        ays.comment("data length");
        ays.log("Int(" + byArray.length + ")");
        dataOutputStream.writeInt(byArray.length);
        ays.hx(8 - this.index % 8);
        ays.comment("raw data");
        ays.log("Bytes(" + stringBuilder.toString().trim() + ")");
        dataOutputStream.write(byArray);
        ays.pop();
    }

    public void gM(boolean bl2) {
        ays.log("Boolean(" + bl2 + ")");
        ays.hx(1);
        this.cnt.set(this.index++, bl2);
    }

    public void gN(boolean bl2) {
        boolean bl3 = bl2;
        ++this.index;
        for (int i2 = 0; i2 < this.index - 1; ++i2) {
            boolean bl4 = this.cnt.get(i2);
            this.cnt.set(i2, bl3);
            bl3 = bl4;
        }
    }
}

