/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.InputStream;
import java.io.OutputStream;
import net.badlion.a.agB;
import net.badlion.a.aid;
import net.badlion.a.aiq;
import net.badlion.a.db;

public class aip {
    public static int readInt(InputStream inputStream) {
        int n2;
        int n3;
        int n4;
        int n5 = inputStream.read();
        if ((n5 | (n4 = inputStream.read()) | (n3 = inputStream.read()) | (n2 = inputStream.read())) < 0) {
            return -1;
        }
        return n5 << 24 | n4 << 16 | n3 << 8 | n2;
    }

    public static void a(OutputStream outputStream, int n2) {
        outputStream.write(n2 >>> 24 & 0xFF);
        outputStream.write(n2 >>> 16 & 0xFF);
        outputStream.write(n2 >>> 8 & 0xFF);
        outputStream.write(n2 & 0xFF);
    }

    public static boolean j(Object[] objectArray) {
        for (Object object : objectArray) {
            if (object == null) continue;
            return false;
        }
        return true;
    }

    public static long b(long l2, long l3, long l4) {
        if (l2 > l4) {
            return l4;
        }
        if (l2 < l3) {
            return l3;
        }
        return l2;
    }

    public static InputStream g(InputStream inputStream) {
        return new aiq(inputStream);
    }

    public static void a(InputStream inputStream, OutputStream outputStream) {
        int n2;
        byte[] byArray = new byte[1024];
        while ((n2 = inputStream.read(byArray)) > -1) {
            outputStream.write(byArray, 0, n2);
        }
        inputStream.close();
    }

    public static void aCt() {
        agB agB2 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
        aid aid2 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
        if (aid2 != null && agB2 != null && aid2.isRecording()) {
            int n2 = agB2.frames;
            int n3 = n2 % agB2.bdS;
            db.minecraft.UR().cw((float)n3 / (float)agB2.bdS);
        }
    }

    public static float cW(float f2) {
        agB agB2 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
        aid aid2 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
        if (aid2 != null && agB2 != null && aid2.isRecording()) {
            int n2 = agB2.frames;
            int n3 = n2 % agB2.bdS;
            return (float)n3 / (float)agB2.bdS;
        }
        return f2;
    }
}

