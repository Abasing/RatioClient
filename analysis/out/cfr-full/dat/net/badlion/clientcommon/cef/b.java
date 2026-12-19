/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  me.friwi.jcefmaven.CefAppBuilder
 *  me.friwi.jcefmaven.IProgressHandler
 *  me.friwi.jcefmaven.MavenCefAppHandlerAdapter
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.cef.CefApp
 *  org.cef.CefClient
 *  org.cef.browser.CefMessageRouter
 *  org.cef.browser.CefMessageRouter$CefMessageRouterConfig
 *  org.cef.handler.CefDisplayHandler
 *  org.cef.handler.CefFocusHandler
 *  org.cef.handler.CefLifeSpanHandler
 *  org.cef.handler.CefLoadHandler
 *  org.cef.handler.CefMessageRouterHandler
 *  org.cef.network.CefCookie
 *  org.cef.network.CefCookieManager
 */
package net.badlion.clientcommon.cef;

import com.google.gson.JsonObject;
import java.awt.EventQueue;
import java.awt.Toolkit;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayDeque;
import java.util.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.Deque;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import me.friwi.jcefmaven.CefAppBuilder;
import me.friwi.jcefmaven.IProgressHandler;
import me.friwi.jcefmaven.MavenCefAppHandlerAdapter;
import net.badlion.a.MG;
import net.badlion.a.db;
import net.badlion.clientcommon.cef.a;
import net.badlion.clientcommon.cef.c;
import net.badlion.clientcommon.cef.d;
import net.badlion.clientcommon.cef.e;
import net.badlion.clientcommon.cef.f;
import net.badlion.clientcommon.cef.g;
import net.badlion.clientcommon.cef.h;
import net.badlion.clientcommon.cef.i;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.CefApp;
import org.cef.CefClient;
import org.cef.browser.BLBrowser;
import org.cef.browser.CefMessageRouter;
import org.cef.handler.CefDisplayHandler;
import org.cef.handler.CefFocusHandler;
import org.cef.handler.CefLifeSpanHandler;
import org.cef.handler.CefLoadHandler;
import org.cef.handler.CefMessageRouterHandler;
import org.cef.network.CefCookie;
import org.cef.network.CefCookieManager;
import sun.awt.FwDispatcher;

public class b {
    private static volatile boolean mV = false;
    private static volatile boolean mW = false;
    private static final Logger LOGGER = LogManager.getLogger(b.class);
    private static b mX;
    private static boolean initialized;
    private CefClient mY;
    private CefApp mZ;
    private Method na;
    private final Deque<BLBrowser> nb = new ArrayDeque<BLBrowser>();
    private static int nc;

    public b() {
        try {
            CefMessageRouter cefMessageRouter;
            Object object;
            Object object2;
            CefAppBuilder cefAppBuilder = new CefAppBuilder();
            File file = new File(db.minecraft.UE(), "BLClient-JCEF-Bundle");
            cefAppBuilder.setInstallDir(file);
            cefAppBuilder.setProgressHandler((IProgressHandler)new c(this));
            cefAppBuilder.getCefSettings().windowless_rendering_enabled = true;
            cefAppBuilder.addJcefArgs(new String[]{"--disable-in-process-stack-traces"});
            cefAppBuilder.addJcefArgs(new String[]{"--no-sandbox"});
            cefAppBuilder.getCefSettings().cache_path = Paths.get("", new String[0]).resolveSibling("web-cache").toAbsolutePath().toString();
            this.na = CefApp.class.getDeclaredMethod("N_DoMessageLoopWork", new Class[0]);
            Method method = CefClient.class.getDeclaredMethod("getAllBrowser", new Class[0]);
            method.setAccessible(true);
            this.na.setAccessible(true);
            cefAppBuilder.setAppHandler((MavenCefAppHandlerAdapter)new d(this));
            if (SystemUtils.IS_OS_WINDOWS && file.exists() && ((File)(object2 = new File(file, "install.lock"))).exists()) {
                boolean bl2 = false;
                object = new File(file, "jcef_helper.exe");
                if (!((File)object).exists()) {
                    bl2 = true;
                }
                if (bl2) {
                    Files.delete(((File)object2).toPath());
                }
            }
            LOGGER.info("Building cef app");
            this.mZ = cefAppBuilder.build();
            LOGGER.info("Finished building cef app");
            object2 = Toolkit.getDefaultToolkit().getSystemEventQueue();
            Method method2 = EventQueue.class.getDeclaredMethod("setFwDispatcher", FwDispatcher.class);
            method2.setAccessible(true);
            method2.invoke(object2, new e(this));
            LOGGER.info("Building cef client");
            this.mY = this.mZ.createClient();
            LOGGER.info("Finished creating cef client");
            this.mY.addLifeSpanHandler((CefLifeSpanHandler)new f(this));
            this.mY.addDisplayHandler((CefDisplayHandler)new g(this));
            object = Collections.newSetFromMap(new WeakHashMap());
            this.mY.addLoadHandler((CefLoadHandler)new h(this));
            this.mY.addFocusHandler((CefFocusHandler)new i(this, (Set)object));
            String string = System.getenv("BLC_JWT");
            if (string != null && !string.isEmpty()) {
                cefMessageRouter = string.split("\\.");
                if (((CefMessageRouter)cefMessageRouter).length == 3) {
                    CefMessageRouter cefMessageRouter2 = cefMessageRouter[1];
                    try {
                        String string2 = new String(Base64.getDecoder().decode((String)cefMessageRouter2), StandardCharsets.UTF_8);
                        JsonObject jsonObject = (JsonObject)db.iR.fromJson(string2, JsonObject.class);
                        boolean bl3 = jsonObject.has("refresh_token");
                        CefCookie cefCookie = new CefCookie(bl3 ? "ms_jwt" : "jwtn", string, ".badlion.net", "/", false, false, new Date(), new Date(), false, new Date());
                        CefCookieManager.getGlobalManager().setCookie("https://store.badlion.net", cefCookie);
                        LOGGER.info("Setup cookies");
                    }
                    catch (Exception exception) {
                        LOGGER.warn("Found invalid BLC JWT: {}", (Object)exception.getMessage());
                    }
                } else {
                    LOGGER.info("Failed to initialize cookies");
                }
            } else {
                LOGGER.info("BLC JWT Missing");
            }
            cefMessageRouter = CefMessageRouter.create((CefMessageRouter.CefMessageRouterConfig)a.gy(), (CefMessageRouterHandler)a.gz());
            this.mY.addMessageRouter(cefMessageRouter);
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to initialize cef manager", throwable);
        }
    }

