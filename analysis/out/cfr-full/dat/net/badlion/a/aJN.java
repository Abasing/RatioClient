/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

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

public class ajn
implements ajg {
    @Override
    public void k(String[] stringArray) {
        if (stringArray.length == 1) {
            Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to find route: Please specify the name of the route to find!", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
            db.minecraft.UP().f(xl2);
            return;
        }
        Optional<alH> optional = ais.biq.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to find route: Current room id is unknown", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl3);
            return;
        }
        UP uP2 = db.minecraft.UP();
        String string = stringArray[1];
        String string2 = uP2.getName() + "-" + stringArray[1];
        Optional<amb> optional2 = ais.biq.hH(string);
        if (!optional2.isPresent()) {
            optional2 = ais.biq.hH(string2);
        }
        if (optional2.isPresent()) {
            amb amb2 = optional2.get();
            Xl xl4 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Route found: ", new Object[]{WY.AQUA, WY.GREEN}));
            xl4.s(aje.a(amb2, optional.get().aLM(), WY.GRAY));
            db.minecraft.UP().f(xl4);
        } else {
            Xl xl5 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to find route: No route found with that name!", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl5);
        }
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.empty();
    }
}

