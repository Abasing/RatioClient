/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import java.util.Optional;
import java.util.stream.Stream;
import net.badlion.a.LC;
import net.badlion.a.UV;
import net.badlion.a.UW;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.ais;
import net.badlion.a.aje;
import net.badlion.a.ajg;
import net.badlion.a.alH;
import net.badlion.a.amh;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;

public class ajs
implements ajg {
    @Override
    public void k(String[] stringArray) {
        Optional<alH> optional = ais.biq.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Current room id is unknown", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl2);
            return;
        }
        Optional<amh> optional2 = ais.biq.aMJ();
        if (!optional2.isPresent()) {
            Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: No route currently active", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
            db.minecraft.UP().f(xl3);
            return;
        }
        if (stringArray.length == 2) {
            switch (stringArray[1].toLowerCase(Locale.ROOT)) {
                case "prev": {
                    if (optional2.get().getIndex() == 0) {
                        Xl xl4 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to go to prev section: Selected section is already first", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                        db.minecraft.UP().f(xl4);
                        break;
                    }
                    int n2 = optional2.get().getIndex();
                    amh amh2 = optional2.get().aMW().aMh().get(n2 - 1);
                    ais.biq.f(amh2);
                    optional2 = ais.biq.aMJ();
                    Xl xl5 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Successfully swapped to prev section", new Object[]{WY.AQUA, WY.GREEN}));
                    db.minecraft.UP().f(xl5);
                    break;
                }
                case "next": {
                    if (optional2.get().getIndex() == optional2.get().aMW().aMh().size() - 1) {
                        Xl xl6 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to go to next section: Selected section is already last", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                        db.minecraft.UP().f(xl6);
                        break;
                    }
                    int n3 = optional2.get().getIndex();
                    amh amh3 = optional2.get().aMW().aMh().get(n3 + 1);
                    ais.biq.f(amh3);
                    optional2 = ais.biq.aMJ();
                    Xl xl7 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Successfully swapped to next section", new Object[]{WY.AQUA, WY.GREEN}));
                    db.minecraft.UP().f(xl7);
                    break;
                }
                default: {
                    try {
                        int n4 = Integer.parseInt(stringArray[1]);
                        if (n4 >= optional2.get().aMW().aMh().size()) {
                            Xl xl8 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to go to section: Selected section index is too large", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                            db.minecraft.UP().f(xl8);
                            break;
                        }
                        if (n4 < 0) {
                            Xl xl9 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to go to section: Selected section index is too small", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                            db.minecraft.UP().f(xl9);
                            break;
                        }
                        amh amh4 = optional2.get().aMW().aMh().get(n4 + 1);
                        ais.biq.f(amh4);
                        optional2 = ais.biq.aMJ();
                        Xl xl10 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Successfully swapped to the section", new Object[]{WY.AQUA, WY.GREEN}));
                        db.minecraft.UP().f(xl10);
                        break;
                    }
                    catch (NumberFormatException numberFormatException) {
                        Xl xl11 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to go to section: Invalid number", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                        db.minecraft.UP().f(xl11);
                    }
                }
            }
        }
        Object object = ab.mr(LC.b("{0}[BLC] {1}\u2714 Current route section: ", new Object[]{WY.AQUA, WY.GREEN}));
        ((Xl)object).s(aje.a(optional2.get().aMW(), optional.get().aLM(), WY.GRAY));
        ((Xl)object).s(ab.mr((Object)((Object)WY.GRAY) + ":" + optional2.get().getIndex() + " "));
        ((Xl)object).s(ab.a(LC.b("[PREV]", new Object[0]), WY.GREEN).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to go to prev section!", new Object[0]))).b(UV.a.RUN_COMMAND, "/route section prev"));
        ((Xl)object).s(ab.mp(" "));
        ((Xl)object).s(ab.a(LC.b("[NEXT]", new Object[0]), WY.GREEN).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to go to next section!", new Object[0]))).b(UV.a.RUN_COMMAND, "/route section next"));
        db.minecraft.UP().f((Xl)object);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return Stream.of("prev", "next");
        }
        return Stream.empty();
    }
}

