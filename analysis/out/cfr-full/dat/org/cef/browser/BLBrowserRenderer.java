/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.cef.browser.CefBrowser
 *  org.cef.browser.CefPaintEvent
 *  org.cef.callback.CefDragData
 *  org.cef.handler.CefRenderHandler
 *  org.cef.handler.CefScreenInfo
 *  org.lwjgl.BufferUtils
 */
package org.cef.browser;

import java.awt.Point;
import java.awt.Rectangle;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.util.function.Consumer;
import net.badlion.a.IP;
import net.badlion.a.IQ;
import net.badlion.a.Kb;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.clientcommon.util.G;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.BLBrowser;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefPaintEvent;
import org.cef.callback.CefDragData;
import org.cef.handler.CefRenderHandler;
import org.cef.handler.CefScreenInfo;
import org.lwjgl.BufferUtils;

public class BLBrowserRenderer
implements CefRenderHandler {
    private static final Logger LOGGER = LogManager.getLogger(BLBrowserRenderer.class);
    private final Rectangle viewRect;
    private final IP baseTexture;
    private IP popupTexture;
    private int bufferWidth;
    private int bufferHeight;
    private ByteBuffer buffer;
    private String lastPaintDomain;
    private int popupX;
    private int popupY;
    private gG.a cursorType = gG.a.NORMAL;

    public BLBrowserRenderer(int n2, int n3) {
        n2 = Math.round((float)n2 / Kb.DISPLAY_MULTIPLIER);
        n3 = Math.round((float)n3 / Kb.DISPLAY_MULTIPLIER);
        this.viewRect = new Rectangle(0, 0, n2, n3);
        this.baseTexture = new IP();
    }

    public void setWidthHeight(int n2, int n3) {
        n2 = Math.round((float)n2 / Kb.DISPLAY_MULTIPLIER);
        n3 = Math.round((float)n3 / Kb.DISPLAY_MULTIPLIER);
        this.viewRect.setBounds(0, 0, n2, n3);
    }

    public Rectangle getViewRect(CefBrowser cefBrowser) {
        return this.viewRect;
    }

    public boolean getScreenInfo(CefBrowser cefBrowser, CefScreenInfo cefScreenInfo) {
        cefScreenInfo.Set((double)Kb.DISPLAY_MULTIPLIER, 8, 24, false, this.viewRect, this.viewRect);
        return true;
    }

    public Point getScreenPoint(CefBrowser cefBrowser, Point point) {
        return null;
    }

    public void onPopupShow(CefBrowser cefBrowser, boolean bl2) {
        if (!bl2 && this.popupTexture != null) {
            LOGGER.info("Freeing popup texture");
            this.popupTexture.free();
            this.popupTexture = null;
        }
    }

    public void onPopupSize(CefBrowser cefBrowser, Rectangle rectangle) {
        this.popupX = rectangle.x;
        this.popupY = rectangle.y;
    }

    /*
     * WARNING - void declaration
     */
    public void onPaint(CefBrowser cefBrowser, boolean bl2, Rectangle[] rectangleArray, ByteBuffer byteBuffer, int n2, int n3) {
        if (!(cefBrowser instanceof BLBrowser)) {
            return;
        }
        try {
            void var7_9;
            String object = new URI(cefBrowser.getURL()).getHost();
            if (object == null) {
                String uRISyntaxException = "";
            }
            if (!var7_9.equals(this.lastPaintDomain)) {
                LOGGER.info("Paint domain changed old {} new {}", (Object)this.lastPaintDomain, (Object)var7_9);
                BLBrowser bLBrowser = (BLBrowser)cefBrowser;
                if (bLBrowser.getAwaitingPaintDomainChange()) {
                    bLBrowser.setAwaitingPaintDomainChange(false);
                }
                this.lastPaintDomain = var7_9;
            }
        }
        catch (URISyntaxException uRISyntaxException) {
            return;
        }
        if (db.minecraft.isMainThread()) {
            if (bl2 && this.popupTexture == null) {
                LOGGER.info("Creating popup texture");
                this.popupTexture = new IP();
            }
            G.a(rectangleArray, byteBuffer, n2, n3, bl2 ? this.popupTexture : this.baseTexture);
        } else {
            if (this.bufferWidth != n2 || this.bufferHeight != n3) {
                this.bufferWidth = n2;
                this.bufferHeight = n3;
                this.buffer = BufferUtils.createByteBuffer((int)(n2 * n3 * 4));
            }
            for (Rectangle rectangle : rectangleArray) {
                int n4;
                int n5;
                if (rectangle.width == n2) {
                    n5 = (rectangle.y * n2 + rectangle.x) * 4;
                    n4 = rectangle.width * rectangle.height * 4;
                    byteBuffer.limit(n5 + n4);
                    byteBuffer.position(n5);
                    this.buffer.position(n5);
                    this.buffer.put(byteBuffer);
                    continue;
                }
                n5 = rectangle.width * 4;
                int n6 = rectangle.height;
                for (n4 = 0; n4 < n6; ++n4) {
                    int n7 = ((n4 + rectangle.y) * n2 + rectangle.x) * 4;
                    byteBuffer.limit(n7 + n5);
                    byteBuffer.position(n7);
                    this.buffer.position(n7);
                    this.buffer.put(byteBuffer);
                }
            }
            this.buffer.clear();
            byteBuffer.clear();
            ByteBuffer byteBuffer2 = this.buffer.slice();
            db.minecraft.q(() -> {
                if (bl2 && this.popupTexture == null) {
                    LOGGER.info("Creating popup texture");
                    this.popupTexture = new IP();
                }
                G.a(rectangleArray, byteBuffer2, n2, n3, bl2 ? this.popupTexture : this.baseTexture);
            });
        }
    }

    public void addOnPaintListener(Consumer<CefPaintEvent> consumer) {
    }

    public void setOnPaintListener(Consumer<CefPaintEvent> consumer) {
    }

    public void removeOnPaintListener(Consumer<CefPaintEvent> consumer) {
    }

    public boolean onCursorChange(CefBrowser cefBrowser, int n2) {
        gG.a a2 = IQ.bw(n2);
        LOGGER.info("Change cursor {} {}", (Object)a2.name(), (Object)n2);
        this.cursorType = a2;
        return true;
    }

    public gG.a getCursorType() {
        return this.cursorType;
    }

    public boolean startDragging(CefBrowser cefBrowser, CefDragData cefDragData, int n2, int n3, int n4) {
        return false;
    }

    public void updateDragCursor(CefBrowser cefBrowser, int n2) {
    }

    public IP getBaseTexture() {
        return this.baseTexture;
    }

    public IP getPopupTexture() {
        return this.popupTexture;
    }

    public int getPopupX() {
        return this.popupX;
    }

    public int getPopupY() {
        return this.popupY;
    }

    public void free() {
        this.baseTexture.free();
        if (this.popupTexture != null) {
            this.popupTexture.free();
        }
    }
}

