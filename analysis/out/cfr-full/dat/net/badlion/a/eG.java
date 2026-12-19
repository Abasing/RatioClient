/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.List;
import net.badlion.clientcommon.util.cl;
import org.apache.commons.lang3.mutable.MutableInt;

public class eG {
    public static cl a(cl cl2, MutableInt mutableInt) {
        String string = cl2.input;
        int n2 = mutableInt.intValue() + 1;
        int n3 = string.indexOf(32, n2);
        if (n3 == -1) {
            n3 = string.length();
        }
        mutableInt.setValue(n3);
        cl2.startIndex = n2;
        cl2.endIndex = n3;
        return cl2;
    }

    public static String a(String string, MutableInt mutableInt) {
        int n2 = mutableInt.intValue() + 1;
        int n3 = string.indexOf(32, n2);
        if (n3 == -1) {
            mutableInt.setValue(string.length());
            return string.substring(n2);
        }
        mutableInt.setValue(n3);
        return string.substring(n2, n3);
    }

    public static void a(String string, List<cl> list) {
        int n2;
        int n3 = 0;
        while ((n2 = string.indexOf(32, n3)) != -1) {
            list.add(new cl(string, n3, n2));
            n3 = n2 + 1;
        }
        list.add(new cl(string, n3, string.length()));
    }
}

