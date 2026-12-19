/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnq
 *  bpg
 *  bqn
 *  com.google.common.base.Charsets
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.Gson
 *  ff
 *  ih
 *  ns
 *  oj
 *  org.apache.commons.io.input.BoundedInputStream
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.GL11
 *  wo
 */
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.Xv;
import net.badlion.a.db;
import org.apache.commons.io.input.BoundedInputStream;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class avh {
    private static final Logger aP = LogManager.getLogger();
    private static final Gson aQ = new Gson();
    private static final ParameterizedType aR = new ParameterizedType(){

        @Override
        public Type[] getActualTypeArguments() {
            return new Type[]{String.class};
        }

        @Override
        public Type getRawType() {
            return List.class;
        }

        @Override
        public Type getOwnerType() {
            return null;
        }
    };
    private static final String[] aS = new String[]{"options.guiScale.auto", "options.guiScale.small", "options.guiScale.normal", "options.guiScale.large"};
    private static final String[] aT = new String[]{"options.particles.all", "options.particles.decreased", "options.particles.minimal"};
    private static final String[] aU = new String[]{"options.ao.off", "options.ao.min", "options.ao.max"};
    private static final String[] aV = new String[]{"options.stream.compression.low", "options.stream.compression.medium", "options.stream.compression.high"};
    private static final String[] aW = new String[]{"options.stream.chat.enabled.streaming", "options.stream.chat.enabled.always", "options.stream.chat.enabled.never"};
    private static final String[] aX = new String[]{"options.stream.chat.userFilter.all", "options.stream.chat.userFilter.subs", "options.stream.chat.userFilter.mods"};
    private static final String[] aY = new String[]{"options.stream.mic_toggle.mute", "options.stream.mic_toggle.talk"};
    private static final String[] aZ = new String[]{"options.off", "options.graphics.fast", "options.graphics.fancy"};
    public float a = 0.5f;
    public boolean b;
    public int c = -1;
    public boolean d = true;
    public boolean e;
    public boolean f = true;
    public int g = 120;
    public int h = 2;
    public boolean i = true;
    public int j = 2;
    public List<String> k = Lists.newArrayList();
    public List<String> l = Lists.newArrayList();
    public wn.b m = wn.b.a;
    public boolean n = true;
    public boolean o = true;
    public boolean p = true;
    public float q = 1.0f;
    public boolean r = true;
    public boolean s;
    public boolean t = true;
    public boolean u = false;
    public boolean v = true;
    public boolean w = false;
    public boolean x;
    public boolean y;
    public boolean z = true;
    private final Set<wo> ba = Sets.newHashSet((Object[])wo.values());
    public boolean A;
    public int B;
    public int C;
    public boolean D = true;
    public float E = 1.0f;
    public float F = 1.0f;
    public float G = 0.44366196f;
    public float H = 1.0f;
    public boolean I = true;
    public int J = 4;
    private Map<bpg, Float> bb = Maps.newEnumMap(bpg.class);
    public float K = 0.5f;
    public float L = 1.0f;
    public float M = 1.0f;
    public float N = 0.5412844f;
    public float O = 0.31690142f;
    public int P = 1;
    public boolean Q = true;
    public String R = "";
    public int S = 0;
    public int T = 0;
    public int U = 0;
    public boolean V = true;
    public boolean W = true;
    public boolean X = true;
    public avb Y = new avb("key.forward", 17, "key.categories.movement");
    public avb Z = new avb("key.left", 30, "key.categories.movement");
    public avb aa = new avb("key.back", 31, "key.categories.movement");
    public avb ab = new avb("key.right", 32, "key.categories.movement");
    public avb ac = new avb("key.jump", 57, "key.categories.movement");
    public avb ad = new avb("key.sneak", 42, "key.categories.movement");
    public avb ae = new avb("key.sprint", 29, "key.categories.movement");
    public avb af = new avb("key.inventory", 18, "key.categories.inventory");
    public avb ag = new avb("key.use", -99, "key.categories.gameplay");
    public avb ah = new avb("key.drop", 16, "key.categories.gameplay");
    public avb ai = new avb("key.attack", -100, "key.categories.gameplay");
    public avb aj = new avb("key.pickItem", -98, "key.categories.gameplay");
    public avb ak = new avb("key.chat", 20, "key.categories.multiplayer");
    public avb al = new avb("key.playerlist", 15, "key.categories.multiplayer");
    public avb am = new avb("key.command", 53, "key.categories.multiplayer");
    public avb an = new avb("key.screenshot", 60, "key.categories.misc");
    public avb ao = new avb("key.togglePerspective", 63, "key.categories.misc");
    public avb ap = new avb("key.smoothCamera", 0, "key.categories.misc");
    public avb aq = new avb("key.fullscreen", 87, "key.categories.misc");
    public avb ar = new avb("key.spectatorOutlines", 0, "key.categories.misc");
    public avb as = new avb("key.streamStartStop", 64, "key.categories.stream");
    public avb at = new avb("key.streamPauseUnpause", 65, "key.categories.stream");
    public avb au = new avb("key.streamCommercial", 0, "key.categories.stream");
    public avb av = new avb("key.streamToggleMic", 0, "key.categories.stream");
    public avb[] aw = new avb[]{new avb("key.hotbar.1", 2, "key.categories.inventory"), new avb("key.hotbar.2", 3, "key.categories.inventory"), new avb("key.hotbar.3", 4, "key.categories.inventory"), new avb("key.hotbar.4", 5, "key.categories.inventory"), new avb("key.hotbar.5", 6, "key.categories.inventory"), new avb("key.hotbar.6", 7, "key.categories.inventory"), new avb("key.hotbar.7", 8, "key.categories.inventory"), new avb("key.hotbar.8", 9, "key.categories.inventory"), new avb("key.hotbar.9", 10, "key.categories.inventory")};
    public avb[] ax = (avb[])ArrayUtils.addAll((Object[])new avb[]{this.ai, this.ag, this.Y, this.Z, this.aa, this.ab, this.ac, this.ad, this.ae, this.ah, this.af, this.ak, this.al, this.aj, this.am, this.an, this.ao, this.ap, this.as, this.at, this.au, this.av, this.aq, this.ar}, (Object[])this.aw);
    protected ave ay;
    private File bc;
    public oj az = oj.c;
    public boolean aA;
    public int aB;
    public boolean aC;
    public boolean aD;
    public boolean aE;
    public String aF = "";
    public boolean aG;
    public boolean aH;
    public float aI = 70.0f;
    public float aJ;
    public float aK;
    public int aL;
    public int aM;
    public String aN = "en_US";
    public boolean aO = false;
    public boolean ofRenderRegions = false;

    public avh(ave ave2, File file) {
        this.ay = ave2;
        this.bc = new File(file, "options.txt");
        if (ave2.U() && Runtime.getRuntime().maxMemory() >= 1000000000L) {
            avh$a.f.a(32.0f);
        } else {
            avh$a.f.a(16.0f);
        }
        this.c = ave2.U() ? 12 : 8;
        this.a();
    }

    public avh() {
    }

    public void updateVSync() {
        if (SystemUtils.IS_OS_WINDOWS && Display.isCreated()) {
            GL11.glGetError();
        }
        Display.setVSyncEnabled((boolean)this.t);
    }

    public static String c(int n2) {
        return n2 < 0 ? bnq.a((String)"key.mouseButton", (Object[])new Object[]{n2 + 101}) : (n2 < 256 ? (n2 != 0 ? Xv.KEYNAME_TO_KEYCHAR.get(Keyboard.getKeyName((int)n2)) : Keyboard.getKeyName((int)n2)) : String.format("%c", Character.valueOf((char)(n2 - 256))).toUpperCase());
    }

    public static boolean a(avb avb2) {
        int n2 = avb2.i();
        if (n2 != 0 && n2 < 256) {
            return n2 < 0 ? Mouse.isButtonDown((int)(n2 + 100)) : Keyboard.isKeyDown((int)n2);
        }
        return false;
    }

    public void a(avb avb2, int n2) {
        avb2.b(n2);
        this.b();
    }

    public void a(a a2, float f2) {
        if (a2 == avh$a.b) {
            this.a = f2;
        }
        if (a2 == avh$a.c) {
            this.aI = f2;
        }
        if (a2 == avh$a.d) {
            this.aJ = f2;
        }
        if (a2 == avh$a.i) {
            this.g = (int)f2;
        }
        if (a2 == avh$a.s) {
            this.q = f2;
            this.ay.q.d().b();
        }
        if (a2 == avh$a.B) {
            this.H = f2;
            this.ay.q.d().b();
        }
        if (a2 == avh$a.C) {
            this.G = f2;
            this.ay.q.d().b();
        }
        if (a2 == avh$a.A) {
            this.F = f2;
            this.ay.q.d().b();
        }
        if (a2 == avh$a.z) {
            this.E = f2;
            this.ay.q.d().b();
        }
        if (a2 == avh$a.D) {
            int n2 = this.J;
            this.J = (int)f2;
            if ((float)n2 != f2) {
                this.ay.T().a(this.J);
                this.ay.P().a(bmh.g);
                this.ay.T().a(false, this.J > 0);
                this.ay.B();
            }
        }
        if (a2 == avh$a.P) {
            this.v = !this.v;
            this.ay.g.a();
        }
        if (a2 == avh$a.f) {
            this.c = (int)f2;
            this.ay.g.m();
        }
        if (a2 == avh$a.F) {
            this.K = f2;
        }
        if (a2 == avh$a.G) {
            this.L = f2;
            this.ay.Y().p();
        }
        if (a2 == avh$a.H) {
            this.M = f2;
            this.ay.Y().p();
        }
        if (a2 == avh$a.I) {
            this.N = f2;
        }
        if (a2 == avh$a.J) {
            this.O = f2;
        }
    }

    public void a(a a2, int n2) {
        if (a2 == avh$a.a) {
            boolean bl2 = this.b = !this.b;
        }
        if (a2 == avh$a.n) {
            this.aL = this.aL + n2 & 3;
        }
        if (a2 == avh$a.o) {
            this.aM = (this.aM + n2) % 3;
        }
        if (a2 == avh$a.g) {
            boolean bl3 = this.d = !this.d;
        }
        if (a2 == avh$a.k) {
            this.h = (this.h + n2) % 3;
        }
        if (a2 == avh$a.E) {
            this.aO = !this.aO;
            this.ay.k.a(this.ay.S().a() || this.aO);
        }
        if (a2 == avh$a.j) {
            boolean bl4 = this.f = !this.f;
        }
        if (a2 == avh$a.h) {
            this.e = !this.e;
            this.ay.e();
        }
        if (a2 == avh$a.l) {
            this.i = !this.i;
            this.ay.g.a();
        }
        if (a2 == avh$a.m) {
            this.j = (this.j + n2) % 3;
            this.ay.g.a();
        }
        if (a2 == avh$a.p) {
            this.m = wn.b.a((this.m.a() + n2) % 3);
        }
        if (a2 == avh$a.K) {
            this.P = (this.P + n2) % 3;
        }
        if (a2 == avh$a.L) {
            boolean bl5 = this.Q = !this.Q;
        }
        if (a2 == avh$a.M) {
            this.S = (this.S + n2) % 3;
        }
        if (a2 == avh$a.N) {
            this.T = (this.T + n2) % 3;
        }
        if (a2 == avh$a.O) {
            this.U = (this.U + n2) % 2;
        }
        if (a2 == avh$a.q) {
            boolean bl6 = this.n = !this.n;
        }
        if (a2 == avh$a.r) {
            boolean bl7 = this.o = !this.o;
        }
        if (a2 == avh$a.t) {
            boolean bl8 = this.p = !this.p;
        }
        if (a2 == avh$a.u) {
            boolean bl9 = this.r = !this.r;
        }
        if (a2 == avh$a.y) {
            boolean bl10 = this.A = !this.A;
        }
        if (a2 == avh$a.v) {
            boolean bl11 = this.s = !this.s;
            if (this.ay.K() != this.s) {
                this.ay.q();
            }
        }
        if (a2 == avh$a.w) {
            this.t = !this.t;
            this.updateVSync();
        }
        if (a2 == avh$a.x) {
            this.u = !this.u;
            this.ay.g.a();
        }
        if (a2 == avh$a.P) {
            this.v = !this.v;
            this.ay.g.a();
        }
        if (a2 == avh$a.Q) {
            boolean bl12 = this.w = !this.w;
        }
        if (a2 == avh$a.R) {
            boolean bl13 = this.W = !this.W;
        }
        if (a2 == avh$a.S) {
            this.X = !this.X;
        }
        this.b();
    }

    public float a(a a2) {
        return a2 == avh$a.c ? this.aI : (a2 == avh$a.d ? this.aJ : (a2 == avh$a.e ? this.aK : (a2 == avh$a.b ? this.a : (a2 == avh$a.s ? this.q : (a2 == avh$a.B ? this.H : (a2 == avh$a.C ? this.G : (a2 == avh$a.z ? this.E : (a2 == avh$a.A ? this.F : (a2 == avh$a.i ? (float)this.g : (a2 == avh$a.D ? (float)this.J : (a2 == avh$a.f ? (float)this.c : (a2 == avh$a.F ? this.K : (a2 == avh$a.G ? this.L : (a2 == avh$a.H ? this.M : (a2 == avh$a.I ? this.N : (a2 == avh$a.J ? this.O : 0.0f))))))))))))))));
    }

    public boolean b(a a2) {
        switch (a2) {
            case a: {
                return this.b;
            }
            case g: {
                return this.d;
            }
            case h: {
                return this.e;
            }
            case j: {
                return this.f;
            }
            case q: {
                return this.n;
            }
            case r: {
                return this.o;
            }
            case t: {
                return this.p;
            }
            case u: {
                return this.r;
            }
            case v: {
                return this.s;
            }
            case w: {
                return this.t;
            }
            case x: {
                return this.u;
            }
            case y: {
                return this.A;
            }
            case L: {
                return this.Q;
            }
            case E: {
                return this.aO;
            }
            case P: {
                return this.v;
            }
            case Q: {
                return this.w;
            }
            case R: {
                return this.W;
            }
            case S: {
                return this.X;
            }
        }
        return false;
    }

    private static String a(String[] stringArray, int n2) {
        if (n2 < 0 || n2 >= stringArray.length) {
            n2 = 0;
        }
        return bnq.a((String)stringArray[n2], (Object[])new Object[0]);
    }

    public String c(a a2) {
        String string = bnq.a((String)a2.d(), (Object[])new Object[0]) + ": ";
        if (a2.a()) {
            float f2 = this.a(a2);
            float f3 = a2.c(f2);
            return a2 == avh$a.b ? (f3 == 0.0f ? string + bnq.a((String)"options.sensitivity.min", (Object[])new Object[0]) : (f3 == 1.0f ? string + bnq.a((String)"options.sensitivity.max", (Object[])new Object[0]) : string + (int)(f3 * 200.0f) + "%")) : (a2 == avh$a.c ? (f2 == 70.0f ? string + bnq.a((String)"options.fov.min", (Object[])new Object[0]) : (f2 == 110.0f ? string + bnq.a((String)"options.fov.max", (Object[])new Object[0]) : string + (int)f2)) : (a2 == avh$a.i ? (f2 == a2.Y ? string + bnq.a((String)"options.framerateLimit.max", (Object[])new Object[0]) : string + (int)f2 + " fps") : (a2 == avh$a.k ? (f2 == a2.X ? string + bnq.a((String)"options.cloudHeight.min", (Object[])new Object[0]) : string + ((int)f2 + 128)) : (a2 == avh$a.d ? (f3 == 0.0f ? string + bnq.a((String)"options.gamma.min", (Object[])new Object[0]) : (f3 == 1.0f ? string + bnq.a((String)"options.gamma.max", (Object[])new Object[0]) : string + "+" + (int)(f3 * 100.0f) + "%")) : (a2 == avh$a.e ? string + (int)(f3 * 400.0f) + "%" : (a2 == avh$a.s ? string + (int)(f3 * 90.0f + 10.0f) + "%" : (a2 == avh$a.C ? string + avt.b(f3) + "px" : (a2 == avh$a.B ? string + avt.b(f3) + "px" : (a2 == avh$a.A ? string + avt.a(f3) + "px" : (a2 == avh$a.f ? string + (int)f2 + " chunks" : (a2 == avh$a.D ? (f2 == 0.0f ? string + bnq.a((String)"options.off", (Object[])new Object[0]) : string + (int)f2) : (a2 == avh$a.J ? string + bqn.a((float)f3) + " fps" : (a2 == avh$a.I ? string + bqn.b((float)f3) + " Kbps" : (a2 == avh$a.F ? string + String.format("%.3f bpp", Float.valueOf(bqn.c((float)f3))) : (f3 == 0.0f ? string + bnq.a((String)"options.off", (Object[])new Object[0]) : string + (int)(f3 * 100.0f) + "%")))))))))))))));
        }
        if (a2.b()) {
            boolean bl2 = this.b(a2);
            return bl2 ? string + bnq.a((String)"options.on", (Object[])new Object[0]) : string + bnq.a((String)"options.off", (Object[])new Object[0]);
        }
        if (a2 == avh$a.n) {
            return string + avh.a(aS, this.aL);
        }
        if (a2 == avh$a.p) {
            return string + bnq.a((String)this.m.b(), (Object[])new Object[0]);
        }
        if (a2 == avh$a.o) {
            return string + avh.a(aT, this.aM);
        }
        if (a2 == avh$a.m) {
            return string + avh.a(aU, this.j);
        }
        if (a2 == avh$a.K) {
            return string + avh.a(aV, this.P);
        }
        if (a2 == avh$a.M) {
            return string + avh.a(aW, this.S);
        }
        if (a2 == avh$a.N) {
            return string + avh.a(aX, this.T);
        }
        if (a2 == avh$a.O) {
            return string + avh.a(aY, this.U);
        }
        if (a2 == avh$a.k) {
            return string + avh.a(aZ, this.h);
        }
        if (a2 == avh$a.l) {
            if (this.i) {
                return string + bnq.a((String)"options.graphics.fancy", (Object[])new Object[0]);
            }
            String string2 = "options.graphics.fast";
            return string + bnq.a((String)"options.graphics.fast", (Object[])new Object[0]);
        }
        return string;
    }

    public void a() {
        try {
            if (!this.bc.exists()) {
                return;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)new BoundedInputStream(Files.newInputStream(this.bc.toPath(), new OpenOption[0]), 0x100000L), Charsets.UTF_8));
            String string = "";
            this.bb.clear();
            while ((string = bufferedReader.readLine()) != null) {
                try {
                    String[] stringArray = string.split(":");
                    if (stringArray[0].equals("mouseSensitivity")) {
                        this.a = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("fov")) {
                        this.aI = this.a(stringArray[1]) * 40.0f + 70.0f;
                    }
                    if (stringArray[0].equals("gamma")) {
                        this.aJ = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("saturation")) {
                        this.aK = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("invertYMouse")) {
                        this.b = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("renderDistance")) {
                        this.c = Integer.parseInt(stringArray[1]);
                    }
                    if (stringArray[0].equals("guiScale")) {
                        this.aL = Integer.parseInt(stringArray[1]);
                    }
                    if (stringArray[0].equals("particles")) {
                        this.aM = Integer.parseInt(stringArray[1]);
                    }
                    if (stringArray[0].equals("bobView")) {
                        this.d = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("anaglyph3d")) {
                        this.e = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("maxFps")) {
                        this.g = Integer.parseInt(stringArray[1]);
                        if (this.t) {
                            this.g = (int)avh$a.i.f();
                        }
                        if (this.g <= 0 || (float)this.g > avh$a.i.f()) {
                            this.g = (int)avh$a.i.f();
                        }
                    }
                    if (stringArray[0].equals("fboEnable")) {
                        this.f = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("difficulty")) {
                        this.az = oj.a((int)Integer.parseInt(stringArray[1]));
                    }
                    if (stringArray[0].equals("fancyGraphics")) {
                        this.i = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("ao")) {
                        this.j = stringArray[1].equals("true") ? 2 : (stringArray[1].equals("false") ? 0 : Integer.parseInt(stringArray[1]));
                    }
                    if (stringArray[0].equals("renderClouds")) {
                        if (stringArray[1].equals("true")) {
                            this.h = 2;
                        } else if (stringArray[1].equals("false")) {
                            this.h = 0;
                        } else if (stringArray[1].equals("fast")) {
                            this.h = 1;
                        }
                    }
                    if (stringArray[0].equals("resourcePacks")) {
                        this.k = (List)aQ.fromJson(string.substring(string.indexOf(58) + 1), (Type)aR);
                        if (this.k == null) {
                            this.k = Lists.newArrayList();
                        }
                    }
                    if (stringArray[0].equals("incompatibleResourcePacks")) {
                        this.l = (List)aQ.fromJson(string.substring(string.indexOf(58) + 1), (Type)aR);
                        if (this.l == null) {
                            this.l = Lists.newArrayList();
                        }
                    }
                    if (stringArray[0].equals("lastServer") && stringArray.length >= 2) {
                        this.aF = string.substring(string.indexOf(58) + 1);
                    }
                    if (stringArray[0].equals("lang") && stringArray.length >= 2) {
                        this.aN = stringArray[1];
                    }
                    if (stringArray[0].equals("chatVisibility")) {
                        this.m = wn.b.a(Integer.parseInt(stringArray[1]));
                    }
                    if (stringArray[0].equals("chatColors")) {
                        this.n = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("chatLinks")) {
                        this.o = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("chatLinksPrompt")) {
                        this.p = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("chatOpacity")) {
                        this.q = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("snooperEnabled")) {
                        this.r = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("fullscreen")) {
                        this.s = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("enableVsync")) {
                        this.t = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("useVbo")) {
                        this.u = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("hideServerAddress")) {
                        this.x = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("advancedItemTooltips")) {
                        this.y = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("pauseOnLostFocus")) {
                        this.z = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("touchscreen")) {
                        this.A = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("overrideHeight")) {
                        this.C = Integer.parseInt(stringArray[1]);
                    }
                    if (stringArray[0].equals("overrideWidth")) {
                        this.B = Integer.parseInt(stringArray[1]);
                    }
                    if (stringArray[0].equals("heldItemTooltips")) {
                        this.D = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("chatHeightFocused")) {
                        this.H = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("chatHeightUnfocused")) {
                        this.G = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("chatScale")) {
                        this.E = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("chatWidth")) {
                        this.F = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("showInventoryAchievementHint")) {
                        this.I = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("mipmapLevels")) {
                        this.J = Integer.parseInt(stringArray[1]);
                    }
                    if (stringArray[0].equals("streamBytesPerPixel")) {
                        this.K = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("streamMicVolume")) {
                        this.L = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("streamSystemVolume")) {
                        this.M = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("streamKbps")) {
                        this.N = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("streamFps")) {
                        this.O = this.a(stringArray[1]);
                    }
                    if (stringArray[0].equals("streamCompression")) {
                        this.P = Integer.parseInt(stringArray[1]);
                    }
                    if (stringArray[0].equals("streamSendMetadata")) {
                        this.Q = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("streamPreferredServer") && stringArray.length >= 2) {
                        this.R = string.substring(string.indexOf(58) + 1);
                    }
                    if (stringArray[0].equals("streamChatEnabled")) {
                        this.S = Integer.parseInt(stringArray[1]);
                    }
                    if (stringArray[0].equals("streamChatUserFilter")) {
                        this.T = Integer.parseInt(stringArray[1]);
                    }
                    if (stringArray[0].equals("streamMicToggleBehavior")) {
                        this.U = Integer.parseInt(stringArray[1]);
                    }
                    if (stringArray[0].equals("forceUnicodeFont")) {
                        this.aO = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("allowBlockAlternatives")) {
                        this.v = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("reducedDebugInfo")) {
                        this.w = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("useNativeTransport")) {
                        this.V = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("entityShadows")) {
                        this.W = stringArray[1].equals("true");
                    }
                    if (stringArray[0].equals("realmsNotifications")) {
                        this.X = stringArray[1].equals("true");
                    }
                    for (avb avb2 : this.ax) {
                        if (!stringArray[0].equals("key_" + avb2.g())) continue;
                        avb2.b(Integer.parseInt(stringArray[1]));
                    }
                    for (avb avb3 : bpg.values()) {
                        if (!stringArray[0].equals("soundCategory_" + avb3.a())) continue;
                        this.bb.put((bpg)avb3, Float.valueOf(this.a(stringArray[1])));
                    }
                    for (avb avb4 : wo.values()) {
                        if (!stringArray[0].equals("modelPart_" + avb4.c())) continue;
                        this.a((wo)avb4, stringArray[1].equals("true"));
                    }
                }
                catch (Exception exception) {
                    aP.warn("Skipping bad option: " + string);
                }
            }
            avb.b();
            bufferedReader.close();
        }
        catch (Exception exception) {
            aP.error("Failed to load options", (Throwable)exception);
        }
    }

    private float a(String string) {
        return string.equals("true") ? 1.0f : (string.equals("false") ? 0.0f : Float.parseFloat(string));
    }

    public void b() {
        try {
            PrintWriter printWriter = new PrintWriter(new OutputStreamWriter((OutputStream)new FileOutputStream(this.bc), StandardCharsets.UTF_8));
            printWriter.println("invertYMouse:" + this.b);
            printWriter.println("mouseSensitivity:" + this.a);
            printWriter.println("fov:" + (this.aI - 70.0f) / 40.0f);
            printWriter.println("gamma:" + this.aJ);
            printWriter.println("saturation:" + this.aK);
            printWriter.println("renderDistance:" + this.c);
            printWriter.println("guiScale:" + this.aL);
            printWriter.println("particles:" + this.aM);
            printWriter.println("bobView:" + this.d);
            printWriter.println("anaglyph3d:" + this.e);
            printWriter.println("maxFps:" + this.g);
            printWriter.println("fboEnable:" + this.f);
            printWriter.println("difficulty:" + this.az.a());
            printWriter.println("fancyGraphics:" + this.i);
            printWriter.println("ao:" + this.j);
            switch (this.h) {
                case 0: {
                    printWriter.println("renderClouds:false");
                    break;
                }
                case 1: {
                    printWriter.println("renderClouds:fast");
                    break;
                }
                case 2: {
                    printWriter.println("renderClouds:true");
                }
            }
            printWriter.println("resourcePacks:" + aQ.toJson(this.k));
            printWriter.println("incompatibleResourcePacks:" + aQ.toJson(this.l));
            printWriter.println("lastServer:" + this.aF);
            printWriter.println("lang:" + this.aN);
            printWriter.println("chatVisibility:" + this.m.a());
            printWriter.println("chatColors:" + this.n);
            printWriter.println("chatLinks:" + this.o);
            printWriter.println("chatLinksPrompt:" + this.p);
            printWriter.println("chatOpacity:" + this.q);
            printWriter.println("snooperEnabled:" + this.r);
            printWriter.println("fullscreen:" + this.s);
            printWriter.println("enableVsync:" + this.t);
            printWriter.println("useVbo:" + this.u);
            printWriter.println("hideServerAddress:" + this.x);
            printWriter.println("advancedItemTooltips:" + this.y);
            printWriter.println("pauseOnLostFocus:" + this.z);
            printWriter.println("touchscreen:" + this.A);
            printWriter.println("overrideWidth:" + this.B);
            printWriter.println("overrideHeight:" + this.C);
            printWriter.println("heldItemTooltips:" + this.D);
            printWriter.println("chatHeightFocused:" + this.H);
            printWriter.println("chatHeightUnfocused:" + this.G);
            printWriter.println("chatScale:" + this.E);
            printWriter.println("chatWidth:" + this.F);
            printWriter.println("showInventoryAchievementHint:" + this.I);
            printWriter.println("mipmapLevels:" + this.J);
            printWriter.println("streamBytesPerPixel:" + this.K);
            printWriter.println("streamMicVolume:" + this.L);
            printWriter.println("streamSystemVolume:" + this.M);
            printWriter.println("streamKbps:" + this.N);
            printWriter.println("streamFps:" + this.O);
            printWriter.println("streamCompression:" + this.P);
            printWriter.println("streamSendMetadata:" + this.Q);
            printWriter.println("streamPreferredServer:" + this.R);
            printWriter.println("streamChatEnabled:" + this.S);
            printWriter.println("streamChatUserFilter:" + this.T);
            printWriter.println("streamMicToggleBehavior:" + this.U);
            printWriter.println("forceUnicodeFont:" + this.aO);
            printWriter.println("allowBlockAlternatives:" + this.v);
            printWriter.println("reducedDebugInfo:" + this.w);
            printWriter.println("useNativeTransport:" + this.V);
            printWriter.println("entityShadows:" + this.W);
            printWriter.println("realmsNotifications:" + this.X);
            for (avb avb2 : this.ax) {
                printWriter.println("key_" + avb2.g() + ":" + avb2.i());
            }
            for (avb avb2 : bpg.values()) {
                printWriter.println("soundCategory_" + avb2.a() + ":" + this.a((bpg)avb2));
            }
            for (avb avb3 : wo.values()) {
                printWriter.println("modelPart_" + avb3.c() + ":" + this.ba.contains(avb3));
            }
            printWriter.close();
        }
        catch (Exception exception) {
            aP.error("Failed to save options", (Throwable)exception);
        }
        this.c();
        db.getInstance().fQ();
    }

    public float a(bpg bpg2) {
        return this.bb.containsKey(bpg2) ? this.bb.get(bpg2).floatValue() : 1.0f;
    }

    public void a(bpg bpg2, float f2) {
        this.ay.W().a(bpg2, f2);
        this.bb.put(bpg2, Float.valueOf(f2));
    }

    public void c() {
        if (this.ay.h != null) {
            int n2 = 0;
            for (wo wo2 : this.ba) {
                n2 |= wo2.a();
            }
            this.ay.h.a.a((ff)new ih(this.aN, this.c, this.m, this.n, n2));
        }
    }

    public Set<wo> d() {
        return ImmutableSet.copyOf(this.ba);
    }

    public void a(wo wo2, boolean bl2) {
        if (bl2) {
            this.ba.add(wo2);
        } else {
            this.ba.remove(wo2);
        }
        this.c();
    }

    public void a(wo wo2) {
        if (!this.d().contains(wo2)) {
            this.ba.add(wo2);
        } else {
            this.ba.remove(wo2);
        }
        this.c();
    }

    public int e() {
        return this.c >= 4 ? this.h : 0;
    }

    public boolean f() {
        return this.V;
    }

    public void updateOF() {
    }

    public static enum a {
        a("options.invertMouse", false, true),
        b("options.sensitivity", true, false),
        c("options.fov", true, false, 30.0f, 110.0f, 1.0f),
        d("options.gamma", true, false),
        e("options.saturation", true, false),
        f("options.renderDistance", true, false, 2.0f, 16.0f, 1.0f),
        g("options.viewBobbing", false, true),
        h("options.anaglyph", false, true),
        i("options.framerateLimit", true, false, 10.0f, 260.0f, 5.0f),
        j("options.fboEnable", false, true),
        k("options.renderClouds", false, false),
        l("options.graphics", false, false),
        m("options.ao", false, false),
        n("options.guiScale", false, false),
        o("options.particles", false, false),
        p("options.chat.visibility", false, false),
        q("options.chat.color", false, true),
        r("options.chat.links", false, true),
        s("options.chat.opacity", true, false),
        t("options.chat.links.prompt", false, true),
        u("options.snooper", false, true),
        v("options.fullscreen", false, true),
        w("options.vsync", false, true),
        x("options.vbo", false, true),
        y("options.touchscreen", false, true),
        z("options.chat.scale", true, false),
        A("options.chat.width", true, false),
        B("options.chat.height.focused", true, false),
        C("options.chat.height.unfocused", true, false),
        D("options.mipmapLevels", true, false, 0.0f, 4.0f, 1.0f),
        E("options.forceUnicodeFont", false, true),
        F("options.stream.bytesPerPixel", true, false),
        G("options.stream.micVolumne", true, false),
        H("options.stream.systemVolume", true, false),
        I("options.stream.kbps", true, false),
        J("options.stream.fps", true, false),
        K("options.stream.compression", false, false),
        L("options.stream.sendMetadata", false, true),
        M("options.stream.chat.enabled", false, false),
        N("options.stream.chat.userFilter", false, false),
        O("options.stream.micToggleBehavior", false, false),
        P("options.blockAlternatives", false, true),
        Q("options.reducedDebugInfo", false, true),
        R("options.entityShadows", false, true),
        S("options.realmsNotifications", false, true);

        private final boolean T;
        private final boolean U;
        private final String V;
        private final float W;
        private float X;
        private float Y;

        public static a a(int n2) {
            for (a a2 : avh$a.values()) {
                if (a2.c() != n2) continue;
                return a2;
            }
            return null;
        }

        private a(String string2, boolean bl2, boolean bl3) {
            this(string2, bl2, bl3, 0.0f, 1.0f, 0.0f);
        }

        private a(String string2, boolean bl2, boolean bl3, float f2, float f3, float f4) {
            this.V = string2;
            this.T = bl2;
            this.U = bl3;
            this.X = f2;
            this.Y = f3;
            this.W = f4;
        }

        public boolean a() {
            return this.T;
        }

        public boolean b() {
            return this.U;
        }

        public int c() {
            return this.ordinal();
        }

        public String d() {
            return this.V;
        }

        public float f() {
            return this.Y;
        }

        public void a(float f2) {
            this.Y = f2;
        }

        public float c(float f2) {
            return ns.a((float)((this.e(f2) - this.X) / (this.Y - this.X)), (float)0.0f, (float)1.0f);
        }

        public float d(float f2) {
            return this.e(this.X + (this.Y - this.X) * ns.a((float)f2, (float)0.0f, (float)1.0f));
        }

        public float e(float f2) {
            f2 = this.f(f2);
            return ns.a((float)f2, (float)this.X, (float)this.Y);
        }

        protected float f(float f2) {
            if (this.W > 0.0f) {
                f2 = this.W * (float)Math.round(f2 / this.W);
            }
            return f2;
        }
    }
}

