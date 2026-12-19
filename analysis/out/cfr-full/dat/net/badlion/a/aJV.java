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

public class ajv
implements ajg {
    @Override
    public void k(String[] stringArray) {
        if (stringArray.length == 2) {
            this.gx(stringArray[1]);
            return;
        }
        boolean bl2 = ais.biq.aMG();
        Xl xl2 = bl2 ? ab.mr(LC.b("{0}[BLC] {1}\u2714 Showing all routes in the current room!", new Object[]{WY.AQUA, WY.YELLOW})) : ab.mr(LC.b("{0}[BLC] {1}\u2714 No longer showing all routes!", new Object[]{WY.AQUA, WY.YELLOW}));
        db.minecraft.UP().f(xl2);
    }

    private void gx(String string) {
        Optional<alH> optional = ais.biq.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to find route: Current room id is unknown", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl2);
            return;
        }
        UP uP2 = db.minecraft.UP();
        String string2 = uP2.getName() + "-" + string;
        Optional<amb> optional2 = ais.biq.hH(string);
        if (!optional2.isPresent()) {
            optional2 = ais.biq.hH(string2);
        }
        if (optional2.isPresent()) {
            amb amb2 = optional2.get();
            ais.biq.b(amb2);
            Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Route found, showing: ", new Object[]{WY.AQUA, WY.GREEN}));
            xl3.s(aje.a(amb2, optional.get().aLM(), WY.GRAY));
            db.minecraft.UP().f(xl3);
        } else {
            Xl xl4 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to find route: No route found with that name!", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl4);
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

