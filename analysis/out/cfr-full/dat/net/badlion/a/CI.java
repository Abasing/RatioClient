/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aPo;
import net.badlion.a.azQ;
import net.badlion.a.fH;
import net.badlion.a.fI;
import net.badlion.client.Wrapper;

public class ci {
    public static void b(ek ek2) {
        fH fH2 = new fH(new aPo(ek2));
        Wrapper.getInstance().getHypixelApiLoader().a(fH2);
        Wrapper.getInstance().getActiveModProfile().passEvent(fH2);
        ek2.closeRunnable = azQ.f(runnable -> ave.A().a(() -> {
            fI fI2 = new fI();
            Wrapper.getInstance().getHypixelApiLoader().a(fI2);
            Wrapper.getInstance().getActiveModProfile().passEvent(fI2);
            runnable.run();
            ave.reclaimMemory();
        }));
    }
}

