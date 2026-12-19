/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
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

public class ajp
implements ajg {
    @Override
    public void k(String[] stringArray) {
        Object object;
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
        if (stringArray.length >= 2) {
            String string;
            boolean bl2 = ais.biq.aMy().anyMatch(amb2 -> amb2 == ((amh)optional2.get()).aMW());
            if (!bl2) {
                Xl xl4 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Route is default and therefore not modifiable, see {2}/route clone [name]{1} to create a modifiable copy of the route", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                db.minecraft.UP().f(xl4);
                return;
            }
            switch (string = stringArray[1]) {
                case "hidden": {
                    Object object2;
                    object = null;
                    if (stringArray.length > 2) {
                        switch (stringArray[2].toLowerCase(Locale.ROOT)) {
                            case "yes": 
                            case "enable": 
                            case "true": {
                                object = true;
                                break;
                            }
                            case "no": 
                            case "disable": 
                            case "false": {
                                object = false;
                            }
                        }
                    }
                    if (object == null) {
                        object2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route meta hidden [true|false]", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                        db.minecraft.UP().f((Xl)object2);
                        return;
                    }
                    try {
                        optional2.get().aMW().aMo().hidden = (Boolean)object;
                        ais.biq.a(optional.get().aLM(), optional2.get().aMW());
                        ais.biq.a(optional2.get().aMW(), optional.get().aLM(), optional2.get().aMW().aMm());
                        ais.biq.f(optional2.get());
                        object2 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Set route meta hidden to: {2}", new Object[]{WY.AQUA, WY.GREEN, "" + object}));
                        db.minecraft.UP().f((Xl)object2);
                        break;
                    }
                    catch (IOException iOException) {
                        Xl xl5 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to update the route: {2}", new Object[]{WY.AQUA, WY.RED, iOException.getMessage()}));
                        db.minecraft.UP().f(xl5);
                        return;
                    }
                }
                case "swaponcomplete": {
                    if (stringArray.length == 2) {
                        Xl xl6 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route meta swaponcomplete [null|<value>]", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                        db.minecraft.UP().f(xl6);
                        return;
                    }
                    object = stringArray[2];
                    object = ((String)object).equals("null") ? null : aje.gw((String)object);
                    try {
                        optional2.get().aMW().aMo().swapOnComplete = object;
                        ais.biq.a(optional.get().aLM(), optional2.get().aMW());
                        ais.biq.a(optional2.get().aMW(), optional.get().aLM(), optional2.get().aMW().aMm());
                        ais.biq.f(optional2.get());
                        Xl xl7 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Set route meta SwapOnComplete to: ", new Object[]{WY.AQUA, WY.GREEN}));
                        xl7.s(aje.a((String)object, optional.get()));
                        db.minecraft.UP().f(xl7);
                        break;
                    }
                    catch (IOException iOException) {
                        Xl xl8 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to update the route: {2}", new Object[]{WY.AQUA, WY.RED, iOException.getMessage()}));
                        db.minecraft.UP().f(xl8);
                        return;
                    }
                }
                default: {
                    Xl xl9 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Unknown meta value: {2}{3}", new Object[]{WY.AQUA, WY.RED, WY.YELLOW, string}));
                    db.minecraft.UP().f(xl9);
                    return;
                }
            }
        }
        Xl xl10 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Meta for current route: (", new Object[]{WY.AQUA, WY.GREEN}));
        xl10.s(aje.a(optional2.get().aMW(), optional.get().aLM(), WY.WHITE));
        xl10.s(ab.a(LC.b(")", new Object[0]), WY.GREEN));
        boolean bl3 = optional2.get().aMW().aMo().hidden;
        String string = LC.b("ENABLED", new Object[0]);
        String string2 = LC.b("DISABLED", new Object[0]);
        xl10.s(ab.mr(LC.b("\n{0} - {1}Hidden{0}: {2}{3} ", new Object[]{WY.GRAY, WY.YELLOW, bl3 ? WY.GREEN : WY.RED, bl3 ? string : string2})));
        xl10.s(ab.a(LC.b("[TOGGLE]", new Object[0]), WY.GRAY).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to {0}", bl3 ? LC.b("Disable", new Object[0]) : LC.b("Enable", new Object[0])))).b(UV.a.RUN_COMMAND, "/route meta hidden " + (bl3 ? "disable" : "enable")));
        object = optional2.get().aMW().aMo().swapOnComplete;
        xl10.s(ab.mr(LC.b("\n{0} - {1}SwapOnComplete{0}: ", new Object[]{WY.GRAY, WY.YELLOW})));
        xl10.s(aje.a((String)object, optional.get()));
        xl10.s(ab.mp(" "));
        xl10.s(ab.a("[EDIT]", WY.GRAY).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to modify", new Object[0]))).b(UV.a.SUGGEST_COMMAND, "/route meta swaponcomplete "));
        if (object != null) {
            xl10.s(ab.mp(" "));
            xl10.s(ab.a("[REMOVE]", WY.GRAY).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to remove", new Object[0]))).b(UV.a.RUN_COMMAND, "/route meta swaponcomplete null"));
        }
        db.minecraft.UP().f(xl10);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return Stream.of("hidden", "swaponcomplete");
        }
        if (stringArray.length == 3 && stringArray[1].equalsIgnoreCase("hidden")) {
            return Stream.of("true", "false");
        }
        if (stringArray.length == 3 && stringArray[1].equalsIgnoreCase("swaponcomplete")) {
            return Stream.of("null");
        }
        return Stream.empty();
    }
}

