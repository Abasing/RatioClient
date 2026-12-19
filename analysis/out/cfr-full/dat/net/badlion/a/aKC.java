/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.ajZ;
import net.badlion.a.aka;
import net.badlion.a.ake;
import org.jetbrains.annotations.NotNull;

public class akc {
    public static final List<ajZ> biL = new ArrayList<ajZ>();

    public static Xl c(Xl xl2, int n2) {
        return akc.a(xl2, n2, biL);
    }

    public static Xl a(Xl xl2, int n2, List<ajZ> list) {
        AtomicReference<Xl> atomicReference = new AtomicReference<Xl>(xl2);
        String string = xl2.ajq();
        String string2 = xl2.ajo();
        list.stream().filter(akc.fs(n2)).filter(akc::b).filter(ajZ2 -> akc.a(ajZ2, string2, string)).forEach(ajZ2 -> {
            BiFunction<aka, Matcher, Xl> biFunction = ajZ2.aHN();
            aka aka2 = new aka();
            aka2.qE = (Xl)atomicReference.get();
            aka2.bqz = ajZ2.aHR();
            if (biFunction != null) {
                atomicReference.set(biFunction.apply(aka2, ajZ2.aHP()));
            } else {
                ajZ2.aHO().accept(aka2, ajZ2.aHP());
            }
        });
        return atomicReference.get();
    }

    @NotNull
    private static Predicate<ajZ> fs(int n2) {
        return ajZ2 -> ajZ2.getType() == n2;
    }

    private static boolean a(ajZ ajZ2, String string, String string2) {
        Object object;
        Object object2;
        if (ajZ2.aHS()) {
            return true;
        }
        boolean bl2 = false;
        String string3 = string;
        if (ajZ2.aHM()) {
            string3 = string2;
        }
        if (ajZ2.aHQ()) {
            string3 = WY.getTextWithoutFormattingCodes(string3);
        }
        if (ajZ2.aHT()) {
            string3 = string3.trim();
        }
        ajZ2.hp(string3);
        String string4 = ajZ2.getString();
        List<String> list = ajZ2.aHJ();
        boolean bl3 = string4 != null || list != null;
        ake ake2 = ajZ2.aHK();
        if (string4 != null) {
            bl2 = akc.a(ake2, string4, string3);
        } else if (list != null) {
            object2 = list.iterator();
            while (object2.hasNext() && !(bl2 = akc.a(ake2, (String)(object = (String)object2.next()), string3))) {
            }
        }
        object2 = ajZ2.getPattern();
        if (object2 != null) {
            object = ((Pattern)object2).matcher(string3);
            ajZ2.a((Matcher)object);
            bl2 = bl3 ? bl2 && ((Matcher)object).matches() : ((Matcher)object).matches();
        }
        return bl2;
    }

    private static boolean a(ake ake2, String string, String string2) {
        boolean bl2 = false;
        switch (ake2) {
            case EQUALS: {
                bl2 = string.equals(string2);
                break;
            }
            case EQUALS_IGNORE_CASE: {
                bl2 = string.equalsIgnoreCase(string2);
                break;
            }
            case STARTS_WITH: {
                bl2 = string2.startsWith(string);
                break;
            }
            case ENDS_WITH: {
                bl2 = string2.endsWith(string);
                break;
            }
            case CONTAINS: {
                bl2 = string2.contains(string);
            }
        }
        return bl2;
    }

    private static boolean b(ajZ ajZ2) {
        return ajZ2.aHL().stream().allMatch(Supplier::get);
    }
}

