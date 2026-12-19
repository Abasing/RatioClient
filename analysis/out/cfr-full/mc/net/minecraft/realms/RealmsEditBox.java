/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

public class RealmsEditBox {
    private final avw editBox;

    public RealmsEditBox(int n2, int n3, int n4, int n5, int n6) {
        this.editBox = new avw(n2, ave.A().k, n3, n4, n5, n6);
    }

    public String getValue() {
        return this.editBox.b();
    }

    public void tick() {
        this.editBox.a();
    }

    public void setFocus(boolean bl2) {
        this.editBox.b(bl2);
    }

    public void setValue(String string) {
        this.editBox.a(string);
    }

    public void keyPressed(char c2, int n2) {
        this.editBox.a(c2, n2);
    }

    public boolean isFocused() {
        return this.editBox.m();
    }

    public void mouseClicked(int n2, int n3, int n4) {
        this.editBox.a(n2, n3, n4);
    }

    public void render() {
        this.editBox.g();
    }

    public void setMaxLength(int n2) {
        this.editBox.f(n2);
    }

    public void setIsEditable(boolean bl2) {
        this.editBox.c(bl2);
    }
}

