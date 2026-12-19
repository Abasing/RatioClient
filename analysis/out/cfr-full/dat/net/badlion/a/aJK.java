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
import net.badlion.a.amh;
import net.badlion.a.amq;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;

public class ajk
implements ajg {
    @Override
    public void k(String[] stringArray) {
        if (stringArray.length == 1) {
            Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to delete the route: Please specify the name of the route to delete, try doing {2}/route show{1} or {2}/route list{1} if you are unsure!", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
            db.minecraft.UP().f(xl2);
            return;
        }
        Optional<alH> optional = ais.biq.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to delete the route: Current room id is unknown", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl3);
            return;
        }
        UP uP2 = db.minecraft.UP();
        String string = stringArray[1];
        String string2 = uP2.getName() + "-" + stringArray[1];
        String string3 = optional.get().aLM();
        Optional<amb> optional2 = ais.biq.aMy().filter(amb2 -> amb2.aMm().equals(string) || amb2.aMm().equals(string2)).findFirst();
        optional2.ifPresent(amb2 -> ais.biq.aMy().forEach(amb3 -> {
            if (amb3.aMo().aNb() != null && amb3.aMo().aNb().stream().anyMatch(amr2 -> amr2.a(ais.biq).map(amh::aMW).orElse(null) == amb2)) {
                Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}! WARNING: Route ", new Object[]{WY.AQUA, WY.YELLOW}));
                xl2.s(aje.a(amb3, string3, WY.GRAY));
                xl2.s(ab.mr(LC.b("{0} includes the deleted route in its swapOnComplete (", new Object[]{WY.YELLOW})));
                xl2.s(aje.a(amb3.aMo().swapOnComplete, (alH)optional.get()));
                xl2.s(ab.mr(LC.b("{0})", new Object[]{WY.YELLOW})));
                db.minecraft.UP().f(xl2);
            }
            for (amh amh2 : amb3.aMh()) {
                amq amq2 = amh2.aMX();
                if (amq2.aNc() == null || !amq2.aNc().stream().anyMatch(amr2 -> amr2.a(ais.biq).map(amh::aMW).orElse(null) == amb2)) continue;
                Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}! WARNING: Route ", new Object[]{WY.AQUA, WY.YELLOW}));
                xl3.s(aje.a(amb3, string3, WY.GRAY));
                xl3.s(ab.mr(LC.b("{0} section {1} includes the deleted route in its swapOnLocked (", new Object[]{WY.YELLOW, amh2.getIndex() + 1})));
                xl3.s(ab.mr(LC.b("{0})", new Object[]{WY.YELLOW})));
                db.minecraft.UP().f(xl3);
            }
        }));
        try {
            boolean bl2 = ais.biq.I(string3, string);
            if (!bl2) {
                bl2 = ais.biq.I(string3, string2);
            }
            if (!bl2) {
                Xl xl4 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to delete the route: No route exists under that name in this room, try doing {2}/route show{1} or {2}/route list{1} to see all the routes!", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                db.minecraft.UP().f(xl4);
                return;
            }
            ais.biq.aME();
            Xl xl5 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Successfully deleted the route {2}{3}{1} in the room {2}{4}", new Object[]{WY.AQUA, WY.GREEN, WY.YELLOW, string, string3}));
            db.minecraft.UP().f(xl5);
        }
        catch (IOException iOException) {
            Xl xl6 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to delete the route: {2}", new Object[]{WY.AQUA, WY.RED, iOException.getMessage()}));
            db.minecraft.UP().f(xl6);
        }
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return ais.biq.fv(true).map(amb::aMm);
        }
        return Stream.empty();
    }
}

