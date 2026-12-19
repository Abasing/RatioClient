import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.net.SocketAddress;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import javax.imageio.ImageIO;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.IOUtils;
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

public class ave implements od, os {
   private static final Logger K = LogManager.getLogger();
   private static final jy L = new jy("textures/gui/title/mojang.png");
   public static final boolean a = g.a() == g.a.d;
   public static byte[] b = new byte[10485760];
   private static final List<DisplayMode> M = Lists.newArrayList(new DisplayMode[]{new DisplayMode(2560, 1600), new DisplayMode(2880, 1800)});
   private final File N;
   private final PropertyMap O;
   private final PropertyMap P;
   private bde Q;
   private bmj R;
   private static ave S;
   public bda c;
   private boolean T;
   private boolean U = true;
   private boolean V;
   private b W;
   public int d;
   public int e;
   private boolean X = false;
   private avl Y = new avl(20.0F);
   private or Z = new or("client", this, MinecraftServer.az());
   public bdb f;
   public bfr g;
   private biu aa;
   private bjh ab;
   private bfn ac;
   public bew h;
   private pk ad;
   public pk i;
   public bec j;
   private final avm ae;
   private boolean af;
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
   private final File ak;
   private final String al;
   private final Proxy am;
   private atr an;
   private static int ao;
   private int ap;
   private String aq;
   private int ar;
   public boolean w;
   long x = J();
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
   private bou aP;
   private bgd aQ;
   volatile boolean B = true;
   public String C = "";
   public boolean D = false;
   public boolean E = false;
   public boolean F = false;
   public boolean G = true;
   long H = J();
   int I;
   long J = -1L;
   private String aR = "root";

   public ave(bao var1) {
      S = this;
      this.v = snowman.c.a;
      this.ak = snowman.c.c;
      this.N = snowman.c.b;
      this.al = snowman.d.b;
      this.O = snowman.a.b;
      this.P = snowman.a.c;
      this.aB = new bna(new bmy(snowman.c.c, snowman.c.d).a());
      this.am = snowman.a.d == null ? Proxy.NO_PROXY : snowman.a.d;
      this.aK = new YggdrasilAuthenticationService(snowman.a.d, UUID.randomUUID().toString()).createMinecraftSessionService();
      this.ae = snowman.a.a;
      K.info("Setting user: " + this.ae.c());
      K.info("(Session ID is " + this.ae.a() + ")");
      this.au = snowman.d.a;
      this.d = snowman.b.a > 0 ? snowman.b.a : 1;
      this.e = snowman.b.b > 0 ? snowman.b.b : 1;
      this.ah = snowman.b.a;
      this.ai = snowman.b.b;
      this.T = snowman.b.c;
      this.at = as();
      this.aj = new bpo(this);
      if (snowman.e.a != null) {
         this.aq = snowman.e.a;
         this.ar = snowman.e.b;
      }

      ImageIO.setUseCache(false);
      kb.c();
   }

   public void a() {
      this.B = true;

      try {
         this.am();
      } catch (Throwable var11) {
         b snowman = b.a(var11, "Initializing game");
         snowman.a("Initialization");
         this.c(this.b(snowman));
         return;
      }

      try {
         try {
            while (this.B) {
               if (this.V && this.W != null) {
                  this.c(this.W);
                  return;
               } else {
                  try {
                     this.av();
                  } catch (OutOfMemoryError var10) {
                     this.l();
                     this.a(new axo());
                     System.gc();
                  }
               }
            }

            return;
         } catch (avk var12) {
         } catch (e var13) {
            this.b(var13.a());
            this.l();
            K.fatal("Reported exception thrown!", var13);
            this.c(var13.a());
         } catch (Throwable var14) {
            b snowman = this.b(new b("Unexpected error", var14));
            this.l();
            K.fatal("Unreported exception thrown!", var14);
            this.c(snowman);
         }
      } finally {
         this.g();
      }
   }

   private void am() throws LWJGLException, IOException {
      this.t = new avh(this, this.v);
      this.aA.add(this.aB);
      this.at();
      if (this.t.C > 0 && this.t.B > 0) {
         this.d = this.t.B;
         this.e = this.t.C;
      }

      K.info("LWJGL Version: " + Sys.getVersion());
      this.ar();
      this.aq();
      this.ap();
      bqs.a();
      this.aF = new bfw(this.d, this.e, true);
      this.aF.a(0.0F, 0.0F, 0.0F, 0.0F);
      this.an();
      this.aC = new bnm(this.N, new File(this.v, "server-resource-packs"), this.aB, this.az, this.t);
      this.ay = new bnn(this.az);
      this.aD = new bns(this.az, this.t.aN);
      this.ay.a(this.aD);
      this.e();
      this.R = new bmj(this.ay);
      this.ay.a(this.R);
      this.a(this.R);
      this.ao();
      this.aL = new bnp(this.R, new File(this.ak, "skins"), this.aK);
      this.an = new atk(new File(this.v, "saves"));
      this.aH = new bpz(this.ay, this.t);
      this.ay.a(this.aH);
      this.aI = new bpv(this);
      this.k = new avn(this.t, new jy("textures/font/ascii.png"), this.R, false);
      if (this.t.aN != null) {
         this.k.a(this.d());
         this.k.b(this.aD.b());
      }

      this.l = new avn(this.t, new jy("textures/font/ascii_sga.png"), this.R, false);
      this.ay.a(this.k);
      this.ay.a(this.l);
      this.ay.a(new bnf());
      this.ay.a(new bne());
      mr.f.a(new ms() {
         @Override
         public String a(String var1) {
            try {
               return String.format(snowman, avh.c(ave.this.t.af.i()));
            } catch (Exception var3) {
               return "Error: " + var3.getLocalizedMessage();
            }
         }
      });
      this.u = new avf();
      this.b("Pre startup");
      bfl.w();
      bfl.j(7425);
      bfl.a(1.0);
      bfl.j();
      bfl.c(515);
      bfl.d();
      bfl.a(516, 0.1F);
      bfl.e(1029);
      bfl.n(5889);
      bfl.D();
      bfl.n(5888);
      this.b("Startup");
      this.aG = new bmh("textures");
      this.aG.a(this.t.J);
      this.R.a(bmh.g, (bmn)this.aG);
      this.R.a(bmh.g);
      this.aG.a(false, this.t.J > 0);
      this.aP = new bou(this.aG);
      this.ay.a(this.aP);
      this.ab = new bjh(this.R, this.aP);
      this.aa = new biu(this.R, this.ab);
      this.ac = new bfn(this);
      this.ay.a(this.ab);
      this.o = new bfk(this, this.ay);
      this.ay.a(this.o);
      this.aQ = new bgd(this.aP.c(), this.t);
      this.ay.a(this.aQ);
      this.g = new bfr(this);
      this.ay.a(this.g);
      this.p = new ayd(this);
      bfl.b(0, 0, this.d, this.e);
      this.j = new bec(this.f, this.R);
      this.b("Post startup");
      this.q = new avo(this);
      if (this.aq != null) {
         this.a(new awz(new aya(), this, this.aq, this.ar));
      } else {
         this.a(new aya());
      }

      this.R.c(this.aJ);
      this.aJ = null;
      this.n = new avi(this);
      if (this.t.s && !this.T) {
         this.q();
      }

      try {
         Display.setVSyncEnabled(this.t.t);
      } catch (OpenGLException var2) {
         this.t.t = false;
         this.t.b();
      }

      this.g.b();
   }

   private void an() {
      this.az.a(new boo(), bon.class);
      this.az.a(new boe(), bod.class);
      this.az.a(new bob(), boa.class);
      this.az.a(new bok(), boj.class);
      this.az.a(new boh(), bog.class);
   }

   private void ao() {
      try {
         this.aE = new bqn(this, (Property)Iterables.getFirst(this.O.get("twitch_access_token"), null));
      } catch (Throwable var2) {
         this.aE = new bqo(var2);
         K.error("Couldn't initialize twitch stream");
      }
   }

   private void ap() throws LWJGLException {
      Display.setResizable(true);
      Display.setTitle("Minecraft 1.8.9");

      try {
         Display.create(new PixelFormat().withDepthBits(24));
      } catch (LWJGLException var4) {
         K.error("Couldn't set pixel format", var4);

         try {
            Thread.sleep(1000L);
         } catch (InterruptedException var3) {
         }

         if (this.T) {
            this.au();
         }

         Display.create();
      }
   }

   private void aq() throws LWJGLException {
      if (this.T) {
         Display.setFullscreen(true);
         DisplayMode snowman = Display.getDisplayMode();
         this.d = Math.max(1, snowman.getWidth());
         this.e = Math.max(1, snowman.getHeight());
      } else {
         Display.setDisplayMode(new DisplayMode(this.d, this.e));
      }
   }

