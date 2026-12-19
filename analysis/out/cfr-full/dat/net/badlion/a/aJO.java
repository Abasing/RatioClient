/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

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
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;

public class ajo
implements ajg {
    @Override
    public void k(String[] stringArray) {
        Optional<alH> optional = ais.biq.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Current room id is unknown", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl2);
            return;
        }
        Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Routes in current room:", new Object[]{WY.AQUA, WY.GREEN}));
        ais.biq.fv(true).forEach(amb2 -> {
            xl3.s(ab.mr(LC.b("\n{0} - ", new Object[]{WY.GRAY})));
            boolean bl2 = ais.biq.aMy().anyMatch(amb3 -> amb3 == amb2);
            boolean bl3 = false;
            if (!bl2) {
                xl3.s(ab.a("[B]", WY.YELLOW).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Builtin!", new Object[0]))));
                bl3 = true;
            }
            if (amb2.aMo().hidden) {
                xl3.s(ab.a("[H]", WY.YELLOW).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Hidden!", new Object[0]))));
                bl3 = true;
            }
            if (bl3) {
                xl3.s(ab.mr(LC.b(" ", new Object[]{WY.GRAY})));
            }
            xl3.s(aje.a(amb2, ((alH)optional.get()).aLL(), WY.GREEN));
            xl3.s(ab.mr(LC.b(" ", new Object[]{WY.GRAY})));
            xl3.s(ab.a(LC.b("[SELECT]", new Object[0]), WY.YELLOW).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to select this route!", new Object[0]))).b(UV.a.RUN_COMMAND, "/route select " + amb2.aMm()));
        });
        db.minecraft.UP().f(xl3);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        return Stream.empty();
    }
}

