/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.stream.Stream;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.ais;
import net.badlion.a.ajg;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;

public class aji
implements ajg {
    @Override
    public void k(String[] stringArray) {
        if (!ais.biq.aMB().aMP()) {
            Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 You are not currently recording a route!", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl2);
            return;
        }
        ais.biq.aMB().aMK();
        ais.biq.aME();
        Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2714 The route recording has been cancelled!", new Object[]{WY.AQUA, WY.YELLOW}));
        db.minecraft.UP().f(xl3);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.empty();
    }
}

