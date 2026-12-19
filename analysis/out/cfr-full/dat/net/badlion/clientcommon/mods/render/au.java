/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.Yv;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.av;
import net.badlion.clientcommon.mods.render.bF;

public class au
extends bF {
    private transient auh aUF = new auh(this);
    private int cbo = 0;
    private String cbp = "Example";

    public au() {
        super("Custom Text Ex.", "Example mod for testing custom text", false, new Yv[0]);
        this.a(gb.GRAPHICS);
        this.h(new b(l.TOP_LEFT, 0.0f, 0.0f, 120.0f, 30.0f, 1920, 1080));
    }

    @Override
    public void init() {
        this.customModText.b(this);
        auf.registerCallback(this, auf.EXAMPLE, new av(this));
        super.init();
        this.customModText.bhM().a(auf.EXAMPLE, this.graphicModeSettings.ji().bBe());
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fq && this.isEnabled()) {
            ++this.cbo;
            if (this.cbo > 69) {
                this.cbo = 0;
            }
            this.cbp = "Example".substring(this.cbo / 10);
        } else if (event instanceof fC) {
            this.customModText.bhQ();
            this.eF(((fC)event).lw());
        }
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        this.customModText.bhR();
        boolean bl3 = !db.jn.Mm() || bl2;
        this.c(this.customModText.bhT(), this.customModText.bhS(), bl3);
        this.customModText.a(this.aUF, bl2);
        this.fe(bl3);
    }

    @Override
    public int ayg() {
        return this.customModText.bhT();
    }

    @Override
    public int ayf() {
        return this.customModText.bhS();
    }

    static /* synthetic */ String a(au au2) {
        return au2.cbp;
    }
}

