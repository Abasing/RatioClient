/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.function.Supplier;
import net.badlion.a.Xl;
import net.badlion.a.Xt;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class eO
extends Event {
    private Xl qE;
    private List<Xl> qF;
    private Supplier<Xt> qG;

    public eO(Xl xl2, List<Xl> list, Supplier<Xt> supplier) {
        super(a.CHAT_RECEIVED);
        this.qE = xl2;
        this.qF = list;
        this.qG = supplier;
    }

    public Xl kE() {
        return this.qE;
    }

    public List<Xl> kF() {
        return this.qF;
    }

    public Xt kG() {
        return this.qG.get();
    }

    public void b(Xl xl2) {
        this.qE = xl2;
    }
}

