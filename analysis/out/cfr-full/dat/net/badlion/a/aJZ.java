/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.Xl;
import net.badlion.a.aka;
import net.badlion.a.akb;
import net.badlion.a.ake;
import org.jetbrains.annotations.Nullable;

public class ajZ {
    private final String string;
    private final ake bqq;
    private final Pattern pattern;
    private final List<Supplier<Boolean>> bqr;
    private final boolean bqs;
    private final boolean bqt;
    private final BiFunction<aka, Matcher, Xl> bqu;
    private final BiConsumer<aka, Matcher> bqv;
    private final int type;
    private final List<String> bqw;
    private final boolean bqx;
    private final boolean trim;
    private Matcher matcher;
    private String bqy;

    public ajZ(String string, List<String> list, ake ake2, Pattern pattern, List<Supplier<Boolean>> list2, boolean bl2, boolean bl3, BiFunction<aka, Matcher, Xl> biFunction, BiConsumer<aka, Matcher> biConsumer, int n2, boolean bl4, boolean bl5) {
        this.string = string;
        this.bqw = list;
        this.bqq = ake2;
        this.pattern = pattern;
        this.bqr = list2;
        this.bqs = bl2;
        this.bqt = bl3;
        this.bqu = biFunction;
        this.bqv = biConsumer;
        this.type = n2;
        this.bqx = bl4;
        this.trim = bl5;
    }

    protected String getString() {
        return this.string;
    }

    protected List<String> aHJ() {
        return this.bqw;
    }

    protected ake aHK() {
        return this.bqq;
    }

    protected Pattern getPattern() {
        return this.pattern;
    }

    protected List<Supplier<Boolean>> aHL() {
        return this.bqr;
    }

    protected boolean aHM() {
        return this.bqs;
    }

    protected BiFunction<aka, Matcher, Xl> aHN() {
        return this.bqu;
    }

    protected BiConsumer<aka, Matcher> aHO() {
        return this.bqv;
    }

    protected void a(Matcher matcher) {
        this.matcher = matcher;
    }

    @Nullable
    protected Matcher aHP() {
        return this.matcher;
    }

    protected int getType() {
        return this.type;
    }

    protected boolean aHQ() {
        return this.bqt;
    }

    protected String aHR() {
        return this.bqy;
    }

    protected void hp(String string) {
        this.bqy = string;
    }

    protected boolean aHS() {
        return this.bqx;
    }

    protected boolean aHT() {
        return this.trim;
    }

    public static class a {
        private String string;
        private ake bqq = ake.EQUALS;
        private Pattern pattern;
        private final List<Supplier<Boolean>> bqr = new ArrayList<Supplier<Boolean>>();
        private boolean bqs = false;
        private BiFunction<aka, Matcher, Xl> bqu;
        private BiConsumer<aka, Matcher> bqv;
        private int type = 0;
        private List<String> bqw;
        private boolean bqt = false;
        private boolean bqx;
        private boolean trim;

        public a a(ake ake2, String string) {
            this.bqq = ake2;
            this.string = string;
            return this;
        }

        public a hq(String string) {
            this.string = string;
            return this;
        }

        public a b(Pattern pattern) {
            this.pattern = pattern;
            return this;
        }

        @SafeVarargs
        public final a a(Supplier<Boolean> ... supplierArray) {
            this.bqr.addAll(Arrays.asList(supplierArray));
            return this;
        }

        public a aHU() {
            this.bqr.addAll(Arrays.asList(akb.bqA, akb.bqB));
            return this;
        }

        public a aHV() {
            this.bqs = true;
            return this;
        }

        public a a(BiFunction<aka, Matcher, Xl> biFunction) {
            this.bqu = biFunction;
            return this;
        }

        public a a(BiConsumer<aka, Matcher> biConsumer) {
            this.bqv = biConsumer;
            return this;
        }

        public a fr(int n2) {
            this.type = n2;
            return this;
        }

        public a ab(List<String> list) {
            this.bqw = list;
            return this;
        }

        public a a(ake ake2) {
            this.bqq = ake2;
            return this;
        }

        public a aHW() {
            this.bqt = true;
            return this;
        }

        public a aHX() {
            this.type = 2;
            return this;
        }

        public a aHY() {
            this.bqx = true;
            return this;
        }

        public a aHZ() {
            this.trim = true;
            return this;
        }

        public ajZ aIa() {
            return new ajZ(this.string, this.bqw, this.bqq, this.pattern, this.bqr, this.bqs, this.bqt, this.bqu, this.bqv, this.type, this.bqx, this.trim);
        }
    }
}

