/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Map;

public class ani {
    private static final Map<File, anh> a = Maps.newHashMap();

    public static synchronized anh a(File file, int n2, int n3) {
        File file2 = new File(file, "region");
        cfr_renamed_1 = new File(file2, "r." + (n2 >> 5) + "." + (n3 >> 5) + ".mca");
        anh cfr_renamed_0 = a.get(cfr_renamed_1);
        if (cfr_renamed_0 != null) {
            return cfr_renamed_0;
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (a.size() >= 256) {
            ani.a();
        }
        anh cfr_renamed_2 = new anh(cfr_renamed_1);
        a.put(cfr_renamed_1, cfr_renamed_2);
        return cfr_renamed_2;
    }

    public static synchronized void a() {
        for (anh anh2 : a.values()) {
            try {
                if (anh2 == null) continue;
                anh2.c();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
        a.clear();
    }

    public static DataInputStream c(File file, int n2, int n3) {
        anh anh2 = ani.a(file, n2, n3);
        return anh2.a(n2 & 0x1F, n3 & 0x1F);
    }

    public static DataOutputStream d(File file, int n2, int n3) {
        anh anh2 = ani.a(file, n2, n3);
        return anh2.b(n2 & 0x1F, n3 & 0x1F);
    }
}

