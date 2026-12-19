import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

public class avh {
   private static final Logger aP = LogManager.getLogger();
   private static final Gson aQ = new Gson();
   private static final ParameterizedType aR = new ParameterizedType() {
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
   private static final String[] aW = new String[]{
      "options.stream.chat.enabled.streaming", "options.stream.chat.enabled.always", "options.stream.chat.enabled.never"
   };
   private static final String[] aX = new String[]{
      "options.stream.chat.userFilter.all", "options.stream.chat.userFilter.subs", "options.stream.chat.userFilter.mods"
   };
   private static final String[] aY = new String[]{"options.stream.mic_toggle.mute", "options.stream.mic_toggle.talk"};
   private static final String[] aZ = new String[]{"options.off", "options.graphics.fast", "options.graphics.fancy"};
   public float a = 0.5F;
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
   public float q = 1.0F;
   public boolean r = true;
   public boolean s;
   public boolean t = true;
   public boolean u = false;
   public boolean v = true;
   public boolean w = false;
   public boolean x;
   public boolean y;
   public boolean z = true;
   private final Set<wo> ba = Sets.newHashSet(wo.values());
   public boolean A;
   public int B;
   public int C;
   public boolean D = true;
   public float E = 1.0F;
   public float F = 1.0F;
   public float G = 0.44366196F;
   public float H = 1.0F;
   public boolean I = true;
   public int J = 4;
   private Map<bpg, Float> bb = Maps.newEnumMap(bpg.class);
   public float K = 0.5F;
   public float L = 1.0F;
   public float M = 1.0F;
   public float N = 0.5412844F;
   public float O = 0.31690142F;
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
   public avb[] aw = new avb[]{
      new avb("key.hotbar.1", 2, "key.categories.inventory"),
      new avb("key.hotbar.2", 3, "key.categories.inventory"),
      new avb("key.hotbar.3", 4, "key.categories.inventory"),
      new avb("key.hotbar.4", 5, "key.categories.inventory"),
      new avb("key.hotbar.5", 6, "key.categories.inventory"),
      new avb("key.hotbar.6", 7, "key.categories.inventory"),
      new avb("key.hotbar.7", 8, "key.categories.inventory"),
      new avb("key.hotbar.8", 9, "key.categories.inventory"),
      new avb("key.hotbar.9", 10, "key.categories.inventory")
   };
   public avb[] ax = (avb[])ArrayUtils.addAll(
      new avb[]{
         this.ai,
         this.ag,
         this.Y,
         this.Z,
         this.aa,
         this.ab,
         this.ac,
         this.ad,
         this.ae,
         this.ah,
         this.af,
         this.ak,
         this.al,
         this.aj,
         this.am,
         this.an,
         this.ao,
         this.ap,
         this.as,
         this.at,
         this.au,
         this.av,
         this.aq,
         this.ar
      },
      this.aw
   );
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
   public float aI = 70.0F;
   public float aJ;
   public float aK;
   public int aL;
   public int aM;
   public String aN = "en_US";
   public boolean aO = false;

   public avh(ave var1, File var2) {
      this.ay = ☃;
      this.bc = new File(☃, "options.txt");
      if (☃.U() && Runtime.getRuntime().maxMemory() >= 1000000000L) {
         avh.a.f.a(32.0F);
      } else {
         avh.a.f.a(16.0F);
      }

      this.c = ☃.U() ? 12 : 8;
      this.a();
   }

   public avh() {
   }

   public static String c(int var0) {
      if (☃ < 0) {
         return bnq.a("key.mouseButton", ☃ + 101);
      } else {
         return ☃ < 256 ? Keyboard.getKeyName(☃) : String.format("%c", (char)(☃ - 256)).toUpperCase();
      }
   }

   public static boolean a(avb var0) {
      if (☃.i() == 0) {
         return false;
      } else {
         return ☃.i() < 0 ? Mouse.isButtonDown(☃.i() + 100) : Keyboard.isKeyDown(☃.i());
      }
   }

   public void a(avb var1, int var2) {
      ☃.b(☃);
      this.b();
   }

   public void a(avh.a var1, float var2) {
      if (☃ == avh.a.b) {
         this.a = ☃;
      }

      if (☃ == avh.a.c) {
         this.aI = ☃;
      }

      if (☃ == avh.a.d) {
         this.aJ = ☃;
      }

      if (☃ == avh.a.i) {
         this.g = (int)☃;
      }

      if (☃ == avh.a.s) {
         this.q = ☃;
         this.ay.q.d().b();
      }

      if (☃ == avh.a.B) {
         this.H = ☃;
         this.ay.q.d().b();
      }

      if (☃ == avh.a.C) {
         this.G = ☃;
         this.ay.q.d().b();
      }

      if (☃ == avh.a.A) {
         this.F = ☃;
         this.ay.q.d().b();
      }

      if (☃ == avh.a.z) {
         this.E = ☃;
         this.ay.q.d().b();
      }

      if (☃ == avh.a.D) {
         int ☃ = this.J;
         this.J = (int)☃;
         if (☃ != ☃) {
            this.ay.T().a(this.J);
            this.ay.P().a(bmh.g);
            this.ay.T().a(false, this.J > 0);
            this.ay.B();
         }
      }

      if (☃ == avh.a.P) {
         this.v = !this.v;
         this.ay.g.a();
      }

      if (☃ == avh.a.f) {
         this.c = (int)☃;
         this.ay.g.m();
      }

      if (☃ == avh.a.F) {
         this.K = ☃;
      }

      if (☃ == avh.a.G) {
         this.L = ☃;
         this.ay.Y().p();
      }

      if (☃ == avh.a.H) {
         this.M = ☃;
         this.ay.Y().p();
      }

      if (☃ == avh.a.I) {
         this.N = ☃;
      }

      if (☃ == avh.a.J) {
         this.O = ☃;
      }
   }

   public void a(avh.a var1, int var2) {
      if (☃ == avh.a.a) {
         this.b = !this.b;
      }

      if (☃ == avh.a.n) {
         this.aL = this.aL + ☃ & 3;
      }

      if (☃ == avh.a.o) {
         this.aM = (this.aM + ☃) % 3;
      }

      if (☃ == avh.a.g) {
         this.d = !this.d;
      }

      if (☃ == avh.a.k) {
         this.h = (this.h + ☃) % 3;
      }

      if (☃ == avh.a.E) {
         this.aO = !this.aO;
         this.ay.k.a(this.ay.S().a() || this.aO);
      }

      if (☃ == avh.a.j) {
         this.f = !this.f;
      }

      if (☃ == avh.a.h) {
         this.e = !this.e;
         this.ay.e();
      }

      if (☃ == avh.a.l) {
         this.i = !this.i;
         this.ay.g.a();
      }

      if (☃ == avh.a.m) {
         this.j = (this.j + ☃) % 3;
         this.ay.g.a();
      }

      if (☃ == avh.a.p) {
         this.m = wn.b.a((this.m.a() + ☃) % 3);
      }

      if (☃ == avh.a.K) {
         this.P = (this.P + ☃) % 3;
      }

      if (☃ == avh.a.L) {
         this.Q = !this.Q;
      }

      if (☃ == avh.a.M) {
         this.S = (this.S + ☃) % 3;
      }

      if (☃ == avh.a.N) {
         this.T = (this.T + ☃) % 3;
      }

      if (☃ == avh.a.O) {
         this.U = (this.U + ☃) % 2;
      }

      if (☃ == avh.a.q) {
         this.n = !this.n;
      }

      if (☃ == avh.a.r) {
         this.o = !this.o;
      }

      if (☃ == avh.a.t) {
         this.p = !this.p;
      }

      if (☃ == avh.a.u) {
         this.r = !this.r;
      }

      if (☃ == avh.a.y) {
         this.A = !this.A;
      }

      if (☃ == avh.a.v) {
         this.s = !this.s;
         if (this.ay.K() != this.s) {
            this.ay.q();
         }
      }

      if (☃ == avh.a.w) {
         this.t = !this.t;
         Display.setVSyncEnabled(this.t);
      }

      if (☃ == avh.a.x) {
         this.u = !this.u;
         this.ay.g.a();
      }

      if (☃ == avh.a.P) {
         this.v = !this.v;
         this.ay.g.a();
      }

      if (☃ == avh.a.Q) {
         this.w = !this.w;
      }

      if (☃ == avh.a.R) {
         this.W = !this.W;
      }

      if (☃ == avh.a.S) {
         this.X = !this.X;
      }

      this.b();
   }

   public float a(avh.a var1) {
      if (☃ == avh.a.c) {
         return this.aI;
      } else if (☃ == avh.a.d) {
         return this.aJ;
      } else if (☃ == avh.a.e) {
         return this.aK;
      } else if (☃ == avh.a.b) {
         return this.a;
      } else if (☃ == avh.a.s) {
         return this.q;
      } else if (☃ == avh.a.B) {
         return this.H;
      } else if (☃ == avh.a.C) {
         return this.G;
      } else if (☃ == avh.a.z) {
         return this.E;
      } else if (☃ == avh.a.A) {
         return this.F;
      } else if (☃ == avh.a.i) {
         return this.g;
      } else if (☃ == avh.a.D) {
         return this.J;
      } else if (☃ == avh.a.f) {
         return this.c;
      } else if (☃ == avh.a.F) {
         return this.K;
      } else if (☃ == avh.a.G) {
         return this.L;
      } else if (☃ == avh.a.H) {
         return this.M;
      } else if (☃ == avh.a.I) {
         return this.N;
      } else {
         return ☃ == avh.a.J ? this.O : 0.0F;
      }
   }

   public boolean b(avh.a var1) {
      switch (☃) {
         case a:
            return this.b;
         case g:
            return this.d;
         case h:
            return this.e;
         case j:
            return this.f;
         case q:
            return this.n;
         case r:
            return this.o;
         case t:
            return this.p;
         case u:
            return this.r;
         case v:
            return this.s;
         case w:
            return this.t;
         case x:
            return this.u;
         case y:
            return this.A;
         case L:
            return this.Q;
         case E:
            return this.aO;
         case P:
            return this.v;
         case Q:
            return this.w;
         case R:
            return this.W;
         case S:
            return this.X;
         default:
            return false;
      }
   }

   private static String a(String[] var0, int var1) {
      if (☃ < 0 || ☃ >= ☃.length) {
         ☃ = 0;
      }

      return bnq.a(☃[☃]);
   }

   public String c(avh.a var1) {
      String ☃ = bnq.a(☃.d()) + ": ";
      if (☃.a()) {
         float ☃x = this.a(☃);
         float ☃xx = ☃.c(☃x);
         if (☃ == avh.a.b) {
            if (☃xx == 0.0F) {
               return ☃ + bnq.a("options.sensitivity.min");
            } else {
               return ☃xx == 1.0F ? ☃ + bnq.a("options.sensitivity.max") : ☃ + (int)(☃xx * 200.0F) + "%";
            }
         } else if (☃ == avh.a.c) {
            if (☃x == 70.0F) {
               return ☃ + bnq.a("options.fov.min");
            } else {
               return ☃x == 110.0F ? ☃ + bnq.a("options.fov.max") : ☃ + (int)☃x;
            }
         } else if (☃ == avh.a.i) {
            return ☃x == ☃.Y ? ☃ + bnq.a("options.framerateLimit.max") : ☃ + (int)☃x + " fps";
         } else if (☃ == avh.a.k) {
            return ☃x == ☃.X ? ☃ + bnq.a("options.cloudHeight.min") : ☃ + ((int)☃x + 128);
         } else if (☃ == avh.a.d) {
            if (☃xx == 0.0F) {
               return ☃ + bnq.a("options.gamma.min");
            } else {
               return ☃xx == 1.0F ? ☃ + bnq.a("options.gamma.max") : ☃ + "+" + (int)(☃xx * 100.0F) + "%";
            }
         } else if (☃ == avh.a.e) {
            return ☃ + (int)(☃xx * 400.0F) + "%";
         } else if (☃ == avh.a.s) {
            return ☃ + (int)(☃xx * 90.0F + 10.0F) + "%";
         } else if (☃ == avh.a.C) {
            return ☃ + avt.b(☃xx) + "px";
         } else if (☃ == avh.a.B) {
            return ☃ + avt.b(☃xx) + "px";
         } else if (☃ == avh.a.A) {
            return ☃ + avt.a(☃xx) + "px";
         } else if (☃ == avh.a.f) {
            return ☃ + (int)☃x + " chunks";
         } else if (☃ == avh.a.D) {
            return ☃x == 0.0F ? ☃ + bnq.a("options.off") : ☃ + (int)☃x;
         } else if (☃ == avh.a.J) {
            return ☃ + bqn.a(☃xx) + " fps";
         } else if (☃ == avh.a.I) {
            return ☃ + bqn.b(☃xx) + " Kbps";
         } else if (☃ == avh.a.F) {
            return ☃ + String.format("%.3f bpp", bqn.c(☃xx));
         } else {
            return ☃xx == 0.0F ? ☃ + bnq.a("options.off") : ☃ + (int)(☃xx * 100.0F) + "%";
         }
      } else if (☃.b()) {
         boolean ☃x = this.b(☃);
         return ☃x ? ☃ + bnq.a("options.on") : ☃ + bnq.a("options.off");
      } else if (☃ == avh.a.n) {
         return ☃ + a(aS, this.aL);
      } else if (☃ == avh.a.p) {
         return ☃ + bnq.a(this.m.b());
      } else if (☃ == avh.a.o) {
         return ☃ + a(aT, this.aM);
      } else if (☃ == avh.a.m) {
         return ☃ + a(aU, this.j);
      } else if (☃ == avh.a.K) {
         return ☃ + a(aV, this.P);
      } else if (☃ == avh.a.M) {
         return ☃ + a(aW, this.S);
      } else if (☃ == avh.a.N) {
         return ☃ + a(aX, this.T);
      } else if (☃ == avh.a.O) {
         return ☃ + a(aY, this.U);
      } else if (☃ == avh.a.k) {
         return ☃ + a(aZ, this.h);
      } else if (☃ == avh.a.l) {
         if (this.i) {
            return ☃ + bnq.a("options.graphics.fancy");
         } else {
            String ☃x = "options.graphics.fast";
            return ☃ + bnq.a("options.graphics.fast");
         }
      } else {
         return ☃;
      }
   }

   public void a() {
      try {
         if (!this.bc.exists()) {
            return;
         }

         BufferedReader ☃ = new BufferedReader(new FileReader(this.bc));
         String ☃x = "";
         this.bb.clear();

         while ((☃x = ☃.readLine()) != null) {
            try {
               String[] ☃xx = ☃x.split(":");
               if (☃xx[0].equals("mouseSensitivity")) {
                  this.a = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("fov")) {
                  this.aI = this.a(☃xx[1]) * 40.0F + 70.0F;
               }

               if (☃xx[0].equals("gamma")) {
                  this.aJ = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("saturation")) {
                  this.aK = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("invertYMouse")) {
                  this.b = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("renderDistance")) {
                  this.c = Integer.parseInt(☃xx[1]);
               }

               if (☃xx[0].equals("guiScale")) {
                  this.aL = Integer.parseInt(☃xx[1]);
               }

               if (☃xx[0].equals("particles")) {
                  this.aM = Integer.parseInt(☃xx[1]);
               }

               if (☃xx[0].equals("bobView")) {
                  this.d = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("anaglyph3d")) {
                  this.e = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("maxFps")) {
                  this.g = Integer.parseInt(☃xx[1]);
               }

               if (☃xx[0].equals("fboEnable")) {
                  this.f = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("difficulty")) {
                  this.az = oj.a(Integer.parseInt(☃xx[1]));
               }

               if (☃xx[0].equals("fancyGraphics")) {
                  this.i = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("ao")) {
                  if (☃xx[1].equals("true")) {
                     this.j = 2;
                  } else if (☃xx[1].equals("false")) {
                     this.j = 0;
                  } else {
                     this.j = Integer.parseInt(☃xx[1]);
                  }
               }

               if (☃xx[0].equals("renderClouds")) {
                  if (☃xx[1].equals("true")) {
                     this.h = 2;
                  } else if (☃xx[1].equals("false")) {
                     this.h = 0;
                  } else if (☃xx[1].equals("fast")) {
                     this.h = 1;
                  }
               }

               if (☃xx[0].equals("resourcePacks")) {
                  this.k = (List<String>)aQ.fromJson(☃x.substring(☃x.indexOf(58) + 1), aR);
                  if (this.k == null) {
                     this.k = Lists.newArrayList();
                  }
               }

               if (☃xx[0].equals("incompatibleResourcePacks")) {
                  this.l = (List<String>)aQ.fromJson(☃x.substring(☃x.indexOf(58) + 1), aR);
                  if (this.l == null) {
                     this.l = Lists.newArrayList();
                  }
               }

               if (☃xx[0].equals("lastServer") && ☃xx.length >= 2) {
                  this.aF = ☃x.substring(☃x.indexOf(58) + 1);
               }

               if (☃xx[0].equals("lang") && ☃xx.length >= 2) {
                  this.aN = ☃xx[1];
               }

               if (☃xx[0].equals("chatVisibility")) {
                  this.m = wn.b.a(Integer.parseInt(☃xx[1]));
               }

               if (☃xx[0].equals("chatColors")) {
                  this.n = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("chatLinks")) {
                  this.o = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("chatLinksPrompt")) {
                  this.p = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("chatOpacity")) {
                  this.q = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("snooperEnabled")) {
                  this.r = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("fullscreen")) {
                  this.s = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("enableVsync")) {
                  this.t = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("useVbo")) {
                  this.u = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("hideServerAddress")) {
                  this.x = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("advancedItemTooltips")) {
                  this.y = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("pauseOnLostFocus")) {
                  this.z = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("touchscreen")) {
                  this.A = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("overrideHeight")) {
                  this.C = Integer.parseInt(☃xx[1]);
               }

               if (☃xx[0].equals("overrideWidth")) {
                  this.B = Integer.parseInt(☃xx[1]);
               }

               if (☃xx[0].equals("heldItemTooltips")) {
                  this.D = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("chatHeightFocused")) {
                  this.H = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("chatHeightUnfocused")) {
                  this.G = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("chatScale")) {
                  this.E = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("chatWidth")) {
                  this.F = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("showInventoryAchievementHint")) {
                  this.I = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("mipmapLevels")) {
                  this.J = Integer.parseInt(☃xx[1]);
               }

               if (☃xx[0].equals("streamBytesPerPixel")) {
                  this.K = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("streamMicVolume")) {
                  this.L = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("streamSystemVolume")) {
                  this.M = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("streamKbps")) {
                  this.N = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("streamFps")) {
                  this.O = this.a(☃xx[1]);
               }

               if (☃xx[0].equals("streamCompression")) {
                  this.P = Integer.parseInt(☃xx[1]);
               }

               if (☃xx[0].equals("streamSendMetadata")) {
                  this.Q = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("streamPreferredServer") && ☃xx.length >= 2) {
                  this.R = ☃x.substring(☃x.indexOf(58) + 1);
               }

               if (☃xx[0].equals("streamChatEnabled")) {
                  this.S = Integer.parseInt(☃xx[1]);
               }

               if (☃xx[0].equals("streamChatUserFilter")) {
                  this.T = Integer.parseInt(☃xx[1]);
               }

               if (☃xx[0].equals("streamMicToggleBehavior")) {
                  this.U = Integer.parseInt(☃xx[1]);
               }

               if (☃xx[0].equals("forceUnicodeFont")) {
                  this.aO = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("allowBlockAlternatives")) {
                  this.v = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("reducedDebugInfo")) {
                  this.w = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("useNativeTransport")) {
                  this.V = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("entityShadows")) {
                  this.W = ☃xx[1].equals("true");
               }

               if (☃xx[0].equals("realmsNotifications")) {
                  this.X = ☃xx[1].equals("true");
               }

               for (avb ☃xxx : this.ax) {
                  if (☃xx[0].equals("key_" + ☃xxx.g())) {
                     ☃xxx.b(Integer.parseInt(☃xx[1]));
                  }
               }

               for (bpg ☃xxxx : bpg.values()) {
                  if (☃xx[0].equals("soundCategory_" + ☃xxxx.a())) {
                     this.bb.put(☃xxxx, this.a(☃xx[1]));
                  }
               }

               for (wo ☃xxxxx : wo.values()) {
                  if (☃xx[0].equals("modelPart_" + ☃xxxxx.c())) {
                     this.a(☃xxxxx, ☃xx[1].equals("true"));
                  }
               }
            } catch (Exception var8) {
               aP.warn("Skipping bad option: " + ☃x);
            }
         }

         avb.b();
         ☃.close();
      } catch (Exception var9) {
         aP.error("Failed to load options", var9);
      }
   }

   private float a(String var1) {
      if (☃.equals("true")) {
         return 1.0F;
      } else {
         return ☃.equals("false") ? 0.0F : Float.parseFloat(☃);
      }
   }

   public void b() {
      try {
         PrintWriter ☃ = new PrintWriter(new FileWriter(this.bc));
         ☃.println("invertYMouse:" + this.b);
         ☃.println("mouseSensitivity:" + this.a);
         ☃.println("fov:" + (this.aI - 70.0F) / 40.0F);
         ☃.println("gamma:" + this.aJ);
         ☃.println("saturation:" + this.aK);
         ☃.println("renderDistance:" + this.c);
         ☃.println("guiScale:" + this.aL);
         ☃.println("particles:" + this.aM);
         ☃.println("bobView:" + this.d);
         ☃.println("anaglyph3d:" + this.e);
         ☃.println("maxFps:" + this.g);
         ☃.println("fboEnable:" + this.f);
         ☃.println("difficulty:" + this.az.a());
         ☃.println("fancyGraphics:" + this.i);
         ☃.println("ao:" + this.j);
         switch (this.h) {
            case 0:
               ☃.println("renderClouds:false");
               break;
            case 1:
               ☃.println("renderClouds:fast");
               break;
            case 2:
               ☃.println("renderClouds:true");
         }

         ☃.println("resourcePacks:" + aQ.toJson(this.k));
         ☃.println("incompatibleResourcePacks:" + aQ.toJson(this.l));
         ☃.println("lastServer:" + this.aF);
         ☃.println("lang:" + this.aN);
         ☃.println("chatVisibility:" + this.m.a());
         ☃.println("chatColors:" + this.n);
         ☃.println("chatLinks:" + this.o);
         ☃.println("chatLinksPrompt:" + this.p);
         ☃.println("chatOpacity:" + this.q);
         ☃.println("snooperEnabled:" + this.r);
         ☃.println("fullscreen:" + this.s);
         ☃.println("enableVsync:" + this.t);
         ☃.println("useVbo:" + this.u);
         ☃.println("hideServerAddress:" + this.x);
         ☃.println("advancedItemTooltips:" + this.y);
         ☃.println("pauseOnLostFocus:" + this.z);
         ☃.println("touchscreen:" + this.A);
         ☃.println("overrideWidth:" + this.B);
         ☃.println("overrideHeight:" + this.C);
         ☃.println("heldItemTooltips:" + this.D);
         ☃.println("chatHeightFocused:" + this.H);
         ☃.println("chatHeightUnfocused:" + this.G);
         ☃.println("chatScale:" + this.E);
         ☃.println("chatWidth:" + this.F);
         ☃.println("showInventoryAchievementHint:" + this.I);
         ☃.println("mipmapLevels:" + this.J);
         ☃.println("streamBytesPerPixel:" + this.K);
         ☃.println("streamMicVolume:" + this.L);
         ☃.println("streamSystemVolume:" + this.M);
         ☃.println("streamKbps:" + this.N);
         ☃.println("streamFps:" + this.O);
         ☃.println("streamCompression:" + this.P);
         ☃.println("streamSendMetadata:" + this.Q);
         ☃.println("streamPreferredServer:" + this.R);
         ☃.println("streamChatEnabled:" + this.S);
         ☃.println("streamChatUserFilter:" + this.T);
         ☃.println("streamMicToggleBehavior:" + this.U);
         ☃.println("forceUnicodeFont:" + this.aO);
         ☃.println("allowBlockAlternatives:" + this.v);
         ☃.println("reducedDebugInfo:" + this.w);
         ☃.println("useNativeTransport:" + this.V);
         ☃.println("entityShadows:" + this.W);
         ☃.println("realmsNotifications:" + this.X);

         for (avb ☃ : this.ax) {
            ☃.println("key_" + ☃.g() + ":" + ☃.i());
         }

         for (bpg ☃ : bpg.values()) {
            ☃.println("soundCategory_" + ☃.a() + ":" + this.a(☃));
         }

         for (wo ☃ : wo.values()) {
            ☃.println("modelPart_" + ☃.c() + ":" + this.ba.contains(☃));
         }

         ☃.close();
      } catch (Exception var6) {
         aP.error("Failed to save options", var6);
      }

      this.c();
   }

   public float a(bpg var1) {
      return this.bb.containsKey(☃) ? this.bb.get(☃) : 1.0F;
   }

   public void a(bpg var1, float var2) {
      this.ay.W().a(☃, ☃);
      this.bb.put(☃, ☃);
   }

   public void c() {
      if (this.ay.h != null) {
         int ☃ = 0;

         for (wo ☃x : this.ba) {
            ☃ |= ☃x.a();
         }

         this.ay.h.a.a(new ih(this.aN, this.c, this.m, this.n, ☃));
      }
   }

   public Set<wo> d() {
      return ImmutableSet.copyOf(this.ba);
   }

   public void a(wo var1, boolean var2) {
      if (☃) {
         this.ba.add(☃);
      } else {
         this.ba.remove(☃);
      }

      this.c();
   }

   public void a(wo var1) {
      if (!this.d().contains(☃)) {
         this.ba.add(☃);
      } else {
         this.ba.remove(☃);
      }

      this.c();
   }

   public int e() {
      return this.c >= 4 ? this.h : 0;
   }

   public boolean f() {
      return this.V;
   }

   public static enum a {
      a("options.invertMouse", false, true),
      b("options.sensitivity", true, false),
      c("options.fov", true, false, 30.0F, 110.0F, 1.0F),
      d("options.gamma", true, false),
      e("options.saturation", true, false),
      f("options.renderDistance", true, false, 2.0F, 16.0F, 1.0F),
      g("options.viewBobbing", false, true),
      h("options.anaglyph", false, true),
      i("options.framerateLimit", true, false, 10.0F, 260.0F, 10.0F),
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
      D("options.mipmapLevels", true, false, 0.0F, 4.0F, 1.0F),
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

      public static avh.a a(int var0) {
         for (avh.a ☃ : values()) {
            if (☃.c() == ☃) {
               return ☃;
            }
         }

         return null;
      }

      private a(String var3, boolean var4, boolean var5) {
         this(☃, ☃, ☃, 0.0F, 1.0F, 0.0F);
      }

      private a(String var3, boolean var4, boolean var5, float var6, float var7, float var8) {
         this.V = ☃;
         this.T = ☃;
         this.U = ☃;
         this.X = ☃;
         this.Y = ☃;
         this.W = ☃;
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

      public void a(float var1) {
         this.Y = ☃;
      }

      public float c(float var1) {
         return ns.a((this.e(☃) - this.X) / (this.Y - this.X), 0.0F, 1.0F);
      }

      public float d(float var1) {
         return this.e(this.X + (this.Y - this.X) * ns.a(☃, 0.0F, 1.0F));
      }

      public float e(float var1) {
         ☃ = this.f(☃);
         return ns.a(☃, this.X, this.Y);
      }

      protected float f(float var1) {
         if (this.W > 0.0F) {
            ☃ = this.W * Math.round(☃ / this.W);
         }

         return ☃;
      }
   }
}
