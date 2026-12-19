/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.UI;
import net.badlion.a.Yc;
import net.badlion.a.db;
import net.badlion.a.fX;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fo
extends Event {
    private final Yc qA;
    private final UI qw;

    public fo(Yc yc2, UI uI2) {
        super(a.WORLD_SWITCH);
        this.qA = yc2;
        this.qw = uI2;
        if (this.lb()) {
            db.getInstance().getActiveModProfile().passEvent(new fX());
        }
    }

    public Yc kA() {
        return this.qA;
    }

    public UI kw() {
        return this.qw;
    }

    public boolean lb() {
        return Objects.equals(this.qw, db.minecraft.UP());
    }
}