    public static void init() {
        if (!initialized) {
            initialized = true;
            Toolkit.getDefaultToolkit();
            mX = new b();
        }
    }

    private static boolean gA() {
        return MG.dh("launch_web_views");
    }

    public static b gB() {
        return mX;
    }

    public void gC() {
        if (this.mZ == null) {
            return;
        }
        db.c(() -> {
            try {
                this.na.invoke((Object)this.mZ, new Object[0]);
            }
            catch (Throwable throwable) {
                throw new RuntimeException(throwable);
            }
        });
    }

    public BLBrowser z(String string) {
        if (!db.minecraft.isMainThread()) {
            throw new RuntimeException("Requesting browser instance from the wrong thread");
        }
        if (this.nb.isEmpty()) {
            LOGGER.info("Browser pool empty creating new browser");
            BLBrowser bLBrowser = new BLBrowser(this.mY, string, db.minecraft.UH(), db.minecraft.UI());
            this.nb.add(bLBrowser);
            return this.nb.poll();
        }
        Iterator<BLBrowser> iterator = this.nb.iterator();
        while (iterator.hasNext()) {
            BLBrowser bLBrowser = iterator.next();
            String string2 = bLBrowser.getURL();
            if (string2 == null || !string2.equals(string)) continue;
            iterator.remove();
            return bLBrowser;
        }
        return this.nb.poll();
    }

    public void a(BLBrowser bLBrowser) {
        if (bLBrowser.isClosed() || bLBrowser.willClose()) {
            LOGGER.info("Didn't save browser instance for reuse due to instance closing");
        } else {
            LOGGER.info("Saving browser instance for reuse");
            this.nb.add(bLBrowser);
        }
    }

    public void destroy() {
        this.mY.dispose();
        this.mZ.dispose();
        long l2 = System.currentTimeMillis();
        int n2 = 0;
        while (nc != 0) {
            if (System.currentTimeMillis() - l2 > 1000L) {
                LOGGER.info("Failed to clean up before timeout. Pumped events {} times", (Object)n2);
                return;
            }
            this.gC();
            ++n2;
        }
        LOGGER.info("Cleanup successful");
    }

    public static void gD() {
        mW = true;
        db.c(() -> {
            if (b.gA()) {
                b.init();
                mV = true;
            }
        });
    }

    public static boolean gE() {
        if (!mW) {
            LOGGER.info("Cef waiting for FF Response Start");
            long l2 = System.currentTimeMillis();
            boolean bl2 = false;
            try {
                while (!mW && !(bl2 = System.currentTimeMillis() - l2 > 5000L)) {
                    Thread.sleep(100L);
                }
            }
            catch (Throwable throwable) {
                LOGGER.error("Error waiting for FF response", throwable);
            }
            if (bl2) {
                LOGGER.info("FF took too long to respond. Disabling web capabilities");
            } else {
                LOGGER.info("Cef waited for FF response for {} ms", (Object)(System.currentTimeMillis() - l2));
            }
            mW = true;
        }
        return mV;
    }

    public static boolean enabled() {
        return mV;
    }

    static /* synthetic */ CefApp a(b b2) {
        return b2.mZ;
    }

    static /* synthetic */ int gH() {
        return nc++;
    }

    static /* synthetic */ int gI() {
        return nc--;
    }

    static {
        initialized = false;
        nc = 0;
    }
}

