/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  aba
 *  adp
 *  ann
 *  anp
 *  arm
 *  atk
 *  ato
 *  atp
 *  atr
 *  auh
 *  auh$a
 *  avk
 *  avl
 *  awx
 *  awy
 *  axo
 *  aya
 *  baa
 *  bao
 *  bms
 *  bmy
 *  bne
 *  bnf
 *  bnj
 *  bnq
 *  bnx
 *  bny
 *  boa
 *  bob
 *  bod
 *  boe
 *  bog
 *  boh
 *  boj
 *  bok
 *  bon
 *  boo
 *  bpo
 *  bpv
 *  bpv$a
 *  bqm
 *  bqo
 *  c
 *  cj
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 *  com.google.common.collect.Queues
 *  com.google.common.collect.Sets
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.ListenableFutureTask
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  com.mojang.authlib.properties.PropertyMap
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 *  du
 *  e
 *  ea
 *  eb
 *  el
 *  ep
 *  ff
 *  g
 *  g$a
 *  ig
 *  ig$a
 *  jc
 *  jl
 *  jy
 *  kb
 *  mr
 *  ms
 *  nb
 *  net.minecraft.client.ClientBrandRetriever
 *  net.minecraft.server.MinecraftServer
 *  nh
 *  ns
 *  od
 *  oj
 *  or
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.commons.lang3.Validate
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.LWJGLException
 *  org.lwjgl.Sys
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.ContextCapabilities
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.DisplayMode
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 *  org.lwjgl.opengl.OpenGLException
 *  org.lwjgl.opengl.PixelFormat
 *  org.lwjgl.util.glu.GLU
 *  os
 *  pe
 *  pm
 *  um
 *  uo
 *  up
 *  uq
 *  ux
 *  va
 *  yo
 *  zy
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.management.ManagementFactory;
import java.lang.reflect.Constructor;
import java.net.JarURLConnection;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.jar.JarFile;
import javax.imageio.ImageIO;
import net.badlion.a.G;
import net.badlion.a.LC;
import net.badlion.a.Q;
import net.badlion.a.R;
import net.badlion.a.Yl;
import net.badlion.a.aBh;
import net.badlion.a.aDY;
import net.badlion.a.aKk;
import net.badlion.a.aO;
import net.badlion.a.aOV;
import net.badlion.a.aOX;
import net.badlion.a.aOl;
import net.badlion.a.aPT;
import net.badlion.a.aPv;
import net.badlion.a.ad;
import net.badlion.a.afR;
import net.badlion.a.aga;
import net.badlion.a.ahU;
import net.badlion.a.ahX;
import net.badlion.a.ais;
import net.badlion.a.asI;
import net.badlion.a.awt;
import net.badlion.a.bF;
import net.badlion.a.cR;
import net.badlion.a.cS;
import net.badlion.a.cV;
import net.badlion.a.cW;
import net.badlion.a.cs;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.dt;
import net.badlion.a.eN;
import net.badlion.a.eS;
import net.badlion.a.fL;
import net.badlion.a.fM;
import net.badlion.a.fw;
import net.badlion.a.hL;
import net.badlion.a.hS;
import net.badlion.a.hm;
import net.badlion.a.im;
import net.badlion.a.mk;
import net.badlion.a.ml;
import net.badlion.a.nX;
import net.badlion.a.ny;
import net.badlion.a.sv;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.e;
import net.badlion.clientcommon.hooks.f;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.hooks.n;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.E;
import net.badlion.clientcommon.util.bL;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.OpenGLException;
import org.lwjgl.opengl.PixelFormat;
import org.lwjgl.util.glu.GLU;

