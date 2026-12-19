/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.realms.Tezzelator;

public class RealmsClickableScrolledSelectionList {
    private final awq proxy;

    public RealmsClickableScrolledSelectionList(int n2, int n3, int n4, int n5, int n6) {
        this.proxy = new awq(this, n2, n3, n4, n5, n6);
    }

    public void render(int n2, int n3, float f2) {
        this.proxy.a(n2, n3, f2);
    }

    public int width() {
        return this.proxy.e();
    }

    public int ym() {
        return this.proxy.f();
    }

    public int xm() {
        return this.proxy.g();
    }

    protected void renderItem(int n2, int n3, int n4, int n5, Tezzelator tezzelator, int n6, int n7) {
    }

    public void renderItem(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.renderItem(n2, n3, n4, n5, Tezzelator.instance, n6, n7);
    }

    public int getItemCount() {
        return 0;
    }

    public void selectItem(int n2, boolean bl2, int n3, int n4) {
    }

    public boolean isSelectedItem(int n2) {
        return false;
    }

    public void renderBackground() {
    }

    public int getMaxPosition() {
        return 0;
    }

    public int getScrollbarPosition() {
        return this.proxy.e() / 2 + 124;
    }

    public void mouseEvent() {
        this.proxy.p();
    }

    public void customMouseEvent(int n2, int n3, int n4, float f2, int n5) {
    }

    public void scroll(int n2) {
        this.proxy.h(n2);
    }

    public int getScroll() {
        return this.proxy.n();
    }

    protected void renderList(int n2, int n3, int n4, int n5) {
    }

    public void itemClicked(int n2, int n3, int n4, int n5, int n6) {
    }

    public void renderSelected(int n2, int n3, int n4, Tezzelator tezzelator) {
    }

    public void setLeftPos(int n2) {
        this.proxy.i(n2);
    }
}

