/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  nu
 */
import net.badlion.a.ml;

public class axr
extends axu
implements nu {
    private String a = "";
    private String f = "";
    private int g;
    private boolean h;

    public void a(String string) {
        this.b(string);
    }

    public void b(String string) {
        this.a = string;
        this.c("Working...");
    }

    public void c(String string) {
        this.f = string;
        this.a(0);
    }

    public void a(int n2) {
        this.g = n2;
    }

    public void a() {
        this.h = true;
    }

    @Override
    public void a(int n2, int n3, float f2) {
        if (this.h) {
            if (!this.j.al()) {
                this.j.a((axu)null);
            }
        } else {
            ave.A().getLoadingScreenManager().a(this, this.a, ml.GAME_INIT);
            super.a(n2, n3, f2);
        }
    }
}

