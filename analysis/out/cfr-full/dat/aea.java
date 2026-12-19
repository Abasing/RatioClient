/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adq
 *  ady
 *  cj
 *  cj$a
 */
import net.badlion.a.aQG;

public class aea {
    private static final a a = new a(){

        @Override
        public int a(ady ady2, cj cj2) {
            return ady2.b(cj2);
        }
    };
    private static final a b = new a(){

        @Override
        public int a(ady ady2, cj cj2) {
            return ady2.c(cj2);
        }
    };
    private static final a c = new a(){

        @Override
        public int a(ady ady2, cj cj2) {
            return ady2.ar;
        }
    };

    private static int a(adq adq2, cj cj2, a a2) {
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        cj.a a3 = aQG.av(0, 0, 0);
        int n5 = cj2.n();
        int n6 = cj2.o();
        int n7 = cj2.p();
        int n8 = n5 + 1;
        for (int i2 = n5 - 1; i2 <= n8; ++i2) {
            int n9 = n7 + 1;
            for (int i3 = n7 - 1; i3 <= n9; ++i3) {
                a3.c(i2, n6, i3);
                int n10 = a2.a(adq2.b((cj)a3), (cj)a3);
                n2 += (n10 & 0xFF0000) >> 16;
                n3 += (n10 & 0xFF00) >> 8;
                n4 += n10 & 0xFF;
            }
        }
        return (n2 / 9 & 0xFF) << 16 | (n3 / 9 & 0xFF) << 8 | n4 / 9 & 0xFF;
    }

    public static int a(adq adq2, cj cj2) {
        return aea.a(adq2, cj2, a);
    }

    public static int b(adq adq2, cj cj2) {
        return aea.a(adq2, cj2, b);
    }

    public static int c(adq adq2, cj cj2) {
        return aea.a(adq2, cj2, c);
    }

    static interface a {
        public int a(ady var1, cj var2);
    }
}

