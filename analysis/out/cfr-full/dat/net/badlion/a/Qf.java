/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.PY;
import net.badlion.a.Qa;
import net.badlion.a.Vt;
import net.badlion.a.db;
import net.badlion.clientcommon.util.co;

public class Qf
extends PY {
    private String text;
    private co<String> ajl;
    private int color;
    private boolean shadow;

    public Qf(String string, Qa qa2) {
        this(string, qa2, false);
    }

    public Qf(String string, Qa qa2, boolean bl2) {
        this(string, 0xFFFFFF, qa2, bl2);
    }

    public Qf(String string, int n2, Qa qa2) {
        this(string, n2, qa2, false);
    }

    public Qf(String string, int n2, Qa qa2, boolean bl2) {
        super(qa2, 0, 0);
        this.text = string;
        this.color = n2;
        this.shadow = bl2;
    }

    public Qf(Qa qa2, co<String> co2, int n2, boolean bl2) {
        super(qa2, 0, 0);
        this.text = "";
        this.ajl = co2;
        this.color = n2;
        this.shadow = bl2;
    }

    public void render(int n2, int n3) {
        Vt vt2 = db.minecraft.UO();
        this.setWidth(vt2.cq(this.getText()));
        this.setHeight(vt2.abU());
        Qa qa2 = this.Tu();
        int n4 = qa2.aL(this.getWidth(), n2);
        int n5 = qa2.aM(this.getHeight(), n3);
        vt2.c(this.getText(), n4, n5, this.getColor(), this.shadow);
    }

    public void tick() {
        if (this.ajl != null) {
            this.text = this.ajl.get();
        }
    }

    public String getText() {
        return this.text;
    }

    public void setText(String string) {
        this.text = string;
    }

    public int getColor() {
        return this.color;
    }

    public void setColor(int n2) {
        this.color = n2;
    }
}

