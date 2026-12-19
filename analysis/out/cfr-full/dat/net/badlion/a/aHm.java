/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.common.collect.Iterables
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Iterables;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.ahD;
import net.badlion.a.ahE;
import net.badlion.a.ahH;
import net.badlion.a.ahL;
import net.badlion.a.ahM;
import net.badlion.a.ahg;
import net.badlion.a.ahn;
import net.badlion.a.aim;

public final class ahm
implements ahg {
    private final int bfi;
    private final int index;
    private final Map<String, aim<Object>> bfp;
    private final Map<String, aim<Object>> bfq = new HashMap<String, aim<Object>>();
    private boolean bfh;

    private static String a(ahL ahL2) {
        assert (ahL2 != null);
        ahM ahM2 = ahL2.aBu();
        return (ahM2 != null ? ahM2.getId() + ":" : "") + ahL2.getId();
    }

    public static a d(ahE ahE2, ahD ahD2) {
        return new a(ahE2.aAW().getPaths().indexOf(ahE2), Iterables.indexOf(ahE2.aAX(), (Predicate)Predicates.equalTo((Object)ahD2)), null);
    }

    ahm(int n2, int n3, Map<String, aim<Object>> map) {
        this.bfi = n2;
        this.index = n3;
        this.bfp = map;
    }

    @Override
    public void a(ahH ahH2) {
        Preconditions.checkState((!this.bfh ? 1 : 0) != 0, (Object)"Already applied!");
        ahE ahE2 = ahH2.getPaths().get(this.bfi);
        ahD ahD2 = (ahD)Iterables.get(ahE2.aAX(), (int)this.index);
        for (Map.Entry<String, aim<Object>> entry : this.bfp.entrySet()) {
            ahL ahL2 = ahH2.gl(entry.getKey());
            if (ahL2 == null) {
                throw new IllegalStateException("Property " + entry.getKey() + " unknown.");
            }
            aim<Object> aim2 = entry.getValue();
            this.bfq.put(entry.getKey(), ahD2.d(ahL2));
            if (aim2.isPresent()) {
                ahD2.b(ahL2, aim2.get());
                continue;
            }
            ahD2.e(ahL2);
        }
        this.bfh = true;
    }

    @Override
    public void b(ahH ahH2) {
        Preconditions.checkState((boolean)this.bfh, (Object)"Not yet applied!");
        ahE ahE2 = ahH2.getPaths().get(this.bfi);
        ahD ahD2 = (ahD)Iterables.get(ahE2.aAX(), (int)this.index);
        for (Map.Entry<String, aim<Object>> entry : this.bfq.entrySet()) {
            ahL ahL2 = ahH2.gl(entry.getKey());
            if (ahL2 == null) {
                throw new IllegalStateException("Property " + entry.getKey() + " unknown.");
            }
            aim<Object> aim2 = entry.getValue();
            this.bfp.put(entry.getKey(), ahD2.d(ahL2));
            if (aim2.isPresent()) {
                ahD2.b(ahL2, aim2.get());
                continue;
            }
            ahD2.e(ahL2);
        }
        this.bfh = false;
    }

    public static class a {
        private final int bfi;
        private final int bfr;
        private final Map<String, aim<Object>> bfs = new HashMap<String, aim<Object>>();

        private a(int n2, int n3) {
            this.bfi = n2;
            this.bfr = n3;
        }

        public <T> a a(ahL<T> ahL2, T t2) {
            this.bfs.put(ahm.a(ahL2), aim.F(t2));
            return this;
        }

        public a c(ahL ahL2) {
            this.bfs.put(ahm.a(ahL2), aim.aCm());
            return this;
        }

        public ahm aAU() {
            return new ahm(this.bfi, this.bfr, this.bfs);
        }

        /* synthetic */ a(int n2, int n3, ahn ahn2) {
            this(n2, n3);
        }
    }
}

