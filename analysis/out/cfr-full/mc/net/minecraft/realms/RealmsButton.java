/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

public class RealmsButton {
    protected static final jy WIDGETS_LOCATION = new jy("textures/gui/widgets.png");
    private awp proxy;

    public RealmsButton(int n2, int n3, int n4, String string) {
        this.proxy = new awp(this, n2, n3, n4, string);
    }

    public RealmsButton(int n2, int n3, int n4, int n5, int n6, String string) {
        this.proxy = new awp(this, n2, n3, n4, string, n5, n6);
    }

    public avs getProxy() {
        return this.proxy;
    }

    public int id() {
        return this.proxy.c();
    }

    public boolean active() {
        return this.proxy.d();
    }

    public void active(boolean bl2) {
        this.proxy.b(bl2);
    }

    public void msg(String string) {
        this.proxy.a(string);
    }

    public int getWidth() {
        return this.proxy.b();
    }

    public int getHeight() {
        return this.proxy.g();
    }

    public int y() {
        return this.proxy.e();
    }

    public void render(int n2, int n3) {
        this.proxy.a(ave.A(), n2, n3);
    }

    public void clicked(int n2, int n3) {
    }

    public void released(int n2, int n3) {
    }

    public void blit(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.proxy.b(n2, n3, n4, n5, n6, n7);
    }

    public void renderBg(int n2, int n3) {
    }

    public int getYImage(boolean bl2) {
        return this.proxy.c(bl2);
    }
}

