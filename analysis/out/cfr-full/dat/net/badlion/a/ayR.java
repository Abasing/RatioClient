/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.zip.Deflater;
import net.badlion.a.ayo;
import net.badlion.a.ayq;
import net.badlion.a.ays;

public class ayr {
    private static final String[] cnF = new String[]{"Waypoint", "Unnamed group", "mc.hypixel.net", "SKYBLOCK", "Singleplayer", "Multiplayer", "Supplies", "Build Ballista", "Fuel Ballista", "Killed", "P5", "BLOOD_OPEN", "BLOOD_CLEAR", "F1_BONZO_1_KILLED", "F1_BONZO_2_KILLED", "F2_SCARF_FREED", "F2_SCARF_KILLED", "F3_BOSS_ENTERED", "F3_PROFESSOR_FREED", "F3_PROFESSOR_1_KILLED", "F3_PROFESSOR_2_KILLED", "F4_THORN_ENTERED", "F4_THORN_KILLED", "F5_LIVID_ENTERED", "F5_LIVID_KILLED", "F6_ENTRY", "F6_TERRACOTTA", "F6_GIANTS", "F6_SADAN", "F7_ENTRY", "F7_PHASE1", "F7_PHASE2", "F7_PHASE3", "F7_PHASE4", "F7_PHASE5"};
    public static String cnG = String.join((CharSequence)"", cnF);
    private String string = "";

    public void a(DataOutputStream dataOutputStream, ayq ayq2) {
        int n2;
        ays.push("RawStringData");
        ays.log("//Writing strings rawlen: " + this.string.length());
        ays.log("//Raw: " + this.string);
        Deflater deflater = new Deflater(8);
        deflater.setInput(this.string.getBytes(StandardCharsets.UTF_8));
        deflater.finish();
        byte[] byArray = new byte[1024];
        byte[] byArray2 = new byte[]{};
        do {
            n2 = deflater.deflate(byArray, 0, byArray.length, 0);
            byArray2 = Arrays.copyOf(byArray2, byArray2.length + n2);
            System.arraycopy(byArray, 0, byArray2, byArray2.length - n2, n2);
        } while (n2 >= byArray.length);
        deflater.end();
        ays.log("//Strings compressed length: " + byArray2.length);
        boolean bl2 = byArray2.length < this.string.length();
        ays.comment("whether strings stored are compressed");
        ayq2.gN(bl2);
        if (bl2) {
            ays.comment("data length");
            ays.hx(32);
            ays.log("Int(" + byArray2.length + ")");
            dataOutputStream.writeInt(byArray2.length);
            ays.comment("raw data");
            ays.hx(byArray2.length * 8);
            ays.log("Bytes");
            dataOutputStream.write(byArray2);
        } else {
            ays.comment("data length");
            ays.hx(32);
            ays.log("Int(" + this.string.length() + ")");
            dataOutputStream.writeInt(this.string.length());
            ays.comment("raw data");
            ays.hx(this.string.length() * 8);
            ays.log("Bytes");
            dataOutputStream.write(this.string.getBytes(StandardCharsets.UTF_8));
        }
        ays.pop();
    }

    public void a(String string, ayo ayo2) {
        int n2 = cnG.indexOf(string);
        ays.comment("whether string is in specialStrings");
        ayo2.gL(n2 != -1);
        if (n2 == -1 && (n2 = this.string.indexOf(string)) == -1) {
            n2 = this.string.length();
            String string2 = string;
            for (int i2 = 1; i2 < string.length(); ++i2) {
                String string3 = string.substring(0, string.length() - i2);
                if (!this.string.endsWith(string3)) continue;
                string2 = string.substring(string.length() - i2);
                n2 = this.string.length() - string3.length();
                System.out.println(this.string);
                System.out.println(string3 + " | " + i2 + " | " + string + " " + string2);
                break;
            }
            this.string = this.string + string2;
        }
        int n3 = string.length();
        ays.comment("String start index");
        ayo2.ar(n2);
        ays.comment("String length");
        ayo2.ar(n3);
    }
}