public class ave
implements od,
os {
    private static final Logger K = LogManager.getLogger();
    private static final jy L = new jy("textures/gui/title/mojang.png");
    public static final boolean a = g.a() == g.a.d;
    public static byte[] b = new byte[0xA00000];
    private static final List<DisplayMode> M = Lists.newArrayList((Object[])new DisplayMode[]{new DisplayMode(2560, 1600), new DisplayMode(2880, 1800)});
    private final File N;
    private final PropertyMap O;
    private final PropertyMap P;
    private bde Q;
    private bmj R;
    private static ave S;
    public bda c;
    private boolean T;
    private boolean U = true;
    private long lastGlError = System.currentTimeMillis();
    private boolean V;
    private b W;
    public int d;
    public int e;
    private boolean X = false;
    private avl Y = new avl(20.0f);
    private avl normalSpeedTimer = new avl(20.0f);
    private or Z = new or("client", (os)this, MinecraftServer.az());
    public bdb f;
    public bfr g;
    private biu aa;
    private bjh ab;
    private bfn ac;
    public bew h;
    private pk ad;
    public pk i;
    public bec j;
    private avm ae;
    public boolean af;
    public avn k;
    public avn l;
    public axu m;
    public avi n;
    public bfk o;
    private int ag;
    private int ah;
    private int ai;
    private bpo aj;
    public ayd p;
    public avo q;
    public boolean r;
    public auh s;
    public avh t;
    public avf u;
    public final File v;
    public final File ak;
    private final String al;
    private final Proxy am;
    private atr an;
    private static int ao;
    private int ap;
    private String aq;
    private int ar;
    public boolean w;
    long x = ave.J();
    private int as;
    public final nh y = new nh();
    long z = System.nanoTime();
    private final boolean at;
    private final boolean au;
    private ek av;
    private boolean aw;
    public final nt A = new nt();
    private long ax = -1L;
    private bng ay;
    private final bny az = new bny();
    private final List<bnk> aA = Lists.newArrayList();
    private final bna aB;
    private bnm aC;
    private bns aD;
    private bqm aE;
    private bfw aF;
    private bmh aG;
    private bpz aH;
    private bpv aI;
    private jy aJ;
    private final MinecraftSessionService aK;
    private bnp aL;
    private final Queue<FutureTask<?>> aM = Queues.newArrayDeque();
    private long aN = 0L;
    private final Thread aO = Thread.currentThread();
    public bou aP;
    private bgd aQ;
    public volatile boolean B = true;
    public String C = "";
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public boolean G = true;
    long H = ave.J();
    int I;
    long J = -1L;
    private String aR = "root";
    public int windowWidth;
    public int windowHeight;
    public boolean customFrameBufferSize = false;
    public AtomicBoolean finishedStarting = new AtomicBoolean(false);
    private final aOX loadingScreenManager = new aOX();
    private boolean simSwinging;
    private boolean legacyUsing;
    private boolean forceRemoveReset;
    public static int SERVER_VIEW_DISTANCE;
    public boolean gameLoadFinished = false;

    public bna getMcDefaultResourcePack() {
        return this.aB;
    }

    public ave(bao bao2) {
        aBh.lt("start");
        S = this;
        this.v = bao2.c.a;
        this.ak = bao2.c.c;
        this.N = bao2.c.b;
        this.al = bao2.d.b;
        this.O = bao2.a.b;
        this.P = bao2.a.c;
        JarFile jarFile = null;
        URL uRL = this.getClass().getClassLoader().getResource("pack.png");
        if (uRL != null) {
            try {
                URLConnection uRLConnection = uRL.openConnection();
                if (uRLConnection instanceof JarURLConnection) {
                    jarFile = ((JarURLConnection)uRLConnection).getJarFile();
                }
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
        this.aB = new bna(new bmy(bao2.c.c, bao2.c.d).a(), jarFile);
        this.am = bao2.a.d == null ? Proxy.NO_PROXY : bao2.a.d;
        this.aK = new YggdrasilAuthenticationService(bao2.a.d, UUID.randomUUID().toString()).createMinecraftSessionService();
        this.ae = bao2.a.a;
        aBh.lt("pre-optifine");
        Launch.recordOptifineVersion();
        K.info("Setting user: " + this.ae.c());
        K.info("---------[ Badlion Client Loading Start ]---------");
        K.info("MC Version: 1.8");
        K.info("BLC Version: " + Wrapper.getVersion());
        K.info("OF: " + Launch.OPTIFINE_LOADED);
        K.info("OF VER: " + Launch.OPTIFINE_VERSION);
        K.info("Width: " + bao2.b.a);
        K.info("Height: " + bao2.b.b);
        K.info("FullScreen: " + bao2.b.c);
        K.info("-------------------------------------------------");
        db.u("WRAPPER_PRE_INIT");
        aBh.lt("blc-debug");
        db.jd = new aOV();
        K.info("PRE WRAPPER INIT");
        new Wrapper(new aOl(this));
        Wrapper.getInstance().loadModProfile();
        aBh.lt("blc-wrapper");
        db.u("WRAPPER_POST_INIT");
        this.au = bao2.d.a;
        this.d = bao2.b.a > 0 ? bao2.b.a : 1;
        this.e = bao2.b.b > 0 ? bao2.b.b : 1;
        this.ah = bao2.b.a;
        this.ai = bao2.b.b;
        this.T = bao2.b.c;
        this.at = ave.as();
        this.aj = new bpo(this);
        if (bao2.e.a != null) {
            this.aq = bao2.e.a;
            this.ar = bao2.e.b;
        }
        ImageIO.setUseCache(false);
    }

    public void a() {
        block15: {
            this.B = true;
            db.u("PRE_START");
            try {
                this.am();
            }
            catch (Throwable throwable) {
                b b2 = b.a(throwable, "Initializing game");
                b2.a("Initialization");
                this.c(this.b(b2));
                return;
            }
            db.u("POST_START");
            db.getInstance().fx();
            try {
                while (this.B) {
                    if (!this.V || this.W == null) {
                        try {
                            dt.gm();
                            this.av();
                            dt.gn();
                        }
                        catch (OutOfMemoryError outOfMemoryError) {
                            this.l();
                            this.a((axu)new axo());
                            System.gc();
                        }
                        this.finishedStarting.set(true);
                        continue;
                    }
                    this.c(this.W);
                }
            }
            catch (avk avk2) {
                break block15;
            }
            catch (e e2) {
                this.b(e2.a());
                this.l();
                K.fatal("Reported exception thrown!", (Throwable)e2);
                this.c(e2.a());
                break block15;
            }
            catch (Throwable throwable) {
                b b3 = this.b(new b("Unexpected error", throwable));
                this.l();
                K.fatal("Unreported exception thrown!", throwable);
                this.c(b3);
                break block15;
            }
            finally {
                this.g();
            }
            return;
        }
    }

    private void am() {
        PrintStream printStream;
        cS cS2;
        block16: {
            aBh.lt("start-game");
            db.vanillaSettings.e(new File(this.v, "options.txt"));
            aBh.lt("vanilla-settings");
            db.jp.cU("bootstrap");
            this.t = new avh(this, this.v);
            this.t.updateOF();
            aBh.lt("game-settings");
            cV.a(this.t);
            this.aA.add(this.aB);
            this.aA.add(new cW());
            if (this.t.C > 0 && this.t.B > 0) {
                this.d = this.t.B;
                this.e = this.t.C;
            }
            aBh.lt("resource-packs");
            Display.setTitle((String)("Badlion Minecraft Client " + Wrapper.getVersion() + " (1.8.9)"));
            K.info("LWJGL Version: " + Sys.getVersion());
            this.ar();
            aBh.lt("window-icon");
            this.aq();
            aBh.lt("initial-display-mode");
            this.ap();
            aBh.lt("create-display");
            bqs.a();
            aBh.lt("texture-init");
            this.aF = new bfw(this.d, this.e, true);
            this.aF.a(0.0f, 0.0f, 0.0f, 0.0f);
            this.an();
            aBh.lt("framebuffer");
            this.aC = new bnm(this.N, new File(this.v, "server-resource-packs"), this.aB, this.az, this.t);
            this.ay = new bnn(this.az);
            this.aD = new bns(this.az, this.t.aN);
            aBh.lt("managers");
            this.ay.a(this.aD);
            this.e();
            aBh.lt("resource-reload");
            this.R = new bmj(this.ay);
            this.ay.a(this.R);
            aBh.lt("texture-manager");
            this.a(this.R);
            aBh.lt("splash-screen");
            this.ao();
            aBh.lt("stream-stub");
            this.aL = new bnp(this.R, new File(this.ak, "skins"), this.aK);
            aBh.lt("skin-manager");
            this.an = new atk(new File(this.v, "saves"));
            this.aH = new bpz(this.ay, this.t);
            this.ay.a(this.aH);
            this.aI = new bpv(this);
            this.k = new avn(this.t, new jy("textures/font/ascii.png"), this.R, false);
            if (this.t.aN != null) {
                this.k.a(this.d());
                this.k.b(this.aD.b());
            }
            aBh.lt("font-manager");
            Wrapper.getInstance().init();
            aBh.lt("wrapper-init");
            db.getInstance().fo().f(new aPv(this.ae));
            cS2 = null;
            printStream = System.err;
            try {
                cS2 = new cS();
                System.setErr(new PrintStream(cS2, true));
            }
            catch (Exception exception) {
                exception.printStackTrace();
                db.jZ = db.jZ + "DEBUG field override failed! (exception: " + exception.getMessage() + ", err: " + System.err.getClass() + ")\n";
                if (cS2 == null) break block16;
                cS2.close();
            }
        }
        int n2 = Display.getDisplayMode().getFrequency();
        db.jZ = db.jZ + String.format("(PRE) Display dimensions: %sx%s (actual: %sx%s), fullscreen: %s (actual: %s, setting: %s, capability: %s, hz: %s), vsync setting: %s, undecorated: %s, borderless toggled: %s, resizable: %s, currentScreen: %s\n", this.d, this.e, Display.getWidth(), Display.getHeight(), this.T, Display.isFullscreen(), this.t.s, Display.getDisplayMode().isFullscreenCapable(), n2, this.t.t, System.getProperty("org.lwjgl.opengl.Window.undecorated"), db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getBorderlessWindow().isTrue(), Display.isResizable(), this.m == null ? null : this.m.getClass().getName());
        if (this.t.s && !SystemUtils.IS_OS_MAC_OSX && db.getInstance().getActiveModProfile().getBetterframesConfig().getBorderlessWindow().isTrue()) {
            this.T = true;
            System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");
            Display.setLocation((int)0, (int)0);
            Display.setResizable((boolean)false);
            this.au();
            if (this.m != null) {
                this.a(this.d, this.e);
            } else {
                this.ay();
                net.badlion.clientcommon.hooks.e.MinecraftHandleDisplayResize(this.d, this.e);
            }
            this.A.a("display_update");
            Display.update();
            this.A.b();
        } else if (this.t.s && !this.T && !SystemUtils.IS_OS_MAC_OSX) {
            this.q();
        }
        aBh.lt("fullscreen");
        try {
            Display.setVSyncEnabled((boolean)this.t.t);
        }
        catch (OpenGLException openGLException) {
            this.t.t = false;
            this.t.b();
        }
        try {
            System.setErr(printStream);
            if (cS2 != null) {
                cS2.flush();
                cS2.close();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            Keyboard.next();
        }
        catch (IllegalStateException illegalStateException) {
            ave.findBestDisplayMode();
        }
        this.l = new avn(this.t, new jy("textures/font/ascii_sga.png"), this.R, false);
        this.ay.a(this.k);
        this.ay.a(this.l);
        this.ay.a((bnj)new bnf());
        this.ay.a((bnj)new bne());
        mr.f.a(new ms(){

            public String a(String string) {
                try {
                    return String.format(string, avh.c(ave.this.t.af.i()));
                }
                catch (Exception exception) {
                    return "Error: " + exception.getLocalizedMessage();
                }
            }
        });
        aBh.lt("font");
        this.u = new avf();
        this.b("Pre startup");
        bfl.w();
        bfl.j(7425);
        bfl.a(1.0);
        bfl.j();
        bfl.c(515);
        bfl.d();
        bfl.a(516, 0.1f);
        bfl.e(1029);
        bfl.n(5889);
        bfl.D();
        bfl.n(5888);
        this.b("Startup");
        aBh.lt("gl-setup");
        this.aG = new bmh("textures");
        aBh.lt("texture-map");
        this.aP = new bou(this.aG);
        net.badlion.a.ad.a(this.aP);
        aBh.lt("model-manager");
        this.aG.a(this.t.J);
        this.R.a(bmh.g, this.aG);
        this.R.a(bmh.g);
        aBh.lt("startup-texture");
        this.aG.a(false, this.t.J > 0);
        this.ay.a(this.aP);
        aBh.lt("vanilla-model-manager");
        this.ab = new bjh(this.R, this.aP);
        this.aa = new biu(this.R, this.ab);
        this.ac = new bfn(this);
        this.ay.a(this.ab);
        this.o = new bfk(this, this.ay);
        this.ay.a(this.o);
        aBh.lt("entity-renderer");
        this.aQ = new bgd(this.aP.c(), this.t);
        this.ay.a(this.aQ);
        aBh.lt("block-render-dispatcher");
        this.g = new bfr(this);
        this.ay.a(this.g);
        aBh.lt("render-global");
        this.ay.a(new Q());
        this.p = new ayd(this);
        bfl.b(0, 0, this.d, this.e);
        this.j = new bec(this.f, this.R);
        this.b("Post startup");
        this.q = new avo(this);
        this.n = new avi(this);
        mk mk2 = new cR().a(LC.b("Loading Badlion Client {0}", "4.4"), this.finishedStarting, ml.GAME_INIT);
        db.getInstance().fI().a((yM)mk2, false);
        this.g.b();
        aBh.lt("finish-start-game");
        db.jZ = "";
    }

    private static void findBestDisplayMode() {
        ArrayList<DisplayMode> arrayList = new ArrayList<DisplayMode>();
        ave ave2 = ave.A();
        try {
            for (DisplayMode displayMode2 : Display.getAvailableDisplayModes()) {
                if (displayMode2.getWidth() != ave2.d || displayMode2.getHeight() != ave2.e || !displayMode2.isFullscreenCapable()) continue;
                arrayList.add(displayMode2);
            }
            arrayList.sort(Comparator.comparing(displayMode -> displayMode.getFrequency()));
            Collections.reverse(arrayList);
        }
        catch (Exception exception) {
            // empty catch block
        }
        boolean bl2 = false;
        for (DisplayMode displayMode3 : arrayList) {
            try {
                Display.setDisplayMode((DisplayMode)displayMode3);
                Keyboard.next();
            }
            catch (Throwable throwable) {
                continue;
            }
            ave2.d = Math.max(1, displayMode3.getWidth());
            ave2.e = Math.max(1, displayMode3.getHeight());
            bl2 = true;
            break;
        }
        if (!bl2) {
            db.jZ = String.format("Current Mode %s, fullscreen %b, valid modes %s", Display.getDisplayMode(), ave.A().T, Arrays.toString(arrayList.toArray()));
            Keyboard.next();
        }
    }

    public void onResourceLoadFinished() {
        if (!this.gameLoadFinished) {
            this.gameLoadFinished = true;
            if (Launch.quickLaunchWorld != null) {
                ato ato2;
                File file = new File(this.v, "saves");
                File file2 = new File(file, Launch.quickLaunchWorld);
                if (file2.exists() && file2.isDirectory() && (ato2 = this.an.c(file2.getName())) != null) {
                    this.a(file2.getName(), ato2.k(), null);
                    return;
                }
            } else if (Launch.quickLaunchServerIp != null) {
                this.a(new awz(new aPT(yQ.Aj()), this, new bde("Minecraft Server", Launch.FULL_ADDRESS, false)));
                return;
            }
            K.info("Loading Main Menu");
            this.a(new aPT(yQ.Aj()));
            K.info("Main Menu Loaded");
        }
    }

    private void an() {
        this.az.a((bnx)new boo(), bon.class);
        this.az.a((bnx)new boe(), bod.class);
        this.az.a((bnx)new bob(), boa.class);
        this.az.a((bnx)new bok(), boj.class);
        this.az.a((bnx)new boh(), bog.class);
    }

    private void ao() {
        this.aE = new bqo((Throwable)new bL("Twitch streams are no longer supported"));
    }

    private void ap() {
        Display.setResizable((boolean)true);
        try {
            Display.create((PixelFormat)new PixelFormat().withDepthBits(24));
        }
        catch (LWJGLException lWJGLException) {
            K.error("Couldn't set pixel format", (Throwable)lWJGLException);
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
            if (this.T && !SystemUtils.IS_OS_MAC_OSX) {
                this.au();
            }
            Display.create();
        }
    }

    private void aq() {
        if (this.T && !SystemUtils.IS_OS_MAC_OSX) {
            Display.setFullscreen((boolean)true);
            DisplayMode displayMode = Display.getDisplayMode();
            this.d = Math.max(1, displayMode.getWidth());
            this.e = Math.max(1, displayMode.getHeight());
        } else {
            Display.setDisplayMode((DisplayMode)new DisplayMode(this.d, this.e));
        }
    }

    public avl getTimer() {
        return this.Y;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void ar() {
        g.a a2 = g.a();
        if (a2 != g.a.d) {
            InputStream inputStream;
            InputStream inputStream2;
            block5: {
                inputStream2 = null;
                inputStream = null;
                try {
                    inputStream2 = this.aB.c(new jy("icons/icon_16x16.png"));
                    inputStream = this.aB.c(new jy("icons/icon_32x32.png"));
                    if (inputStream2 == null || inputStream == null) break block5;
                    Display.setIcon((ByteBuffer[])new ByteBuffer[]{this.a(inputStream2), this.a(inputStream)});
                }
                catch (IOException iOException) {
                    try {
                        K.error("Couldn't set icon", (Throwable)iOException);
                    }
                    catch (Throwable throwable) {
                        IOUtils.closeQuietly(inputStream2);
                        IOUtils.closeQuietly(inputStream);
                        throw throwable;
                    }
                    IOUtils.closeQuietly((InputStream)inputStream2);
                    IOUtils.closeQuietly(inputStream);
                }
            }
            IOUtils.closeQuietly((InputStream)inputStream2);
            IOUtils.closeQuietly((InputStream)inputStream);
        }
    }

    private static boolean as() {
        String[] stringArray;
        for (String string : stringArray = new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"}) {
            String string2 = System.getProperty(string);
            if (string2 == null || !string2.contains("64")) continue;
            return true;
        }
        return false;
    }

    public bfw b() {
        return this.aF;
    }

    public String c() {
        return this.al;
    }

    private void at() {
        Thread thread = new Thread("Timer hack thread"){

            @Override
            public void run() {
                while (ave.this.B) {
                    try {
                        Thread.sleep(Integer.MAX_VALUE);
                    }
                    catch (InterruptedException interruptedException) {}
                }
            }
        };
        thread.setDaemon(true);
        thread.start();
    }

    public void a(b b2) {
        this.V = true;
        this.W = b2;
    }

    public void c(b b2) {
        File file = new File(ave.A().v, "logs/blclient/crash-reports");
        File file2 = new File(file, "crash-" + ManagementFactory.getRuntimeMXBean().getName().split("@")[0] + "-client.txt");
        kb.a((String)b2.e());
        db.v(b2.d());
        if (b2.f() != null) {
            kb.a((String)("#@!@# Game crashed! Crash report saved to: #@!@# " + b2.f()));
            System.exit(-1);
        } else if (b2.a(file2)) {
            kb.a((String)("#@!@# Game crashed! Crash report saved to: #@!@# " + file2.getAbsolutePath()));
            System.exit(-1);
        } else {
            kb.a((String)"#@?@# Game crashed! Crash report could not be saved. #@?@#");
            System.exit(-2);
        }
    }

    public boolean d() {
        return this.aD.a() || this.t.aO;
    }

    public void e() {
        ArrayList arrayList = Lists.newArrayList(this.aA);
        Object object = this.aC.c().iterator();
        while (object.hasNext()) {
            bnm.a a2 = object.next();
            arrayList.add(a2.c());
        }
        if (this.aC.e() != null) {
            arrayList.add(this.aC.e());
        }
        try {
            this.ay.a(arrayList);
        }
        catch (RuntimeException runtimeException) {
            K.info("Caught error stitching, removing all assigned resourcepacks", (Throwable)runtimeException);
            arrayList.clear();
            arrayList.addAll(this.aA);
            this.aC.a(Collections.emptyList());
            this.ay.a(arrayList);
            this.t.k.clear();
            this.t.l.clear();
            this.t.b();
        }
        this.aD.a(arrayList);
        if (this.g != null) {
            this.g.a();
        }
        if (db.getInstance().getActiveModProfile() != null && ((awt)(object = db.getInstance().getActiveModProfile().getMotionBlur())).bkr()) {
            ((awt)object).bdQ();
        }
        net.badlion.a.G.resetCustomItems();
        net.badlion.clientcommon.hooks.n.Lc();
    }

    private ByteBuffer a(InputStream inputStream) {
        BufferedImage bufferedImage = ImageIO.read(inputStream);
        int[] nArray = bufferedImage.getRGB(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), null, 0, bufferedImage.getWidth());
        ByteBuffer byteBuffer = ByteBuffer.allocate(4 * nArray.length);
        for (int n2 : nArray) {
            byteBuffer.putInt(n2 << 8 | n2 >> 24 & 0xFF);
        }
        byteBuffer.flip();
        return byteBuffer;
    }

    private void au() {
        HashSet hashSet = Sets.newHashSet();
        Collections.addAll(hashSet, Display.getAvailableDisplayModes());
        DisplayMode displayMode = Display.getDesktopDisplayMode();
        if (!hashSet.contains(displayMode) && g.a() == g.a.d) {
            block2: for (DisplayMode displayMode2 : M) {
                boolean bl2 = true;
                for (DisplayMode displayMode3 : hashSet) {
                    if (displayMode3.getBitsPerPixel() != 32 || displayMode3.getWidth() != displayMode2.getWidth() || displayMode3.getHeight() != displayMode2.getHeight()) continue;
                    bl2 = false;
                    break;
                }
                if (bl2) continue;
                for (DisplayMode displayMode3 : hashSet) {
                    if (displayMode3.getBitsPerPixel() != 32 || displayMode3.getWidth() != displayMode2.getWidth() / 2 || displayMode3.getHeight() != displayMode2.getHeight() / 2) continue;
                    displayMode = displayMode3;
                    continue block2;
                }
            }
        }
        if (SystemUtils.IS_OS_WINDOWS) {
            try {
                Constructor constructor = DisplayMode.class.getDeclaredConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE);
                constructor.setAccessible(true);
                displayMode = (DisplayMode)constructor.newInstance(displayMode.getWidth(), displayMode.getHeight(), displayMode.getBitsPerPixel(), 0, displayMode.isFullscreenCapable());
            }
            catch (Exception exception) {
                K.warn("Failed to inject into display mode: " + exception.getMessage(), (Throwable)exception);
            }
        }
        Display.setDisplayMode((DisplayMode)displayMode);
        this.d = Math.max(1, displayMode.getWidth());
        this.e = Math.max(1, displayMode.getHeight());
    }

    private void a(bmj bmj2) {
        avr avr2 = new avr(this);
        int n2 = avr2.e();
        bfw bfw2 = new bfw(avr2.a() * n2, avr2.b() * n2, true);
        bfw2.a(false);
        bfl.n(5889);
        bfl.D();
        bfl.a(0.0, avr2.a(), avr2.b(), 0.0, 1000.0, 3000.0);
        bfl.n(5888);
        bfl.D();
        bfl.b(0.0f, 0.0f, -2000.0f);
        bfl.f();
        bfl.n();
        bfl.i();
        bfl.x();
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.f);
        bfd2.b(0.0, (double)this.e, 0.0).b(15, 15, 15, 255).d();
        bfd2.b((double)this.d, (double)this.e, 0.0).b(15, 15, 15, 255).d();
        bfd2.b((double)this.d, 0.0, 0.0).b(15, 15, 15, 255).d();
        bfd2.b(0.0, 0.0, 0.0).b(15, 15, 15, 255).d();
        bfx2.b();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.w();
        bfl.l();
        bfl.a(770, 771, 1, 0);
        int n3 = 232;
        int n4 = 64;
        int n5 = (avr2.a() - n3) / 2;
        int n6 = (avr2.b() - n4) / 2;
        jy jy2 = new jy("blc/textures/gui/badlion-client-30-logo.png");
        bmj2.a(jy2);
        bfd2.a(7, bms.i);
        bfd2.b((double)n5, (double)(n6 + n4), 0.0).a(0.0, 1.0).b(255, 255, 255, 255).d();
        bfd2.b((double)(n5 + n3), (double)(n6 + n4), 0.0).a(1.0, 1.0).b(255, 255, 255, 255).d();
        bfd2.b((double)(n5 + n3), (double)n6, 0.0).a(1.0, 0.0).b(255, 255, 255, 255).d();
        bfd2.b((double)n5, (double)n6, 0.0).a(0.0, 0.0).b(255, 255, 255, 255).d();
        bfx2.b();
        bfl.k();
        bfl.f();
        bfl.n();
        bfw2.e();
        bfw2.c(avr2.a() * n2, avr2.b() * n2);
        bfl.d();
        bfl.a(516, 0.1f);
        this.h();
    }

    public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11) {
        float f2 = 0.00390625f;
        float f3 = 0.00390625f;
        bfd bfd2 = bfx.a().c();
        bfd2.a(7, bms.i);
        bfd2.b((double)n2, (double)(n3 + n7), 0.0).a((float)n4 * f2, (float)(n5 + n7) * f3).b(n8, n9, n10, n11).d();
        bfd2.b((double)(n2 + n6), (double)(n3 + n7), 0.0).a((float)(n4 + n6) * f2, (float)(n5 + n7) * f3).b(n8, n9, n10, n11).d();
        bfd2.b((double)(n2 + n6), (double)n3, 0.0).a((float)(n4 + n6) * f2, (float)n5 * f3).b(n8, n9, n10, n11).d();
        bfd2.b((double)n2, (double)n3, 0.0).a((float)n4 * f2, (float)n5 * f3).b(n8, n9, n10, n11).d();
        bfx.a().b();
    }

    public atr f() {
        return this.an;
    }

    public void a(axu axu2) {
        boolean bl2;
        yQ.bc(false);
        if (axu2 instanceof aya) {
            this.m = null;
            if (!this.loadingScreenManager.isFinished()) {
                this.loadingScreenManager.abJ();
            }
            db.getInstance().fI().l(yQ.Aj());
            return;
        }
        if (this.m != null && !db.getInstance().getActiveModProfile().getSkyblockAddons().bgV.aHu()) {
            this.m.m();
            if (axu2 != null && this.m instanceof aPT) {
                ((aPT)this.m).bJy();
            }
        }
        if (Wrapper.getInstance().isPremium() && axu2 instanceof axh) {
            Wrapper.getInstance().updateConnection(false);
        }
        if (!(axu2 == null || !db.getInstance().fC().ayv() || axu2 instanceof cs || axu2 instanceof axn || axu2 instanceof aPT || this.m instanceof axn || this.m instanceof ayb || axu2 instanceof ayb)) {
            return;
        }
        if (this.loadingScreenManager.b(axu2) && !this.loadingScreenManager.isFinished()) {
            this.loadingScreenManager.abJ();
        }
        if (axu2 == null && this.f == null) {
            axu2 = new aPT(yQ.Aj());
        } else if (axu2 == null && this.h.bn() <= 0.0f) {
            Wrapper.getInstance().getActiveModProfile().passEvent(fw.rk);
            axu2 = new axe();
        }
        ais.bhd.n(axu2 == null, axu2 instanceof ayr);
        if (axu2 instanceof aya) {
            this.t.aC = false;
            this.q.d().a();
        }
        boolean bl3 = bl2 = db.getInstance().fI().zZ().size() > 1;
        if (axu2 == null && bl2 && db.getInstance().getActiveModProfile().getSkyblockAddons().bgV.aHu()) {
            axu2 = new aPT();
        }
        if (axu2 == null && bl2 && (db.getInstance().fI().r(ny.class) != null || db.getInstance().fI().r(nX.class) != null)) {
            axu2 = new aPT();
        }
        this.m = axu2;
        if (axu2 != null) {
            if (axu2 instanceof aPT) {
                ((aPT)axu2).bJx();
            }
            this.o();
            while (Mouse.next()) {
            }
            while (Keyboard.next()) {
            }
            avb.a();
            avr avr2 = new avr(this);
            int n2 = avr2.a();
            int n3 = avr2.b();
            axu2.a(this, n2, n3);
            this.r = false;
        } else {
            if (!db.getInstance().fC().wr().aBP()) {
                this.aH.e();
            }
            this.n();
            cV.eT();
        }
    }

    public void b(String string) {
        int n2;
        if (this.U && db.getInstance().getActiveModProfile().getBetterframesConfig().getCheckGlError().isTrue() && (n2 = GL11.glGetError()) != 0 && this.lastGlError < System.currentTimeMillis() - 3000L) {
            this.lastGlError = System.currentTimeMillis();
            String string2 = GLU.gluErrorString((int)n2);
            K.error("########## GL ERROR ##########");
            K.error("@ " + string);
            K.error(n2 + ": " + string2);
        }
    }

    public void g() {
        try {
            if (db.getInstance() != null) {
                db.getInstance().destroy();
            }
            this.aE.f();
            K.info("Stopping!");
            try {
                this.a((bdb)null);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.aH.d();
        }
        finally {
            Display.destroy();
            if (!this.V) {
                System.exit(0);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void av() {
        int n2;
        long l2 = System.nanoTime();
        this.A.a("root");
        dt.w("frametick");
        aDY.ay(l2);
        if (Display.isCreated() && Display.isCloseRequested()) {
            this.m();
        }
        boolean bl2 = false;
        afR afR2 = db.getInstance().fC();
        boolean bl3 = afR2.ayv();
        if (bl3) {
            if (afR2.ayt().isPaused() && !afR2.ayt().ayT()) {
                this.af = true;
                bl2 = true;
            }
            ahX ahX2 = afR2.wr().aBL();
            aga aga2 = afR2.ayt();
            if ((aga2.ayY() != null || aga2.ayX() != null) && this.f != null && ahX2 != null) {
                this.f.a((pk)((Object)ahX2), true);
            }
        }
        if (this.af && this.f != null) {
            float f2 = this.Y.c;
            this.normalSpeedTimer.a();
            this.Y.a();
            if (bl2) {
                ahU.cU(this.Y.c);
            }
            this.Y.c = f2;
        } else {
            this.normalSpeedTimer.a();
            this.Y.a();
            if (db.getInstance().fC().ayt().ayU()) {
                this.Y.c = ahU.lY();
            }
        }
        this.A.a("scheduledExecutables");
        dt.w("scheduledTasks");
        dt.w("sync");
        Queue<FutureTask<?>> queue = this.aM;
        synchronized (queue) {
            dt.x("sync");
            dt.w("process");
            while (!this.aM.isEmpty()) {
                g.a(this.aM.poll(), (Logger)K);
            }
            dt.x("process");
        }
        dt.x("scheduledTasks");
        this.A.b();
        long l3 = System.nanoTime();
        this.A.a("tick");
        if (!Wrapper.getInstance().frameTick()) {
            dt.x("frametick");
            return;
        }
        dt.x("frametick");
        dt.w("tick");
        Iterator<avb> iterator = avb.getKeybindArray().iterator();
        while (iterator.hasNext()) {
            avb avb2;
            avb avb3 = avb2 = iterator.next();
            Object object = avb.getHash().a(avb3.i());
            avb avb4 = (avb)object;
            if (avb4 == null) {
                avb.b();
                continue;
            }
            if (avb4.i() == avb3.i()) continue;
            avb.b();
        }
        db.getInstance().fI().zS();
        if (bl3 && (double)this.Y.d != 1.0) {
            for (int i2 = 0; i2 < this.normalSpeedTimer.b; ++i2) {
                dt.w("input-tick");
                this.runInputTick();
                dt.x("input-tick");
            }
        }
        if (!db.getInstance().fC().ayt().ayU()) {
            for (n2 = 0; n2 < this.Y.b; ++n2) {
                dt.w("run-tick");
                this.s();
                db.getInstance().postTick();
                dt.x("run-tick");
            }
        } else {
            n2 = this.af;
            this.af = true;
            for (int i3 = 0; i3 < this.Y.b; ++i3) {
                dt.w("run-tick");
                this.s();
                db.getInstance().postTick();
                dt.x("run-tick");
            }
            this.af = n2;
        }
        dt.x("tick");
        dt.w("render");
        this.A.c("preRenderErrors");
        long l4 = System.nanoTime() - l3;
        this.b("Pre render");
        this.A.c("sound");
        this.aH.a(this.h, this.Y.c);
        this.A.b();
        this.A.a("render");
        bfl.E();
        bfl.m(16640);
        this.aF.a(true);
        this.A.a("display");
        bfl.w();
        if (this.h != null && this.h.aj()) {
            this.t.aB = 0;
        }
        this.A.b();
        if (!this.r) {
            this.A.c("gameRenderer");
            dt.w("entityrenderer");
            this.o.a(this.Y.c, l2);
            dt.x("entityrenderer");
            this.A.b();
            dt.w("menus");
            db.getInstance().fI().render();
            dt.x("menus");
        }
        this.A.b();
        if (this.t.aC && this.t.aD && !this.t.aA) {
            if (!this.A.a) {
                this.A.a();
            }
            this.A.a = true;
            this.a(l4);
        } else {
            this.A.a = false;
            this.J = System.nanoTime();
        }
        if (!sv.No) {
            this.aF.e();
            bfl.F();
            bfl.E();
            this.aF.c(this.d, this.e);
            bfl.F();
            bfl.E();
        }
        dt.x("render");
        dt.w("end-render");
        dt.w("Render stream");
        this.o.b(this.Y.c);
        dt.x("Render stream");
        bfl.F();
        this.A.a("root");
        dt.w("Update display");
        this.h();
        dt.x("Update display");
        this.A.a("stream");
        this.A.a("update");
        this.aE.g();
        this.A.c("submit");
        this.aE.h();
        this.A.b();
        this.A.b();
        dt.w("glError");
        this.b("Post render");
        dt.x("glError");
        dt.w("Debug Loop");
        ++this.I;
        this.af = this.F() && this.m != null && this.m.d() && !this.aj.b();
        long l5 = System.nanoTime();
        this.y.a(l5 - this.z);
        this.z = l5;
        while (ave.J() >= this.H + 1000L) {
            ao = this.I;
            Object[] objectArray = new Object[8];
            objectArray[0] = ao;
            objectArray[1] = bht.a;
            objectArray[2] = bht.a != 1 ? "s" : "";
            objectArray[3] = (float)this.t.g == avh.a.i.f() ? "inf" : Integer.valueOf(this.t.g);
            objectArray[4] = this.t.t ? " vsync" : "";
            Object object = objectArray[5] = this.t.i ? "" : " fast";
            objectArray[6] = this.t.h == 0 ? "" : (this.t.h == 1 ? " fast-clouds" : " fancy-clouds");
            objectArray[7] = bqs.f() ? " vbo" : "";
            this.C = String.format("%d fps (%d chunk update%s) T: %s%s%s%s%s", objectArray);
            bht.a = 0;
            this.H += 1000L;
            this.I = 0;
            this.Z.b();
            if (this.Z.d()) continue;
            this.Z.a();
        }
        dt.x("Debug loop");
        dt.x("end-render");
        dt.w("fps-limit");
        if (this.k()) {
            this.A.a("fpslimit_wait");
            Display.sync((int)this.j());
            this.A.b();
        }
        dt.x("fps-limit");
        this.A.b();
    }

    public void h() {
        this.A.a("display_update");
        Display.update();
        this.A.b();
        this.i();
    }

    protected void i() {
        if (!this.T && Display.wasResized()) {
            int n2 = this.d;
            int n3 = this.e;
            this.d = Display.getWidth();
            this.e = Display.getHeight();
            if (this.d != n2 || this.e != n3) {
                if (this.d <= 0) {
                    this.d = 1;
                }
                if (this.e <= 0) {
                    this.e = 1;
                }
                this.a(this.d, this.e);
            }
        }
    }

    public int j() {
        int n2 = dF.getUnfocusedFPSLimit();
        if (n2 != -1 && !Display.isActive()) {
            return Math.min(this.t.g, n2);
        }
        if (this.f == null && this.m != null) {
            return 120;
        }
        return this.t.g;
    }

    public boolean k() {
        return (float)this.j() < avh.a.i.f();
    }

    public void l() {
        try {
            b = new byte[0];
            this.g.k();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            System.gc();
            if (this.f != null) {
                this.f.H();
            }
            this.a((bdb)null);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        System.gc();
    }

    private void b(int n2) {
        List<nt.a> list = this.A.b(this.aR);
        if (list != null && !list.isEmpty()) {
            nt.a a2 = list.remove(0);
            if (n2 == 0) {
                int n3;
                if (a2.c.length() > 0 && (n3 = this.aR.lastIndexOf(".")) >= 0) {
                    this.aR = this.aR.substring(0, n3);
                }
            } else if (--n2 < list.size() && !list.get((int)n2).c.equals("unspecified")) {
                if (this.aR.length() > 0) {
                    this.aR = this.aR + ".";
                }
                this.aR = this.aR + list.get((int)n2).c;
            }
        }
    }

    private void a(long l2) {
        if (this.A.a) {
            int n2;
            int n3;
            Object object;
            List<nt.a> list = this.A.b(this.aR);
            nt.a a2 = list.remove(0);
            bfl.m(256);
            bfl.n(5889);
            bfl.g();
            bfl.D();
            bfl.a(0.0, this.d, this.e, 0.0, 1000.0, 3000.0);
            bfl.n(5888);
            bfl.D();
            bfl.b(0.0f, 0.0f, -2000.0f);
            GL11.glLineWidth((float)1.0f);
            bfl.x();
            bfx bfx2 = bfx.a();
            bfd bfd2 = bfx2.c();
            int n4 = 160;
            int n5 = this.d - n4 - 10;
            int n6 = this.e - n4 * 2;
            bfl.l();
            bfd2.a(7, bms.f);
            bfd2.b((double)((float)n5 - (float)n4 * 1.1f), (double)((float)n6 - (float)n4 * 0.6f - 16.0f), 0.0).b(200, 0, 0, 0).d();
            bfd2.b((double)((float)n5 - (float)n4 * 1.1f), (double)(n6 + n4 * 2), 0.0).b(200, 0, 0, 0).d();
            bfd2.b((double)((float)n5 + (float)n4 * 1.1f), (double)(n6 + n4 * 2), 0.0).b(200, 0, 0, 0).d();
            bfd2.b((double)((float)n5 + (float)n4 * 1.1f), (double)((float)n6 - (float)n4 * 0.6f - 16.0f), 0.0).b(200, 0, 0, 0).d();
            bfx2.b();
            bfl.k();
            double d2 = 0.0;
            for (int i2 = 0; i2 < list.size(); ++i2) {
                float f2;
                float f3;
                float f4;
                int n7;
                object = list.get(i2);
                n3 = ns.c((double)(((nt.a)object).a / 4.0)) + 1;
                bfd2.a(6, bms.f);
                n2 = ((nt.a)object).a();
                int n8 = n2 >> 16 & 0xFF;
                int n9 = n2 >> 8 & 0xFF;
                int n10 = n2 & 0xFF;
                bfd2.b((double)n5, (double)n6, 0.0).b(n8, n9, n10, 255).d();
                for (n7 = n3; n7 >= 0; --n7) {
                    f4 = (float)((d2 + ((nt.a)object).a * (double)n7 / (double)n3) * Math.PI * 2.0 / 100.0);
                    f3 = ns.a((float)f4) * (float)n4;
                    f2 = ns.b((float)f4) * (float)n4 * 0.5f;
                    bfd2.b((double)((float)n5 + f3), (double)((float)n6 - f2), 0.0).b(n8, n9, n10, 255).d();
                }
                bfx2.b();
                bfd2.a(5, bms.f);
                for (n7 = n3; n7 >= 0; --n7) {
                    f4 = (float)((d2 + ((nt.a)object).a * (double)n7 / (double)n3) * Math.PI * 2.0 / 100.0);
                    f3 = ns.a((float)f4) * (float)n4;
                    f2 = ns.b((float)f4) * (float)n4 * 0.5f;
                    bfd2.b((double)((float)n5 + f3), (double)((float)n6 - f2), 0.0).b(n8 >> 1, n9 >> 1, n10 >> 1, 255).d();
                    bfd2.b((double)((float)n5 + f3), (double)((float)n6 - f2 + 10.0f), 0.0).b(n8 >> 1, n9 >> 1, n10 >> 1, 255).d();
                }
                bfx2.b();
                d2 += ((nt.a)object).a;
            }
            DecimalFormat decimalFormat = new DecimalFormat("##0.00");
            bfl.w();
            object = "";
            if (!a2.c.equals("unspecified")) {
                object = (String)object + "[0] ";
            }
            object = a2.c.length() == 0 ? (String)object + "ROOT " : (String)object + a2.c + " ";
            n3 = 0xFFFFFF;
            this.k.a((String)object, (float)(n5 - n4), (float)(n6 - n4 / 2 - 16), n3);
            object = decimalFormat.format(a2.b) + "%";
            this.k.a((String)object, (float)(n5 + n4 - this.k.a((String)object)), (float)(n6 - n4 / 2 - 16), n3);
            for (n2 = 0; n2 < list.size(); ++n2) {
                nt.a a3 = list.get(n2);
                String string = "";
                string = a3.c.equals("unspecified") ? string + "[?] " : string + "[" + (n2 + 1) + "] ";
                string = string + a3.c;
                this.k.a(string, (float)(n5 - n4), (float)(n6 + n4 / 2 + n2 * 8 + 20), a3.a());
                string = decimalFormat.format(a3.a) + "%";
                this.k.a(string, (float)(n5 + n4 - 50 - this.k.a(string)), (float)(n6 + n4 / 2 + n2 * 8 + 20), a3.a());
                string = decimalFormat.format(a3.b) + "%";
                this.k.a(string, (float)(n5 + n4 - this.k.a(string)), (float)(n6 + n4 / 2 + n2 * 8 + 20), a3.a());
            }
        }
    }

    public void m() {
        this.B = false;
    }

    public void n() {
        if (Display.isActive() && !this.w) {
            this.w = true;
            this.u.a();
            this.a((axu)null);
            this.ag = 10000;
        }
    }

    public void o() {
        if (this.w) {
            avb.a();
            this.w = false;
            this.u.b();
        }
    }

    public void p() {
        if (this.m == null) {
            if (db.getInstance().fC().wr().aBP()) {
                db.getInstance().fI().l(hS.class);
                return;
            }
            boolean bl2 = db.eX() && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getLiteShowVanillaEscapeMenu().booleanValue();
            Class clazz = bl2 ? hL.class : hm.class;
            db.getInstance().fI().k(clazz);
            if (this.F() && !this.aj.b()) {
                this.aH.a();
            }
        }
    }

    private void b(boolean bl2) {
        if (!bl2) {
            this.ag = 0;
        }
        if (this.ag <= 0 && !this.h.bS()) {
            if (!this.forceRemoveReset && bl2 && this.s != null && this.s.a == auh.a.b) {
                cj cj2 = this.s.a();
                if (this.f.p(cj2).c().t() != arm.a && this.c.c(cj2, this.s.b)) {
                    this.j.a(cj2, this.s.b);
                    this.h.bw();
                }
            } else {
                this.c.c();
            }
        }
        this.forceRemoveReset = false;
    }

    private void aw() {
        block11: {
            block9: {
                block10: {
                    boolean bl2;
                    if (!db.jE.hz(true)) {
                        return;
                    }
                    eS eS2 = new eS(this.t.ai.i() + 100);
                    Yl yl2 = db.getInstance().getActiveModProfile();
                    yl2.passEvent(eS2);
                    if (eS2.isCancelled()) {
                        return;
                    }
                    boolean bl3 = bl2 = this.ag > 0 && this.s != null && this.s.a != auh.a.b && yl2.getAnimations().bcX().isTrue();
                    if (this.ag > 0 && !bl2) break block9;
                    this.h.bw();
                    if (this.s != null) break block10;
                    K.error("Null returned as 'hitResult', this shouldn't happen!");
                    if (this.c.g()) {
                        this.ag = 10;
                    }
                    break block11;
                }
                switch (this.s.a) {
                    case c: {
                        this.c.a(this.h, this.s.d);
                        break;
                    }
                    case b: {
                        cj cj2 = this.s.a();
                        if (!this.legacyUsing && this.f.p(cj2).c().t() != arm.a) {
                            this.c.b(cj2, this.s.b);
                            break;
                        }
                    }
                    default: {
                        if (this.c.g()) {
                            this.ag = 10;
                            break;
                        }
                        break block11;
                    }
                }
                break block11;
            }
            net.badlion.a.R.fakeSwingItem(this.h);
        }
    }

    private void ax() {
        if (!this.c.m() || this.forceRemoveReset) {
            zx zx2;
            if (ais.bhd.aEU()) {
                return;
            }
            this.ap = 4;
            boolean bl2 = true;
            zx zx3 = this.h.bi.h();
            if (this.s == null) {
                K.warn("Null returned as 'hitResult', this shouldn't happen!");
            } else {
                switch (this.s.a) {
                    case c: {
                        if (this.c.a((wn)this.h, this.s.d, this.s)) {
                            bl2 = false;
                            break;
                        }
                        if (!this.c.b(this.h, this.s.d)) break;
                        bl2 = false;
                        break;
                    }
                    case b: {
                        int n2;
                        zx2 = this.s.a();
                        if (this.f.p((cj)zx2).c().t() == arm.a) break;
                        int n3 = n2 = zx3 != null ? zx3.b : 0;
                        if (this.c.a(this.h, this.f, zx3, (cj)zx2, this.s.b, this.s.c)) {
                            bl2 = false;
                            this.h.bw();
                        }
                        if (zx3 == null) {
                            return;
                        }
                        if (zx3.b == 0) {
                            this.h.bi.a[this.h.bi.c] = null;
                            break;
                        }
                        if (zx3.b == n2 && !this.c.h()) break;
                        this.o.c.b();
                    }
                }
            }
            if (bl2 && (zx2 = this.h.bi.h()) != null && this.c.a((wn)this.h, this.f, zx2)) {
                this.o.c.c();
            }
        }
    }

    public void q() {
        try {
            this.t.s = this.T = !this.T;
            K.info("Toggling fullscreen: " + this.T);
            if (SystemUtils.IS_OS_MAC_OSX) {
                return;
            }
            if (this.T) {
                Display.setDisplayMode((DisplayMode)new DisplayMode(this.d + 10, this.e + 10));
                this.au();
                this.d = Display.getDisplayMode().getWidth();
                this.e = Display.getDisplayMode().getHeight();
                if (this.d <= 0) {
                    this.d = 1;
                }
                if (this.e <= 0) {
                    this.e = 1;
                }
            } else {
                Display.setDisplayMode((DisplayMode)new DisplayMode(this.ah, this.ai));
                this.d = this.ah;
                this.e = this.ai;
                if (this.d <= 0) {
                    this.d = 1;
                }
                if (this.e <= 0) {
                    this.e = 1;
                }
            }
            db.jZ = db.jZ + "Fullscreen update: (" + this.T + ", " + Display.getDesktopDisplayMode() + ", " + Display.getDisplayMode() + ')';
            if (this.m != null) {
                this.a(this.d, this.e);
            } else {
                this.ay();
                net.badlion.clientcommon.hooks.e.MinecraftHandleDisplayResize(this.d, this.e);
            }
            Display.setFullscreen((boolean)this.T);
            if (!this.T) {
                Display.setResizable((boolean)false);
                Display.setResizable((boolean)true);
            }
            Display.setVSyncEnabled((boolean)this.t.t);
            this.h();
        }
        catch (Exception exception) {
            K.error("Couldn't toggle fullscreen", (Throwable)exception);
        }
        try {
            Wrapper.getInstance().handleFullScreen();
        }
        catch (LWJGLException lWJGLException) {
            lWJGLException.printStackTrace();
        }
    }

    public void frameResize(int n2, int n3) {
        if (!bqs.i()) {
            return;
        }
        if (!this.customFrameBufferSize) {
            this.windowWidth = this.d;
            this.windowHeight = this.e;
        }
        this.a(n2, n3);
        this.customFrameBufferSize = true;
    }

    public void privateResize(int n2, int n3) {
        Object object;
        this.d = Math.max(1, n2);
        this.e = Math.max(1, n3);
        if (this.m != null) {
            object = new avr(this);
            this.m.b(this, ((avr)object).a(), ((avr)object).b());
        }
        if ((object = db.getInstance().fI().r(sv.class)) != null) {
            ((yM)object).I(n2, n3);
        }
    }

    public void frameReset() {
        if (!bqs.i()) {
            return;
        }
        if (this.customFrameBufferSize) {
            this.a(this.windowWidth, this.windowHeight);
        }
    }

    private void a(int n2, int n3) {
        this.customFrameBufferSize = false;
        this.d = Math.max(1, n2);
        this.e = Math.max(1, n3);
        if (this.m != null) {
            avr avr2 = new avr(this);
            this.m.b(this, avr2.a(), avr2.b());
        }
        net.badlion.clientcommon.hooks.e.MinecraftHandleDisplayResize(this.d, this.e);
        this.n = new avi(this);
        this.n.a(bnq.a((String)"menu.loadingLevel", (Object[])new Object[0]));
        this.ay();
    }

    private void ay() {
        this.aF.a(this.d, this.e);
        if (this.o != null) {
            this.o.a(this.d, this.e);
        }
    }

    public bpv r() {
        return this.aI;
    }

    public void runInputTick() {
        if (this.m != null) {
            this.ag = 10000;
        }
        if (this.m != null) {
            try {
                this.m.p();
            }
            catch (Throwable throwable) {
                b b2 = b.a(throwable, "Updating screen events");
                c c2 = b2.a("Affected screen");
                c2.a("Screen name", (Callable)new Callable<String>(){

                    public String a() {
                        return ave.this.m.getClass().getCanonicalName();
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.a();
                    }
                });
                throw new e(b2);
            }
            if (this.m != null) {
                try {
                    this.m.e();
                }
                catch (Throwable throwable) {
                    b b3 = b.a(throwable, "Ticking screen");
                    c c3 = b3.a("Affected screen");
                    c3.a("Screen name", (Callable)new Callable<String>(){

                        public String a() {
                            return ave.this.m.getClass().getCanonicalName();
                        }

                        @Override
                        public /* synthetic */ Object call() {
                            return this.a();
                        }
                    });
                    throw new e(b3);
                }
            }
        }
        if (this.m == null || this.m.p) {
            int n2;
            int n3;
            this.A.c("mouse");
            dt.w("mouse");
            while (Mouse.next()) {
                long l2;
                dt.w("menu-mouse");
                if (Mouse.getEventButtonState()) {
                    db.getInstance().fI().p(Mouse.getX(), this.e - Mouse.getY(), Mouse.getEventButton());
                }
                db.getInstance().fI().G(Mouse.getX(), this.e - Mouse.getY());
                n3 = db.minecraft.Vo();
                if (n3 != 0) {
                    db.getInstance().fI().aC(n3);
                }
                dt.x("menu-mouse");
                int n4 = Mouse.getEventButton();
                avb.a(n4 - 100, Mouse.getEventButtonState());
                if (Mouse.getEventButtonState()) {
                    if (this.h != null && this.h.v() && n4 == 2) {
                        this.q.g().b();
                    } else {
                        avb.a(n4 - 100);
                    }
                }
                if ((l2 = ave.J() - this.x) > 200L) continue;
                n2 = Mouse.getEventDWheel();
                if (n2 != 0) {
                    if (this.h != null && this.h.v()) {
                        int n5 = n2 = n2 < 0 ? -1 : 1;
                        if (this.q.g().a()) {
                            this.q.g().b(-n2);
                        } else if (db.getInstance().getActiveModProfile().getZoom().A(n2)) {
                            float f2 = ns.a((float)(this.h.bA.a() + (float)n2 * 0.005f), (float)0.0f, (float)0.2f);
                            this.h.bA.a(f2);
                        }
                    } else if (db.getInstance().getActiveModProfile().getZoom().A(n2) && !dF.isScrollingDisabled()) {
                        this.h.bi.d(n2);
                    }
                }
                if (this.m == null) {
                    if (this.w || !Mouse.getEventButtonState()) continue;
                    this.n();
                    continue;
                }
                if (this.m == null) continue;
                this.m.k();
            }
            if (this.ag > 0) {
                --this.ag;
            }
            dt.x("mouse");
            this.A.c("keyboard");
            dt.w("keyboard");
            block5: while (Keyboard.next()) {
                dt.w("blc-keyboard");
                n3 = db.getInstance().fI().a(Keyboard.getEventKey(), Keyboard.getEventCharacter(), Keyboard.getEventKeyState()) ? 1 : 0;
                if (n3 != 0 && !db.getInstance().fC().ayv()) {
                    for (yM yM2 : db.getInstance().fI().zZ()) {
                        if (!yM2.zu() && !(yM2 instanceof im)) continue;
                        continue block5;
                    }
                }
                dt.x("blc-keyboard");
                int n6 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
                avb.a(n6, Keyboard.getEventKeyState());
                if (db.jI.mf()) {
                    db.jI.mg();
                    continue;
                }
                if (Keyboard.getEventKeyState()) {
                    avb.a(n6);
                }
                if (this.ax > 0L) {
                    if (ave.J() - this.ax >= 6000L) {
                        throw new e(new b("Manually triggered debug crash", new Throwable()));
                    }
                    if (!Keyboard.isKeyDown((int)46) || !Keyboard.isKeyDown((int)61)) {
                        this.ax = -1L;
                    }
                } else if (Keyboard.isKeyDown((int)46) && Keyboard.isKeyDown((int)61)) {
                    this.ax = ave.J();
                }
                this.Z();
                if (!Keyboard.getEventKeyState()) continue;
                if (n6 == 62 && this.o != null) {
                    this.o.c();
                }
                if (this.m != null) {
                    this.m.l();
                } else {
                    if (n6 == 1 && !db.getInstance().eY().bsE().aA(500L)) {
                        this.p();
                    }
                    if (n6 == 32 && Keyboard.isKeyDown((int)61) && this.q != null) {
                        this.q.d().a();
                    }
                    if (n6 == 31 && Keyboard.isKeyDown((int)61)) {
                        db.jg.cT();
                    }
                    if (n6 != 17 || Keyboard.isKeyDown((int)61)) {
                        // empty if block
                    }
                    if (n6 != 18 || Keyboard.isKeyDown((int)61)) {
                        // empty if block
                    }
                    if (n6 != 47 || Keyboard.isKeyDown((int)61)) {
                        // empty if block
                    }
                    if (n6 != 38 || Keyboard.isKeyDown((int)61)) {
                        // empty if block
                    }
                    if (n6 != 22 || Keyboard.isKeyDown((int)61)) {
                        // empty if block
                    }
                    if (n6 == 20 && Keyboard.isKeyDown((int)61)) {
                        db.jg.cT();
                    }
                    if (n6 == 33 && Keyboard.isKeyDown((int)61)) {
                        this.t.a(avh.a.f, axu.r() ? -1 : 1);
                    }
                    if (n6 == 30 && Keyboard.isKeyDown((int)61)) {
                        this.g.a();
                    }
                    if (n6 == 35 && Keyboard.isKeyDown((int)61)) {
                        this.t.y = !this.t.y;
                        this.t.b();
                    }
                    if (n6 == 48 && Keyboard.isKeyDown((int)61)) {
                        db.getInstance().getActiveModProfile().getHitboxes().toggle();
                    }
                    if (n6 == 34 && Keyboard.isKeyDown((int)61)) {
                        db.getInstance().getActiveModProfile().getChunkBorders().toggle();
                    }
                    if (n6 == 25 && Keyboard.isKeyDown((int)61)) {
                        this.t.z = !this.t.z;
                        this.t.b();
                    }
                    if (n6 == 59) {
                        boolean bl2 = this.t.aA = !this.t.aA;
                    }
                    if (n6 == 61) {
                        this.t.aC = !this.t.aC;
                        this.t.aD = axu.r();
                        this.t.aE = axu.s();
                    }
                }
                if (!this.t.aC || !this.t.aD) continue;
                if (n6 == 11) {
                    this.b(0);
                }
                for (int i2 = 0; i2 < 9; ++i2) {
                    if (n6 != 2 + i2) continue;
                    this.b(i2 + 1);
                }
            }
            dt.x("keyboard");
            avb avb2 = this.t.ai;
            avb avb3 = this.t.ag;
            if (this.simSwinging) {
                int n7;
                int n8 = this.h.a(pe.e) ? 6 - (1 + this.h.b(pe.e).c()) : (n7 = this.h.a(pe.f) ? 6 + (1 + this.h.b(pe.f).c()) * 2 : 6);
                if (!this.h.ar || this.h.as >= n7 / 2 || this.h.as < 0) {
                    this.h.as = -1;
                    this.h.ar = true;
                }
            }
            boolean bl3 = avb2.i() < 0 ? Mouse.isButtonDown((int)(100 + avb2.i())) : Keyboard.isKeyDown((int)avb2.i());
            boolean bl4 = avb3.i() < 0 ? Mouse.isButtonDown((int)(100 + avb3.i())) : Keyboard.isKeyDown((int)avb3.i());
            if (bl3 && bl4 && this.c.m() && net.badlion.a.G.hasLegacyBlockAnimation()) {
                this.forceRemoveReset = true;
            }
            if (this.s == null || !this.s.a.equals((Object)auh.a.b)) {
                bl3 = false;
            }
            if (!bl3 || !this.h.bS()) {
                this.simSwinging = false;
            }
            if (bl3 && this.h.bS() && this.s != null && this.s.a.equals((Object)auh.a.b) && !this.h.bQ().m().equals((Object)aba.a) && net.badlion.a.G.hasLegacyBlockAnimation()) {
                this.simSwinging = true;
            }
            for (n2 = 0; n2 < 9; ++n2) {
                if (!this.t.aw[n2].f()) continue;
                if (this.h.v()) {
                    this.q.g().a(n2);
                    continue;
                }
                this.h.bi.c = n2;
            }
            while (this.t.ao.f()) {
                if (db.getInstance().getActiveModProfile().getPerspective().isEnabled() && db.getInstance().getActiveModProfile().getPerspective().getToggleKeybind().a(this.t.ao.i(), false, false, false)) continue;
                ++this.t.aB;
                if (this.t.aB > 2) {
                    if (db.getInstance().getActiveModProfile().getPerspective().isEnabled() && db.getInstance().getActiveModProfile().getPerspective().isF5MenuOption()) {
                        if (this.t.aB > 3) {
                            this.t.aB = 0;
                        }
                    } else {
                        this.t.aB = 0;
                    }
                }
                if (!net.badlion.clientcommon.util.E.isRunning()) {
                    if (this.t.aB == 0) {
                        this.o.a(this.ac());
                    } else if (this.t.aB == 1) {
                        this.o.a((pk)null);
                    }
                }
                this.g.m();
            }
            while (this.t.ap.f()) {
                this.t.aG = !this.t.aG;
            }
            int n9 = n2 = this.t.m != wn.b.c ? 1 : 0;
            while (this.t.af.f()) {
                if (this.c.j()) {
                    this.h.u();
                    continue;
                }
                this.u().a((ff)new ig(ig.a.c));
                this.a(new azc(this.h));
            }
            while (this.t.ah.f()) {
                if (this.h.v()) continue;
                this.h.a(axu.q());
            }
            while (this.t.ak.f() && n2 != 0) {
                if (db.getInstance().fC().ayv()) {
                    this.a(new cs());
                    continue;
                }
                this.a(new awv());
            }
            if (this.m == null && this.t.am.f() && n2 != 0) {
                this.a(new awv("/"));
            }
            if (this.h.bS()) {
                if (!this.t.ag.d()) {
                    this.c.c(this.h);
                }
                while (this.t.ai.f()) {
                    if (!db.jE.hz(true)) continue;
                    eN eN2 = new eN(0);
                    db.getInstance().getActiveModProfile().passEvent(eN2);
                }
                while (this.t.ag.f()) {
                    if (!db.jE.hz(false)) continue;
                    eN eN3 = new eN(1);
                    db.getInstance().getActiveModProfile().passEvent(eN3);
                }
                while (this.t.aj.f()) {
                    eN eN4 = new eN(2);
                    db.getInstance().getActiveModProfile().passEvent(eN4);
                }
            } else {
                boolean bl5 = this.legacyUsing = net.badlion.a.G.hasLegacyBlockAnimation() && bl4 && !this.c.m();
                while (this.t.ai.f()) {
                    this.aw();
                }
                while (this.t.ag.f()) {
                    if (!db.jE.hz(false)) continue;
                    eS eS2 = new eS(this.t.ag.i() + 100);
                    db.getInstance().getActiveModProfile().passEvent(eS2);
                    int n10 = this.h.bi.c;
                    if (n10 >= 0 && n10 < 9 && this.h.bi.a[n10] != null) {
                        this.h.controller.v(0);
                    }
                    this.ax();
                }
                while (this.t.aj.f()) {
                    this.az();
                }
            }
            if (this.t.ag.d() && this.ap == 0 && !this.h.bS()) {
                this.ax();
            }
            this.b(this.m == null && this.t.ai.d() && this.w && !db.getInstance().eY().bsE().aA(500L));
        }
    }

    public void s() {
        db.getInstance().fz();
        if (this.ap > 0) {
            --this.ap;
        }
        this.A.a("gui");
        dt.w("gui-tick");
        if (!this.af) {
            this.q.c();
        }
        dt.x("gui-tick");
        this.A.b();
        this.o.a(1.0f);
        this.A.a("gameMode");
        if (!this.af && this.f != null) {
            this.c.e();
        }
        this.A.c("textures");
        dt.w("texture-tick");
        if (!this.af) {
            this.R.e();
        }
        dt.x("texture-tick");
        if (this.m == null && this.h != null) {
            if (this.h.bn() <= 0.0f) {
                this.a((axu)null);
            } else if (this.h.bJ() && this.f != null) {
                this.a(new axk());
            }
        } else if (this.m != null && this.m instanceof axk && !this.h.bJ()) {
            this.a((axu)null);
            yQ.bc(false);
        }
        if (!db.getInstance().fC().ayv() || (double)this.Y.d == 1.0) {
            dt.w("input-tick");
            this.runInputTick();
            dt.x("input-tick");
        }
        if (this.f != null) {
            if (this.h != null) {
                ++this.as;
                if (this.as == 30) {
                    this.as = 0;
                    this.f.h(this.h);
                }
            }
            this.A.c("gameRenderer");
            if (!this.af) {
                dt.w("mc-update-gamerender");
                this.o.e();
                dt.x("mc-update-gamerender");
            }
            this.A.c("levelRenderer");
            if (!this.af) {
                dt.w("mc-clouds");
                this.g.j();
                dt.x("mc-clouds");
            }
            this.A.c("level");
            if (!this.af) {
                dt.w("mc-update-entities");
                if (this.f.ac() > 0) {
                    this.f.d(this.f.ac() - 1);
                }
                this.f.i();
                dt.x("mc-update-entities");
            }
        } else if (this.o.a()) {
            this.o.b();
        }
        if (!this.af || asI.bbl()) {
            dt.w("mc-sound");
            this.aI.c();
            this.aH.c();
            dt.x("mc-sound");
        }
        if (this.f != null) {
            if (!this.af) {
                this.f.a(this.f.aa() != oj.a, true);
                try {
                    dt.w("mc-world-tick");
                    this.f.c();
                    dt.x("mc-world-tick");
                }
                catch (Throwable throwable) {
                    b b2 = b.a(throwable, "Exception in world tick");
                    if (this.f == null) {
                        c c2 = b2.a("Affected level");
                        c2.a("Problem", (Object)"Level is null!");
                    } else {
                        this.f.a(b2);
                    }
                    throw new e(b2);
                }
            }
            this.A.c("animateTick");
            if (!this.af && this.f != null) {
                dt.w("mc-void-fog");
                this.f.b(ns.c((double)this.h.s), ns.c((double)this.h.t), ns.c((double)this.h.u));
                dt.x("mc-void-fog");
            }
            this.A.c("particles");
            if (!this.af) {
                dt.w("mc-particles");
                this.j.a();
                dt.x("mc-particles");
            }
        } else if (this.av != null) {
            this.A.c("pendingConnection");
            dt.w("mc-packets");
            this.av.a();
            dt.x("mc-packets");
        }
        this.A.b();
        this.x = ave.J();
    }

    public void a(String string, String string2, adp adp2) {
        Object object;
        db.jE.reset();
        this.a((bdb)null);
        System.gc();
        atp atp2 = this.an.a(string, false);
        ato ato2 = atp2.d();
        if (ato2 == null && adp2 != null) {
            ato2 = new ato(adp2, string);
            atp2.a(ato2);
        }
        if (adp2 == null) {
            adp2 = new adp(ato2);
        }
        try {
            this.aj = new bpo(this, string, string2, adp2);
            this.aj.D();
            this.aw = true;
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Starting integrated server");
            c c2 = b2.a("Starting integrated server");
            c2.a("Level ID", (Object)string);
            c2.a("Level Name", (Object)string2);
            throw new e(b2);
        }
        this.n.a(bnq.a((String)"menu.loadingLevel", (Object[])new Object[0]));
        while (!this.aj.ar()) {
            object = this.aj.j();
            if (object != null) {
                this.n.c(bnq.a((String)object, (Object[])new Object[0]));
            } else {
                this.n.c("");
            }
            try {
                Thread.sleep(200L);
            }
            catch (InterruptedException interruptedException) {}
        }
        db.getInstance().getActiveModProfile().passEvent(new fM());
        object = this.aj.aq().a();
        ek ek2 = ek.a((SocketAddress)object);
        ((aO)db.getInstance().fC().ayr()).a(ek2);
        if (db.getInstance().getActiveModProfile().getReplay().isEnabled() && db.getInstance().getActiveModProfile().getReplay().azv().booleanValue()) {
            db.getInstance().fC().stopRecording();
            db.getInstance().fC().startRecording();
        }
        ek2.a((ep)new bcx(ek2, this, null));
        ek2.a((ff)new jc(47, object.toString(), 0, el.d));
        ek2.a((ff)new jl(this.L().e()));
        this.av = ek2;
    }

    public void a(bdb bdb2) {
        this.a(bdb2, "");
    }

    public void a(bdb bdb2, String string) {
        Object object;
        if (this.f != null) {
            bF.d(this.f);
        }
        if (this.f != null) {
            ajd.b.remove(this.f);
        }
        if (this.f != null) {
            for (pk pk2 : this.f.f) {
                net.badlion.clientcommon.hooks.m.b(pk2.getBadlionEntity());
            }
        }
        net.badlion.a.R.unloadTextures();
        net.badlion.clientcommon.hooks.f.cU(bdb2 == null);
        if (bdb2 == null) {
            object = this.u();
            if (object != null) {
                ((bcy)object).b();
            }
            if (this.aj != null && this.aj.O()) {
                ave.reclaimMemory();
                db.getInstance().getActiveModProfile().passEvent(new fL());
                this.aj.a();
            }
            this.aj = null;
            this.p.b();
            this.o.k().a();
        }
        if (this.n != null) {
            this.n.b(string);
            this.n.c("");
        }
        this.ad = null;
        this.av = null;
        if (bdb2 == null && this.f != null) {
            this.aC.f();
            this.q.i();
            this.a((bde)null);
            this.aw = false;
        }
        this.aH.b();
        this.f = bdb2;
        db.minecraft.Vb();
        if (bdb2 != null) {
            this.aP.setAntiXray(!this.aw);
            if (this.g != null) {
                this.g.a(bdb2);
            }
            if (this.j != null) {
                this.j.a(bdb2);
            }
            if (this.h == null) {
                this.h = this.c.a(bdb2, new nb());
                this.c.b(this.h);
            }
            this.h.I();
            bdb2.d(this.h);
            this.h.b = new bev(this.t);
            this.c.a(this.h);
            this.ad = this.h;
            db.getInstance().getActiveModProfile().getWorldEditCUI().bcb();
        } else {
            this.an.d();
            object = this.h;
            if (object != null) {
                net.badlion.clientcommon.hooks.m.b(((wn)object).getBadlionEntity());
            }
            this.h = null;
        }
        this.x = 0L;
    }

    public void a(int n2) {
        this.f.g();
        this.f.a();
        int n3 = 0;
        String string = null;
        if (this.h != null) {
            n3 = this.h.F();
            this.f.e(this.h);
            string = this.h.w();
        }
        this.ad = null;
        bew bew2 = this.h;
        this.h = this.c.a(this.f, this.h == null ? new nb() : this.h.x());
        this.h.H().a(bew2.H().c());
        this.h.am = n2;
        this.ad = this.h;
        this.h.I();
        this.h.f(string);
        this.f.d(this.h);
        this.c.b(this.h);
        this.h.b = new bev(this.t);
        this.h.d(n3);
        this.c.a(this.h);
        this.h.k(bew2.cq());
        if (this.m instanceof axe) {
            this.a((axu)null);
        }
    }

    public final boolean t() {
        return this.au;
    }

    public bcy u() {
        return this.h != null ? this.h.a : null;
    }

    public static boolean v() {
        return S == null || !ave.S.t.aA;
    }

    public static boolean w() {
        return S != null && ave.S.t.i;
    }

    public static boolean x() {
        return S != null && ave.S.t.j != 0;
    }

    private void az() {
        eS eS2 = new eS(this.t.aj.i() + 100);
        db.getInstance().getActiveModProfile().passEvent(eS2);
        if (this.s != null) {
            zw zw2;
            Object object;
            cj cj2;
            boolean bl2 = this.h.bA.d;
            int n2 = 0;
            boolean bl3 = false;
            akw akw2 = null;
            if (this.s.a == auh.a.b) {
                cj2 = this.s.a();
                object = this.f.p(cj2).c();
                if (((afh)object).t() == arm.a) {
                    return;
                }
                zw2 = ((afh)object).c(this.f, cj2);
                if (zw2 == null) {
                    return;
                }
                if (bl2 && axu.q()) {
                    akw2 = this.f.s(cj2);
                }
                afh afh2 = zw2 instanceof yo && !((afh)object).M() ? afh.a(zw2) : object;
                n2 = afh2.j(this.f, cj2);
                bl3 = zw2.k();
            } else {
                if (this.s.a != auh.a.c || this.s.d == null || !bl2) {
                    return;
                }
                if (this.s.d instanceof uq) {
                    zw2 = zy.an;
                } else if (this.s.d instanceof up) {
                    zw2 = zy.cn;
                } else if (this.s.d instanceof uo) {
                    cj2 = (uo)this.s.d;
                    object = cj2.o();
                    if (object == null) {
                        zw2 = zy.bP;
                    } else {
                        zw2 = ((zx)object).b();
                        n2 = ((zx)object).i();
                        bl3 = true;
                    }
                } else if (this.s.d instanceof va) {
                    cj2 = (va)this.s.d;
                    switch (cj2.s()) {
                        case c: {
                            zw2 = zy.aO;
                            break;
                        }
                        case b: {
                            zw2 = zy.aN;
                            break;
                        }
                        case d: {
                            zw2 = zy.ch;
                            break;
                        }
                        case f: {
                            zw2 = zy.ci;
                            break;
                        }
                        case g: {
                            zw2 = zy.cp;
                            break;
                        }
                        default: {
                            zw2 = zy.az;
                            break;
                        }
                    }
                } else if (this.s.d instanceof ux) {
                    zw2 = zy.aE;
                } else if (this.s.d instanceof um) {
                    zw2 = zy.cj;
                } else {
                    zw2 = zy.bJ;
                    n2 = pm.a((pk)this.s.d);
                    bl3 = true;
                    if (!pm.a.containsKey(n2)) {
                        return;
                    }
                }
            }
            cj2 = this.h.bi;
            if (akw2 == null) {
                cj2.a(zw2, n2, bl3, bl2);
            } else {
                object = this.a(zw2, n2, akw2);
                cj2.a(cj2.c, (zx)object);
            }
            if (bl2) {
                int n3 = this.h.bj.c.size() - 9 + cj2.c;
                this.c.a(cj2.a(cj2.c), n3);
            }
        }
    }

    private zx a(zw zw2, int n2, akw akw2) {
        zx zx2 = new zx(zw2, 1, n2);
        dn dn2 = new dn();
        akw2.b(dn2);
        if (zw2 == zy.bX && dn2.c("Owner")) {
            dn dn3 = dn2.m("Owner");
            dn dn4 = new dn();
            dn4.a("SkullOwner", dn3);
            zx2.d(dn4);
            return zx2;
        }
        zx2.a("BlockEntityTag", dn2);
        dn dn5 = new dn();
        du du2 = new du();
        du2.a((eb)new ea("(+NBT)"));
        dn5.a("Lore", (eb)du2);
        zx2.a("display", dn5);
        return zx2;
    }

    public b b(b b2) {
        b2.g().a("Launched Version", (Callable)new Callable<String>(){

            public String a() {
                return ave.this.al;
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        b2.g().a("LWJGL", (Callable)new Callable<String>(){

            public String a() {
                return Sys.getVersion();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        b2.g().a("OpenGL", (Callable)new Callable<String>(){

            public String a() {
                return GL11.glGetString((int)7937) + " GL version " + GL11.glGetString((int)7938) + ", " + GL11.glGetString((int)7936);
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        b2.g().a("GL Caps", (Callable)new Callable<String>(){

            public String a() {
                return bqs.c();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        b2.g().a("Using VBOs", (Callable)new Callable<String>(){

            public String a() {
                return ave.this.t.u ? "Yes" : "No";
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        b2.g().a("Is Modded", (Callable)new Callable<String>(){

            public String a() {
                String string = ClientBrandRetriever.getClientModName();
                return !string.equals("vanilla") ? "Definitely; Client brand changed to '" + string + "'" : (ave.class.getSigners() == null ? "Very likely; Jar signature invalidated" : "Probably not. Jar signature remains and client brand is untouched.");
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        b2.g().a("Type", (Callable)new Callable<String>(){

            public String a() {
                return "Client (map_client.txt)";
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        b2.g().a("Resource Packs", (Callable)new Callable<String>(){

            public String a() {
                StringBuilder stringBuilder = new StringBuilder();
                for (String string : ave.this.t.k) {
                    if (stringBuilder.length() > 0) {
                        stringBuilder.append(", ");
                    }
                    stringBuilder.append(string);
                    if (!ave.this.t.l.contains(string)) continue;
                    stringBuilder.append(" (incompatible)");
                }
                return stringBuilder.toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        b2.g().a("Current Language", (Callable)new Callable<String>(){

            public String a() {
                return ave.this.aD.c().toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        b2.g().a("Profiler Position", (Callable)new Callable<String>(){

            public String a() {
                return ave.this.A.a ? ave.this.A.c() : "N/A (disabled)";
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        b2.g().a("CPU", (Callable)new Callable<String>(){

            public String a() {
                return bqs.j();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        if (this.f != null) {
            this.f.a(b2);
        }
        return b2;
    }

    public static ave A() {
        return S;
    }

    public ListenableFuture<Object> B() {
        return this.a(new Runnable(){

            @Override
            public void run() {
                ave.this.e();
            }
        });
    }

    public void a(or or2) {
        or2.a("fps", (Object)ao);
        or2.a("vsync_enabled", (Object)this.t.t);
        or2.a("display_frequency", (Object)Display.getDisplayMode().getFrequency());
        or2.a("display_type", (Object)(this.T ? "fullscreen" : "windowed"));
        or2.a("run_time", (Object)((MinecraftServer.az() - or2.g()) / 60L * 1000L));
        or2.a("current_action", (Object)this.aA());
        String string = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? "little" : "big";
        or2.a("endianness", (Object)string);
        or2.a("resource_packs", (Object)this.aC.c().size());
        int n2 = 0;
        for (bnm.a a2 : this.aC.c()) {
            or2.a("resource_pack[" + n2++ + "]", (Object)a2.d());
        }
        if (this.aj != null && this.aj.av() != null) {
            or2.a("snooper_partner", (Object)this.aj.av().f());
        }
    }

    private String aA() {
        return this.aj != null ? (this.aj.b() ? "hosting_lan" : "singleplayer") : (this.Q != null ? (this.Q.d() ? "playing_lan" : "multiplayer") : "out_of_game");
    }

    public void b(or or2) {
        or2.b("opengl_version", (Object)GL11.glGetString((int)7938));
        or2.b("opengl_vendor", (Object)GL11.glGetString((int)7936));
        or2.b("client_brand", (Object)ClientBrandRetriever.getClientModName());
        or2.b("launched_version", (Object)this.al);
        ContextCapabilities contextCapabilities = GLContext.getCapabilities();
        or2.b("gl_caps[ARB_arrays_of_arrays]", (Object)contextCapabilities.GL_ARB_arrays_of_arrays);
        or2.b("gl_caps[ARB_base_instance]", (Object)contextCapabilities.GL_ARB_base_instance);
        or2.b("gl_caps[ARB_blend_func_extended]", (Object)contextCapabilities.GL_ARB_blend_func_extended);
        or2.b("gl_caps[ARB_clear_buffer_object]", (Object)contextCapabilities.GL_ARB_clear_buffer_object);
        or2.b("gl_caps[ARB_color_buffer_float]", (Object)contextCapabilities.GL_ARB_color_buffer_float);
        or2.b("gl_caps[ARB_compatibility]", (Object)contextCapabilities.GL_ARB_compatibility);
        or2.b("gl_caps[ARB_compressed_texture_pixel_storage]", (Object)contextCapabilities.GL_ARB_compressed_texture_pixel_storage);
        or2.b("gl_caps[ARB_compute_shader]", (Object)contextCapabilities.GL_ARB_compute_shader);
        or2.b("gl_caps[ARB_copy_buffer]", (Object)contextCapabilities.GL_ARB_copy_buffer);
        or2.b("gl_caps[ARB_copy_image]", (Object)contextCapabilities.GL_ARB_copy_image);
        or2.b("gl_caps[ARB_depth_buffer_float]", (Object)contextCapabilities.GL_ARB_depth_buffer_float);
        or2.b("gl_caps[ARB_compute_shader]", (Object)contextCapabilities.GL_ARB_compute_shader);
        or2.b("gl_caps[ARB_copy_buffer]", (Object)contextCapabilities.GL_ARB_copy_buffer);
        or2.b("gl_caps[ARB_copy_image]", (Object)contextCapabilities.GL_ARB_copy_image);
        or2.b("gl_caps[ARB_depth_buffer_float]", (Object)contextCapabilities.GL_ARB_depth_buffer_float);
        or2.b("gl_caps[ARB_depth_clamp]", (Object)contextCapabilities.GL_ARB_depth_clamp);
        or2.b("gl_caps[ARB_depth_texture]", (Object)contextCapabilities.GL_ARB_depth_texture);
        or2.b("gl_caps[ARB_draw_buffers]", (Object)contextCapabilities.GL_ARB_draw_buffers);
        or2.b("gl_caps[ARB_draw_buffers_blend]", (Object)contextCapabilities.GL_ARB_draw_buffers_blend);
        or2.b("gl_caps[ARB_draw_elements_base_vertex]", (Object)contextCapabilities.GL_ARB_draw_elements_base_vertex);
        or2.b("gl_caps[ARB_draw_indirect]", (Object)contextCapabilities.GL_ARB_draw_indirect);
        or2.b("gl_caps[ARB_draw_instanced]", (Object)contextCapabilities.GL_ARB_draw_instanced);
        or2.b("gl_caps[ARB_explicit_attrib_location]", (Object)contextCapabilities.GL_ARB_explicit_attrib_location);
        or2.b("gl_caps[ARB_explicit_uniform_location]", (Object)contextCapabilities.GL_ARB_explicit_uniform_location);
        or2.b("gl_caps[ARB_fragment_layer_viewport]", (Object)contextCapabilities.GL_ARB_fragment_layer_viewport);
        or2.b("gl_caps[ARB_fragment_program]", (Object)contextCapabilities.GL_ARB_fragment_program);
        or2.b("gl_caps[ARB_fragment_shader]", (Object)contextCapabilities.GL_ARB_fragment_shader);
        or2.b("gl_caps[ARB_fragment_program_shadow]", (Object)contextCapabilities.GL_ARB_fragment_program_shadow);
        or2.b("gl_caps[ARB_framebuffer_object]", (Object)contextCapabilities.GL_ARB_framebuffer_object);
        or2.b("gl_caps[ARB_framebuffer_sRGB]", (Object)contextCapabilities.GL_ARB_framebuffer_sRGB);
        or2.b("gl_caps[ARB_geometry_shader4]", (Object)contextCapabilities.GL_ARB_geometry_shader4);
        or2.b("gl_caps[ARB_gpu_shader5]", (Object)contextCapabilities.GL_ARB_gpu_shader5);
        or2.b("gl_caps[ARB_half_float_pixel]", (Object)contextCapabilities.GL_ARB_half_float_pixel);
        or2.b("gl_caps[ARB_half_float_vertex]", (Object)contextCapabilities.GL_ARB_half_float_vertex);
        or2.b("gl_caps[ARB_instanced_arrays]", (Object)contextCapabilities.GL_ARB_instanced_arrays);
        or2.b("gl_caps[ARB_map_buffer_alignment]", (Object)contextCapabilities.GL_ARB_map_buffer_alignment);
        or2.b("gl_caps[ARB_map_buffer_range]", (Object)contextCapabilities.GL_ARB_map_buffer_range);
        or2.b("gl_caps[ARB_multisample]", (Object)contextCapabilities.GL_ARB_multisample);
        or2.b("gl_caps[ARB_multitexture]", (Object)contextCapabilities.GL_ARB_multitexture);
        or2.b("gl_caps[ARB_occlusion_query2]", (Object)contextCapabilities.GL_ARB_occlusion_query2);
        or2.b("gl_caps[ARB_pixel_buffer_object]", (Object)contextCapabilities.GL_ARB_pixel_buffer_object);
        or2.b("gl_caps[ARB_seamless_cube_map]", (Object)contextCapabilities.GL_ARB_seamless_cube_map);
        or2.b("gl_caps[ARB_shader_objects]", (Object)contextCapabilities.GL_ARB_shader_objects);
        or2.b("gl_caps[ARB_shader_stencil_export]", (Object)contextCapabilities.GL_ARB_shader_stencil_export);
        or2.b("gl_caps[ARB_shader_texture_lod]", (Object)contextCapabilities.GL_ARB_shader_texture_lod);
        or2.b("gl_caps[ARB_shadow]", (Object)contextCapabilities.GL_ARB_shadow);
        or2.b("gl_caps[ARB_shadow_ambient]", (Object)contextCapabilities.GL_ARB_shadow_ambient);
        or2.b("gl_caps[ARB_stencil_texturing]", (Object)contextCapabilities.GL_ARB_stencil_texturing);
        or2.b("gl_caps[ARB_sync]", (Object)contextCapabilities.GL_ARB_sync);
        or2.b("gl_caps[ARB_tessellation_shader]", (Object)contextCapabilities.GL_ARB_tessellation_shader);
        or2.b("gl_caps[ARB_texture_border_clamp]", (Object)contextCapabilities.GL_ARB_texture_border_clamp);
        or2.b("gl_caps[ARB_texture_buffer_object]", (Object)contextCapabilities.GL_ARB_texture_buffer_object);
        or2.b("gl_caps[ARB_texture_cube_map]", (Object)contextCapabilities.GL_ARB_texture_cube_map);
        or2.b("gl_caps[ARB_texture_cube_map_array]", (Object)contextCapabilities.GL_ARB_texture_cube_map_array);
        or2.b("gl_caps[ARB_texture_non_power_of_two]", (Object)contextCapabilities.GL_ARB_texture_non_power_of_two);
        or2.b("gl_caps[ARB_uniform_buffer_object]", (Object)contextCapabilities.GL_ARB_uniform_buffer_object);
        or2.b("gl_caps[ARB_vertex_blend]", (Object)contextCapabilities.GL_ARB_vertex_blend);
        or2.b("gl_caps[ARB_vertex_buffer_object]", (Object)contextCapabilities.GL_ARB_vertex_buffer_object);
        or2.b("gl_caps[ARB_vertex_program]", (Object)contextCapabilities.GL_ARB_vertex_program);
        or2.b("gl_caps[ARB_vertex_shader]", (Object)contextCapabilities.GL_ARB_vertex_shader);
        or2.b("gl_caps[EXT_bindable_uniform]", (Object)contextCapabilities.GL_EXT_bindable_uniform);
        or2.b("gl_caps[EXT_blend_equation_separate]", (Object)contextCapabilities.GL_EXT_blend_equation_separate);
        or2.b("gl_caps[EXT_blend_func_separate]", (Object)contextCapabilities.GL_EXT_blend_func_separate);
        or2.b("gl_caps[EXT_blend_minmax]", (Object)contextCapabilities.GL_EXT_blend_minmax);
        or2.b("gl_caps[EXT_blend_subtract]", (Object)contextCapabilities.GL_EXT_blend_subtract);
        or2.b("gl_caps[EXT_draw_instanced]", (Object)contextCapabilities.GL_EXT_draw_instanced);
        or2.b("gl_caps[EXT_framebuffer_multisample]", (Object)contextCapabilities.GL_EXT_framebuffer_multisample);
        or2.b("gl_caps[EXT_framebuffer_object]", (Object)contextCapabilities.GL_EXT_framebuffer_object);
        or2.b("gl_caps[EXT_framebuffer_sRGB]", (Object)contextCapabilities.GL_EXT_framebuffer_sRGB);
        or2.b("gl_caps[EXT_geometry_shader4]", (Object)contextCapabilities.GL_EXT_geometry_shader4);
        or2.b("gl_caps[EXT_gpu_program_parameters]", (Object)contextCapabilities.GL_EXT_gpu_program_parameters);
        or2.b("gl_caps[EXT_gpu_shader4]", (Object)contextCapabilities.GL_EXT_gpu_shader4);
        or2.b("gl_caps[EXT_multi_draw_arrays]", (Object)contextCapabilities.GL_EXT_multi_draw_arrays);
        or2.b("gl_caps[EXT_packed_depth_stencil]", (Object)contextCapabilities.GL_EXT_packed_depth_stencil);
        or2.b("gl_caps[EXT_paletted_texture]", (Object)contextCapabilities.GL_EXT_paletted_texture);
        or2.b("gl_caps[EXT_rescale_normal]", (Object)contextCapabilities.GL_EXT_rescale_normal);
        or2.b("gl_caps[EXT_separate_shader_objects]", (Object)contextCapabilities.GL_EXT_separate_shader_objects);
        or2.b("gl_caps[EXT_shader_image_load_store]", (Object)contextCapabilities.GL_EXT_shader_image_load_store);
        or2.b("gl_caps[EXT_shadow_funcs]", (Object)contextCapabilities.GL_EXT_shadow_funcs);
        or2.b("gl_caps[EXT_shared_texture_palette]", (Object)contextCapabilities.GL_EXT_shared_texture_palette);
        or2.b("gl_caps[EXT_stencil_clear_tag]", (Object)contextCapabilities.GL_EXT_stencil_clear_tag);
        or2.b("gl_caps[EXT_stencil_two_side]", (Object)contextCapabilities.GL_EXT_stencil_two_side);
        or2.b("gl_caps[EXT_stencil_wrap]", (Object)contextCapabilities.GL_EXT_stencil_wrap);
        or2.b("gl_caps[EXT_texture_3d]", (Object)contextCapabilities.GL_EXT_texture_3d);
        or2.b("gl_caps[EXT_texture_array]", (Object)contextCapabilities.GL_EXT_texture_array);
        or2.b("gl_caps[EXT_texture_buffer_object]", (Object)contextCapabilities.GL_EXT_texture_buffer_object);
        or2.b("gl_caps[EXT_texture_integer]", (Object)contextCapabilities.GL_EXT_texture_integer);
        or2.b("gl_caps[EXT_texture_lod_bias]", (Object)contextCapabilities.GL_EXT_texture_lod_bias);
        or2.b("gl_caps[EXT_texture_sRGB]", (Object)contextCapabilities.GL_EXT_texture_sRGB);
        or2.b("gl_caps[EXT_vertex_shader]", (Object)contextCapabilities.GL_EXT_vertex_shader);
        or2.b("gl_caps[EXT_vertex_weighting]", (Object)contextCapabilities.GL_EXT_vertex_weighting);
        or2.b("gl_caps[gl_max_vertex_uniforms]", (Object)GL11.glGetInteger((int)35658));
        GL11.glGetError();
        or2.b("gl_caps[gl_max_fragment_uniforms]", (Object)GL11.glGetInteger((int)35657));
        GL11.glGetError();
        or2.b("gl_caps[gl_max_vertex_attribs]", (Object)GL11.glGetInteger((int)34921));
        GL11.glGetError();
        or2.b("gl_caps[gl_max_vertex_texture_image_units]", (Object)GL11.glGetInteger((int)35660));
        GL11.glGetError();
        or2.b("gl_caps[gl_max_texture_image_units]", (Object)GL11.glGetInteger((int)34930));
        GL11.glGetError();
        or2.b("gl_caps[gl_max_texture_image_units]", (Object)GL11.glGetInteger((int)35071));
        GL11.glGetError();
        or2.b("gl_max_texture_size", (Object)ave.C());
    }

    public static int C() {
        for (int i2 = 16384; i2 > 0; i2 >>= 1) {
            GL11.glTexImage2D((int)32868, (int)0, (int)6408, (int)i2, (int)i2, (int)0, (int)6408, (int)5121, (ByteBuffer)null);
            int n2 = GL11.glGetTexLevelParameteri((int)32868, (int)0, (int)4096);
            if (n2 == 0) continue;
            return i2;
        }
        return -1;
    }

    public boolean ad() {
        return this.t.r;
    }

    public void a(bde bde2) {
        this.Q = bde2;
    }

    public bde D() {
        return this.Q;
    }

    public boolean E() {
        return this.aw;
    }

    public boolean F() {
        return this.aw && this.aj != null;
    }

    public bpo G() {
        return this.aj;
    }

    public static void H() {
        bpo bpo2;
        if (S != null && (bpo2 = S.G()) != null) {
            bpo2.t();
        }
    }

    public or I() {
        return this.Z;
    }

    public static long J() {
        return Sys.getTime() * 1000L / Sys.getTimerResolution();
    }

    public boolean K() {
        return this.T;
    }

    public avm L() {
        return this.ae;
    }

    public void setSession(avm avm2) {
        this.ae = avm2;
    }

    public PropertyMap M() {
        return this.O;
    }

    public PropertyMap N() {
        if (this.P.isEmpty()) {
            GameProfile gameProfile = this.aa().fillProfileProperties(this.ae.e(), false);
            this.P.putAll((Multimap)gameProfile.getProperties());
        }
        return this.P;
    }

    public Proxy O() {
        return this.am;
    }

    public bmj P() {
        return this.R;
    }

    public bni Q() {
        return this.ay;
    }

    public bnm R() {
        return this.aC;
    }

    public bns S() {
        return this.aD;
    }

    public bmh T() {
        return this.aG;
    }

    public boolean U() {
        return this.at;
    }

    public boolean V() {
        return this.af;
    }

    public bpz W() {
        return this.aH;
    }

    public bpv.a X() {
        return this.h != null ? (this.h.o.t instanceof ann ? bpv.a.e : (this.h.o.t instanceof anp ? (bfc.c != null && bfc.b > 0 ? bpv.a.f : bpv.a.g) : (this.h.bA.d && this.h.bA.c ? bpv.a.c : bpv.a.b))) : bpv.a.a;
    }

    public bqm Y() {
        return this.aE;
    }

    public void Z() {
        int n2;
        int n3 = n2 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
        if (!(n2 == 0 || Keyboard.isRepeatEvent() || this.m instanceof ayj && ((ayj)this.m).g > ave.J() - 20L)) {
            if (Keyboard.getEventKeyState()) {
                if (n2 == this.t.as.i()) {
                    if (this.Y().k()) {
                        this.Y().r();
                    } else if (this.Y().j()) {
                        this.a((axu)new awy(new awx(){

                            public void a(boolean bl2, int n2) {
                                if (bl2) {
                                    ave.this.Y().q();
                                }
                                ave.this.a((axu)null);
                            }
                        }, bnq.a((String)"stream.confirm_start", (Object[])new Object[0]), "", 0));
                    } else if (this.Y().A() && this.Y().i()) {
                        if (this.f != null) {
                            this.q.d().a((eu)((Object)new fa("Not ready to start streaming yet!")));
                        }
                    } else {
                        baa.a((axu)this.m);
                    }
                } else if (n2 == this.t.at.i()) {
                    if (this.Y().k()) {
                        if (this.Y().l()) {
                            this.Y().o();
                        } else {
                            this.Y().n();
                        }
                    }
                } else if (n2 == this.t.au.i()) {
                    if (this.Y().k()) {
                        this.Y().m();
                    }
                } else if (n2 == this.t.av.i()) {
                    this.aE.a(true);
                } else if (n2 == this.t.aq.i()) {
                    this.q();
                    this.t.b();
                } else if (n2 == this.t.an.i()) {
                    aKk.bDQ();
                }
            } else if (n2 == this.t.av.i()) {
                this.aE.a(false);
            }
        }
    }

    public MinecraftSessionService aa() {
        return this.aK;
    }

    public bnp ab() {
        return this.aL;
    }

    public pk ac() {
        return this.ad;
    }

    public void a(pk pk2) {
        this.ad = pk2;
        this.o.a(pk2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void clearScheduledTasks() {
        Queue<FutureTask<?>> queue = this.aM;
        synchronized (queue) {
            this.aM.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public <V> ListenableFuture<V> a(Callable<V> callable) {
        Validate.notNull(callable);
        if (!this.aJ()) {
            ListenableFutureTask listenableFutureTask = ListenableFutureTask.create(callable);
            Queue<FutureTask<?>> queue = this.aM;
            synchronized (queue) {
                this.aM.add((FutureTask<?>)listenableFutureTask);
                return listenableFutureTask;
            }
        }
        try {
            return Futures.immediateFuture(callable.call());
        }
        catch (Exception exception) {
            return Futures.immediateFailedCheckedFuture((Exception)exception);
        }
    }

    public ListenableFuture<Object> a(Runnable runnable) {
        Validate.notNull((Object)runnable);
        return this.a(Executors.callable(runnable));
    }

    public boolean aJ() {
        return Thread.currentThread() == this.aO;
    }

    public bgd ae() {
        return this.aQ;
    }

    public biu af() {
        return this.aa;
    }

    public bjh ag() {
        return this.ab;
    }

    public bfn ah() {
        return this.ac;
    }

    public static int ai() {
        return ao;
    }

    public nh aj() {
        return this.y;
    }

    public static Map<String, String> ak() {
        HashMap hashMap = Maps.newHashMap();
        hashMap.put("X-Minecraft-Username", ave.A().L().c());
        hashMap.put("X-Minecraft-UUID", ave.A().L().b());
        hashMap.put("X-Minecraft-Version", "1.8.9");
        return hashMap;
    }

    public boolean al() {
        return this.X;
    }

    public void a(boolean bl2) {
        this.X = bl2;
    }

    public aOX getLoadingScreenManager() {
        return this.loadingScreenManager;
    }

    public static void reclaimMemory() {
        for (bht bht2 : ave.A().g.o.f) {
            bht2.a();
        }
    }

    static {
        SERVER_VIEW_DISTANCE = -1;
    }
}

