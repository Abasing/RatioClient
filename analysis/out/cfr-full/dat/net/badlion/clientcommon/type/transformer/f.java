/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.objectweb.asm.MethodVisitor
 *  org.objectweb.asm.signature.SignatureReader
 *  org.objectweb.asm.signature.SignatureVisitor
 */
package net.badlion.clientcommon.type.transformer;

import java.util.ArrayList;
import java.util.List;
import net.badlion.clientcommon.type.transformer.e;
import net.badlion.clientcommon.type.transformer.g;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.signature.SignatureReader;
import org.objectweb.asm.signature.SignatureVisitor;

public class f {
    public static a lT(String string) {
        ArrayList<b> arrayList = new ArrayList<b>();
        String[] stringArray = new String[1];
        SignatureReader signatureReader = new SignatureReader(string);
        signatureReader.accept((SignatureVisitor)new g(327680, arrayList, stringArray));
        return new a(string, arrayList, stringArray[0]);
    }

    public void a(boolean bl2, byte by2, char c2, short s2, int n2, long l2, float f2, double d2, e e2, String[] stringArray) {
        f.a(this, bl2, by2, c2, s2, n2, l2, f2, d2, e2, stringArray);
    }

    public static void a(f f2, boolean bl2, byte by2, char c2, short s2, int n2, long l2, float f3, double d2, e e2, String[] stringArray) {
    }

    public static String getClassName(Class clazz) {
        return clazz.getName().replace(".", "/");
    }

    public static enum b {
        BOOLEAN('Z', 21),
        BYTE('B', 21),
        CHAR('C', 21),
        SHORT('S', 21),
        INT('I', 21),
        LONG('J', 22, 2),
        FLOAT('F', 23),
        DOUBLE('D', 24, 2),
        CLS('L', 25),
        ARRAY('[', 25);

        private char sig;
        private int loadType;
        private int stackIncrement;

        private b(char c2, int n3) {
            this(c2, n3, 1);
        }

        private b(char c2, int n3, int n4) {
            this.sig = c2;
            this.loadType = n3;
            this.stackIncrement = n4;
        }

        public static b fromDescritor(char c2) {
            for (b b2 : b.values()) {
                if (b2.sig != c2) continue;
                return b2;
            }
            return null;
        }

        public int loadFromStack(MethodVisitor methodVisitor, int n2) {
            methodVisitor.visitVarInsn(this.loadType, n2);
            return n2 + this.stackIncrement;
        }
    }

    public static class a {
        private final String cBX;
        private final List<b> cBY;
        private final String cBZ;

        public a(String string, List<b> list, String string2) {
            this.cBX = string;
            this.cBY = list;
            this.cBZ = string2;
        }

        public String bzN() {
            return this.cBX;
        }

        public List<b> bzO() {
            return this.cBY;
        }

        public String bzP() {
            return this.cBZ;
        }
    }
}

