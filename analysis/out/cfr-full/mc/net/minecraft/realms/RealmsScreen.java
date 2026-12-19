/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.util.UUIDTypeAdapter
 */
package net.minecraft.realms;

import com.mojang.util.UUIDTypeAdapter;
import java.util.List;
import net.minecraft.realms.RealmsAnvilLevelStorageSource;
import net.minecraft.realms.RealmsButton;
import net.minecraft.realms.RealmsEditBox;

public class RealmsScreen {
    public static final int SKIN_HEAD_U = 8;
    public static final int SKIN_HEAD_V = 8;
    public static final int SKIN_HEAD_WIDTH = 8;
    public static final int SKIN_HEAD_HEIGHT = 8;
    public static final int SKIN_HAT_U = 40;
    public static final int SKIN_HAT_V = 8;
    public static final int SKIN_HAT_WIDTH = 8;
    public static final int SKIN_HAT_HEIGHT = 8;
    public static final int SKIN_TEX_WIDTH = 64;
    public static final int SKIN_TEX_HEIGHT = 64;
    protected ave minecraft;
    public int width;
    public int height;
    private awr proxy = new awr(this);

    public awr getProxy() {
        return this.proxy;
    }

    public void init() {
    }

    public void init(ave ave2, int n2, int n3) {
    }

    public void drawCenteredString(String string, int n2, int n3, int n4) {
        this.proxy.a(string, n2, n3, n4);
    }

    public void drawString(String string, int n2, int n3, int n4) {
        this.drawString(string, n2, n3, n4, true);
    }

    public void drawString(String string, int n2, int n3, int n4, boolean bl2) {
        this.proxy.a(string, n2, n3, n4, false);
    }

    public void blit(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.proxy.b(n2, n3, n4, n5, n6, n7);
    }

    public static void blit(int n2, int n3, float f2, float f3, int n4, int n5, int n6, int n7, float f4, float f5) {
        avp.a(n2, n3, f2, f3, n4, n5, n6, n7, f4, f5);
    }

    public static void blit(int n2, int n3, float f2, float f3, int n4, int n5, float f4, float f5) {
        avp.a(n2, n3, f2, f3, n4, n5, f4, f5);
    }

    public void fillGradient(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.proxy.a(n2, n3, n4, n5, n6, n7);
    }

    public void renderBackground() {
        this.proxy.c();
    }

    public boolean isPauseScreen() {
        return this.proxy.d();
    }

    public void renderBackground(int n2) {
        this.proxy.b_(n2);
    }

    public void render(int n2, int n3, float f2) {
        for (int i2 = 0; i2 < this.proxy.j().size(); ++i2) {
            this.proxy.j().get(i2).render(n2, n3);
        }
    }

    public void renderTooltip(zx zx2, int n2, int n3) {
        this.proxy.a(zx2, n2, n3);
    }

    public void renderTooltip(String string, int n2, int n3) {
        this.proxy.a(string, n2, n3);
    }

    public void renderTooltip(List<String> list, int n2, int n3) {
        this.proxy.a(list, n2, n3);
    }

    public static void bindFace(String string, String string2) {
        jy jy2 = bet.c(string2);
        if (jy2 == null) {
            jy2 = bmz.a(UUIDTypeAdapter.fromString((String)string));
        }
        bet.a(jy2, string2);
        ave.A().P().a(jy2);
    }

    public static void bind(String string) {
        jy jy2 = new jy(string);
        ave.A().P().a(jy2);
    }

    public void tick() {
    }

    public int width() {
        return this.proxy.l;
    }

    public int height() {
        return this.proxy.m;
    }

    public int fontLineHeight() {
        return this.proxy.h();
    }

    public int fontWidth(String string) {
        return this.proxy.c(string);
    }

    public void fontDrawShadow(String string, int n2, int n3, int n4) {
        this.proxy.b(string, n2, n3, n4);
    }

    public List<String> fontSplit(String string, int n2) {
        return this.proxy.a(string, n2);
    }

    public void buttonClicked(RealmsButton realmsButton) {
    }

    public static RealmsButton newButton(int n2, int n3, int n4, String string) {
        return new RealmsButton(n2, n3, n4, string);
    }

    public static RealmsButton newButton(int n2, int n3, int n4, int n5, int n6, String string) {
        return new RealmsButton(n2, n3, n4, n5, n6, string);
    }

    public void buttonsClear() {
        this.proxy.i();
    }

    public void buttonsAdd(RealmsButton realmsButton) {
        this.proxy.a(realmsButton);
    }

    public List<RealmsButton> buttons() {
        return this.proxy.j();
    }

    public void buttonsRemove(RealmsButton realmsButton) {
        this.proxy.b(realmsButton);
    }

    public RealmsEditBox newEditBox(int n2, int n3, int n4, int n5, int n6) {
        return new RealmsEditBox(n2, n3, n4, n5, n6);
    }

    public void mouseClicked(int n2, int n3, int n4) {
    }

    public void mouseEvent() {
    }

    public void keyboardEvent() {
    }

    public void mouseReleased(int n2, int n3, int n4) {
    }

    public void mouseDragged(int n2, int n3, int n4, long l2) {
    }

    public void keyPressed(char c2, int n2) {
    }

    public void confirmResult(boolean bl2, int n2) {
    }

    public static String getLocalizedString(String string) {
        return bnq.a(string, new Object[0]);
    }

    public static String getLocalizedString(String string, Object ... objectArray) {
        return bnq.a(string, objectArray);
    }

    public RealmsAnvilLevelStorageSource getLevelStorageSource() {
        return new RealmsAnvilLevelStorageSource(ave.A().f());
    }

    public void removed() {
    }
}

