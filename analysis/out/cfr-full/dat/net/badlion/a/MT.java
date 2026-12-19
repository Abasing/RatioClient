/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Mu;
import net.badlion.a.Nd;
import net.badlion.a.Py;
import net.badlion.a.db;

public abstract class Mt {
    final Nd awz;
    final Py awA;
    private boolean awB = false;
    private boolean Sb = false;

    protected Mt() {
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        this.awz = db.jm.ax(n2, n3);
        this.awA = new Py();
        Mu.awC.a(this);
    }

    public boolean NY() {
        if (!Mu.awC.isEnabled() || this.da()) {
            this.awB = false;
            this.Sb = false;
            return true;
        }
        this.Sb = true;
        if (!this.awB) {
            this.bind();
            return true;
        }
        return false;
    }

    public void endSection() {
        if (this.Sb && !this.awB) {
            this.My();
        }
        if (this.Sb) {
            this.render();
        }
    }

    public void bind() {
        db.jm.a(this.awz, false);
        db.iW.z(0.0f, 0.0f, 0.0f, 0.0f);
        db.iW.clear(16640);
        db.minecraft.Va().adK();
    }

    public void My() {
        db.jm.dl(false);
    }

    public void resize(int n2, int n3) {
        this.awz.as(n2, n3);
        this.awB = false;
    }

    public void cleanUp() {
        Mu.awC.b(this);
        db.jm.c(this.awz);
    }

    public void render() {
        db.iW.adZ();
        Py py2 = Mu.awC.NZ();
        int n2 = this.awz.cd(0).getId();
        int n3 = this.awz.cd(1).getId();
        py2.render(n2, n3);
        this.awB = true;
    }

    protected abstract boolean da();
}

