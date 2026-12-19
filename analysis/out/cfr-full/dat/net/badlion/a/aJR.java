/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import java.util.Optional;
import java.util.stream.Stream;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.ais;
import net.badlion.a.aje;
import net.badlion.a.ajg;
import net.badlion.a.alH;
import net.badlion.a.amb;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;

public class ajr
implements ajg {
    @Override
    public void k(String[] stringArray) {
        Optional<amb> optional;
        if (stringArray.length == 1) {
            Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to save the route: Please give the route a name, eg {2}/route save Normal{1} or {2}/route save Alternate{1} or {2}/route save AotvLess{1} ect", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
            db.minecraft.UP().f(xl2);
            return;
        }
        Optional<alH> optional2 = ais.biq.aMF();
        if (!optional2.isPresent() || !optional2.get().aLS()) {
            Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to save the route: Current room id is unknown", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl3);
            return;
        }
        UP uP2 = db.minecraft.UP();
        String string = uP2.getName() + "-" + stringArray[1];
        String string2 = optional2.get().aLM();
        try {
            optional = ais.biq.aMB().J(string2, string);
        }
        catch (IOException iOException) {
            Xl xl4 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to save the route: {2}", new Object[]{WY.AQUA, WY.RED, iOException.getMessage()}));
            db.minecraft.UP().f(xl4);
            return;
        }
        if (!optional.isPresent()) {
            Xl xl5 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to save the route: No route currently being recorded!", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl5);
            return;
        }
        ais.biq.aME();
        amb amb2 = optional.get();
        Xl xl6 = ab.mr(LC.b("{0}[BLC] {1}\u2714 The route has been saved to ", new Object[]{WY.AQUA, WY.GREEN}));
        xl6.s(aje.a(amb2, string2, WY.GRAY));
        db.minecraft.UP().f(xl6);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.empty();
    }
}

