/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import net.badlion.a.asw;
import net.badlion.a.axP;
import net.badlion.a.axR;
import net.badlion.a.axS;
import net.badlion.a.axT;
import net.badlion.a.ayv;

public class ayk
extends axT {
    public ayk(String string) {
        super(string);
    }

    @Override
    public Collection<axS> bmA() {
        byte[] byArray = Base64.getDecoder().decode(this.data);
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
        byte by2 = dataInputStream.readByte();
        if (by2 != 1) {
            throw new IOException();
        }
        HashMap<String, axS> hashMap = new HashMap<String, axS>();
        int n2 = dataInputStream.readInt();
        for (int i2 = 0; i2 < n2; ++i2) {
            dataInputStream.readUTF();
            float f2 = dataInputStream.readFloat();
            float f3 = dataInputStream.readFloat();
            float f4 = dataInputStream.readFloat();
            dataInputStream.readByte();
            dataInputStream.readByte();
            dataInputStream.readByte();
            String string2 = dataInputStream.readUTF();
            String string3 = dataInputStream.readUTF();
            String string4 = string2.isEmpty() ? "Imported Waypoints" : string2;
            axS axS2 = hashMap.computeIfAbsent(string4, string -> {
                axS axS2 = new axS();
                axS2.lc((String)string);
                axP axP2 = axS2.bmx();
                asw.b b2 = null;
                for (asw.b b3 : asw.b.values()) {
                    if (!b3.matches((String)string)) continue;
                    b2 = b3;
                    break;
                }
                if (b2 != null) {
                    axP2.a(b2);
                } else {
                    axP2.b(ayv.TYPE).setValue(false);
                }
                return axS2;
            });
            axR axR2 = new axR();
            axR2.B(f2);
            axR2.C(f3);
            axR2.D(f4);
            axR2.setName(string3);
            axS2.a(axR2);
        }
        return hashMap.values();
    }
}

