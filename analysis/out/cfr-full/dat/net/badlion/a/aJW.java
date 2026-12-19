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

public class ajw
implements ajg {
    @Override
    public void k(String[] stringArray) {
        Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}Please dont use spirit scepter as it will be detected as a superboom usage!", new Object[]{WY.AQUA, WY.YELLOW}));
        if (ais.biq.aMB().aMP()) {
            ais.biq.aMB().aMK();
            ais.biq.aME();
            ais.biq.aMB().startRecording();
            Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Reset current route recording, you are free to record the route now!", new Object[]{WY.AQUA, WY.GREEN}));
            db.minecraft.UP().f(xl3);
            db.minecraft.UP().f(xl2);
            return;
        }
        ais.biq.aMB().startRecording();
        ais.biq.aME();
        Xl xl4 = ab.mr(LC.b("{0}[BLC] {1}\u2714 You are free to record the route now!", new Object[]{WY.AQUA, WY.GREEN}));
        db.minecraft.UP().f(xl4);
        db.minecraft.UP().f(xl2);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.empty();
    }
}

