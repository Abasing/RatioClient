/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.stream.Stream;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.ais;
import net.badlion.a.aje;
import net.badlion.a.ajg;
import net.badlion.a.alH;
import net.badlion.a.amh;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;

public class ajl
implements ajg {
    @Override
    public void k(String[] stringArray) {
        Optional<alH> optional = ais.biq.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to deselect route: Current room id is unknown", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl2);
            return;
        }
        Optional<amh> optional2 = ais.biq.aMJ();
        if (!optional2.isPresent()) {
            Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to deselect the route: No route currently selected", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
            db.minecraft.UP().f(xl3);
            return;
        }
        ais.biq.f(null);
        Xl xl4 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Successfully deselected the route ", new Object[]{WY.AQUA, WY.GREEN}));
        xl4.s(aje.a(optional2.get().aMW(), optional.get().aLM(), WY.GRAY));
        db.minecraft.UP().f(xl4);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.of(new String[0]);
    }
}

