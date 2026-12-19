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
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;

public class ajj
implements ajg {
    @Override
    public void k(String[] stringArray) {
        Optional<amh> optional = ais.biq.aMJ();
        if (!optional.isPresent()) {
            Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to clone a route: Please select a route using {2}/route select [name]{1}, eg {2}/route select Soopyboo32-normal", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
            db.minecraft.UP().f(xl2);
            return;
        }
        Optional<alH> optional2 = ais.biq.aMF();
        if (!optional2.isPresent() || !optional2.get().aLS()) {
            Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to clone route: Current room id is unknown", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl3);
            return;
        }
        if (stringArray.length == 1) {
            Xl xl4 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to clone the route: Please give the route a name, eg {2}/route clone Normal", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
            db.minecraft.UP().f(xl4);
            return;
        }
        UP uP2 = db.minecraft.UP();
        String string = uP2.getName() + "-" + stringArray[1];
        amb amb2 = new amb(optional.get().aMW());
        try {
            ais.biq.a(amb2, optional2.get().aLM(), string);
            ais.biq.f(amb2.aMh().get(optional.get().getIndex()));
        }
        catch (IOException iOException) {
            Xl xl5 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to clone the route: {2}", new Object[]{WY.AQUA, WY.RED, iOException.getMessage()}));
            db.minecraft.UP().f(xl5);
            return;
        }
        Xl xl6 = ab.mr(LC.b("{0}[BLC] {1}\u2714 The route has been cloned to ", new Object[]{WY.AQUA, WY.GREEN}));
        xl6.s(aje.a(amb2, string, WY.GRAY));
        db.minecraft.UP().f(xl6);
        ais.biq.f(amb2.aMh().get(optional.get().getIndex()));
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.empty();
    }
}

