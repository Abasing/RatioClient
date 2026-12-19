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
      this.ay = snowman;
      this.bc = new File(snowman, "options.txt");
      if (snowman.U() && Runtime.getRuntime().maxMemory() >= 1000000000L) {
         avh.a.f.a(32.0F);
      } else {
         avh.a.f.a(16.0F);
      }

      this.c = snowman.U() ? 12 : 8;
      this.a();
   }

   public avh() {
   }

   public static String c(int var0) {
      if (snowman < 0) {
         return bnq.a("key.mouseButton", snowman + 101);
      } else {
         return snowman < 256 ? Keyboard.getKeyName(snowman) : String.format("%c", (char)(snowman - 256)).toUpperCase();
      }
   }

   public static boolean a(avb var0) {
      if (snowman.i() == 0) {
         return false;
      } else {
         return snowman.i() < 0 ? Mouse.isButtonDown(snowman.i() + 100) : Keyboard.isKeyDown(snowman.i());
      }
   }

   public void a(avb var1, int var2) {
      snowman.b(snowman);
      this.b();
   }

   public void a(avh.a var1, float var2) {
      if (snowman == avh.a.b) {
         this.a = snowman;
      }

      if (snowman == avh.a.c) {
         this.aI = snowman;
      }

      if (snowman == avh.a.d) {
         this.aJ = snowman;
      }

      if (snowman == avh.a.i) {
         this.g = (int)snowman;
      }

      if (snowman == avh.a.s) {
         this.q = snowman;
         this.ay.q.d().b();
      }

      if (snowman == avh.a.B) {
         this.H = snowman;
         this.ay.q.d().b();
      }

      if (snowman == avh.a.C) {
         this.G = snowman;
         this.ay.q.d().b();
      }

      if (snowman == avh.a.A) {
         this.F = snowman;
         this.ay.q.d().b();
      }

      if (snowman == avh.a.z) {
         this.E = snowman;
         this.ay.q.d().b();
      }

      if (snowman == avh.a.D) {
         int snowman = this.J;
         this.J = (int)snowman;
         if (snowman != snowman) {
            this.ay.T().a(this.J);
            this.ay.P().a(bmh.g);
            this.ay.T().a(false, this.J > 0);
            this.ay.B();
         }
      }

      if (snowman == avh.a.P) {
         this.v = !this.v;
         this.ay.g.a();
      }

      if (snowman == avh.a.f) {
         this.c = (int)snowman;
         this.ay.g.m();
      }

      if (snowman == avh.a.F) {
         this.K = snowman;
      }

      if (snowman == avh.a.G) {
         this.L = snowman;
         this.ay.Y().p();
      }

      if (snowman == avh.a.H) {
         this.M = snowman;
         this.ay.Y().p();
      }

      if (snowman == avh.a.I) {
         this.N = snowman;
      }

      if (snowman == avh.a.J) {
         this.O = snowman;
      }
   }

   public void a(avh.a var1, int var2) {
      if (snowman == avh.a.a) {
         this.b = !this.b;
      }

      if (snowman == avh.a.n) {
         this.aL = this.aL + snowman & 3;
      }

      if (snowman == avh.a.o) {
         this.aM = (this.aM + snowman) % 3;
      }

      if (snowman == avh.a.g) {
         this.d = !this.d;
      }

      if (snowman == avh.a.k) {
         this.h = (this.h + snowman) % 3;
      }

      if (snowman == avh.a.E) {
         this.aO = !this.aO;
         this.ay.k.a(this.ay.S().a() || this.aO);
      }

      if (snowman == avh.a.j) {
         this.f = !this.f;
      }

      if (snowman == avh.a.h) {
         this.e = !this.e;
         this.ay.e();
      }

      if (snowman == avh.a.l) {
         this.i = !this.i;
         this.ay.g.a();
      }

      if (snowman == avh.a.m) {
         this.j = (this.j + snowman) % 3;
         this.ay.g.a();
      }

      if (snowman == avh.a.p) {
         this.m = wn.b.a((this.m.a() + snowman) % 3);
      }

      if (snowman == avh.a.K) {
         this.P = (this.P + snowman) % 3;
      }

      if (snowman == avh.a.L) {
         this.Q = !this.Q;
      }

      if (snowman == avh.a.M) {
         this.S = (this.S + snowman) % 3;
      }

      if (snowman == avh.a.N) {
         this.T = (this.T + snowman) % 3;
      }

      if (snowman == avh.a.O) {
         this.U = (this.U + snowman) % 2;
      }

      if (snowman == avh.a.q) {
         this.n = !this.n;
      }

      if (snowman == avh.a.r) {
         this.o = !this.o;
      }

      if (snowman == avh.a.t) {
         this.p = !this.p;
      }

      if (snowman == avh.a.u) {
         this.r = !this.r;
      }

      if (snowman == avh.a.y) {
         this.A = !this.A;
      }

      if (snowman == avh.a.v) {
         this.s = !this.s;
         if (this.ay.K() != this.s) {
            this.ay.q();
         }
      }

      if (snowman == avh.a.w) {
         this.t = !this.t;
         Display.setVSyncEnabled(this.t);
      }

      if (snowman == avh.a.x) {
         this.u = !this.u;
         this.ay.g.a();
      }

      if (snowman == avh.a.P) {
         this.v = !this.v;
         this.ay.g.a();
      }

      if (snowman == avh.a.Q) {
         this.w = !this.w;
      }

      if (snowman == avh.a.R) {
         this.W = !this.W;
      }

      if (snowman == avh.a.S) {
         this.X = !this.X;
      }

      this.b();
   }

   public float a(avh.a var1) {
      if (snowman == avh.a.c) {
         return this.aI;
      } else if (snowman == avh.a.d) {
         return this.aJ;
      } else if (snowman == avh.a.e) {
         return this.aK;
      } else if (snowman == avh.a.b) {
         return this.a;
      } else if (snowman == avh.a.s) {
         return this.q;
      } else if (snowman == avh.a.B) {
         return this.H;
      } else if (snowman == avh.a.C) {
         return this.G;
      } else if (snowman == avh.a.z) {
         return this.E;
      } else if (snowman == avh.a.A) {
         return this.F;
      } else if (snowman == avh.a.i) {
         return this.g;
      } else if (snowman == avh.a.D) {
         return this.J;
      } else if (snowman == avh.a.f) {
         return this.c;
      } else if (snowman == avh.a.F) {
         return this.K;
      } else if (snowman == avh.a.G) {
         return this.L;
      } else if (snowman == avh.a.H) {
         return this.M;
      } else if (snowman == avh.a.I) {
         return this.N;
      } else {
         return snowman == avh.a.J ? this.O : 0.0F;
      }
   }

   public boolean b(avh.a var1) {
      switch (snowman) {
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
      if (snowman < 0 || snowman >= snowman.length) {
         snowman = 0;
      }

      return bnq.a(snowman[snowman]);
   }

   public String c(avh.a var1) {
      String snowman = bnq.a(snowman.d()) + ": ";
      if (snowman.a()) {
         float snowmanx = this.a(snowman);
         float snowmanxx = snowman.c(snowmanx);
         if (snowman == avh.a.b) {
            if (snowmanxx == 0.0F) {
               return snowman + bnq.a("options.sensitivity.min");
            } else {
               return snowmanxx == 1.0F ? snowman + bnq.a("options.sensitivity.max") : snowman + (int)(snowmanxx * 200.0F) + "%";
            }
         } else if (snowman == avh.a.c) {
            if (snowmanx == 70.0F) {
               return snowman + bnq.a("options.fov.min");
            } else {
               return snowmanx == 110.0F ? snowman + bnq.a("options.fov.max") : snowman + (int)snowmanx;
            }
         } else if (snowman == avh.a.i) {
            return snowmanx == snowman.Y ? snowman + bnq.a("options.framerateLimit.max") : snowman + (int)snowmanx + " fps";
         } else if (snowman == avh.a.k) {
            return snowmanx == snowman.X ? snowman + bnq.a("options.cloudHeight.min") : snowman + ((int)snowmanx + 128);
         } else if (snowman == avh.a.d) {
            if (snowmanxx == 0.0F) {
               return snowman + bnq.a("options.gamma.min");
            } else {
               return snowmanxx == 1.0F ? snowman + bnq.a("options.gamma.max") : snowman + "+" + (int)(snowmanxx * 100.0F) + "%";
            }
         } else if (snowman == avh.a.e) {
            return snowman + (int)(snowmanxx * 400.0F) + "%";
         } else if (snowman == avh.a.s) {
            return snowman + (int)(snowmanxx * 90.0F + 10.0F) + "%";
         } else if (snowman == avh.a.C) {
            return snowman + avt.b(snowmanxx) + "px";
         } else if (snowman == avh.a.B) {
            return snowman + avt.b(snowmanxx) + "px";
         } else if (snowman == avh.a.A) {
            return snowman + avt.a(snowmanxx) + "px";
         } else if (snowman == avh.a.f) {
            return snowman + (int)snowmanx + " chunks";
         } else if (snowman == avh.a.D) {
            return snowmanx == 0.0F ? snowman + bnq.a("options.off") : snowman + (int)snowmanx;
         } else if (snowman == avh.a.J) {
            return snowman + bqn.a(snowmanxx) + " fps";
         } else if (snowman == avh.a.I) {
            return snowman + bqn.b(snowmanxx) + " Kbps";
         } else if (snowman == avh.a.F) {
            return snowman + String.format("%.3f bpp", bqn.c(snowmanxx));
         } else {
            return snowmanxx == 0.0F ? snowman + bnq.a("options.off") : snowman + (int)(snowmanxx * 100.0F) + "%";
         }
      } else if (snowman.b()) {
         boolean snowmanx = this.b(snowman);
         return snowmanx ? snowman + bnq.a("options.on") : snowman + bnq.a("options.off");
      } else if (snowman == avh.a.n) {
         return snowman + a(aS, this.aL);
      } else if (snowman == avh.a.p) {
         return snowman + bnq.a(this.m.b());
      } else if (snowman == avh.a.o) {
         return snowman + a(aT, this.aM);
      } else if (snowman == avh.a.m) {
         return snowman + a(aU, this.j);
      } else if (snowman == avh.a.K) {
         return snowman + a(aV, this.P);
      } else if (snowman == avh.a.M) {
         return snowman + a(aW, this.S);
      } else if (snowman == avh.a.N) {
         return snowman + a(aX, this.T);
      } else if (snowman == avh.a.O) {
         return snowman + a(aY, this.U);
      } else if (snowman == avh.a.k) {
         return snowman + a(aZ, this.h);
      } else if (snowman == avh.a.l) {
         if (this.i) {
            return snowman + bnq.a("options.graphics.fancy");
         } else {
            String snowmanx = "options.graphics.fast";
            return snowman + bnq.a("options.graphics.fast");
         }
      } else {
         return snowman;
      }
   }

   public void a() {
      try {
         if (!this.bc.exists()) {
            return;
         }

         BufferedReader snowman = new BufferedReader(new FileReader(this.bc));
         String snowmanx = "";
         this.bb.clear();

         while ((snowmanx = snowman.readLine()) != null) {
            try {
               String[] snowmanxx = snowmanx.split(":");
               if (snowmanxx[0].equals("mouseSensitivity")) {
                  this.a = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("fov")) {
                  this.aI = this.a(snowmanxx[1]) * 40.0F + 70.0F;
               }

               if (snowmanxx[0].equals("gamma")) {
                  this.aJ = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("saturation")) {
                  this.aK = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("invertYMouse")) {
                  this.b = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("renderDistance")) {
                  this.c = Integer.parseInt(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("guiScale")) {
                  this.aL = Integer.parseInt(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("particles")) {
                  this.aM = Integer.parseInt(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("bobView")) {
                  this.d = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("anaglyph3d")) {
                  this.e = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("maxFps")) {
                  this.g = Integer.parseInt(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("fboEnable")) {
                  this.f = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("difficulty")) {
                  this.az = oj.a(Integer.parseInt(snowmanxx[1]));
               }

               if (snowmanxx[0].equals("fancyGraphics")) {
                  this.i = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("ao")) {
                  if (snowmanxx[1].equals("true")) {
                     this.j = 2;
                  } else if (snowmanxx[1].equals("false")) {
                     this.j = 0;
                  } else {
                     this.j = Integer.parseInt(snowmanxx[1]);
                  }
               }

               if (snowmanxx[0].equals("renderClouds")) {
                  if (snowmanxx[1].equals("true")) {
                     this.h = 2;
                  } else if (snowmanxx[1].equals("false")) {
                     this.h = 0;
                  } else if (snowmanxx[1].equals("fast")) {
                     this.h = 1;
                  }
               }

               if (snowmanxx[0].equals("resourcePacks")) {
                  this.k = (List<String>)aQ.fromJson(snowmanx.substring(snowmanx.indexOf(58) + 1), aR);
                  if (this.k == null) {
                     this.k = Lists.newArrayList();
                  }
               }

               if (snowmanxx[0].equals("incompatibleResourcePacks")) {
                  this.l = (List<String>)aQ.fromJson(snowmanx.substring(snowmanx.indexOf(58) + 1), aR);
                  if (this.l == null) {
                     this.l = Lists.newArrayList();
                  }
               }

               if (snowmanxx[0].equals("lastServer") && snowmanxx.length >= 2) {
                  this.aF = snowmanx.substring(snowmanx.indexOf(58) + 1);
               }

               if (snowmanxx[0].equals("lang") && snowmanxx.length >= 2) {
                  this.aN = snowmanxx[1];
               }

               if (snowmanxx[0].equals("chatVisibility")) {
                  this.m = wn.b.a(Integer.parseInt(snowmanxx[1]));
               }

               if (snowmanxx[0].equals("chatColors")) {
                  this.n = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("chatLinks")) {
                  this.o = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("chatLinksPrompt")) {
                  this.p = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("chatOpacity")) {
                  this.q = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("snooperEnabled")) {
                  this.r = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("fullscreen")) {
                  this.s = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("enableVsync")) {
                  this.t = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("useVbo")) {
                  this.u = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("hideServerAddress")) {
                  this.x = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("advancedItemTooltips")) {
                  this.y = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("pauseOnLostFocus")) {
                  this.z = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("touchscreen")) {
                  this.A = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("overrideHeight")) {
                  this.C = Integer.parseInt(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("overrideWidth")) {
                  this.B = Integer.parseInt(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("heldItemTooltips")) {
                  this.D = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("chatHeightFocused")) {
                  this.H = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("chatHeightUnfocused")) {
                  this.G = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("chatScale")) {
                  this.E = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("chatWidth")) {
                  this.F = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("showInventoryAchievementHint")) {
                  this.I = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("mipmapLevels")) {
                  this.J = Integer.parseInt(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("streamBytesPerPixel")) {
                  this.K = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("streamMicVolume")) {
                  this.L = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("streamSystemVolume")) {
                  this.M = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("streamKbps")) {
                  this.N = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("streamFps")) {
                  this.O = this.a(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("streamCompression")) {
                  this.P = Integer.parseInt(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("streamSendMetadata")) {
                  this.Q = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("streamPreferredServer") && snowmanxx.length >= 2) {
                  this.R = snowmanx.substring(snowmanx.indexOf(58) + 1);
               }

               if (snowmanxx[0].equals("streamChatEnabled")) {
                  this.S = Integer.parseInt(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("streamChatUserFilter")) {
                  this.T = Integer.parseInt(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("streamMicToggleBehavior")) {
                  this.U = Integer.parseInt(snowmanxx[1]);
               }

               if (snowmanxx[0].equals("forceUnicodeFont")) {
                  this.aO = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("allowBlockAlternatives")) {
                  this.v = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("reducedDebugInfo")) {
                  this.w = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("useNativeTransport")) {
                  this.V = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("entityShadows")) {
                  this.W = snowmanxx[1].equals("true");
               }

               if (snowmanxx[0].equals("realmsNotifications")) {
                  this.X = snowmanxx[1].equals("true");
               }

               for (avb snowmanxxx : this.ax) {
                  if (snowmanxx[0].equals("key_" + snowmanxxx.g())) {
                     snowmanxxx.b(Integer.parseInt(snowmanxx[1]));
                  }
               }

               for (bpg snowmanxxxx : bpg.values()) {
                  if (snowmanxx[0].equals("soundCategory_" + snowmanxxxx.a())) {
                     this.bb.put(snowmanxxxx, this.a(snowmanxx[1]));
                  }
               }

               for (wo snowmanxxxxx : wo.values()) {
                  if (snowmanxx[0].equals("modelPart_" + snowmanxxxxx.c())) {
                     this.a(snowmanxxxxx, snowmanxx[1].equals("true"));
                  }
               }
            } catch (Exception var8) {
               aP.warn("Skipping bad option: " + snowmanx);
            }
         }

         avb.b();
         snowman.close();
      } catch (Exception var9) {
         aP.error("Failed to load options", var9);
      }
   }

   private float a(String var1) {
      if (snowman.equals("true")) {
         return 1.0F;
      } else {
         return snowman.equals("false") ? 0.0F : Float.parseFloat(snowman);
      }
   }

   public void b() {
      try {
         PrintWriter snowman = new PrintWriter(new FileWriter(this.bc));
         snowman.println("invertYMouse:" + this.b);
         snowman.println("mouseSensitivity:" + this.a);
         snowman.println("fov:" + (this.aI - 70.0F) / 40.0F);
         snowman.println("gamma:" + this.aJ);
         snowman.println("saturation:" + this.aK);
         snowman.println("renderDistance:" + this.c);
         snowman.println("guiScale:" + this.aL);
         snowman.println("particles:" + this.aM);
         snowman.println("bobView:" + this.d);
         snowman.println("anaglyph3d:" + this.e);
         snowman.println("maxFps:" + this.g);
         snowman.println("fboEnable:" + this.f);
         snowman.println("difficulty:" + this.az.a());
         snowman.println("fancyGraphics:" + this.i);
         snowman.println("ao:" + this.j);
         switch (this.h) {
            case 0:
               snowman.println("renderClouds:false");
               break;
            case 1:
               snowman.println("renderClouds:fast");
               break;
            case 2:
               snowman.println("renderClouds:true");
         }

         snowman.println("resourcePacks:" + aQ.toJson(this.k));
         snowman.println("incompatibleResourcePacks:" + aQ.toJson(this.l));
         snowman.println("lastServer:" + this.aF);
         snowman.println("lang:" + this.aN);
         snowman.println("chatVisibility:" + this.m.a());
         snowman.println("chatColors:" + this.n);
         snowman.println("chatLinks:" + this.o);
         snowman.println("chatLinksPrompt:" + this.p);
         snowman.println("chatOpacity:" + this.q);
         snowman.println("snooperEnabled:" + this.r);
         snowman.println("fullscreen:" + this.s);
         snowman.println("enableVsync:" + this.t);
         snowman.println("useVbo:" + this.u);
         snowman.println("hideServerAddress:" + this.x);
         snowman.println("advancedItemTooltips:" + this.y);
         snowman.println("pauseOnLostFocus:" + this.z);
         snowman.println("touchscreen:" + this.A);
         snowman.println("overrideWidth:" + this.B);
         snowman.println("overrideHeight:" + this.C);
         snowman.println("heldItemTooltips:" + this.D);
         snowman.println("chatHeightFocused:" + this.H);
         snowman.println("chatHeightUnfocused:" + this.G);
         snowman.println("chatScale:" + this.E);
         snowman.println("chatWidth:" + this.F);
         snowman.println("showInventoryAchievementHint:" + this.I);
         snowman.println("mipmapLevels:" + this.J);
         snowman.println("streamBytesPerPixel:" + this.K);
         snowman.println("streamMicVolume:" + this.L);
         snowman.println("streamSystemVolume:" + this.M);
         snowman.println("streamKbps:" + this.N);
         snowman.println("streamFps:" + this.O);
         snowman.println("streamCompression:" + this.P);
         snowman.println("streamSendMetadata:" + this.Q);
         snowman.println("streamPreferredServer:" + this.R);
         snowman.println("streamChatEnabled:" + this.S);
         snowman.println("streamChatUserFilter:" + this.T);
         snowman.println("streamMicToggleBehavior:" + this.U);
         snowman.println("forceUnicodeFont:" + this.aO);
         snowman.println("allowBlockAlternatives:" + this.v);
         snowman.println("reducedDebugInfo:" + this.w);
         snowman.println("useNativeTransport:" + this.V);
         snowman.println("entityShadows:" + this.W);
         snowman.println("realmsNotifications:" + this.X);

         for (avb snowman : this.ax) {
            snowman.println("key_" + snowman.g() + ":" + snowman.i());
         }

         for (bpg snowman : bpg.values()) {
            snowman.println("soundCategory_" + snowman.a() + ":" + this.a(snowman));
         }

         for (wo snowman : wo.values()) {
            snowman.println("modelPart_" + snowman.c() + ":" + this.ba.contains(snowman));
         }

         snowman.close();
      } catch (Exception var6) {
         aP.error("Failed to save options", var6);
      }

      this.c();
   }

   public float a(bpg var1) {
      return this.bb.containsKey(snowman) ? this.bb.get(snowman) : 1.0F;
   }

   public void a(bpg var1, float var2) {
      this.ay.W().a(snowman, snowman);
      this.bb.put(snowman, snowman);
   }

   public void c() {
      if (this.ay.h != null) {
         int snowman = 0;

         for (wo snowmanx : this.ba) {
            snowman |= snowmanx.a();
         }

         this.ay.h.a.a(new ih(this.aN, this.c, this.m, this.n, snowman));
      }
   }

   public Set<wo> d() {
      return ImmutableSet.copyOf(this.ba);
   }

   public void a(wo var1, boolean var2) {
      if (snowman) {
         this.ba.add(snowman);
      } else {
         this.ba.remove(snowman);
      }

      this.c();
   }

   public void a(wo var1) {
      if (!this.d().contains(snowman)) {
         this.ba.add(snowman);
      } else {
         this.ba.remove(snowman);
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
         for (avh.a snowman : values()) {
            if (snowman.c() == snowman) {
               return snowman;
            }
         }

         return null;
      }

      private a(String var3, boolean var4, boolean var5) {
         this(snowman, snowman, snowman, 0.0F, 1.0F, 0.0F);
      }

      private a(String var3, boolean var4, boolean var5, float var6, float var7, float var8) {
         this.V = snowman;
         this.T = snowman;
         this.U = snowman;
         this.X = snowman;
         this.Y = snowman;
         this.W = snowman;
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
         this.Y = snowman;
      }

      public float c(float var1) {
         return ns.a((this.e(snowman) - this.X) / (this.Y - this.X), 0.0F, 1.0F);
      }

      public float d(float var1) {
         return this.e(this.X + (this.Y - this.X) * ns.a(snowman, 0.0F, 1.0F));
      }

      public float e(float var1) {
         snowman = this.f(snowman);
         return ns.a(snowman, this.X, this.Y);
      }

      protected float f(float var1) {
         if (this.W > 0.0F) {
            snowman = this.W * Math.round(snowman / this.W);
         }

         return snowman;
      }
   }
}
