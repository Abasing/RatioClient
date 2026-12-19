/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  uc
 */
import net.badlion.a.ais;
import org.apache.commons.lang3.mutable.MutableInt;

public final class bfc {
    public static float a;
    public static int b;
    public static String c;
    public static boolean d;
    public static MutableInt stringRenderId;

    public static void a(uc uc2, boolean bl2) {
        if (ais.aDy() && (uc2.f_().c().equals("Wither") || uc2.f_().c().equals("Ender Dragon"))) {
            return;
        }
        a = uc2.bn() / uc2.bu();
        b = 100;
        c = uc2.f_().d();
        d = bl2;
    }

    static {
        stringRenderId = new MutableInt(-1);
    }
}

