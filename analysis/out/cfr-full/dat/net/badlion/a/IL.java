/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.cef.browser.CefBrowser
 */
package net.badlion.a;

import java.awt.Component;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.lang.reflect.Field;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.function.Consumer;
import net.badlion.a.IM;
import net.badlion.a.IN;
import net.badlion.a.IP;
import net.badlion.a.IR;
import net.badlion.a.Kb;
import net.badlion.a.Kc;
import net.badlion.a.Kd;
import net.badlion.a.Xv;
import net.badlion.a.dB;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.yQ;
import net.badlion.a.zu;
import net.badlion.clientcommon.cef.a;
import net.badlion.clientcommon.cef.b;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.BLBrowser;
import org.cef.browser.BLBrowserRenderer;
import org.cef.browser.CefBrowser;

public class IL<T extends IL<T>>
extends zu<T> {
    private static final Logger LOGGER = LogManager.getLogger(IL.class);
    private static final Field alw;
    private final BLBrowser alx;
    private final Component aly = new IM(this);
    private int alz = -1;
    private int alA = -1;
    private boolean deleted = false;
    private int alB = -1;
    private char alC;
    private final boolean[] alD = new boolean[3];

    public IL(String string) {
        if (!b.enabled()) {
            throw new RuntimeException("A developer forgot to check for Web capabilities");
        }
        this.c(Kc.RENDER);
        this.c(Kc.MOUSE_MOVE);
        this.c(Kc.MOUSE_ACTION);
        this.c(Kc.MOUSE_SCROLL);
        this.c(Kc.KEY_PRESS);
        this.c(Kc.KEY_RELEASE);
        this.c(Kc.CURSOR_TYPE);
        this.alx = b.gB().z(string);
        String string2 = this.alx.getCurrentURL();
        if (string2 == null || !string2.equals(string)) {
            LOGGER.info("URL changed {}", (Object)string);
            this.alx.loadURL(string);
            if (string2 == null) {
                this.alx.setAwaitingPaintDomainChange(true);
                return;
            }
            try {
                String string3 = new URI(string2).getHost();
                String string4 = new URI(string).getHost();
                if (string3 != null && !string3.equals(string4)) {
                    this.alx.setAwaitingPaintDomainChange(true);
                } else {
                    LOGGER.info("Loading same domain don't wait for paint domain change");
                }
            }
            catch (URISyntaxException uRISyntaxException) {
                throw new RuntimeException(uRISyntaxException);
            }
        }
    }

    @Override
    public void init() {
        super.init();
        yQ.bc(true);
        db.minecraft.dw(true);
    }

    @Override
    public boolean a(int n2, int n3, int n4, Kd.a a2) {
        if (this.alx == null) {
            return false;
        }
        if (!this.ak(n2 = (int)((float)n2 - this.x), n3 = (int)((float)n3 - this.y))) {
            return false;
        }
        n2 = Math.round((float)n2 / Kb.DISPLAY_MULTIPLIER);
        n3 = Math.round((float)n3 / Kb.DISPLAY_MULTIPLIER);
        if (a2 == Kd.a.PRESS) {
            if (n4 >= 0 && n4 <= 2) {
                this.alD[n4] = true;
            }
            this.alx.fireMouseEvent(new MouseEvent(this.aly, 501, System.currentTimeMillis(), this.GF(), n2, n3, 1, false, this.bv(n4)));
            return true;
        }
        if (a2 == Kd.a.RELEASE) {
            if (n4 >= 0 && n4 <= 2) {
                this.alD[n4] = false;
            }
            this.alx.fireMouseEvent(new MouseEvent(this.aly, 502, System.currentTimeMillis(), this.GF(), n2, n3, 1, false, this.bv(n4)));
            return true;
        }
        return false;
    }

    @Override
    public gG.a B(int n2, int n3) {
        return this.alx.getCustomBrowserRenderer().getCursorType();
    }

    @Override
    public boolean aj(int n2) {
        int n3;
        int n4;
        if (this.alx == null) {
            return false;
        }
        int n5 = this.Bm();
        int n6 = n5 - (int)this.x;
        if (!this.ak(n6, n4 = (n3 = this.Bn()) - (int)this.y)) {
            return false;
        }
        n6 = Math.round((float)n6 / Kb.DISPLAY_MULTIPLIER);
        n4 = Math.round((float)n4 / Kb.DISPLAY_MULTIPLIER);
        this.alx.fireMouseWheelEvent(new MouseWheelEvent(this.aly, 507, System.currentTimeMillis(), 0, n6, n4, 0, false, 0, 1, n2));
        return true;
    }

    private boolean ak(int n2, int n3) {
        return n2 >= 0 && n3 >= 0 && (float)n2 < this.width && (float)n3 < this.height;
    }

    @Override
    public void G(int n2, int n3) {
        if (this.alx == null) {
            return;
        }
        if (!this.ak(n2 = (int)((float)n2 - this.x), n3 = (int)((float)n3 - this.y))) {
            return;
        }
        n2 = Math.round((float)n2 / Kb.DISPLAY_MULTIPLIER);
        n3 = Math.round((float)n3 / Kb.DISPLAY_MULTIPLIER);
        this.alx.fireMouseEvent(new MouseEvent(this.aly, 503, System.currentTimeMillis(), this.GF(), n2, n3, 0, false, 0));
    }

    @Override
    public boolean a(char c2, int n2, boolean bl2) {
        if (this.alx == null) {
            return false;
        }
        if (n2 < 0) {
            return false;
        }
        if (db.getInstance().fr().is1_16AndUp()) {
            if (!bl2) {
                if (this.alB != -1) {
                    this.b('\u0000', n2, true);
                }
                this.alB = n2;
            } else {
                this.b(c2, this.alB, true);
                this.alC = c2;
                this.alB = -1;
            }
        } else {
            this.b(c2, n2, true);
        }
        return true;
    }

    @Override
    public boolean e(char c2, int n2) {
        if (this.alx == null) {
            return false;
        }
        return this.b(c2, n2, false);
    }

    public boolean b(char c2, int n2, boolean bl2) {
        if (n2 < 0) {
            return false;
        }
        Xv.a a2 = db.jG.dL(n2);
        if (a2 == Xv.a.KEY_UNKNOWN) {
            return false;
        }
        IN.a a3 = new IN.a(a2, c2, n2);
        if (c2 != '\u0000') {
            IN.a(a3);
        }
        a2 = a3.alF;
        n2 = a3.alH;
        c2 = a3.alG;
        int n3 = IN.i(a2);
        int n4 = this.GE();
        if (bl2) {
            KeyEvent keyEvent = new KeyEvent(this.aly, 401, System.currentTimeMillis(), n4, n3, c2);
            IL.a(keyEvent, n2);
            this.alx.fireKeyboardEvent(keyEvent);
            if (c2 != '\u0000') {
                keyEvent = new KeyEvent(this.aly, 400, System.currentTimeMillis(), n4, 0, c2);
                IL.a(keyEvent, n2);
                this.alx.fireKeyboardEvent(keyEvent);
            }
        } else {
            if (c2 == '\u0000') {
                c2 = this.alC;
            }
            KeyEvent keyEvent = new KeyEvent(this.aly, 402, System.currentTimeMillis(), n4, n3, c2);
            IL.a(keyEvent, n2);
            this.alx.fireKeyboardEvent(keyEvent);
        }
        return true;
    }

    public int GE() {
        int n2 = 0;
        if (db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_RSHIFT)) {
            n2 = 64;
        }
        if (db.jG.k(Xv.a.KEY_LCONTROL) || db.jG.k(Xv.a.KEY_RCONTROL)) {
            n2 |= 0x80;
        }
        if (db.jG.k(Xv.a.KEY_LALT) || db.jG.k(Xv.a.KEY_RALT)) {
            n2 |= 0x200;
        }
        return n2;
    }

    private int bv(int n2) {
        if (n2 == 0) {
            return 1;
        }
        if (n2 == 1) {
            return 3;
        }
        if (n2 == 2) {
            return 2;
        }
        return 0;
    }

    private int GF() {
        int n2 = 0;
        if (this.alD[0]) {
            n2 = 1024;
        }
        if (this.alD[1]) {
            n2 |= 0x1000;
        }
        if (this.alD[2]) {
            n2 |= 0x800;
        }
        return n2;
    }

    @Override
    public void a(IR iR2) {
        if (this.deleted || this.width == 0.0f || this.height == 0.0f) {
            return;
        }
        if (this.alz == -1 || this.alA == -1 || this.alz != (int)this.width || this.alA != (int)this.height) {
            this.alz = (int)this.width;
            this.alA = (int)this.height;
            this.alx.setWidthHeight(this.alz, this.alA);
        }
        BLBrowserRenderer bLBrowserRenderer = this.alx.getCustomBrowserRenderer();
        IP iP2 = bLBrowserRenderer.getBaseTexture();
        IP iP3 = bLBrowserRenderer.getPopupTexture();
        if (iP2.Da() == -1) {
            return;
        }
        if (this.alB != -1) {
            this.b('\u0000', this.alB, true);
            this.alB = -1;
            this.alC = '\u0000';
        }
        if (this.alx.getAwaitingPaintDomainChange()) {
            return;
        }
        float f2 = Math.round(this.x);
        float f3 = Math.round(this.y);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.cw(iP2.Da());
        db.iY.drawScaledCustomSizeModalRect(f2, f3, 0.0f, 0.0f, 1.0, 1.0, this.width, this.height, 1.0f, 1.0f);
        if (iP3 != null && iP3.Da() != -1) {
            db.iW.cw(iP3.Da());
            float f4 = f2 + (float)bLBrowserRenderer.getPopupX();
            float f5 = f3 + (float)bLBrowserRenderer.getPopupY();
            int n2 = iP3.getWidth();
            int n3 = iP3.getHeight();
            db.iY.drawScaledCustomSizeModalRect(f4, f5, 0.0f, 0.0f, 1.0, 1.0, n2, n3, 1.0f, 1.0f);
        }
        db.iW.cw(0);
    }

    @Override
    public void nQ() {
        if (this.alx != null) {
            this.deleted = true;
            b.gB().a(this.alx);
            db.minecraft.dw(false);
            yQ.bc(false);
        }
    }

    public IL<T> g(Runnable runnable) {
        this.alx.addBrowserCloseListener(runnable);
        return this;
    }

    @Override
    public IL<T> a(Consumer<String> consumer) {
        this.alx.addAddressChangeListener(consumer);
        return this;
    }

    public void a(dB dB2) {
        a.gz().a((CefBrowser)this.alx, dB2);
    }

    public static void a(KeyEvent keyEvent, int n2) {
        try {
            if (!SystemUtils.IS_OS_WINDOWS) {
                return;
            }
            alw.setInt(keyEvent, db.jG.dN(n2));
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to set scan code", throwable);
        }
    }

    static {
        try {
            alw = KeyEvent.class.getDeclaredField("scancode");
            alw.setAccessible(true);
        }
        catch (NoSuchFieldException noSuchFieldException) {
            throw new RuntimeException(noSuchFieldException);
        }
    }
}

