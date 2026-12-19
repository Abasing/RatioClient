/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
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
import net.badlion.a.amh;
import net.badlion.a.amr;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;

public class aju
implements ajg {
    @Override
    public void k(String[] stringArray) {
        Optional<amh> optional;
        Object object;
        if (stringArray.length == 1) {
            Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to select the route: Please specify the name of the route to select, try doing {2}/route show{1} or {2}/route list{1} if you are unsure!", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
            db.minecraft.UP().f(xl2);
            return;
        }
        Optional<alH> optional2 = ais.biq.aMF();
        if (!optional2.isPresent() || !optional2.get().aLS()) {
            Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to select the route: Current room id is unknown", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl3);
            return;
        }
        UP uP2 = db.minecraft.UP();
        String string = stringArray[1];
        if (string.contains(":")) {
            object = amr.hN(string);
            optional = ais.biq.ah((List<amr>)object);
        } else {
            object = uP2.getName() + "-" + stringArray[1];
            optional = ais.biq.hH(string).map(amb::aMf);
            if (!optional.isPresent()) {
                optional = ais.biq.hH((String)object).map(amb::aMf);
            }
        }
        if (!optional.isPresent()) {
            object = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to select the route: No route exists under that name in this room, try doing {2}/route show{1} or {2}/route list{1} to see all the routes!", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
            db.minecraft.UP().f((Xl)object);
            return;
        }
        ais.biq.f(optional.get());
        object = ab.mr(LC.b("{0}[BLC] {1}\u2714 Successfully selected the route ", new Object[]{WY.AQUA, WY.GREEN}));
        ((Xl)object).s(aje.a(optional.get().aMW(), optional2.get().aLM(), WY.GRAY));
        db.minecraft.UP().f((Xl)object);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return ais.biq.fv(true).map(amb::aMm);
        }
        return Stream.empty();
    }
}

