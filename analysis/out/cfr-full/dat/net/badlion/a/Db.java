/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.spi.FileSystemProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.KN;
import net.badlion.a.KV;
import net.badlion.a.LB;
import net.badlion.a.LD;
import net.badlion.a.LE;
import net.badlion.a.LJ;
import net.badlion.a.LY;
import net.badlion.a.Lk;
import net.badlion.a.Lo;
import net.badlion.a.Lp;
import net.badlion.a.Lt;
import net.badlion.a.Lw;
import net.badlion.a.Lx;
import net.badlion.a.Ly;
import net.badlion.a.MF;
import net.badlion.a.Mc;
import net.badlion.a.NG;
import net.badlion.a.Ng;
import net.badlion.a.Ni;
import net.badlion.a.No;
import net.badlion.a.Ny;
import net.badlion.a.OG;
import net.badlion.a.OO;
import net.badlion.a.OU;
import net.badlion.a.OV;
import net.badlion.a.PF;
import net.badlion.a.PN;
import net.badlion.a.Pa;
import net.badlion.a.Pe;
import net.badlion.a.Pf;
import net.badlion.a.Us;
import net.badlion.a.Ut;
import net.badlion.a.Uz;
import net.badlion.a.VK;
import net.badlion.a.VP;
import net.badlion.a.VW;
import net.badlion.a.VX;
import net.badlion.a.VY;
import net.badlion.a.VZ;
import net.badlion.a.Vr;
import net.badlion.a.Vs;
import net.badlion.a.WV;
import net.badlion.a.Wc;
import net.badlion.a.We;
import net.badlion.a.Wf;
import net.badlion.a.Wl;
import net.badlion.a.XD;
import net.badlion.a.Xv;
import net.badlion.a.YC;
import net.badlion.a.Yd;
import net.badlion.a.Yl;
import net.badlion.a.aAj;
import net.badlion.a.aAo;
import net.badlion.a.aAv;
import net.badlion.a.aBD;
import net.badlion.a.aBG;
import net.badlion.a.aBK;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBh;
import net.badlion.a.aBq;
import net.badlion.a.aBu;
import net.badlion.a.aBv;
import net.badlion.a.aCX;
import net.badlion.a.aFX;
import net.badlion.a.aFZ;
import net.badlion.a.aFi;
import net.badlion.a.aGC;
import net.badlion.a.aGD;
import net.badlion.a.aHc;
import net.badlion.a.aHd;
import net.badlion.a.aHh;
import net.badlion.a.aHr;
import net.badlion.a.aHv;
import net.badlion.a.aIv;
import net.badlion.a.aJf;
import net.badlion.a.aKC;
import net.badlion.a.aKQ;
import net.badlion.a.aKY;
import net.badlion.a.aKv;
import net.badlion.a.aLA;
import net.badlion.a.aLL;
import net.badlion.a.aLS;
import net.badlion.a.aLX;
import net.badlion.a.aME;
import net.badlion.a.aMJ;
import net.badlion.a.aNz;
import net.badlion.a.aaj;
import net.badlion.a.aeZ;
import net.badlion.a.afR;
import net.badlion.a.aim;
import net.badlion.a.ais;
import net.badlion.a.aqg;
import net.badlion.a.azV;
import net.badlion.a.azW;
import net.badlion.a.azX;
import net.badlion.a.azY;
import net.badlion.a.dE;
import net.badlion.a.dc;
import net.badlion.a.de;
import net.badlion.a.df;
import net.badlion.a.dh;
import net.badlion.a.di;
import net.badlion.a.dj;
import net.badlion.a.dn;
import net.badlion.a.dt;
import net.badlion.a.ei;
import net.badlion.a.ek;
import net.badlion.a.fA;
import net.badlion.a.fT;
import net.badlion.a.gF;
import net.badlion.a.gG;
import net.badlion.a.gP;
import net.badlion.a.gj;
import net.badlion.a.gv;
import net.badlion.a.xU;
import net.badlion.a.yQ;
import net.badlion.a.zh;
import net.badlion.clientcommon.cef.b;
import net.badlion.clientcommon.hooks.f;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.manager.survey.c;
import net.badlion.clientcommon.redirect.e;
import net.badlion.clientcommon.util.E;
import net.badlion.clientcommon.util.X;
import net.badlion.clientcommon.util.aO;
import net.badlion.clientcommon.util.ae;
import net.badlion.clientcommon.util.av;
import net.badlion.clientcommon.util.aw;
import net.badlion.clientcommon.util.bF;
import net.badlion.clientcommon.util.bK;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.bm;
import net.badlion.clientcommon.util.co;
import net.badlion.clientcommon.util.h;
import net.badlion.clientcommon.util.j;
import net.badlion.clientcommon.util.n;
import net.badlion.clientcommon.util.o;
import net.badlion.clientcommon.util.w;
import net.badlion.clientcommon.util.x;
import net.badlion.clientcommon.util.z;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class db {
    public static final String iO = "4.4";
    public static final String iP = "4.4.4";
    public static final Gson iQ;
    public static final Gson iR;
    private static final Logger LOGGER;
    public static final aKv iS;
    public static final boolean iT;
    public static long startTime;
    private static db iU;
    private static boolean blcLite;
    @aBP
    public static Us minecraft;
    public static aim<Ut> iV;
    public static VY iW;
    @Nullable
    public static We iX;
    public static Wl iY;
    public static Yd iZ;
    public static Wf ja;
    public static VZ jb;
    public static Wc jc;
    public static Vs jd;
    public static VW je;
    public static VK jf;
    public static Vr jg;
    public static VX jh;
    public static aFZ ji;
    public static aBq jj;
    public static Thread jk;
    @aBP
    public static h badlionFontRenderer;
    public static j jl;
    public static Ng jm;
    public static bk jn;
    public static Ni jo;
    public static final Ly jp;
    public static Mc jq;
    public static LY jr;
    public static zh js;
    public static aFi jt;
    public static Lw ju;
    public static Lk jv;
    public static OU jw;
    public static OV jx;
    public static Pf jy;
    public static Pe jz;
    @Nullable
    public static Pa jA;
    private OO jB;
    private afR jC;
    public static bm jD;
    public static ae jE;
    public static LJ jF;
    public static Xv jG;
    public static Lp jH;
    public static gj jI;
    public static PF jJ;
    public static LB jK;
    @aBP
    public static ei vanillaSettings;
    public static aIv jL;
    public static LD jM;
    @aBP
    public static KN customFontManager;
    public static PN jN;
    public static Uz jO;
    public static aqg jP;
    public static final n jQ;
    public static final aLS jR;
    public static final aLA jS;
    public static final aME jT;
    public static final aLL jU;
    public static final aMJ jV;
    public static final aLX jW;
    public static final aKQ jX;
    public static final aKY jY;
    public static String jZ;
    private final dh ka;
    private final Lo kb;
    private o kc;
    private aCX kd;
    private ek ke;
    private net.badlion.clientcommon.util.b kf;
    private dn kg;
    private aAj kh;
    private aAo ki;
    private aAv kj;
    private aeZ kk;
    private aNz kl;
    private aw km;
    private aaj kn;
    private KV ko;
    private aBD kp;
    private OG kq;
    private aHh kr;
    private MF ks;
    private c kt;
    private Lt ku;
    private aHc kv;
    private aHd kw;
    private aJf kx;
    private X ky;
    private final yQ kz;
    private final NG kA;
    private final azY kB;
    private final aBS mcVersion;
    private boolean kC;
    private Lx kD;
    private gv kE;
    private dE badlionSettings;
    private gG kF;
    public static Ny kG;
    public static LE kH;
    private boolean kI = false;
    public static co<Integer> kJ;
    public static volatile boolean kK;
    private long kL = System.currentTimeMillis();
    private aFX kM;
    private aBv kN;
    private aBG kO;
    private aHv kP;
    private YC kQ;
    private azX kR = new azV();
    private azX kS = new azV();
    private dj kT;

    public db(aBS aBS2) {
        iU = this;
        this.kz = new yQ();
        this.kA = new NG();
        this.kB = new azY();
        this.mcVersion = aBS2;
        this.kb = new Lo();
        this.ka = null;
        this.badlionSettings = new dE();
    }

    public db(dh dh2, aBS aBS2, boolean bl2) {
        iU = this;
        this.ff().init();
        this.fA();
        this.kz = new yQ();
        this.kA = new NG();
        this.kB = new azY();
        this.mcVersion = aBS2;
        this.kb = new Lo();
        this.ka = dh2;
        this.kC = bl2;
        this.kg = new dn();
        this.km = new aw();
        this.kc = new o();
        this.kD = new Lx();
        this.ky = new X(3000, 1500, 2, 5000);
        this.kE = new gv();
        this.kF = new gF();
        this.jB = new OO();
        this.kz.zX().cE(this.badlionSettings.hk());
        this.kp = new aBD();
        if (minecraft.lT() != null && this.mcVersion.is1_19AndUp()) {
            jp.l(new dc(this));
        }
        if (SystemUtils.IS_OS_WINDOWS) {
            jp.l(new de(this));
        }
    }

    public void a(di di2) {
        this.kP = new aHv();
        this.kQ = new YC(di2.cy());
        this.kQ.anW();
    }

    public void b(di di2) {
        this.init();
        aBh.lt("blc-init");
        jl = di2.ct();
        jl.init();
        aBh.lt("bl-texturemanager");
        this.jC = di2.cx();
        aBh.lt("replay-manager");
        if (this.fr().is1_12()) {
            this.kP = new aHv();
            this.kQ = new YC(di2.cy());
            this.kQ.anW();
            aBh.lt("load-mod-profiles");
        }
        this.kQ.anY();
        aBh.lt("preset-mod-profiles");
        this.eY().load();
        aBh.lt("cosmetic-manager-begin");
        badlionFontRenderer = di2.cu();
        aBh.lt("bl-font");
        jy = di2.cv();
        aBh.lt("sky-hooks");
        gP.init();
        aBh.lt("textures-init");
        jl.id(25);
        jl.bAa();
        jl.id(4);
        this.kd.bsE().a(di2.cw());
        aBh.lt("spray-render");
        this.kz.init();
        aBh.lt("menu-manager");
        iY.afo().init();
        aBh.lt("panorama");
        this.kN = new aBv();
        this.kO = new aBG();
        new Thread(this.kN).start();
        new Thread(this.kO).start();
        aBh.lt("packet-threads");
        this.eV();
        bF.bCD().bCB();
        this.ff().bxZ();
        jp.l(this.fg()::Pq);
        jp.l(this.fm()::SK);
        new w(() -> {
            String string = this.ka.getBACServers();
            JsonObject jsonObject = new JsonParser().parse(string).getAsJsonObject();
            if (jsonObject.has("error") || !jsonObject.has("bacServers")) {
                return false;
            }
            JsonArray jsonArray = jsonObject.getAsJsonArray("bacServers");
            ArrayList<aBK> arrayList = new ArrayList<aBK>(jsonArray.size());
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject2 = jsonElement.getAsJsonObject();
                arrayList.add((aBK)iQ.fromJson(jsonObject2.toString(), aBK.class));
            }
            this.ka.setBacServers(arrayList);
            return true;
        }).start();
        this.kf.f(minecraft.lT());
        this.fw();
    }

    public void init() {
        File file;
        av.bBp();
        bK.init();
        aHr.buN();
        this.ke = new ek();
        this.ke.load();
        jM = new LD();
        jM.init();
        jn = new bk();
        jF = new LJ();
        customFontManager = new KN();
        jp.a(() -> customFontManager.Lo(), "Font Loading");
        jN = new PN(8, 8);
        jJ = new PF();
        jo = new Ni();
        jq = new Mc();
        js = new zh();
        jt = new aFi();
        ju = new Lw();
        jv = new Lk(2.0f);
        jz = new Pe();
        jp.Mb();
        jk = Thread.currentThread();
        if (this.mcVersion.is1_18AndUp()) {
            jw = new OU();
            jA = new Pa(jx, 3, 2048, 100.0);
        }
        if (this.mcVersion.is1_19AndUp()) {
            file = new File(minecraft.UE(), "optionsof.txt");
            this.kR = new azW(file, false).gY(aKC.bEy());
            this.kR.load();
            LOGGER.info("Loaded {} of options", (Object)this.kR.boH());
        }
        file = new File(minecraft.UE(), "optionsshaders.txt");
        this.kS = new azW(file, true).gY(aKC.bEy());
        this.kS.load();
        LOGGER.info("Loaded {} of shader options", (Object)this.kS.boH());
        if (aKC.bEy()) {
            aKC.init();
        }
        this.kM = new aFX();
        this.kj = new aAv();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("client_version", this.mcVersion.toFormattedString());
        jsonObject.addProperty("optifine", Boolean.valueOf(this.kC));
        this.fn().a(No.CLIENT_SESSION, jsonObject);
        this.badlionSettings.postInit();
        try {
            List<GarbageCollectorMXBean> list = ManagementFactory.getGarbageCollectorMXBeans();
            for (GarbageCollectorMXBean garbageCollectorMXBean : list) {
                LOGGER.info("GC Name: " + garbageCollectorMXBean.getName());
                LOGGER.info("GC Object Name: " + garbageCollectorMXBean.getObjectName());
            }
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            kK = true;
            YC yC2 = this.kQ;
            if (yC2 != null) {
                yC2.shutdown();
                yC2.a(aBu.bpQ());
            }
            jp.shutdown();
        }, "Badlion Shutdown Thread"));
    }

    public void eV() {
        this.fl().load();
        this.eZ().LH();
        jF.MH();
    }

    public o eW() {
        return this.kc;
    }

    @aBP
    public static db getInstance() {
        return iU;
    }

    public static boolean eX() {
        return true;
    }

    @aBP
    public dh getWrapper() {
        return this.ka;
    }

    public aCX eY() {
        if (this.kd == null) {
            this.kd = new aCX();
        }
        return this.kd;
    }

    public KV eZ() {
        if (this.ko == null) {
            this.ko = new KV();
        }
        return this.ko;
    }

    public aAj fa() {
        if (this.kh == null) {
            this.kh = new aAj();
        }
        return this.kh;
    }

    public aAo fb() {
        if (this.ki == null) {
            this.ki = new aAo();
        }
        return this.ki;
    }

    public aAv fc() {
        return this.kj;
    }

    public aeZ fd() {
        if (this.kk == null) {
            this.kk = new aeZ();
        }
        return this.kk;
    }

    public aNz fe() {
        if (this.kl == null) {
            this.kl = new aNz();
        }
        return this.kl;
    }

    public aHh ff() {
        if (this.kr == null) {
            this.kr = new aHh();
        }
        return this.kr;
    }

    public MF fg() {
        if (this.ks == null) {
            this.ks = new MF();
        }
        return this.ks;
    }

    public aHc fh() {
        if (this.kv == null) {
            this.kv = new aHc();
        }
        return this.kv;
    }

    public aHd fi() {
        if (this.kw == null) {
            this.kw = new aHd();
        }
        return this.kw;
    }

    public aJf fj() {
        if (this.kx == null) {
            this.kx = new aJf();
        }
        return this.kx;
    }

    public ek fk() {
        return this.ke;
    }

    public OG fl() {
        if (this.kq == null) {
            this.kq = new OG();
        }
        return this.kq;
    }

    public c fm() {
        if (this.kt == null) {
            this.kt = new c();
        }
        return this.kt;
    }

    public Lt fn() {
        if (this.ku == null) {
            this.ku = new Lt();
        }
        return this.ku;
    }

    public void a(net.badlion.clientcommon.util.b b2) {
        this.kf = b2;
    }

    public net.badlion.clientcommon.util.b fo() {
        return this.kf;
    }

    public dn fp() {
        return this.kg;
    }

    public aw fq() {
        return this.km;
    }

    public aBS fr() {
        return this.mcVersion;
    }

    public X fs() {
        return this.ky;
    }

    public boolean ft() {
        return this.kC;
    }

    public dE fu() {
        return this.badlionSettings;
    }

    public aBD fv() {
        return this.kp;
    }

    public static void u(String string) {
        dE dE2;
        boolean bl2 = true;
        if (db.getInstance() != null && (dE2 = db.getInstance().fu()) != null) {
            bl2 = dE2.hM().booleanValue();
        }
        if (bl2) {
            LOGGER.info("-- Start Memory Debug --" + string);
            long l2 = Runtime.getRuntime().maxMemory();
            long l3 = Runtime.getRuntime().totalMemory();
            long l4 = Runtime.getRuntime().freeMemory();
            LOGGER.info("Max: " + l2 + " (" + (double)l2 / 1000000.0 + "MB)");
            LOGGER.info("Total: " + l3 + " (" + (double)l3 / 1000000.0 + "MB)");
            LOGGER.info("Free: " + l4 + " (" + (double)l4 / 1000000.0 + "MB)");
            LOGGER.info("-- End Memory Debug --" + string);
        }
    }

    @aBP
    public Lx getPlayerVisManager() {
        return this.kD;
    }

    public void fw() {
        aBh.bpM();
        this.ke.fw();
        aBh.lt("finish-model-loading");
        this.kd.fw();
        aBh.lt("finish-cosmetic-loading");
        jp.cU("Font Loading");
        aBh.lt("finish-font-loading");
        this.kQ.fw();
        aBh.lt("mod-profile-finish-initial-task");
        this.kb.LO();
        aBh.lt("threads-started");
        this.kf.l(Launch.BADLION_UUID, Launch.BADLION_USERNAME);
        db.getInstance().eY().R(() -> {
            this.kb.LP().addPlayer(minecraft.lT().getPlayerUUID());
            db.getInstance().eY().brW();
        });
        aBh.lt("loading-finalization");
    }

    public void fx() {
        jp.Ma();
    }

    public void fy() {
        z.tick();
        this.kj.update();
        df.gf().kY.reset();
        m.apd = false;
        this.kb.LR().bpT();
        this.jC.aym();
        f.KR();
        jl.bAa();
        if (!this.kz.q(xU.class)) {
            this.kz.zX().HX().Hv();
        }
    }

    public void fz() {
        this.kj.update();
        WV.aja();
        df.gf().kY.reset();
        dt.w("blc-game-tick");
        this.kd.brX();
        E.bAB();
        dt.w("item-texture-manager");
        dt.y("particle-renderer");
        jt.tick();
        dt.y("menu-manager");
        this.fI().tick();
        dt.y("memory-debug");
        long l2 = System.currentTimeMillis();
        if (l2 - 60000L > this.kL) {
            this.kL = l2;
            db.u("Interval: " + l2);
        }
        dt.y("main-thread-heartbeat");
        jp.Mb();
        f.KO();
        dt.x("main-thread-heartbeat");
        this.getActiveModProfile().passEvent(fT.rJ);
        db.getInstance().fl().tick();
        dt.x("blc-game-tick");
    }

    public void postTick() {
        Yl yl2 = this.getActiveModProfile();
        if (yl2 != null) {
            dt.w("blc-game-post-tick");
            yl2.passEvent(fA.rn);
            yl2.postTick();
            dt.x("blc-game-post-tick");
        }
        f.KP();
    }

    private void fA() {
        File file = new File(minecraft.UE(), "badlion_settings.json");
        if (!file.isFile()) {
            this.badlionSettings = new dE();
            this.badlionSettings.D("none");
            File file2 = new File(minecraft.UE(), "optionsbadlion.txt");
            if (file2.exists()) {
                LOGGER.info("Found old Badlion Settings file, reading.");
                this.badlionSettings.d(file2);
                LOGGER.info("Deleting old Badlion Settings file.");
                try {
                    Files.delete(file2.toPath());
                }
                catch (IOException iOException) {
                    // empty catch block
                }
            }
            this.fB();
        } else {
            try (BufferedReader bufferedReader = x.w(file);){
                this.badlionSettings = (dE)iQ.fromJson((Reader)bufferedReader, dE.class);
            }
            catch (Exception exception) {
                LOGGER.error("Failed to load Badlion Settings : " + file.getName());
                LOGGER.catching((Throwable)exception);
            }
            if (this.badlionSettings == null) {
                this.badlionSettings = new dE();
                this.badlionSettings.D("none");
                this.badlionSettings.O("Default");
            }
        }
        this.badlionSettings.init();
        blcLite = this.badlionSettings.ib().booleanValue();
        this.badlionSettings.gY();
    }

    public void fB() {
        jp.l(() -> {
            File file = new File(minecraft.UE(), "badlion_settings.json");
            try (BufferedWriter bufferedWriter = x.v(file);){
                iQ.toJson((Object)this.badlionSettings, (Appendable)bufferedWriter);
            }
            catch (Exception exception) {
                LOGGER.error("Failed to save Badlion Settings : " + file.getName());
                LOGGER.catching((Throwable)exception);
            }
        });
    }

    public afR fC() {
        return this.jC;
    }

    public void a(afR afR2) {
        this.jC = afR2;
    }

    public gv fD() {
        return this.kE;
    }

    public gG fE() {
        return this.kF;
    }

    public void a(aaj aaj2) {
        this.kn = aaj2;
    }

    public aaj fF() {
        return this.kn;
    }

    public LD fG() {
        return jM;
    }

    public void a(LD lD2) {
        jM = lD2;
    }

    public Lo fH() {
        return this.kb;
    }

    public yQ fI() {
        return this.kz;
    }

    public NG fJ() {
        return this.kA;
    }

    public azX fK() {
        return this.kR;
    }

    public boolean fL() {
        return this.kR != null;
    }

    public azX fM() {
        return this.kS;
    }

    public boolean fN() {
        return this.kS != null;
    }

    public void fO() {
        if (this.fL()) {
            this.kR.load();
        }
    }

    public void fP() {
        if (this.fN()) {
            this.kS.load();
        }
    }

    public void fQ() {
        vanillaSettings.save();
        if (!iV.isPresent()) {
            if (this.fL()) {
                this.kR.save();
            }
            if (this.fN()) {
                this.kS.save();
            }
        }
    }

    public boolean fR() {
        return this.kI;
    }

    public static void v(String string) {
        try {
            if (iU != null) {
                aGC aGC2 = new aGC(string, aGD.CRASH, db.getInstance().getWrapper().getBlcVersion(), minecraft.getVersionName(), Launch.OPTIFINE_LOADED, Launch.OPTIFINE_VERSION, jZ);
                String string2 = iR.toJson((Object)aGC2);
                LOGGER.info(string2);
                db.getInstance().getWrapper().crashData(string2);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void c(Runnable runnable) {
        if (db.getInstance().fr().is1_19AndUp() && net.badlion.clientcommon.redirect.b.lF && e.cpU != null) {
            e.cpU.P(runnable);
        } else {
            minecraft.q(runnable);
        }
    }

    public OO fS() {
        return this.jB;
    }

    public aFX fT() {
        return this.kM;
    }

    public aHv fU() {
        return this.kP;
    }

    public YC getModProfileManager() {
        return this.kQ;
    }

    @Nullable
    public Yl getActiveModProfile() {
        YC yC2 = this.getModProfileManager();
        if (yC2 == null) {
            return null;
        }
        return yC2.getActiveModProfile();
    }

    public aBG fV() {
        return this.kO;
    }

    public aBv fW() {
        return this.kN;
    }

    public azY fX() {
        return this.kB;
    }

    public dj fY() {
        if (this.kT == null) {
            this.kT = new dj();
        }
        return this.kT;
    }

    public void destroy() {
        if (b.enabled()) {
            b.gB().destroy();
        }
        this.ke.oP.delete();
        this.ke.oQ.delete();
        z.doStop();
        ais.bhq.aFd();
        this.fB();
    }

    public static List<Path> b(File file) {
        File file2 = new File(file, "blclient");
        if (!file2.exists()) {
            return Collections.emptyList();
        }
        File file3 = new File(file2, "objects");
        if (!file3.exists()) {
            return Collections.emptyList();
        }
        ArrayList<Path> arrayList = new ArrayList<Path>();
        File[] fileArray = file3.listFiles();
        if (fileArray == null) {
            return Collections.emptyList();
        }
        for (File file4 : fileArray) {
            if (!file4.isFile()) continue;
            try {
                Path path = Paths.get(file4.toURI());
                for (FileSystemProvider fileSystemProvider : FileSystemProvider.installedProviders()) {
                    try {
                        FileSystem fileSystem = fileSystemProvider.newFileSystem(path, Collections.emptyMap());
                        LOGGER.info("Adding path {}", (Object)path);
                        arrayList.add(fileSystem.getPath("assets", new String[0]));
                    }
                    catch (Throwable throwable) {}
                }
            }
            catch (Throwable throwable) {
                LOGGER.error("Failed to get path", throwable);
            }
        }
        return arrayList;
    }

    static /* synthetic */ boolean a(db db2, boolean bl2) {
        db2.kI = bl2;
        return db2.kI;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }

    static /* synthetic */ aBS a(db db2) {
        return db2.mcVersion;
    }

    static {
        boolean bl2;
        LOGGER = LogManager.getLogger(db.class);
        iS = new aKv();
        GsonBuilder gsonBuilder = aO.bBC();
        iR = gsonBuilder.create();
        iQ = gsonBuilder.setPrettyPrinting().create();
        try {
            Runtime.class.getDeclaredMethod("version", new Class[0]).invoke(null, new Object[0]);
            bl2 = false;
        }
        catch (Exception exception) {
            bl2 = true;
        }
        iT = bl2;
        blcLite = Boolean.getBoolean("blcLite");
        iV = aim.aCm();
        jc = new VP();
        jm = new Ng();
        jp = new Ly();
        jr = () -> {};
        jD = new bm();
        jE = new ae();
        jG = new XD();
        jH = new Lp();
        jK = new LB();
        vanillaSettings = new ei();
        jL = new aIv();
        jO = new Uz();
        jP = new aqg();
        jQ = n.aE(1000L);
        jR = new aLS();
        jS = new aLA();
        jT = new aME();
        jU = new aLL();
        jV = new aMJ();
        jW = new aLX();
        jX = new aKQ();
        jY = new aKY();
        jZ = "";
    }
}

