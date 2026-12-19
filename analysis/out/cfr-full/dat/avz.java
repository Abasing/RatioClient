/*
 * Decompiled with CFR 0.152.
 */
public class avz
extends avs {
    public avz(int n2, int n3, int n4) {
        super(n2, n3, n4, 18, 18, "");
    }

    @Override
    public void a(ave ave2, int n2, int n3) {
        if (this.m) {
            boolean bl2;
            ave2.P().a(avs.earthIcon);
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            boolean bl3 = bl2 = n2 >= this.h && n3 >= this.i && n2 < this.h + this.f && n3 < this.i + this.g;
            if (this.parentGui != null) {
                bl2 &= !this.parentGui.isButtonOccludedByOtherGui(n2, n3);
            }
            if (bl2) {
                bfl.c(0.7f, 0.7f, 0.7f, 1.0f);
            }
            avp.a(this.h, this.i, 0.0f, 0.0f, this.f, this.g, this.f, this.g);
        }
    }
}