   private void ar() {
      g.a snowman = g.a();
      if (snowman != g.a.d) {
         InputStream snowmanx = null;
         InputStream snowmanxx = null;

         try {
            snowmanx = this.aB.c(new jy("icons/icon_16x16.png"));
            snowmanxx = this.aB.c(new jy("icons/icon_32x32.png"));
            if (snowmanx != null && snowmanxx != null) {
               Display.setIcon(new ByteBuffer[]{this.a(snowmanx), this.a(snowmanxx)});
            }
         } catch (IOException var8) {
            K.error("Couldn't set icon", var8);
         } finally {
            IOUtils.closeQuietly(snowmanx);
            IOUtils.closeQuietly(snowmanxx);
         }
      }
   }

   private static boolean as() {
      String[] snowman = new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"};

      for (String snowmanx : snowman) {
         String snowmanxx = System.getProperty(snowmanx);
         if (snowmanxx != null && snowmanxx.contains("64")) {
            return true;
         }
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
      Thread snowman = new Thread("Timer hack thread") {
         @Override
         public void run() {
            while (ave.this.B) {
               try {
                  Thread.sleep(2147483647L);
               } catch (InterruptedException var2) {
               }
            }
         }
      };
      snowman.setDaemon(true);
      snowman.start();
   }

   public void a(b var1) {
      this.V = true;
      this.W = snowman;
   }

   public void c(b var1) {
      File snowman = new File(A().v, "crash-reports");
      File snowmanx = new File(snowman, "crash-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + "-client.txt");
      kb.a(snowman.e());
      if (snowman.f() != null) {
         kb.a("#@!@# Game crashed! Crash report saved to: #@!@# " + snowman.f());
         System.exit(-1);
      } else if (snowman.a(snowmanx)) {
         kb.a("#@!@# Game crashed! Crash report saved to: #@!@# " + snowmanx.getAbsolutePath());
         System.exit(-1);
      } else {
         kb.a("#@?@# Game crashed! Crash report could not be saved. #@?@#");
         System.exit(-2);
      }
   }

   public boolean d() {
      return this.aD.a() || this.t.aO;
   }

   public void e() {
      List<bnk> snowman = Lists.newArrayList(this.aA);

      for (bnm.a snowmanx : this.aC.c()) {
         snowman.add(snowmanx.c());
      }

      if (this.aC.e() != null) {
         snowman.add(this.aC.e());
      }

      try {
         this.ay.a(snowman);
      } catch (RuntimeException var4) {
         K.info("Caught error stitching, removing all assigned resourcepacks", var4);
         snowman.clear();
         snowman.addAll(this.aA);
         this.aC.a(Collections.emptyList());
         this.ay.a(snowman);
         this.t.k.clear();
         this.t.l.clear();
         this.t.b();
      }

      this.aD.a(snowman);
      if (this.g != null) {
         this.g.a();
      }
   }

   private ByteBuffer a(InputStream var1) throws IOException {
      BufferedImage snowman = ImageIO.read(snowman);
      int[] snowmanx = snowman.getRGB(0, 0, snowman.getWidth(), snowman.getHeight(), null, 0, snowman.getWidth());
      ByteBuffer snowmanxx = ByteBuffer.allocate(4 * snowmanx.length);

      for (int snowmanxxx : snowmanx) {
         snowmanxx.putInt(snowmanxxx << 8 | snowmanxxx >> 24 & 0xFF);
      }

      ((Buffer)snowmanxx).flip();
      return snowmanxx;
   }

   private void au() throws LWJGLException {
      Set<DisplayMode> snowman = Sets.newHashSet();
      Collections.addAll(snowman, Display.getAvailableDisplayModes());
      DisplayMode snowmanx = Display.getDesktopDisplayMode();
      if (!snowman.contains(snowmanx) && g.a() == g.a.d) {
         for (DisplayMode snowmanxx : M) {
            boolean snowmanxxx = true;

            for (DisplayMode snowmanxxxx : snowman) {
               if (snowmanxxxx.getBitsPerPixel() == 32 && snowmanxxxx.getWidth() == snowmanxx.getWidth() && snowmanxxxx.getHeight() == snowmanxx.getHeight()) {
                  snowmanxxx = false;
                  break;
               }
            }

            if (!snowmanxxx) {
               for (DisplayMode snowmanxxxxx : snowman) {
                  if (snowmanxxxxx.getBitsPerPixel() == 32 && snowmanxxxxx.getWidth() == snowmanxx.getWidth() / 2 && snowmanxxxxx.getHeight() == snowmanxx.getHeight() / 2) {
                     snowmanx = snowmanxxxxx;
                     break;
                  }
               }
            }
         }
      }

      Display.setDisplayMode(snowmanx);
      this.d = snowmanx.getWidth();
      this.e = snowmanx.getHeight();
   }

   private void a(bmj var1) throws LWJGLException {
      avr snowman = new avr(this);
      int snowmanx = snowman.e();
      bfw snowmanxx = new bfw(snowman.a() * snowmanx, snowman.b() * snowmanx, true);
      snowmanxx.a(false);
      bfl.n(5889);
      bfl.D();
      bfl.a(0.0, snowman.a(), snowman.b(), 0.0, 1000.0, 3000.0);
      bfl.n(5888);
      bfl.D();
      bfl.b(0.0F, 0.0F, -2000.0F);
      bfl.f();
      bfl.n();
      bfl.i();
      bfl.w();
      InputStream snowmanxxx = null;

      try {
         snowmanxxx = this.aB.a(L);
         this.aJ = snowman.a("logo", new blz(ImageIO.read(snowmanxxx)));
         snowman.a(this.aJ);
      } catch (IOException var12) {
         K.error("Unable to load logo: " + L, var12);
      } finally {
         IOUtils.closeQuietly(snowmanxxx);
      }

      bfx snowmanxxxx = bfx.a();
      bfd snowmanxxxxx = snowmanxxxx.c();
      snowmanxxxxx.a(7, bms.i);
      snowmanxxxxx.b(0.0, (double)this.e, 0.0).a(0.0, 0.0).b(255, 255, 255, 255).d();
      snowmanxxxxx.b((double)this.d, (double)this.e, 0.0).a(0.0, 0.0).b(255, 255, 255, 255).d();
      snowmanxxxxx.b((double)this.d, 0.0, 0.0).a(0.0, 0.0).b(255, 255, 255, 255).d();
      snowmanxxxxx.b(0.0, 0.0, 0.0).a(0.0, 0.0).b(255, 255, 255, 255).d();
      snowmanxxxx.b();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      int snowmanxxxxxx = 256;
      int snowmanxxxxxxx = 256;
      this.a((snowman.a() - snowmanxxxxxx) / 2, (snowman.b() - snowmanxxxxxxx) / 2, 0, 0, snowmanxxxxxx, snowmanxxxxxxx, 255, 255, 255, 255);
      bfl.f();
      bfl.n();
      snowmanxx.e();
      snowmanxx.c(snowman.a() * snowmanx, snowman.b() * snowmanx);
      bfl.d();
      bfl.a(516, 0.1F);
      this.h();
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      float snowman = 0.00390625F;
      float snowmanx = 0.00390625F;
      bfd snowmanxx = bfx.a().c();
      snowmanxx.a(7, bms.i);
      snowmanxx.b((double)snowman, (double)(snowman + snowman), 0.0).a((double)(snowman * snowman), (double)((snowman + snowman) * snowmanx)).b(snowman, snowman, snowman, snowman).d();
      snowmanxx.b((double)(snowman + snowman), (double)(snowman + snowman), 0.0).a((double)((snowman + snowman) * snowman), (double)((snowman + snowman) * snowmanx)).b(snowman, snowman, snowman, snowman).d();
      snowmanxx.b((double)(snowman + snowman), (double)snowman, 0.0).a((double)((snowman + snowman) * snowman), (double)(snowman * snowmanx)).b(snowman, snowman, snowman, snowman).d();
      snowmanxx.b((double)snowman, (double)snowman, 0.0).a((double)(snowman * snowman), (double)(snowman * snowmanx)).b(snowman, snowman, snowman, snowman).d();
      bfx.a().b();
   }

   public atr f() {
      return this.an;
   }

   public void a(axu var1) {
      if (this.m != null) {
         this.m.m();
      }

      if (snowman == null && this.f == null) {
         snowman = new aya();
      } else if (snowman == null && this.h.bn() <= 0.0F) {
         snowman = new axe();
      }

      if (snowman instanceof aya) {
         this.t.aC = false;
         this.q.d().a();
      }

      this.m = snowman;
      if (snowman != null) {
         this.o();
         avr snowman = new avr(this);
         int snowmanx = snowman.a();
         int snowmanxx = snowman.b();
         snowman.a(this, snowmanx, snowmanxx);
         this.r = false;
      } else {
         this.aH.e();
         this.n();
      }
   }

   private void b(String var1) {
      if (this.U) {
         int snowman = GL11.glGetError();
         if (snowman != 0) {
            String snowmanx = GLU.gluErrorString(snowman);
            K.error("########## GL ERROR ##########");
            K.error("@ " + snowman);
            K.error(snowman + ": " + snowmanx);
         }
      }
   }

   public void g() {
      try {
         this.aE.f();
         K.info("Stopping!");

         try {
            this.a(null);
         } catch (Throwable var5) {
         }

         this.aH.d();
      } finally {
         Display.destroy();
         if (!this.V) {
            System.exit(0);
         }
      }

      System.gc();
   }

   private void av() {
      long snowman = System.nanoTime();
      this.A.a("root");
      if (Display.isCreated() && Display.isCloseRequested()) {
         this.m();
      }

      if (this.af && this.f != null) {
         float snowmanx = this.Y.c;
         this.Y.a();
         this.Y.c = snowmanx;
      } else {
         this.Y.a();
      }

      this.A.a("scheduledExecutables");
      synchronized (this.aM) {
         while (!this.aM.isEmpty()) {
            g.a(this.aM.poll(), K);
         }
      }

      this.A.b();
      long snowmanx = System.nanoTime();
      this.A.a("tick");

      for (int snowmanxx = 0; snowmanxx < this.Y.b; snowmanxx++) {
         this.s();
      }

      this.A.c("preRenderErrors");
      long snowmanxx = System.nanoTime() - snowmanx;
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
         this.o.a(this.Y.c, snowman);
         this.A.b();
      }

      this.A.b();
      if (this.t.aC && this.t.aD && !this.t.aA) {
         if (!this.A.a) {
            this.A.a();
         }

         this.A.a = true;
         this.a(snowmanxx);
      } else {
         this.A.a = false;
         this.J = System.nanoTime();
      }

      this.p.a();
      this.aF.e();
      bfl.F();
      bfl.E();
      this.aF.c(this.d, this.e);
      bfl.F();
      bfl.E();
      this.o.b(this.Y.c);
      bfl.F();
      this.A.a("root");
      this.h();
      Thread.yield();
      this.A.a("stream");
      this.A.a("update");
      this.aE.g();
      this.A.c("submit");
      this.aE.h();
      this.A.b();
      this.A.b();
      this.b("Post render");
      this.I++;
      this.af = this.F() && this.m != null && this.m.d() && !this.aj.b();
      long snowmanxxx = System.nanoTime();
      this.y.a(snowmanxxx - this.z);
      this.z = snowmanxxx;

      while (J() >= this.H + 1000L) {
         ao = this.I;
         this.C = String.format(
            "%d fps (%d chunk update%s) T: %s%s%s%s%s",
            ao,
            bht.a,
            bht.a != 1 ? "s" : "",
            this.t.g == avh.a.i.f() ? "inf" : this.t.g,
            this.t.t ? " vsync" : "",
            this.t.i ? "" : " fast",
            this.t.h == 0 ? "" : (this.t.h == 1 ? " fast-clouds" : " fancy-clouds"),
            bqs.f() ? " vbo" : ""
         );
         bht.a = 0;
         this.H += 1000L;
         this.I = 0;
         this.Z.b();
         if (!this.Z.d()) {
            this.Z.a();
         }
      }

      if (this.k()) {
         this.A.a("fpslimit_wait");
         Display.sync(this.j());
         this.A.b();
      }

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
         int snowman = this.d;
         int snowmanx = this.e;
         this.d = Display.getWidth();
         this.e = Display.getHeight();
         if (this.d != snowman || this.e != snowmanx) {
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
      return this.f == null && this.m != null ? 30 : this.t.g;
   }

   public boolean k() {
      return this.j() < avh.a.i.f();
   }

   public void l() {
      try {
         b = new byte[0];
         this.g.k();
      } catch (Throwable var3) {
      }

      try {
         System.gc();
         this.a(null);
      } catch (Throwable var2) {
      }

      System.gc();
   }

   private void b(int var1) {
      List<nt.a> snowman = this.A.b(this.aR);
      if (snowman != null && !snowman.isEmpty()) {
         nt.a snowmanx = snowman.remove(0);
         if (snowman == 0) {
            if (snowmanx.c.length() > 0) {
               int snowmanxx = this.aR.lastIndexOf(".");
               if (snowmanxx >= 0) {
                  this.aR = this.aR.substring(0, snowmanxx);
               }
            }
         } else {
            snowman--;
            if (snowman < snowman.size() && !snowman.get(snowman).c.equals("unspecified")) {
               if (this.aR.length() > 0) {
                  this.aR = this.aR + ".";
               }

               this.aR = this.aR + snowman.get(snowman).c;
            }
         }
      }
   }

   private void a(long var1) {
      if (this.A.a) {
         List<nt.a> snowman = this.A.b(this.aR);
         nt.a snowmanx = snowman.remove(0);
         bfl.m(256);
         bfl.n(5889);
         bfl.g();
         bfl.D();
         bfl.a(0.0, this.d, this.e, 0.0, 1000.0, 3000.0);
         bfl.n(5888);
         bfl.D();
         bfl.b(0.0F, 0.0F, -2000.0F);
         GL11.glLineWidth(1.0F);
         bfl.x();
         bfx snowmanxx = bfx.a();
         bfd snowmanxxx = snowmanxx.c();
         int snowmanxxxx = 160;
         int snowmanxxxxx = this.d - snowmanxxxx - 10;
         int snowmanxxxxxx = this.e - snowmanxxxx * 2;
         bfl.l();
         snowmanxxx.a(7, bms.f);
         snowmanxxx.b((double)(snowmanxxxxx - snowmanxxxx * 1.1F), (double)(snowmanxxxxxx - snowmanxxxx * 0.6F - 16.0F), 0.0).b(200, 0, 0, 0).d();
         snowmanxxx.b((double)(snowmanxxxxx - snowmanxxxx * 1.1F), (double)(snowmanxxxxxx + snowmanxxxx * 2), 0.0).b(200, 0, 0, 0).d();
         snowmanxxx.b((double)(snowmanxxxxx + snowmanxxxx * 1.1F), (double)(snowmanxxxxxx + snowmanxxxx * 2), 0.0).b(200, 0, 0, 0).d();
         snowmanxxx.b((double)(snowmanxxxxx + snowmanxxxx * 1.1F), (double)(snowmanxxxxxx - snowmanxxxx * 0.6F - 16.0F), 0.0).b(200, 0, 0, 0).d();
         snowmanxx.b();
         bfl.k();
         double snowmanxxxxxxx = 0.0;

         for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowman.size(); snowmanxxxxxxxx++) {
            nt.a snowmanxxxxxxxxx = snowman.get(snowmanxxxxxxxx);
            int snowmanxxxxxxxxxx = ns.c(snowmanxxxxxxxxx.a / 4.0) + 1;
            snowmanxxx.a(6, bms.f);
            int snowmanxxxxxxxxxxx = snowmanxxxxxxxxx.a();
            int snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx >> 16 & 0xFF;
            int snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx >> 8 & 0xFF;
            int snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx & 0xFF;
            snowmanxxx.b((double)snowmanxxxxx, (double)snowmanxxxxxx, 0.0).b(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx, 255).d();

            for (int snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx; snowmanxxxxxxxxxxxxxxx >= 0; snowmanxxxxxxxxxxxxxxx--) {
               float snowmanxxxxxxxxxxxxxxxx = (float)((snowmanxxxxxxx + snowmanxxxxxxxxx.a * snowmanxxxxxxxxxxxxxxx / snowmanxxxxxxxxxx) * (float) Math.PI * 2.0 / 100.0);
               float snowmanxxxxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxxxxxx) * snowmanxxxx;
               float snowmanxxxxxxxxxxxxxxxxxx = ns.b(snowmanxxxxxxxxxxxxxxxx) * snowmanxxxx * 0.5F;
               snowmanxxx.b((double)(snowmanxxxxx + snowmanxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxx - snowmanxxxxxxxxxxxxxxxxxx), 0.0)
                  .b(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx, 255)
                  .d();
            }

            snowmanxx.b();
            snowmanxxx.a(5, bms.f);

            for (int snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx; snowmanxxxxxxxxxxxxxxx >= 0; snowmanxxxxxxxxxxxxxxx--) {
               float snowmanxxxxxxxxxxxxxxxx = (float)((snowmanxxxxxxx + snowmanxxxxxxxxx.a * snowmanxxxxxxxxxxxxxxx / snowmanxxxxxxxxxx) * (float) Math.PI * 2.0 / 100.0);
               float snowmanxxxxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxxxxxx) * snowmanxxxx;
               float snowmanxxxxxxxxxxxxxxxxxx = ns.b(snowmanxxxxxxxxxxxxxxxx) * snowmanxxxx * 0.5F;
               snowmanxxx.b((double)(snowmanxxxxx + snowmanxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxx - snowmanxxxxxxxxxxxxxxxxxx), 0.0)
                  .b(snowmanxxxxxxxxxxxx >> 1, snowmanxxxxxxxxxxxxx >> 1, snowmanxxxxxxxxxxxxxx >> 1, 255)
                  .d();
               snowmanxxx.b((double)(snowmanxxxxx + snowmanxxxxxxxxxxxxxxxxx), (double)(snowmanxxxxxx - snowmanxxxxxxxxxxxxxxxxxx + 10.0F), 0.0)
                  .b(snowmanxxxxxxxxxxxx >> 1, snowmanxxxxxxxxxxxxx >> 1, snowmanxxxxxxxxxxxxxx >> 1, 255)
                  .d();
            }

            snowmanxx.b();
            snowmanxxxxxxx += snowmanxxxxxxxxx.a;
         }

         DecimalFormat snowmanxxxxxxxx = new DecimalFormat("##0.00");
         bfl.w();
         String snowmanxxxxxxxxx = "";
         if (!snowmanx.c.equals("unspecified")) {
            snowmanxxxxxxxxx = snowmanxxxxxxxxx + "[0] ";
         }

         if (snowmanx.c.length() == 0) {
            snowmanxxxxxxxxx = snowmanxxxxxxxxx + "ROOT ";
         } else {
            snowmanxxxxxxxxx = snowmanxxxxxxxxx + snowmanx.c + " ";
         }

         int snowmanxxxxxxxxxx = 16777215;
         this.k.a(snowmanxxxxxxxxx, (float)(snowmanxxxxx - snowmanxxxx), (float)(snowmanxxxxxx - snowmanxxxx / 2 - 16), snowmanxxxxxxxxxx);
         this.k.a(snowmanxxxxxxxxx = snowmanxxxxxxxx.format(snowmanx.b) + "%", (float)(snowmanxxxxx + snowmanxxxx - this.k.a(snowmanxxxxxxxxx)), (float)(snowmanxxxxxx - snowmanxxxx / 2 - 16), snowmanxxxxxxxxxx);

         for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < snowman.size(); snowmanxxxxxxxxxxx++) {
            nt.a snowmanxxxxxxxxxxxx = snowman.get(snowmanxxxxxxxxxxx);
            String snowmanxxxxxxxxxxxxx = "";
            if (snowmanxxxxxxxxxxxx.c.equals("unspecified")) {
               snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx + "[?] ";
            } else {
               snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx + "[" + (snowmanxxxxxxxxxxx + 1) + "] ";
            }

            snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx + snowmanxxxxxxxxxxxx.c;
            this.k.a(snowmanxxxxxxxxxxxxx, (float)(snowmanxxxxx - snowmanxxxx), (float)(snowmanxxxxxx + snowmanxxxx / 2 + snowmanxxxxxxxxxxx * 8 + 20), snowmanxxxxxxxxxxxx.a());
            this.k
               .a(
                  snowmanxxxxxxxxxxxxx = snowmanxxxxxxxx.format(snowmanxxxxxxxxxxxx.a) + "%",
                  (float)(snowmanxxxxx + snowmanxxxx - 50 - this.k.a(snowmanxxxxxxxxxxxxx)),
                  (float)(snowmanxxxxxx + snowmanxxxx / 2 + snowmanxxxxxxxxxxx * 8 + 20),
                  snowmanxxxxxxxxxxxx.a()
               );
            this.k
               .a(
                  snowmanxxxxxxxxxxxxx = snowmanxxxxxxxx.format(snowmanxxxxxxxxxxxx.b) + "%",
                  (float)(snowmanxxxxx + snowmanxxxx - this.k.a(snowmanxxxxxxxxxxxxx)),
                  (float)(snowmanxxxxxx + snowmanxxxx / 2 + snowmanxxxxxxxxxxx * 8 + 20),
                  snowmanxxxxxxxxxxxx.a()
               );
         }
      }
   }

   public void m() {
      this.B = false;
   }

   public void n() {
      if (Display.isActive()) {
         if (!this.w) {
            this.w = true;
            this.u.a();
            this.a(null);
            this.ag = 10000;
         }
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
         this.a(new axp());
         if (this.F() && !this.aj.b()) {
            this.aH.a();
         }
      }
   }

   private void b(boolean var1) {
      if (!snowman) {
         this.ag = 0;
      }

      if (this.ag <= 0 && !this.h.bS()) {
         if (snowman && this.s != null && this.s.a == auh.a.b) {
            cj snowman = this.s.a();
            if (this.f.p(snowman).c().t() != arm.a && this.c.c(snowman, this.s.b)) {
               this.j.a(snowman, this.s.b);
               this.h.bw();
            }
         } else {
            this.c.c();
         }
      }
   }

   private void aw() {
      if (this.ag <= 0) {
         this.h.bw();
         if (this.s == null) {
            K.error("Null returned as 'hitResult', this shouldn't happen!");
            if (this.c.g()) {
               this.ag = 10;
            }
         } else {
            switch (this.s.a) {
               case c:
                  this.c.a(this.h, this.s.d);
                  break;
               case b:
                  cj snowman = this.s.a();
                  if (this.f.p(snowman).c().t() != arm.a) {
                     this.c.b(snowman, this.s.b);
                     break;
                  }
               case a:
               default:
                  if (this.c.g()) {
                     this.ag = 10;
                  }
            }
         }
      }
   }

   private void ax() {
      if (!this.c.m()) {
         this.ap = 4;
         boolean snowman = true;
         zx snowmanx = this.h.bi.h();
         if (this.s == null) {
            K.warn("Null returned as 'hitResult', this shouldn't happen!");
         } else {
            switch (this.s.a) {
               case c:
                  if (this.c.a(this.h, this.s.d, this.s)) {
                     snowman = false;
                  } else if (this.c.b(this.h, this.s.d)) {
                     snowman = false;
                  }
                  break;
               case b:
                  cj snowmanxx = this.s.a();
                  if (this.f.p(snowmanxx).c().t() != arm.a) {
                     int snowmanxxx = snowmanx != null ? snowmanx.b : 0;
                     if (this.c.a(this.h, this.f, snowmanx, snowmanxx, this.s.b, this.s.c)) {
                        snowman = false;
                        this.h.bw();
                     }

                     if (snowmanx == null) {
                        return;
                     }

                     if (snowmanx.b == 0) {
                        this.h.bi.a[this.h.bi.c] = null;
                     } else if (snowmanx.b != snowmanxxx || this.c.h()) {
                        this.o.c.b();
                     }
                  }
            }
         }

         if (snowman) {
            zx snowmanxx = this.h.bi.h();
            if (snowmanxx != null && this.c.a(this.h, this.f, snowmanxx)) {
               this.o.c.c();
            }
         }
      }
   }

   public void q() {
      try {
         this.T = !this.T;
         this.t.s = this.T;
         if (this.T) {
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
            Display.setDisplayMode(new DisplayMode(this.ah, this.ai));
            this.d = this.ah;
            this.e = this.ai;
            if (this.d <= 0) {
               this.d = 1;
            }

            if (this.e <= 0) {
               this.e = 1;
            }
         }

         if (this.m != null) {
            this.a(this.d, this.e);
         } else {
            this.ay();
         }

         Display.setFullscreen(this.T);
         Display.setVSyncEnabled(this.t.t);
         this.h();
      } catch (Exception var2) {
         K.error("Couldn't toggle fullscreen", var2);
      }
   }

   private void a(int var1, int var2) {
      this.d = Math.max(1, snowman);
      this.e = Math.max(1, snowman);
      if (this.m != null) {
         avr snowman = new avr(this);
         this.m.b(this, snowman.a(), snowman.b());
      }

      this.n = new avi(this);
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

   public void s() {
      if (this.ap > 0) {
         this.ap--;
      }

      this.A.a("gui");
      if (!this.af) {
         this.q.c();
      }

      this.A.b();
      this.o.a(1.0F);
      this.A.a("gameMode");
      if (!this.af && this.f != null) {
         this.c.e();
      }

      this.A.c("textures");
      if (!this.af) {
         this.R.e();
      }

      if (this.m == null && this.h != null) {
         if (this.h.bn() <= 0.0F) {
            this.a(null);
         } else if (this.h.bJ() && this.f != null) {
            this.a(new axk());
         }
      } else if (this.m != null && this.m instanceof axk && !this.h.bJ()) {
         this.a(null);
      }

      if (this.m != null) {
         this.ag = 10000;
      }

      if (this.m != null) {
         try {
            this.m.p();
         } catch (Throwable var7) {
            b snowman = b.a(var7, "Updating screen events");
            c snowmanx = snowman.a("Affected screen");
            snowmanx.a("Screen name", new Callable<String>() {
               public String a() throws Exception {
                  return ave.this.m.getClass().getCanonicalName();
               }
            });
            throw new e(snowman);
         }

         if (this.m != null) {
            try {
               this.m.e();
            } catch (Throwable var6) {
               b snowman = b.a(var6, "Ticking screen");
               c snowmanx = snowman.a("Affected screen");
               snowmanx.a("Screen name", new Callable<String>() {
                  public String a() throws Exception {
                     return ave.this.m.getClass().getCanonicalName();
                  }
               });
               throw new e(snowman);
            }
         }
      }

      if (this.m == null || this.m.p) {
         this.A.c("mouse");

         while (Mouse.next()) {
            int snowman = Mouse.getEventButton();
            avb.a(snowman - 100, Mouse.getEventButtonState());
            if (Mouse.getEventButtonState()) {
               if (this.h.v() && snowman == 2) {
                  this.q.g().b();
               } else {
                  avb.a(snowman - 100);
               }
            }

            long snowmanx = J() - this.x;
            if (snowmanx <= 200L) {
               int snowmanxx = Mouse.getEventDWheel();
               if (snowmanxx != 0) {
                  if (this.h.v()) {
                     snowmanxx = snowmanxx < 0 ? -1 : 1;
                     if (this.q.g().a()) {
                        this.q.g().b(-snowmanxx);
                     } else {
                        float snowmanxxx = ns.a(this.h.bA.a() + snowmanxx * 0.005F, 0.0F, 0.2F);
                        this.h.bA.a(snowmanxxx);
                     }
                  } else {
                     this.h.bi.d(snowmanxx);
                  }
               }

               if (this.m == null) {
                  if (!this.w && Mouse.getEventButtonState()) {
                     this.n();
                  }
               } else if (this.m != null) {
                  this.m.k();
               }
            }
         }

         if (this.ag > 0) {
            this.ag--;
         }

         this.A.c("keyboard");

         while (Keyboard.next()) {
            int snowmanx = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();
            avb.a(snowmanx, Keyboard.getEventKeyState());
            if (Keyboard.getEventKeyState()) {
               avb.a(snowmanx);
            }

            if (this.ax > 0L) {
               if (J() - this.ax >= 6000L) {
                  throw new e(new b("Manually triggered debug crash", new Throwable()));
               }

               if (!Keyboard.isKeyDown(46) || !Keyboard.isKeyDown(61)) {
                  this.ax = -1L;
               }
            } else if (Keyboard.isKeyDown(46) && Keyboard.isKeyDown(61)) {
               this.ax = J();
            }

            this.Z();
            if (Keyboard.getEventKeyState()) {
               if (snowmanx == 62 && this.o != null) {
                  this.o.c();
               }

               if (this.m != null) {
                  this.m.l();
               } else {
                  if (snowmanx == 1) {
                     this.p();
                  }

                  if (snowmanx == 32 && Keyboard.isKeyDown(61) && this.q != null) {
                     this.q.d().a();
                  }

                  if (snowmanx == 31 && Keyboard.isKeyDown(61)) {
                     this.e();
                  }

                  if (snowmanx == 17 && Keyboard.isKeyDown(61)) {
                  }

                  if (snowmanx == 18 && Keyboard.isKeyDown(61)) {
                  }

                  if (snowmanx == 47 && Keyboard.isKeyDown(61)) {
                  }

                  if (snowmanx == 38 && Keyboard.isKeyDown(61)) {
                  }

                  if (snowmanx == 22 && Keyboard.isKeyDown(61)) {
                  }

                  if (snowmanx == 20 && Keyboard.isKeyDown(61)) {
                     this.e();
                  }

                  if (snowmanx == 33 && Keyboard.isKeyDown(61)) {
                     this.t.a(avh.a.f, axu.r() ? -1 : 1);
                  }

                  if (snowmanx == 30 && Keyboard.isKeyDown(61)) {
                     this.g.a();
                  }

                  if (snowmanx == 35 && Keyboard.isKeyDown(61)) {
                     this.t.y = !this.t.y;
                     this.t.b();
                  }

                  if (snowmanx == 48 && Keyboard.isKeyDown(61)) {
                     this.aa.b(!this.aa.b());
                  }

                  if (snowmanx == 25 && Keyboard.isKeyDown(61)) {
                     this.t.z = !this.t.z;
                     this.t.b();
                  }

                  if (snowmanx == 59) {
                     this.t.aA = !this.t.aA;
                  }

                  if (snowmanx == 61) {
                     this.t.aC = !this.t.aC;
                     this.t.aD = axu.r();
                     this.t.aE = axu.s();
                  }

                  if (this.t.ao.f()) {
                     this.t.aB++;
                     if (this.t.aB > 2) {
                        this.t.aB = 0;
                     }

                     if (this.t.aB == 0) {
                        this.o.a(this.ac());
                     } else if (this.t.aB == 1) {
                        this.o.a(null);
                     }

                     this.g.m();
                  }

                  if (this.t.ap.f()) {
                     this.t.aG = !this.t.aG;
                  }
               }

               if (this.t.aC && this.t.aD) {
                  if (snowmanx == 11) {
                     this.b(0);
                  }

                  for (int snowmanxxx = 0; snowmanxxx < 9; snowmanxxx++) {
                     if (snowmanx == 2 + snowmanxxx) {
                        this.b(snowmanxxx + 1);
                     }
                  }
               }
            }
         }

         for (int snowmanxxxx = 0; snowmanxxxx < 9; snowmanxxxx++) {
            if (this.t.aw[snowmanxxxx].f()) {
               if (this.h.v()) {
                  this.q.g().a(snowmanxxxx);
               } else {
                  this.h.bi.c = snowmanxxxx;
               }
            }
         }

         boolean snowmanxxxxx = this.t.m != wn.b.c;

         while (this.t.af.f()) {
            if (this.c.j()) {
               this.h.u();
            } else {
               this.u().a(new ig(ig.a.c));
               this.a(new azc(this.h));
            }
         }

         while (this.t.ah.f()) {
            if (!this.h.v()) {
               this.h.a(axu.q());
            }
         }

         while (this.t.ak.f() && snowmanxxxxx) {
            this.a(new awv());
         }

         if (this.m == null && this.t.am.f() && snowmanxxxxx) {
            this.a(new awv("/"));
         }

         if (this.h.bS()) {
            if (!this.t.ag.d()) {
               this.c.c(this.h);
            }

            while (this.t.ai.f()) {
            }

            while (this.t.ag.f()) {
            }

            while (this.t.aj.f()) {
            }
         } else {
            while (this.t.ai.f()) {
               this.aw();
            }

            while (this.t.ag.f()) {
               this.ax();
            }

            while (this.t.aj.f()) {
               this.az();
            }
         }

         if (this.t.ag.d() && this.ap == 0 && !this.h.bS()) {
            this.ax();
         }

         this.b(this.m == null && this.t.ai.d() && this.w);
      }

      if (this.f != null) {
         if (this.h != null) {
            this.as++;
            if (this.as == 30) {
               this.as = 0;
               this.f.h(this.h);
            }
         }

         this.A.c("gameRenderer");
         if (!this.af) {
            this.o.e();
         }

         this.A.c("levelRenderer");
         if (!this.af) {
            this.g.j();
         }

         this.A.c("level");
         if (!this.af) {
            if (this.f.ac() > 0) {
               this.f.d(this.f.ac() - 1);
            }

            this.f.i();
         }
      } else if (this.o.a()) {
         this.o.b();
      }

      if (!this.af) {
         this.aI.c();
         this.aH.c();
      }

      if (this.f != null) {
         if (!this.af) {
            this.f.a(this.f.aa() != oj.a, true);

            try {
               this.f.c();
            } catch (Throwable var8) {
               b snowmanxxxxx = b.a(var8, "Exception in world tick");
               if (this.f == null) {
                  c snowmanxxxxxx = snowmanxxxxx.a("Affected level");
                  snowmanxxxxxx.a("Problem", "Level is null!");
               } else {
                  this.f.a(snowmanxxxxx);
               }

               throw new e(snowmanxxxxx);
            }
         }

         this.A.c("animateTick");
         if (!this.af && this.f != null) {
            this.f.b(ns.c(this.h.s), ns.c(this.h.t), ns.c(this.h.u));
         }

         this.A.c("particles");
         if (!this.af) {
            this.j.a();
         }
      } else if (this.av != null) {
         this.A.c("pendingConnection");
         this.av.a();
      }

      this.A.b();
      this.x = J();
   }

   public void a(String var1, String var2, adp var3) {
      this.a(null);
      System.gc();
      atp snowman = this.an.a(snowman, false);
      ato snowmanx = snowman.d();
      if (snowmanx == null && snowman != null) {
         snowmanx = new ato(snowman, snowman);
         snowman.a(snowmanx);
      }

      if (snowman == null) {
         snowman = new adp(snowmanx);
      }

      try {
         this.aj = new bpo(this, snowman, snowman, snowman);
         this.aj.D();
         this.aw = true;
      } catch (Throwable var10) {
         b snowmanxx = b.a(var10, "Starting integrated server");
         c snowmanxxx = snowmanxx.a("Starting integrated server");
         snowmanxxx.a("Level ID", snowman);
         snowmanxxx.a("Level Name", snowman);
         throw new e(snowmanxx);
      }

      this.n.a(bnq.a("menu.loadingLevel"));

      while (!this.aj.ar()) {
         String snowmanxx = this.aj.j();
         if (snowmanxx != null) {
            this.n.c(bnq.a(snowmanxx));
         } else {
            this.n.c("");
         }

         try {
            Thread.sleep(200L);
         } catch (InterruptedException var9) {
         }
      }

      this.a(null);
      SocketAddress snowmanxx = this.aj.aq().a();
      ek snowmanxxx = ek.a(snowmanxx);
      snowmanxxx.a(new bcx(snowmanxxx, this, null));
      snowmanxxx.a(new jc(47, snowmanxx.toString(), 0, el.d));
      snowmanxxx.a(new jl(this.L().e()));
      this.av = snowmanxxx;
   }

   public void a(bdb var1) {
      this.a(snowman, "");
   }

   public void a(bdb var1, String var2) {
      if (snowman == null) {
         bcy snowman = this.u();
         if (snowman != null) {
            snowman.b();
         }

         if (this.aj != null && this.aj.O()) {
            this.aj.w();
            this.aj.a();
         }

         this.aj = null;
         this.p.b();
         this.o.k().a();
      }

      this.ad = null;
      this.av = null;
      if (this.n != null) {
         this.n.b(snowman);
         this.n.c("");
      }

      if (snowman == null && this.f != null) {
         this.aC.f();
         this.q.i();
         this.a(null);
         this.aw = false;
      }

      this.aH.b();
      this.f = snowman;
      if (snowman != null) {
         if (this.g != null) {
            this.g.a(snowman);
         }

         if (this.j != null) {
            this.j.a(snowman);
         }

         if (this.h == null) {
            this.h = this.c.a(snowman, new nb());
            this.c.b(this.h);
         }

         this.h.I();
         snowman.d(this.h);
         this.h.b = new bev(this.t);
         this.c.a(this.h);
         this.ad = this.h;
      } else {
         this.an.d();
         this.h = null;
      }

      System.gc();
      this.x = 0L;
   }

   public void a(int var1) {
      this.f.g();
      this.f.a();
      int snowman = 0;
      String snowmanx = null;
      if (this.h != null) {
         snowman = this.h.F();
         this.f.e(this.h);
         snowmanx = this.h.w();
      }

      this.ad = null;
      bew snowmanxx = this.h;
      this.h = this.c.a(this.f, this.h == null ? new nb() : this.h.x());
      this.h.H().a(snowmanxx.H().c());
      this.h.am = snowman;
      this.ad = this.h;
      this.h.I();
      this.h.f(snowmanx);
      this.f.d(this.h);
      this.c.b(this.h);
      this.h.b = new bev(this.t);
      this.h.d(snowman);
      this.c.a(this.h);
      this.h.k(snowmanxx.cq());
      if (this.m instanceof axe) {
         this.a(null);
      }
   }

   public final boolean t() {
      return this.au;
   }

   public bcy u() {
      return this.h != null ? this.h.a : null;
   }

   public static boolean v() {
      return S == null || !S.t.aA;
   }

   public static boolean w() {
      return S != null && S.t.i;
   }

   public static boolean x() {
      return S != null && S.t.j != 0;
   }

   private void az() {
      if (this.s != null) {
         boolean snowman = this.h.bA.d;
         int snowmanx = 0;
         boolean snowmanxx = false;
         akw snowmanxxx = null;
         zw snowmanxxxx;
         if (this.s.a == auh.a.b) {
            cj snowmanxxxxx = this.s.a();
            afh snowmanxxxxxx = this.f.p(snowmanxxxxx).c();
            if (snowmanxxxxxx.t() == arm.a) {
               return;
            }

            snowmanxxxx = snowmanxxxxxx.c((adm)this.f, snowmanxxxxx);
            if (snowmanxxxx == null) {
               return;
            }

            if (snowman && axu.q()) {
               snowmanxxx = this.f.s(snowmanxxxxx);
            }

            afh snowmanxxxxxxx = snowmanxxxx instanceof yo && !snowmanxxxxxx.M() ? afh.a(snowmanxxxx) : snowmanxxxxxx;
            snowmanx = snowmanxxxxxxx.j(this.f, snowmanxxxxx);
            snowmanxx = snowmanxxxx.k();
         } else {
            if (this.s.a != auh.a.c || this.s.d == null || !snowman) {
               return;
            }

            if (this.s.d instanceof uq) {
               snowmanxxxx = zy.an;
            } else if (this.s.d instanceof up) {
               snowmanxxxx = zy.cn;
            } else if (this.s.d instanceof uo) {
               uo snowmanxxxxxxx = (uo)this.s.d;
               zx snowmanxxxxxxxx = snowmanxxxxxxx.o();
               if (snowmanxxxxxxxx == null) {
                  snowmanxxxx = zy.bP;
               } else {
                  snowmanxxxx = snowmanxxxxxxxx.b();
                  snowmanx = snowmanxxxxxxxx.i();
                  snowmanxx = true;
               }
            } else if (this.s.d instanceof va) {
               va snowmanxxxxxxx = (va)this.s.d;
               switch (snowmanxxxxxxx.s()) {
                  case c:
                     snowmanxxxx = zy.aO;
                     break;
                  case b:
                     snowmanxxxx = zy.aN;
                     break;
                  case d:
                     snowmanxxxx = zy.ch;
                     break;
                  case f:
                     snowmanxxxx = zy.ci;
                     break;
                  case g:
                     snowmanxxxx = zy.cp;
                     break;
                  default:
                     snowmanxxxx = zy.az;
               }
            } else if (this.s.d instanceof ux) {
               snowmanxxxx = zy.aE;
            } else if (this.s.d instanceof um) {
               snowmanxxxx = zy.cj;
            } else {
               snowmanxxxx = zy.bJ;
               snowmanx = pm.a(this.s.d);
               snowmanxx = true;
               if (!pm.a.containsKey(snowmanx)) {
                  return;
               }
            }
         }

         wm snowmanxxxxxxx = this.h.bi;
         if (snowmanxxx == null) {
            snowmanxxxxxxx.a(snowmanxxxx, snowmanx, snowmanxx, snowman);
         } else {
            zx snowmanxxxxxxxx = this.a(snowmanxxxx, snowmanx, snowmanxxx);
            snowmanxxxxxxx.a(snowmanxxxxxxx.c, snowmanxxxxxxxx);
         }

         if (snowman) {
            int snowmanxxxxxxxx = this.h.bj.c.size() - 9 + snowmanxxxxxxx.c;
            this.c.a(snowmanxxxxxxx.a(snowmanxxxxxxx.c), snowmanxxxxxxxx);
         }
      }
   }

   private zx a(zw var1, int var2, akw var3) {
      zx snowman = new zx(snowman, 1, snowman);
      dn snowmanx = new dn();
      snowman.b(snowmanx);
      if (snowman == zy.bX && snowmanx.c("Owner")) {
         dn snowmanxx = snowmanx.m("Owner");
         dn snowmanxxx = new dn();
         snowmanxxx.a("SkullOwner", snowmanxx);
         snowman.d(snowmanxxx);
         return snowman;
      } else {
         snowman.a("BlockEntityTag", snowmanx);
         dn snowmanxx = new dn();
         du snowmanxxx = new du();
         snowmanxxx.a(new ea("(+NBT)"));
         snowmanxx.a("Lore", snowmanxxx);
         snowman.a("display", snowmanxx);
         return snowman;
      }
   }

   public b b(b var1) {
      snowman.g().a("Launched Version", new Callable<String>() {
         public String a() {
            return ave.this.al;
         }
      });
      snowman.g().a("LWJGL", new Callable<String>() {
         public String a() {
            return Sys.getVersion();
         }
      });
      snowman.g().a("OpenGL", new Callable<String>() {
         public String a() {
            return GL11.glGetString(7937) + " GL version " + GL11.glGetString(7938) + ", " + GL11.glGetString(7936);
         }
      });
      snowman.g().a("GL Caps", new Callable<String>() {
         public String a() {
            return bqs.c();
         }
      });
      snowman.g().a("Using VBOs", new Callable<String>() {
         public String a() {
            return ave.this.t.u ? "Yes" : "No";
         }
      });
      snowman.g()
         .a(
            "Is Modded",
            new Callable<String>() {
               public String a() throws Exception {
                  String snowman = ClientBrandRetriever.getClientModName();
                  if (!snowman.equals("vanilla")) {
                     return "Definitely; Client brand changed to '" + snowman + "'";
                  } else {
                     return ave.class.getSigners() == null
                        ? "Very likely; Jar signature invalidated"
                        : "Probably not. Jar signature remains and client brand is untouched.";
                  }
               }
            }
         );
      snowman.g().a("Type", new Callable<String>() {
         public String a() throws Exception {
            return "Client (map_client.txt)";
         }
      });
      snowman.g().a("Resource Packs", new Callable<String>() {
         public String a() throws Exception {
            StringBuilder snowman = new StringBuilder();

            for (String snowmanx : ave.this.t.k) {
               if (snowman.length() > 0) {
                  snowman.append(", ");
               }

               snowman.append(snowmanx);
               if (ave.this.t.l.contains(snowmanx)) {
                  snowman.append(" (incompatible)");
               }
            }

            return snowman.toString();
         }
      });
      snowman.g().a("Current Language", new Callable<String>() {
         public String a() throws Exception {
            return ave.this.aD.c().toString();
         }
      });
      snowman.g().a("Profiler Position", new Callable<String>() {
         public String a() throws Exception {
            return ave.this.A.a ? ave.this.A.c() : "N/A (disabled)";
         }
      });
      snowman.g().a("CPU", new Callable<String>() {
         public String a() {
            return bqs.j();
         }
      });
      if (this.f != null) {
         this.f.a(snowman);
      }

      return snowman;
   }

   public static ave A() {
      return S;
   }

   public ListenableFuture<Object> B() {
      return this.a(new Runnable() {
         @Override
         public void run() {
            ave.this.e();
         }
      });
   }

   @Override
   public void a(or var1) {
      snowman.a("fps", ao);
      snowman.a("vsync_enabled", this.t.t);
      snowman.a("display_frequency", Display.getDisplayMode().getFrequency());
      snowman.a("display_type", this.T ? "fullscreen" : "windowed");
      snowman.a("run_time", (MinecraftServer.az() - snowman.g()) / 60L * 1000L);
      snowman.a("current_action", this.aA());
      String snowman = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? "little" : "big";
      snowman.a("endianness", snowman);
      snowman.a("resource_packs", this.aC.c().size());
      int snowmanx = 0;

      for (bnm.a snowmanxx : this.aC.c()) {
         snowman.a("resource_pack[" + snowmanx++ + "]", snowmanxx.d());
      }

      if (this.aj != null && this.aj.av() != null) {
         snowman.a("snooper_partner", this.aj.av().f());
      }
   }

   private String aA() {
      if (this.aj != null) {
         return this.aj.b() ? "hosting_lan" : "singleplayer";
      } else if (this.Q != null) {
         return this.Q.d() ? "playing_lan" : "multiplayer";
      } else {
         return "out_of_game";
      }
   }

   @Override
   public void b(or var1) {
      snowman.b("opengl_version", GL11.glGetString(7938));
      snowman.b("opengl_vendor", GL11.glGetString(7936));
      snowman.b("client_brand", ClientBrandRetriever.getClientModName());
      snowman.b("launched_version", this.al);
      ContextCapabilities snowman = GLContext.getCapabilities();
      snowman.b("gl_caps[ARB_arrays_of_arrays]", snowman.GL_ARB_arrays_of_arrays);
      snowman.b("gl_caps[ARB_base_instance]", snowman.GL_ARB_base_instance);
      snowman.b("gl_caps[ARB_blend_func_extended]", snowman.GL_ARB_blend_func_extended);
      snowman.b("gl_caps[ARB_clear_buffer_object]", snowman.GL_ARB_clear_buffer_object);
      snowman.b("gl_caps[ARB_color_buffer_float]", snowman.GL_ARB_color_buffer_float);
      snowman.b("gl_caps[ARB_compatibility]", snowman.GL_ARB_compatibility);
      snowman.b("gl_caps[ARB_compressed_texture_pixel_storage]", snowman.GL_ARB_compressed_texture_pixel_storage);
      snowman.b("gl_caps[ARB_compute_shader]", snowman.GL_ARB_compute_shader);
      snowman.b("gl_caps[ARB_copy_buffer]", snowman.GL_ARB_copy_buffer);
      snowman.b("gl_caps[ARB_copy_image]", snowman.GL_ARB_copy_image);
      snowman.b("gl_caps[ARB_depth_buffer_float]", snowman.GL_ARB_depth_buffer_float);
      snowman.b("gl_caps[ARB_compute_shader]", snowman.GL_ARB_compute_shader);
      snowman.b("gl_caps[ARB_copy_buffer]", snowman.GL_ARB_copy_buffer);
      snowman.b("gl_caps[ARB_copy_image]", snowman.GL_ARB_copy_image);
      snowman.b("gl_caps[ARB_depth_buffer_float]", snowman.GL_ARB_depth_buffer_float);
      snowman.b("gl_caps[ARB_depth_clamp]", snowman.GL_ARB_depth_clamp);
      snowman.b("gl_caps[ARB_depth_texture]", snowman.GL_ARB_depth_texture);
      snowman.b("gl_caps[ARB_draw_buffers]", snowman.GL_ARB_draw_buffers);
      snowman.b("gl_caps[ARB_draw_buffers_blend]", snowman.GL_ARB_draw_buffers_blend);
      snowman.b("gl_caps[ARB_draw_elements_base_vertex]", snowman.GL_ARB_draw_elements_base_vertex);
      snowman.b("gl_caps[ARB_draw_indirect]", snowman.GL_ARB_draw_indirect);
      snowman.b("gl_caps[ARB_draw_instanced]", snowman.GL_ARB_draw_instanced);
      snowman.b("gl_caps[ARB_explicit_attrib_location]", snowman.GL_ARB_explicit_attrib_location);
      snowman.b("gl_caps[ARB_explicit_uniform_location]", snowman.GL_ARB_explicit_uniform_location);
      snowman.b("gl_caps[ARB_fragment_layer_viewport]", snowman.GL_ARB_fragment_layer_viewport);
      snowman.b("gl_caps[ARB_fragment_program]", snowman.GL_ARB_fragment_program);
      snowman.b("gl_caps[ARB_fragment_shader]", snowman.GL_ARB_fragment_shader);
      snowman.b("gl_caps[ARB_fragment_program_shadow]", snowman.GL_ARB_fragment_program_shadow);
      snowman.b("gl_caps[ARB_framebuffer_object]", snowman.GL_ARB_framebuffer_object);
      snowman.b("gl_caps[ARB_framebuffer_sRGB]", snowman.GL_ARB_framebuffer_sRGB);
      snowman.b("gl_caps[ARB_geometry_shader4]", snowman.GL_ARB_geometry_shader4);
      snowman.b("gl_caps[ARB_gpu_shader5]", snowman.GL_ARB_gpu_shader5);
      snowman.b("gl_caps[ARB_half_float_pixel]", snowman.GL_ARB_half_float_pixel);
      snowman.b("gl_caps[ARB_half_float_vertex]", snowman.GL_ARB_half_float_vertex);
      snowman.b("gl_caps[ARB_instanced_arrays]", snowman.GL_ARB_instanced_arrays);
      snowman.b("gl_caps[ARB_map_buffer_alignment]", snowman.GL_ARB_map_buffer_alignment);
      snowman.b("gl_caps[ARB_map_buffer_range]", snowman.GL_ARB_map_buffer_range);
      snowman.b("gl_caps[ARB_multisample]", snowman.GL_ARB_multisample);
      snowman.b("gl_caps[ARB_multitexture]", snowman.GL_ARB_multitexture);
      snowman.b("gl_caps[ARB_occlusion_query2]", snowman.GL_ARB_occlusion_query2);
      snowman.b("gl_caps[ARB_pixel_buffer_object]", snowman.GL_ARB_pixel_buffer_object);
      snowman.b("gl_caps[ARB_seamless_cube_map]", snowman.GL_ARB_seamless_cube_map);
      snowman.b("gl_caps[ARB_shader_objects]", snowman.GL_ARB_shader_objects);
      snowman.b("gl_caps[ARB_shader_stencil_export]", snowman.GL_ARB_shader_stencil_export);
      snowman.b("gl_caps[ARB_shader_texture_lod]", snowman.GL_ARB_shader_texture_lod);
      snowman.b("gl_caps[ARB_shadow]", snowman.GL_ARB_shadow);
      snowman.b("gl_caps[ARB_shadow_ambient]", snowman.GL_ARB_shadow_ambient);
      snowman.b("gl_caps[ARB_stencil_texturing]", snowman.GL_ARB_stencil_texturing);
      snowman.b("gl_caps[ARB_sync]", snowman.GL_ARB_sync);
      snowman.b("gl_caps[ARB_tessellation_shader]", snowman.GL_ARB_tessellation_shader);
      snowman.b("gl_caps[ARB_texture_border_clamp]", snowman.GL_ARB_texture_border_clamp);
      snowman.b("gl_caps[ARB_texture_buffer_object]", snowman.GL_ARB_texture_buffer_object);
      snowman.b("gl_caps[ARB_texture_cube_map]", snowman.GL_ARB_texture_cube_map);
      snowman.b("gl_caps[ARB_texture_cube_map_array]", snowman.GL_ARB_texture_cube_map_array);
      snowman.b("gl_caps[ARB_texture_non_power_of_two]", snowman.GL_ARB_texture_non_power_of_two);
      snowman.b("gl_caps[ARB_uniform_buffer_object]", snowman.GL_ARB_uniform_buffer_object);
      snowman.b("gl_caps[ARB_vertex_blend]", snowman.GL_ARB_vertex_blend);
      snowman.b("gl_caps[ARB_vertex_buffer_object]", snowman.GL_ARB_vertex_buffer_object);
      snowman.b("gl_caps[ARB_vertex_program]", snowman.GL_ARB_vertex_program);
      snowman.b("gl_caps[ARB_vertex_shader]", snowman.GL_ARB_vertex_shader);
      snowman.b("gl_caps[EXT_bindable_uniform]", snowman.GL_EXT_bindable_uniform);
      snowman.b("gl_caps[EXT_blend_equation_separate]", snowman.GL_EXT_blend_equation_separate);
      snowman.b("gl_caps[EXT_blend_func_separate]", snowman.GL_EXT_blend_func_separate);
      snowman.b("gl_caps[EXT_blend_minmax]", snowman.GL_EXT_blend_minmax);
      snowman.b("gl_caps[EXT_blend_subtract]", snowman.GL_EXT_blend_subtract);
      snowman.b("gl_caps[EXT_draw_instanced]", snowman.GL_EXT_draw_instanced);
      snowman.b("gl_caps[EXT_framebuffer_multisample]", snowman.GL_EXT_framebuffer_multisample);
      snowman.b("gl_caps[EXT_framebuffer_object]", snowman.GL_EXT_framebuffer_object);
      snowman.b("gl_caps[EXT_framebuffer_sRGB]", snowman.GL_EXT_framebuffer_sRGB);
      snowman.b("gl_caps[EXT_geometry_shader4]", snowman.GL_EXT_geometry_shader4);
      snowman.b("gl_caps[EXT_gpu_program_parameters]", snowman.GL_EXT_gpu_program_parameters);
      snowman.b("gl_caps[EXT_gpu_shader4]", snowman.GL_EXT_gpu_shader4);
      snowman.b("gl_caps[EXT_multi_draw_arrays]", snowman.GL_EXT_multi_draw_arrays);
      snowman.b("gl_caps[EXT_packed_depth_stencil]", snowman.GL_EXT_packed_depth_stencil);
      snowman.b("gl_caps[EXT_paletted_texture]", snowman.GL_EXT_paletted_texture);
      snowman.b("gl_caps[EXT_rescale_normal]", snowman.GL_EXT_rescale_normal);
      snowman.b("gl_caps[EXT_separate_shader_objects]", snowman.GL_EXT_separate_shader_objects);
      snowman.b("gl_caps[EXT_shader_image_load_store]", snowman.GL_EXT_shader_image_load_store);
      snowman.b("gl_caps[EXT_shadow_funcs]", snowman.GL_EXT_shadow_funcs);
      snowman.b("gl_caps[EXT_shared_texture_palette]", snowman.GL_EXT_shared_texture_palette);
      snowman.b("gl_caps[EXT_stencil_clear_tag]", snowman.GL_EXT_stencil_clear_tag);
      snowman.b("gl_caps[EXT_stencil_two_side]", snowman.GL_EXT_stencil_two_side);
      snowman.b("gl_caps[EXT_stencil_wrap]", snowman.GL_EXT_stencil_wrap);
      snowman.b("gl_caps[EXT_texture_3d]", snowman.GL_EXT_texture_3d);
      snowman.b("gl_caps[EXT_texture_array]", snowman.GL_EXT_texture_array);
      snowman.b("gl_caps[EXT_texture_buffer_object]", snowman.GL_EXT_texture_buffer_object);
      snowman.b("gl_caps[EXT_texture_integer]", snowman.GL_EXT_texture_integer);
      snowman.b("gl_caps[EXT_texture_lod_bias]", snowman.GL_EXT_texture_lod_bias);
      snowman.b("gl_caps[EXT_texture_sRGB]", snowman.GL_EXT_texture_sRGB);
      snowman.b("gl_caps[EXT_vertex_shader]", snowman.GL_EXT_vertex_shader);
      snowman.b("gl_caps[EXT_vertex_weighting]", snowman.GL_EXT_vertex_weighting);
      snowman.b("gl_caps[gl_max_vertex_uniforms]", GL11.glGetInteger(35658));
      GL11.glGetError();
      snowman.b("gl_caps[gl_max_fragment_uniforms]", GL11.glGetInteger(35657));
      GL11.glGetError();
      snowman.b("gl_caps[gl_max_vertex_attribs]", GL11.glGetInteger(34921));
      GL11.glGetError();
      snowman.b("gl_caps[gl_max_vertex_texture_image_units]", GL11.glGetInteger(35660));
      GL11.glGetError();
      snowman.b("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger(34930));
      GL11.glGetError();
      snowman.b("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger(35071));
      GL11.glGetError();
      snowman.b("gl_max_texture_size", C());
   }

   public static int C() {
      for (int snowman = 16384; snowman > 0; snowman >>= 1) {
         GL11.glTexImage2D(32868, 0, 6408, snowman, snowman, 0, 6408, 5121, (ByteBuffer)null);
         int snowmanx = GL11.glGetTexLevelParameteri(32868, 0, 4096);
         if (snowmanx != 0) {
            return snowman;
         }
      }

      return -1;
   }

   @Override
   public boolean ad() {
      return this.t.r;
   }

   public void a(bde var1) {
      this.Q = snowman;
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
      if (S != null) {
         bpo snowman = S.G();
         if (snowman != null) {
            snowman.t();
         }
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

   public PropertyMap M() {
      return this.O;
   }

   public PropertyMap N() {
      if (this.P.isEmpty()) {
         GameProfile snowman = this.aa().fillProfileProperties(this.ae.e(), false);
         this.P.putAll(snowman.getProperties());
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
      if (this.h != null) {
         if (this.h.o.t instanceof ann) {
            return bpv.a.e;
         } else if (this.h.o.t instanceof anp) {
            return bfc.c != null && bfc.b > 0 ? bpv.a.f : bpv.a.g;
         } else {
            return this.h.bA.d && this.h.bA.c ? bpv.a.c : bpv.a.b;
         }
      } else {
         return bpv.a.a;
      }
   }

   public bqm Y() {
      return this.aE;
   }

   public void Z() {
      int snowman = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() : Keyboard.getEventKey();
      if (snowman != 0 && !Keyboard.isRepeatEvent()) {
         if (!(this.m instanceof ayj) || ((ayj)this.m).g <= J() - 20L) {
            if (Keyboard.getEventKeyState()) {
               if (snowman == this.t.as.i()) {
                  if (this.Y().k()) {
                     this.Y().r();
                  } else if (this.Y().j()) {
                     this.a(new awy(new awx() {
                        @Override
                        public void a(boolean var1, int var2) {
                           if (snowman) {
                              ave.this.Y().q();
                           }

                           ave.this.a(null);
                        }
                     }, bnq.a("stream.confirm_start"), "", 0));
                  } else if (!this.Y().A() || !this.Y().i()) {
                     baa.a(this.m);
                  } else if (this.f != null) {
                     this.q.d().a(new fa("Not ready to start streaming yet!"));
                  }
               } else if (snowman == this.t.at.i()) {
                  if (this.Y().k()) {
                     if (this.Y().l()) {
                        this.Y().o();
                     } else {
                        this.Y().n();
                     }
                  }
               } else if (snowman == this.t.au.i()) {
                  if (this.Y().k()) {
                     this.Y().m();
                  }
               } else if (snowman == this.t.av.i()) {
                  this.aE.a(true);
               } else if (snowman == this.t.aq.i()) {
                  this.q();
               } else if (snowman == this.t.an.i()) {
                  this.q.d().a(avj.a(this.v, this.d, this.e, this.aF));
               }
            } else if (snowman == this.t.av.i()) {
               this.aE.a(false);
            }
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

   public void a(pk var1) {
      this.ad = snowman;
      this.o.a(snowman);
   }

   public <V> ListenableFuture<V> a(Callable<V> var1) {
      Validate.notNull(snowman);
      if (!this.aJ()) {
         ListenableFutureTask<V> snowman = ListenableFutureTask.create(snowman);
         synchronized (this.aM) {
            this.aM.add(snowman);
            return snowman;
         }
      } else {
         try {
            return Futures.immediateFuture(snowman.call());
         } catch (Exception var6) {
            return Futures.immediateFailedCheckedFuture(var6);
         }
      }
   }

   @Override
   public ListenableFuture<Object> a(Runnable var1) {
      Validate.notNull(snowman);
      return this.a(Executors.callable(snowman));
   }

   @Override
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
      Map<String, String> snowman = Maps.newHashMap();
      snowman.put("X-Minecraft-Username", A().L().c());
      snowman.put("X-Minecraft-UUID", A().L().b());
      snowman.put("X-Minecraft-Version", "1.8.9");
      return snowman;
   }

   public boolean al() {
      return this.X;
   }

   public void a(boolean var1) {
      this.X = snowman;
   }
}
