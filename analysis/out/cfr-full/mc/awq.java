/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
import net.minecraft.realms.RealmsClickableScrolledSelectionList;
import net.minecraft.realms.Tezzelator;
import org.lwjgl.input.Mouse;

public class awq
extends awi {
    private final RealmsClickableScrolledSelectionList u;

    public awq(RealmsClickableScrolledSelectionList realmsClickableScrolledSelectionList, int n2, int n3, int n4, int n5, int n6) {
        super(ave.A(), n2, n3, n4, n5, n6);
        this.u = realmsClickableScrolledSelectionList;
    }

    @Override
    protected int b() {
        return this.u.getItemCount();
    }

    @Override
    protected void a(int n2, boolean bl2, int n3, int n4) {
        this.u.selectItem(n2, bl2, n3, n4);
    }

    @Override
    protected boolean a(int n2) {
        return this.u.isSelectedItem(n2);
    }

    @Override
    protected void a() {
        this.u.renderBackground();
    }

    @Override
    protected void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.u.renderItem(n2, n3, n4, n5, n6, n7);
    }

    public int e() {
        return this.b;
    }

    public int f() {
        return this.j;
    }

    public int g() {
        return this.i;
    }

    @Override
    protected int k() {
        return this.u.getMaxPosition();
    }

    @Override
    protected int d() {
        return this.u.getScrollbarPosition();
    }

    @Override
    public void p() {
        super.p();
        if (this.m > 0.0f && Mouse.getEventButtonState()) {
            this.u.customMouseEvent(this.d, this.e, this.t, this.n, this.h);
        }
    }

    public void a(int n2, int n3, int n4, Tezzelator tezzelator) {
        this.u.renderSelected(n2, n3, n4, tezzelator);
    }

    @Override
    protected void b(int n2, int n3, int n4, int n5) {
        cfr_renamed_1 = this.b();
        for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1; ++cfr_renamed_1) {
            cfr_renamed_1 = n3 + cfr_renamed_1 * this.h + this.t;
            cfr_renamed_1 = this.h - 4;
            if (cfr_renamed_1 > this.e || cfr_renamed_1 + cfr_renamed_1 < this.d) {
                this.a(cfr_renamed_1, n2, cfr_renamed_1);
            }
            if (this.r && this.a(cfr_renamed_1)) {
                this.a(this.b, cfr_renamed_1, cfr_renamed_1, Tezzelator.instance);
            }
            this.a(cfr_renamed_1, n2, cfr_renamed_1, cfr_renamed_1, n4, n5);
        }
    }
}

