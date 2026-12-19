/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  alz
 *  amo
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class bgx
extends bgu {
    private final amo<?> a;
    private final String c;
    private final List<amo<?>> d;

    private bgx(amo<?> amo2, String string, List<amo<?>> list) {
        this.a = amo2;
        this.c = string;
        this.d = list;
    }

    @Override
    protected bov a(alz alz2) {
        String string;
        Map<amo, Comparable> map = ((ama.a)alz2).getRawProperties();
        amo<?> amo2 = null;
        if (this.a == null) {
            string = alz2.c().getLocationAsString();
        } else {
            string = this.a.a(map.get(this.a));
            amo2 = this.a;
        }
        if (this.c != null) {
            string = string + this.c;
        }
        return new bov(string, this.getPropertyString(map, this.d, amo2));
    }

    public static class a {
        private amo<?> a;
        private String b;
        private final List<amo<?>> c = Lists.newArrayList();

        public a a(amo<?> amo2) {
            this.a = amo2;
            return this;
        }

        public a a(String string) {
            this.b = string;
            return this;
        }

        public a a(amo<?> ... amoArray) {
            Collections.addAll(this.c, amoArray);
            return this;
        }

        public bgx a() {
            return new bgx(this.a, this.b, this.c);
        }
    }
}

