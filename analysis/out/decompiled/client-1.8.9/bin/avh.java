import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.ParameterizedType;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.LC;
import net.badlion.a.Xv;
import net.badlion.a.aOl;
import net.badlion.a.aQc;
import net.badlion.a.aRv;
import net.badlion.a.aim;
import net.badlion.a.db;
import net.optifine.ClearWater;
import net.optifine.CustomColors;
import net.optifine.CustomGuis;
import net.optifine.CustomSky;
import net.optifine.DynamicLights;
import net.optifine.Lang;
import net.optifine.NaturalTextures;
import net.optifine.RandomEntities;
import net.optifine.shaders.Shaders;
import net.optifine.util.KeyUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.BoundedInputStream;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;

public class avh {
   private static final Logger aP = LogManager.getLogger();
   private static final Gson aQ = new Gson();
   private static final ParameterizedType aR = new avh$1();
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
   public avb[] ax;
   protected ave ay;
   private File bc;
   public oj az;
   public boolean aA;
   public int aB;
   public boolean aC;
   public boolean aD;
   public boolean aE;
   public String aF;
   public boolean aG;
   public boolean aH;
   public float aI;
   public float aJ;
   public float aK;
   public int aL;
   public int aM;
   public String aN;
   public boolean aO;
   public int ofFogType = 1;
   public float ofFogStart = 0.8F;
   public int ofMipmapType = 0;
   public boolean ofOcclusionFancy = false;
   public boolean ofSmoothFps = false;
   public boolean ofSmoothWorld = Config.isSingleProcessor();
   public boolean ofLazyChunkLoading = Config.isSingleProcessor();
   public boolean ofRenderRegions = false;
   public boolean ofSmartAnimations = false;
   public float ofAoLevel = 1.0F;
   public int ofAaLevel = 0;
   public int ofAfLevel = 1;
   public int ofClouds = 0;
   public float ofCloudsHeight = 0.0F;
   public int ofTrees = 0;
   public int ofRain = 0;
   public int ofDroppedItems = 0;
   public int ofBetterGrass = 3;
   public int ofAutoSaveTicks = 4000;
   public boolean ofLagometer = false;
   public boolean ofProfiler = false;
   public boolean ofShowFps = false;
   public boolean ofWeather = true;
   public boolean ofSky = true;
   public boolean ofStars = true;
   public boolean ofSunMoon = true;
   public int ofVignette = 0;
   public int ofChunkUpdates = 1;
   public boolean ofChunkUpdatesDynamic = false;
   public int ofTime = 0;
   public boolean ofClearWater = false;
   public boolean ofBetterSnow = false;
   public String ofFullscreenMode = "Default";
   public boolean ofSwampColors = true;
   public boolean ofRandomEntities = true;
   public boolean ofSmoothBiomes = true;
   public boolean ofCustomFonts = true;
   public boolean ofCustomColors = true;
   public boolean ofCustomSky = true;
   public boolean ofShowCapes = true;
   public int ofConnectedTextures = 2;
   public boolean ofCustomItems = true;
   public boolean ofNaturalTextures = false;
   public boolean ofEmissiveTextures = true;
   public boolean ofFastMath = false;
   public boolean ofFastRender = false;
   public int ofTranslucentBlocks = 0;
   public boolean ofDynamicFov = true;
   public boolean ofAlternateBlocks = true;
   public int ofDynamicLights = 3;
   public boolean ofCustomEntityModels = true;
   public boolean ofCustomGuis = true;
   public boolean ofShowGlErrors = true;
   public int ofScreenshotSize = 1;
   public int ofAnimatedWater = 0;
   public int ofAnimatedLava = 0;
   public boolean ofAnimatedFire = true;
   public boolean ofAnimatedPortal = true;
   public boolean ofAnimatedRedstone = true;
   public boolean ofAnimatedExplosion = true;
   public boolean ofAnimatedFlame = true;
   public boolean ofAnimatedSmoke = true;
   public boolean ofVoidParticles = true;
   public boolean ofWaterParticles = true;
   public boolean ofRainSplash = true;
   public boolean ofPortalParticles = true;
   public boolean ofPotionParticles = true;
   public boolean ofFireworkParticles = true;
   public boolean ofDrippingWaterLava = true;
   public boolean ofAnimatedTerrain = true;
   public boolean ofAnimatedTextures = true;
   public static final int DEFAULT = 0;
   public static final int FAST = 1;
   public static final int FANCY = 2;
   public static final int OFF = 3;
   public static final int SMART = 4;
   public static final int ANIM_ON = 0;
   public static final int ANIM_GENERATED = 1;
   public static final int ANIM_OFF = 2;
   public static final String DEFAULT_STR = "Default";
   private static final int[] OF_TREES_VALUES = new int[]{0, 1, 4, 2};
   private static final int[] OF_DYNAMIC_LIGHTS = new int[]{3, 1, 2};
   private static final String[] KEYS_DYNAMIC_LIGHTS = new String[]{"options.off", "options.graphics.fast", "options.graphics.fancy"};
   public avb ofKeyBindZoom;
   private File optionsFileOF;

   public avh(ave var1, File var2) {
      this.ax = (avb[])ArrayUtils.addAll(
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
      this.az = oj.c;
      this.aF = "";
      this.aI = 70.0F;
      this.aN = "en_US";
      this.aO = false;
      this.ay = var1;
      this.bc = new File(var2, "options.txt");
      if (var1.U() && Runtime.getRuntime().maxMemory() >= 1000000000L) {
         avh.a.f.a(32.0F);
         long var3 = 1000000L;
         if (Runtime.getRuntime().maxMemory() >= 1500L * var3) {
            avh.a.f.a(48.0F);
         }

         if (Runtime.getRuntime().maxMemory() >= 2500L * var3) {
            avh.a.f.a(64.0F);
         }
      } else {
         avh.a.f.a(16.0F);
      }

      this.c = var1.U() ? 12 : 8;
      this.optionsFileOF = new File(var2, "optionsof.txt");
      this.g = (int)avh.a.i.f();
      this.ofKeyBindZoom = new avb("of.key.zoom", 46, "key.categories.misc");
      this.ax = (avb[])ArrayUtils.add(this.ax, this.ofKeyBindZoom);
      KeyUtils.fixKeyConflicts(this.ax, new avb[]{this.ofKeyBindZoom});
      this.c = 8;
      ((aOl)db.minecraft).cTr = new aQc(this);
      this.a();
      Config.initGameSettings(this);
   }

   public avh() {
      this.ax = (avb[])ArrayUtils.addAll(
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
      this.az = oj.c;
      this.aF = "";
      this.aI = 70.0F;
      this.aN = "en_US";
      this.aO = false;
   }

   public static String c(int var0) {
      return var0 < 0
         ? bnq.a("key.mouseButton", new Object[]{var0 + 101})
         : (
            var0 < 256
               ? (var0 != 0 ? (String)Xv.KEYNAME_TO_KEYCHAR.get(Keyboard.getKeyName(var0)) : Keyboard.getKeyName(var0))
               : String.format("%c", (char)(var0 - 256)).toUpperCase()
         );
   }

   public static boolean a(avb var0) {
      int var1 = var0.i();
      if (var1 != 0 && var1 < 256) {
         return var1 < 0 ? Mouse.isButtonDown(var1 + 100) : Keyboard.isKeyDown(var1);
      } else {
         return false;
      }
   }

   public void a(avb var1, int var2) {
      var1.b(var2);
      this.b();
   }

   public void a(avh.a var1, float var2) {
      this.setOptionFloatValueOF(var1, var2);
      if (var1 == avh.a.b) {
         this.a = var2;
      }

      if (var1 == avh.a.c) {
         this.aI = var2;
      }

      if (var1 == avh.a.d) {
         this.aJ = var2;
      }

      if (var1 == avh.a.i) {
         this.g = (int)var2;
         this.t = false;
         if (this.g <= 0) {
            this.g = (int)avh.a.i.f();
            this.t = true;
         }

         this.updateVSync();
      }

      if (var1 == avh.a.s) {
         this.q = var2;
         this.ay.q.d().b();
      }

      if (var1 == avh.a.B) {
         this.H = var2;
         this.ay.q.d().b();
      }

      if (var1 == avh.a.C) {
         this.G = var2;
         this.ay.q.d().b();
      }

      if (var1 == avh.a.A) {
         this.F = var2;
         this.ay.q.d().b();
      }

      if (var1 == avh.a.z) {
         this.E = var2;
         this.ay.q.d().b();
      }

      if (var1 == avh.a.D) {
         int var3 = this.J;
         this.J = (int)var2;
         if (var3 != var2) {
            this.ay.T().a(this.J);
            this.ay.P().a(bmh.g);
            this.ay.T().a(false, this.J > 0);
            this.ay.B();
         }
      }

      if (var1 == avh.a.P) {
         this.v = !this.v;
         this.ay.g.a();
      }

      if (var1 == avh.a.f) {
         this.c = (int)var2;
         this.ay.g.m();
      }

      if (var1 == avh.a.F) {
         this.K = var2;
      }

      if (var1 == avh.a.G) {
         this.L = var2;
         this.ay.Y().p();
      }

      if (var1 == avh.a.H) {
         this.M = var2;
         this.ay.Y().p();
      }

      if (var1 == avh.a.I) {
         this.N = var2;
      }

      if (var1 == avh.a.J) {
         this.O = var2;
      }
   }

   public void a(avh.a var1, int var2) {
      this.setOptionValueOF(var1, var2);
      if (var1 == avh.a.a) {
         this.b = !this.b;
      }

      if (var1 == avh.a.n) {
         this.aL += var2;
         if (axu.r()) {
            this.aL = 0;
         }

         DisplayMode var3 = Config.getLargestDisplayMode();
         int var4 = var3.getWidth() / 320;
         int var5 = var3.getHeight() / 240;
         int var6 = Math.min(var4, var5);
         if (this.aL < 0) {
            this.aL = var6 - 1;
         }

         if (this.ay.d() && this.aL % 2 != 0) {
            this.aL += var2;
         }

         if (this.aL < 0 || this.aL >= var6) {
            this.aL = 0;
         }
      }

      if (var1 == avh.a.o) {
         this.aM = (this.aM + var2) % 3;
      }

      if (var1 == avh.a.g) {
         this.d = !this.d;
      }

      if (var1 == avh.a.k) {
         this.h = (this.h + var2) % 3;
      }

      if (var1 == avh.a.E) {
         this.aO = !this.aO;
         this.ay.k.a(this.ay.S().a() || this.aO);
      }

      if (var1 == avh.a.j) {
         this.f = !this.f;
      }

      if (var1 == avh.a.h) {
         if (!this.e && Config.isShaders()) {
            Config.showGuiMessage(Lang.get("of.message.an.shaders1"), Lang.get("of.message.an.shaders2"));
            return;
         }

         this.e = !this.e;
         this.ay.e();
      }

      if (var1 == avh.a.l) {
         this.i = !this.i;
         this.updateRenderClouds();
         this.ay.g.a();
      }

      if (var1 == avh.a.m) {
         this.j = (this.j + var2) % 3;
         this.ay.g.a();
      }

      if (var1 == avh.a.p) {
         this.m = wn.b.a((this.m.a() + var2) % 3);
      }

      if (var1 == avh.a.K) {
         this.P = (this.P + var2) % 3;
      }

      if (var1 == avh.a.L) {
         this.Q = !this.Q;
      }

      if (var1 == avh.a.M) {
         this.S = (this.S + var2) % 3;
      }

      if (var1 == avh.a.N) {
         this.T = (this.T + var2) % 3;
      }

      if (var1 == avh.a.O) {
         this.U = (this.U + var2) % 2;
      }

      if (var1 == avh.a.q) {
         this.n = !this.n;
      }

      if (var1 == avh.a.r) {
         this.o = !this.o;
      }

      if (var1 == avh.a.t) {
         this.p = !this.p;
      }

      if (var1 == avh.a.u) {
         this.r = !this.r;
      }

      if (var1 == avh.a.y) {
         this.A = !this.A;
      }

      if (var1 == avh.a.v) {
         this.s = !this.s;
         if (this.ay.K() != this.s) {
            this.ay.q();
         }
      }

      if (var1 == avh.a.w) {
         this.t = !this.t;
         this.updateVSync();
      }

      if (var1 == avh.a.x) {
         this.u = !this.u;
         this.ay.g.a();
      }

      if (var1 == avh.a.P) {
         this.v = !this.v;
         this.ay.g.a();
      }

      if (var1 == avh.a.Q) {
         this.w = !this.w;
      }

      if (var1 == avh.a.R) {
         this.W = !this.W;
      }

      if (var1 == avh.a.S) {
         this.X = !this.X;
      }

      this.b();
   }

   public float a(avh.a var1) {
      float var2 = this.getOptionFloatValueOF(var1);
      if (var2 != Float.MAX_VALUE) {
         return var2;
      } else {
         return var1 == avh.a.c
            ? this.aI
            : (
               var1 == avh.a.d
                  ? this.aJ
                  : (
                     var1 == avh.a.e
                        ? this.aK
                        : (
                           var1 == avh.a.b
                              ? this.a
                              : (
                                 var1 == avh.a.s
                                    ? this.q
                                    : (
                                       var1 == avh.a.B
                                          ? this.H
                                          : (
                                             var1 == avh.a.C
                                                ? this.G
                                                : (
                                                   var1 == avh.a.z
                                                      ? this.E
                                                      : (
                                                         var1 == avh.a.A
                                                            ? this.F
                                                            : (
                                                               var1 == avh.a.i
                                                                  ? this.g
                                                                  : (
                                                                     var1 == avh.a.D
                                                                        ? this.J
                                                                        : (
                                                                           var1 == avh.a.f
                                                                              ? this.c
                                                                              : (
                                                                                 var1 == avh.a.F
                                                                                    ? this.K
                                                                                    : (
                                                                                       var1 == avh.a.G
                                                                                          ? this.L
                                                                                          : (
                                                                                             var1 == avh.a.H
                                                                                                ? this.M
                                                                                                : (var1 == avh.a.I ? this.N : (var1 == avh.a.J ? this.O : 0.0F))
                                                                                          )
                                                                                    )
                                                                              )
                                                                        )
                                                                  )
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
            );
      }
   }

   public boolean b(avh.a var1) {
      switch (var1) {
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
      if (var1 < 0 || var1 >= var0.length) {
         var1 = 0;
      }

      return bnq.a(var0[var1], new Object[0]);
   }

   public String c(avh.a var1) {
      String var2 = this.getKeyBindingOF(var1);
      if (var2 != null) {
         return var2;
      } else {
         String var3 = bnq.a(var1.d(), new Object[0]) + ": ";
         if (var1.a()) {
            float var7 = this.a(var1);
            float var5 = var1.c(var7);
            if (var1 == avh.a.D && var7 >= 4.0) {
               return var3 + Lang.get("of.general.max");
            } else {
               return var1 == avh.a.b
                  ? (
                     var5 == 0.0F
                        ? var3 + bnq.a("options.sensitivity.min", new Object[0])
                        : (var5 == 1.0F ? var3 + bnq.a("options.sensitivity.max", new Object[0]) : var3 + (int)(var5 * 200.0F) + "%")
                  )
                  : (
                     var1 == avh.a.c
                        ? (
                           var7 == 70.0F
                              ? var3 + bnq.a("options.fov.min", new Object[0])
                              : (var7 == 110.0F ? var3 + bnq.a("options.fov.max", new Object[0]) : var3 + (int)var7)
                        )
                        : (
                           var1 == avh.a.i
                              ? (var7 == var1.Y ? var3 + bnq.a("options.framerateLimit.max", new Object[0]) : var3 + (int)var7 + " fps")
                              : (
                                 var1 == avh.a.k
                                    ? (var7 == var1.X ? var3 + bnq.a("options.cloudHeight.min", new Object[0]) : var3 + ((int)var7 + 128))
                                    : (
                                       var1 == avh.a.d
                                          ? (
                                             var5 == 0.0F
                                                ? var3 + bnq.a("options.gamma.min", new Object[0])
                                                : (var5 == 1.0F ? var3 + bnq.a("options.gamma.max", new Object[0]) : var3 + "+" + (int)(var5 * 100.0F) + "%")
                                          )
                                          : (
                                             var1 == avh.a.e
                                                ? var3 + (int)(var5 * 400.0F) + "%"
                                                : (
                                                   var1 == avh.a.s
                                                      ? var3 + (int)(var5 * 90.0F + 10.0F) + "%"
                                                      : (
                                                         var1 == avh.a.C
                                                            ? var3 + avt.b(var5) + "px"
                                                            : (
                                                               var1 == avh.a.B
                                                                  ? var3 + avt.b(var5) + "px"
                                                                  : (
                                                                     var1 == avh.a.A
                                                                        ? var3 + avt.a(var5) + "px"
                                                                        : (
                                                                           var1 == avh.a.f
                                                                              ? var3 + (int)var7 + " chunks"
                                                                              : (
                                                                                 var1 == avh.a.D
                                                                                    ? (
                                                                                       var7 == 0.0F
                                                                                          ? var3 + bnq.a("options.off", new Object[0])
                                                                                          : var3 + (int)var7
                                                                                    )
                                                                                    : (
                                                                                       var1 == avh.a.J
                                                                                          ? var3 + bqn.a(var5) + " fps"
                                                                                          : (
                                                                                             var1 == avh.a.I
                                                                                                ? var3 + bqn.b(var5) + " Kbps"
                                                                                                : (
                                                                                                   var1 == avh.a.F
                                                                                                      ? var3 + String.format("%.3f bpp", bqn.c(var5))
                                                                                                      : (
                                                                                                         var5 == 0.0F
                                                                                                            ? var3 + bnq.a("options.off", new Object[0])
                                                                                                            : var3 + (int)(var5 * 100.0F) + "%"
                                                                                                      )
                                                                                                )
                                                                                          )
                                                                                    )
                                                                              )
                                                                        )
                                                                  )
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  );
            }
         } else if (var1.b()) {
            boolean var6 = this.b(var1);
            return var6 ? var3 + bnq.a("options.on", new Object[0]) : var3 + bnq.a("options.off", new Object[0]);
         } else if (var1 == avh.a.n) {
            return this.aL >= aS.length ? var3 + this.aL + "x" : var3 + a(aS, this.aL);
         } else if (var1 == avh.a.p) {
            return var3 + bnq.a(this.m.b(), new Object[0]);
         } else if (var1 == avh.a.o) {
            return var3 + a(aT, this.aM);
         } else if (var1 == avh.a.m) {
            return var3 + a(aU, this.j);
         } else if (var1 == avh.a.K) {
            return var3 + a(aV, this.P);
         } else if (var1 == avh.a.M) {
            return var3 + a(aW, this.S);
         } else if (var1 == avh.a.N) {
            return var3 + a(aX, this.T);
         } else if (var1 == avh.a.O) {
            return var3 + a(aY, this.U);
         } else if (var1 == avh.a.k) {
            return var3 + a(aZ, this.h);
         } else if (var1 == avh.a.l) {
            if (this.i) {
               return var3 + bnq.a("options.graphics.fancy", new Object[0]);
            } else {
               String var4 = "options.graphics.fast";
               return var3 + bnq.a("options.graphics.fast", new Object[0]);
            }
         } else {
            return var3;
         }
      }
   }

   public void a() {
      Object var1 = null;

      label540: {
         try {
            if (this.bc.exists()) {
               BufferedReader var2 = new BufferedReader(
                  new InputStreamReader(new BoundedInputStream(Files.newInputStream(this.bc.toPath()), 1048576L), Charsets.UTF_8)
               );
               String var3 = "";
               this.bb.clear();

               while ((var3 = var2.readLine()) != null) {
                  try {
                     String[] var4 = var3.split(":");
                     if (var4[0].equals("mouseSensitivity")) {
                        this.a = this.a(var4[1]);
                     }

                     if (var4[0].equals("fov")) {
                        this.aI = this.a(var4[1]) * 40.0F + 70.0F;
                     }

                     if (var4[0].equals("gamma")) {
                        this.aJ = this.a(var4[1]);
                     }

                     if (var4[0].equals("saturation")) {
                        this.aK = this.a(var4[1]);
                     }

                     if (var4[0].equals("invertYMouse")) {
                        this.b = var4[1].equals("true");
                     }

                     if (var4[0].equals("renderDistance")) {
                        this.c = Integer.parseInt(var4[1]);
                     }

                     if (var4[0].equals("guiScale")) {
                        this.aL = Integer.parseInt(var4[1]);
                     }

                     if (var4[0].equals("particles")) {
                        this.aM = Integer.parseInt(var4[1]);
                     }

                     if (var4[0].equals("bobView")) {
                        this.d = var4[1].equals("true");
                     }

                     if (var4[0].equals("anaglyph3d")) {
                        this.e = var4[1].equals("true");
                     }

                     if (var4[0].equals("maxFps")) {
                        this.g = Integer.parseInt(var4[1]);
                        if (this.t) {
                           this.g = (int)avh.a.i.f();
                        }

                        if (this.g <= 0 || this.g > avh.a.i.f()) {
                           this.g = (int)avh.a.i.f();
                        }
                     }

                     if (var4[0].equals("fboEnable")) {
                        this.f = var4[1].equals("true");
                     }

                     if (var4[0].equals("difficulty")) {
                        this.az = oj.a(Integer.parseInt(var4[1]));
                     }

                     if (var4[0].equals("fancyGraphics")) {
                        this.i = var4[1].equals("true");
                        this.updateRenderClouds();
                     }

                     if (var4[0].equals("ao")) {
                        if (var4[1].equals("true")) {
                           this.j = 2;
                        } else if (var4[1].equals("false")) {
                           this.j = 0;
                        } else {
                           this.j = Integer.parseInt(var4[1]);
                        }
                     }

                     if (var4[0].equals("renderClouds")) {
                        if (var4[1].equals("true")) {
                           this.h = 2;
                        } else if (var4[1].equals("false")) {
                           this.h = 0;
                        } else if (var4[1].equals("fast")) {
                           this.h = 1;
                        }
                     }

                     if (var4[0].equals("resourcePacks")) {
                        this.k = (List<String>)aQ.fromJson(var3.substring(var3.indexOf(58) + 1), aR);
                        if (this.k == null) {
                           this.k = Lists.newArrayList();
                        }
                     }

                     if (var4[0].equals("incompatibleResourcePacks")) {
                        this.l = (List<String>)aQ.fromJson(var3.substring(var3.indexOf(58) + 1), aR);
                        if (this.l == null) {
                           this.l = Lists.newArrayList();
                        }
                     }

                     if (var4[0].equals("lastServer") && var4.length >= 2) {
                        this.aF = var3.substring(var3.indexOf(58) + 1);
                     }

                     if (var4[0].equals("lang") && var4.length >= 2) {
                        this.aN = var4[1];
                     }

                     if (var4[0].equals("chatVisibility")) {
                        this.m = wn.b.a(Integer.parseInt(var4[1]));
                     }

                     if (var4[0].equals("chatColors")) {
                        this.n = var4[1].equals("true");
                     }

                     if (var4[0].equals("chatLinks")) {
                        this.o = var4[1].equals("true");
                     }

                     if (var4[0].equals("chatLinksPrompt")) {
                        this.p = var4[1].equals("true");
                     }

                     if (var4[0].equals("chatOpacity")) {
                        this.q = this.a(var4[1]);
                     }

                     if (var4[0].equals("snooperEnabled")) {
                        this.r = var4[1].equals("true");
                     }

                     if (var4[0].equals("fullscreen")) {
                        this.s = var4[1].equals("true");
                     }

                     if (var4[0].equals("enableVsync")) {
                        this.t = var4[1].equals("true");
                        if (this.t) {
                           this.g = (int)avh.a.i.f();
                        }

                        this.updateVSync();
                     }

                     if (var4[0].equals("useVbo")) {
                        this.u = var4[1].equals("true");
                     }

                     if (var4[0].equals("hideServerAddress")) {
                        this.x = var4[1].equals("true");
                     }

                     if (var4[0].equals("advancedItemTooltips")) {
                        this.y = var4[1].equals("true");
                     }

                     if (var4[0].equals("pauseOnLostFocus")) {
                        this.z = var4[1].equals("true");
                     }

                     if (var4[0].equals("touchscreen")) {
                        this.A = var4[1].equals("true");
                     }

                     if (var4[0].equals("overrideHeight")) {
                        this.C = Integer.parseInt(var4[1]);
                     }

                     if (var4[0].equals("overrideWidth")) {
                        this.B = Integer.parseInt(var4[1]);
                     }

                     if (var4[0].equals("heldItemTooltips")) {
                        this.D = var4[1].equals("true");
                     }

                     if (var4[0].equals("chatHeightFocused")) {
                        this.H = this.a(var4[1]);
                     }

                     if (var4[0].equals("chatHeightUnfocused")) {
                        this.G = this.a(var4[1]);
                     }

                     if (var4[0].equals("chatScale")) {
                        this.E = this.a(var4[1]);
                     }

                     if (var4[0].equals("chatWidth")) {
                        this.F = this.a(var4[1]);
                     }

                     if (var4[0].equals("showInventoryAchievementHint")) {
                        this.I = var4[1].equals("true");
                     }

                     if (var4[0].equals("mipmapLevels")) {
                        this.J = Integer.parseInt(var4[1]);
                     }

                     if (var4[0].equals("streamBytesPerPixel")) {
                        this.K = this.a(var4[1]);
                     }

                     if (var4[0].equals("streamMicVolume")) {
                        this.L = this.a(var4[1]);
                     }

                     if (var4[0].equals("streamSystemVolume")) {
                        this.M = this.a(var4[1]);
                     }

                     if (var4[0].equals("streamKbps")) {
                        this.N = this.a(var4[1]);
                     }

                     if (var4[0].equals("streamFps")) {
                        this.O = this.a(var4[1]);
                     }

                     if (var4[0].equals("streamCompression")) {
                        this.P = Integer.parseInt(var4[1]);
                     }

                     if (var4[0].equals("streamSendMetadata")) {
                        this.Q = var4[1].equals("true");
                     }

                     if (var4[0].equals("streamPreferredServer") && var4.length >= 2) {
                        this.R = var3.substring(var3.indexOf(58) + 1);
                     }

                     if (var4[0].equals("streamChatEnabled")) {
                        this.S = Integer.parseInt(var4[1]);
                     }

                     if (var4[0].equals("streamChatUserFilter")) {
                        this.T = Integer.parseInt(var4[1]);
                     }

                     if (var4[0].equals("streamMicToggleBehavior")) {
                        this.U = Integer.parseInt(var4[1]);
                     }

                     if (var4[0].equals("forceUnicodeFont")) {
                        this.aO = var4[1].equals("true");
                     }

                     if (var4[0].equals("allowBlockAlternatives")) {
                        this.v = var4[1].equals("true");
                     }

                     if (var4[0].equals("reducedDebugInfo")) {
                        this.w = var4[1].equals("true");
                     }

                     if (var4[0].equals("useNativeTransport")) {
                        this.V = var4[1].equals("true");
                     }

                     if (var4[0].equals("entityShadows")) {
                        this.W = var4[1].equals("true");
                     }

                     if (var4[0].equals("realmsNotifications")) {
                        this.X = var4[1].equals("true");
                     }

                     for (avb var8 : this.ax) {
                        if (var4[0].equals("key_" + var8.g())) {
                           var8.b(Integer.parseInt(var4[1]));
                        }
                     }

                     for (bpg var23 : bpg.values()) {
                        if (var4[0].equals("soundCategory_" + var23.a())) {
                           this.bb.put(var23, this.a(var4[1]));
                        }
                     }

                     for (wo var24 : wo.values()) {
                        if (var4[0].equals("modelPart_" + var24.c())) {
                           this.a(var24, var4[1].equals("true"));
                        }
                     }
                  } catch (Exception var13) {
                     aP.warn("Skipping bad option: " + var3);
                     var13.printStackTrace();
                  }
               }

               avb.b();
               var2.close();
               break label540;
            }
         } catch (Exception var14) {
            aP.error("Failed to load options", var14);
            break label540;
         } finally {
            IOUtils.closeQuietly((InputStream)var1);
         }

         return;
      }

      this.loadOfOptions();
   }

   private float a(String var1) {
      return var1.equals("true") ? 1.0F : (var1.equals("false") ? 0.0F : Float.parseFloat(var1));
   }

   public void b() {
      try {
         PrintWriter var1 = new PrintWriter(new FileWriter(this.bc));
         var1.println("invertYMouse:" + this.b);
         var1.println("mouseSensitivity:" + this.a);
         var1.println("fov:" + (this.aI - 70.0F) / 40.0F);
         var1.println("gamma:" + this.aJ);
         var1.println("saturation:" + this.aK);
         var1.println("renderDistance:" + this.c);
         var1.println("guiScale:" + this.aL);
         var1.println("particles:" + this.aM);
         var1.println("bobView:" + this.d);
         var1.println("anaglyph3d:" + this.e);
         var1.println("maxFps:" + this.g);
         var1.println("fboEnable:" + this.f);
         var1.println("difficulty:" + this.az.a());
         var1.println("fancyGraphics:" + this.i);
         var1.println("ao:" + this.j);
         switch (this.h) {
            case 0:
               var1.println("renderClouds:false");
               break;
            case 1:
               var1.println("renderClouds:fast");
               break;
            case 2:
               var1.println("renderClouds:true");
         }

         var1.println("resourcePacks:" + aQ.toJson(this.k));
         var1.println("incompatibleResourcePacks:" + aQ.toJson(this.l));
         var1.println("lastServer:" + this.aF);
         var1.println("lang:" + this.aN);
         var1.println("chatVisibility:" + this.m.a());
         var1.println("chatColors:" + this.n);
         var1.println("chatLinks:" + this.o);
         var1.println("chatLinksPrompt:" + this.p);
         var1.println("chatOpacity:" + this.q);
         var1.println("snooperEnabled:" + this.r);
         var1.println("fullscreen:" + this.s);
         var1.println("enableVsync:" + this.t);
         var1.println("useVbo:" + this.u);
         var1.println("hideServerAddress:" + this.x);
         var1.println("advancedItemTooltips:" + this.y);
         var1.println("pauseOnLostFocus:" + this.z);
         var1.println("touchscreen:" + this.A);
         var1.println("overrideWidth:" + this.B);
         var1.println("overrideHeight:" + this.C);
         var1.println("heldItemTooltips:" + this.D);
         var1.println("chatHeightFocused:" + this.H);
         var1.println("chatHeightUnfocused:" + this.G);
         var1.println("chatScale:" + this.E);
         var1.println("chatWidth:" + this.F);
         var1.println("showInventoryAchievementHint:" + this.I);
         var1.println("mipmapLevels:" + this.J);
         var1.println("streamBytesPerPixel:" + this.K);
         var1.println("streamMicVolume:" + this.L);
         var1.println("streamSystemVolume:" + this.M);
         var1.println("streamKbps:" + this.N);
         var1.println("streamFps:" + this.O);
         var1.println("streamCompression:" + this.P);
         var1.println("streamSendMetadata:" + this.Q);
         var1.println("streamPreferredServer:" + this.R);
         var1.println("streamChatEnabled:" + this.S);
         var1.println("streamChatUserFilter:" + this.T);
         var1.println("streamMicToggleBehavior:" + this.U);
         var1.println("forceUnicodeFont:" + this.aO);
         var1.println("allowBlockAlternatives:" + this.v);
         var1.println("reducedDebugInfo:" + this.w);
         var1.println("useNativeTransport:" + this.V);
         var1.println("entityShadows:" + this.W);
         var1.println("realmsNotifications:" + this.X);

         for (avb var5 : this.ax) {
            var1.println("key_" + var5.g() + ":" + var5.i());
         }

         for (bpg var13 : bpg.values()) {
            var1.println("soundCategory_" + var13.a() + ":" + this.a(var13));
         }

         for (wo var14 : wo.values()) {
            var1.println("modelPart_" + var14.c() + ":" + this.ba.contains(var14));
         }

         var1.close();
      } catch (Exception var6) {
         aP.error("Failed to save options", var6);
      }

      this.saveOfOptions();
      this.c();
      db.getInstance().fQ();
      db.getInstance().fP();
   }

   public float a(bpg var1) {
      return this.bb.containsKey(var1) ? this.bb.get(var1) : 1.0F;
   }

   public void a(bpg var1, float var2) {
      this.ay.W().a(var1, var2);
      this.bb.put(var1, var2);
   }

   public void c() {
      if (this.ay.h != null) {
         int var1 = 0;

         for (wo var3 : this.ba) {
            var1 |= var3.a();
         }

         this.ay.h.a.a(new ih(this.aN, this.c, this.m, this.n, var1));
      }
   }

   public Set<wo> d() {
      return ImmutableSet.copyOf(this.ba);
   }

   public void a(wo var1, boolean var2) {
      if (var2) {
         this.ba.add(var1);
      } else {
         this.ba.remove(var1);
      }

      this.c();
   }

   public void a(wo var1) {
      if (!this.d().contains(var1)) {
         this.ba.add(var1);
      } else {
         this.ba.remove(var1);
      }

      this.c();
   }

   public int e() {
      return this.c >= 4 ? this.h : 0;
   }

   public boolean f() {
      return this.V;
   }

   private void setOptionFloatValueOF(avh.a var1, float var2) {
      if (var1 == avh.a.CLOUD_HEIGHT) {
         this.ofCloudsHeight = var2;
         this.ay.g.resetClouds();
      }

      if (var1 == avh.a.AO_LEVEL) {
         this.ofAoLevel = var2;
         this.ay.g.a();
      }

      if (var1 == avh.a.AA_LEVEL) {
         int var3 = (int)var2;
         if (var3 > 0 && Config.isShaders()) {
            Config.showGuiMessage(Lang.get("of.message.aa.shaders1"), Lang.get("of.message.aa.shaders2"));
            return;
         }

         int[] var4 = new int[]{0, 2, 4, 6, 8, 12, 16};
         this.ofAaLevel = 0;

         for (int var5 = 0; var5 < var4.length; var5++) {
            if (var3 >= var4[var5]) {
               this.ofAaLevel = var4[var5];
            }
         }

         this.ofAaLevel = Config.limit(this.ofAaLevel, 0, 16);
      }

      if (var1 == avh.a.AF_LEVEL) {
         int var6 = (int)var2;
         if (var6 > 1 && Config.isShaders()) {
            Config.showGuiMessage(Lang.get("of.message.af.shaders1"), Lang.get("of.message.af.shaders2"));
            return;
         }

         this.ofAfLevel = 1;

         while (this.ofAfLevel * 2 <= var6) {
            this.ofAfLevel *= 2;
         }

         this.ofAfLevel = Config.limit(this.ofAfLevel, 1, 16);
         this.ay.e();
      }

      if (var1 == avh.a.MIPMAP_TYPE) {
         int var7 = (int)var2;
         this.ofMipmapType = Config.limit(var7, 0, 3);
         this.ay.e();
      }

      if (var1 == avh.a.FULLSCREEN_MODE) {
         int var8 = (int)var2 - 1;
         String[] var9 = Config.getDisplayModeNames();
         if (var8 < 0 || var8 >= var9.length) {
            this.ofFullscreenMode = "Default";
            return;
         }

         this.ofFullscreenMode = var9[var8];
      }
   }

   private float getOptionFloatValueOF(avh.a var1) {
      if (var1 == avh.a.CLOUD_HEIGHT) {
         return this.ofCloudsHeight;
      } else if (var1 == avh.a.AO_LEVEL) {
         return this.ofAoLevel;
      } else if (var1 == avh.a.AA_LEVEL) {
         return this.ofAaLevel;
      } else if (var1 == avh.a.AF_LEVEL) {
         return this.ofAfLevel;
      } else if (var1 == avh.a.MIPMAP_TYPE) {
         return this.ofMipmapType;
      } else if (var1 != avh.a.i) {
         if (var1 == avh.a.FULLSCREEN_MODE) {
            if (this.ofFullscreenMode.equals("Default")) {
               return 0.0F;
            } else {
               List var2 = Arrays.asList(Config.getDisplayModeNames());
               int var3 = var2.indexOf(this.ofFullscreenMode);
               return var3 < 0 ? 0.0F : var3 + 1;
            }
         } else {
            return Float.MAX_VALUE;
         }
      } else {
         return this.g == avh.a.i.f() && this.t ? 0.0F : this.g;
      }
   }

   private void setOptionValueOF(avh.a var1, int var2) {
      if (var1 == avh.a.FOG_FANCY) {
         switch (this.ofFogType) {
            case 1:
               this.ofFogType = 2;
               if (!Config.isFancyFogAvailable()) {
                  this.ofFogType = 3;
               }
               break;
            case 2:
               this.ofFogType = 3;
               break;
            case 3:
               this.ofFogType = 1;
               break;
            default:
               this.ofFogType = 1;
         }
      }

      if (var1 == avh.a.FOG_START) {
         this.ofFogStart += 0.2F;
         if (this.ofFogStart > 0.81F) {
            this.ofFogStart = 0.2F;
         }
      }

      if (var1 == avh.a.SMOOTH_FPS) {
         this.ofSmoothFps = !this.ofSmoothFps;
      }

      if (var1 == avh.a.SMOOTH_WORLD) {
         this.ofSmoothWorld = !this.ofSmoothWorld;
         Config.updateThreadPriorities();
      }

      if (var1 == avh.a.CLOUDS) {
         this.ofClouds++;
         if (this.ofClouds > 3) {
            this.ofClouds = 0;
         }

         this.updateRenderClouds();
         this.ay.g.resetClouds();
      }

      if (var1 == avh.a.TREES) {
         this.ofTrees = nextValue(this.ofTrees, OF_TREES_VALUES);
         this.ay.g.a();
      }

      if (var1 == avh.a.DROPPED_ITEMS) {
         this.ofDroppedItems++;
         if (this.ofDroppedItems > 2) {
            this.ofDroppedItems = 0;
         }
      }

      if (var1 == avh.a.RAIN) {
         this.ofRain++;
         if (this.ofRain > 3) {
            this.ofRain = 0;
         }
      }

      if (var1 == avh.a.ANIMATED_WATER) {
         this.ofAnimatedWater++;
         if (this.ofAnimatedWater == 1) {
            this.ofAnimatedWater++;
         }

         if (this.ofAnimatedWater > 2) {
            this.ofAnimatedWater = 0;
         }
      }

      if (var1 == avh.a.ANIMATED_LAVA) {
         this.ofAnimatedLava++;
         if (this.ofAnimatedLava == 1) {
            this.ofAnimatedLava++;
         }

         if (this.ofAnimatedLava > 2) {
            this.ofAnimatedLava = 0;
         }
      }

      if (var1 == avh.a.ANIMATED_FIRE) {
         this.ofAnimatedFire = !this.ofAnimatedFire;
      }

      if (var1 == avh.a.ANIMATED_PORTAL) {
         this.ofAnimatedPortal = !this.ofAnimatedPortal;
      }

      if (var1 == avh.a.ANIMATED_REDSTONE) {
         this.ofAnimatedRedstone = !this.ofAnimatedRedstone;
      }

      if (var1 == avh.a.ANIMATED_EXPLOSION) {
         this.ofAnimatedExplosion = !this.ofAnimatedExplosion;
      }

      if (var1 == avh.a.ANIMATED_FLAME) {
         this.ofAnimatedFlame = !this.ofAnimatedFlame;
      }

      if (var1 == avh.a.ANIMATED_SMOKE) {
         this.ofAnimatedSmoke = !this.ofAnimatedSmoke;
      }

      if (var1 == avh.a.VOID_PARTICLES) {
         this.ofVoidParticles = !this.ofVoidParticles;
      }

      if (var1 == avh.a.WATER_PARTICLES) {
         this.ofWaterParticles = !this.ofWaterParticles;
      }

      if (var1 == avh.a.PORTAL_PARTICLES) {
         this.ofPortalParticles = !this.ofPortalParticles;
      }

      if (var1 == avh.a.POTION_PARTICLES) {
         this.ofPotionParticles = !this.ofPotionParticles;
      }

      if (var1 == avh.a.FIREWORK_PARTICLES) {
         this.ofFireworkParticles = !this.ofFireworkParticles;
      }

      if (var1 == avh.a.DRIPPING_WATER_LAVA) {
         this.ofDrippingWaterLava = !this.ofDrippingWaterLava;
      }

      if (var1 == avh.a.ANIMATED_TERRAIN) {
         this.ofAnimatedTerrain = !this.ofAnimatedTerrain;
      }

      if (var1 == avh.a.ANIMATED_TEXTURES) {
         this.ofAnimatedTextures = !this.ofAnimatedTextures;
      }

      if (var1 == avh.a.RAIN_SPLASH) {
         this.ofRainSplash = !this.ofRainSplash;
      }

      if (var1 == avh.a.LAGOMETER) {
         this.ofLagometer = !this.ofLagometer;
      }

      if (var1 == avh.a.SHOW_FPS) {
         this.ofShowFps = !this.ofShowFps;
      }

      if (var1 == avh.a.AUTOSAVE_TICKS) {
         short var3 = 900;
         this.ofAutoSaveTicks = Math.max(this.ofAutoSaveTicks / var3 * var3, var3);
         this.ofAutoSaveTicks *= 2;
         if (this.ofAutoSaveTicks > 32 * var3) {
            this.ofAutoSaveTicks = var3;
         }
      }

      if (var1 == avh.a.BETTER_GRASS) {
         this.ofBetterGrass++;
         if (this.ofBetterGrass > 3) {
            this.ofBetterGrass = 1;
         }

         this.ay.g.a();
      }

      if (var1 == avh.a.CONNECTED_TEXTURES) {
         this.ofConnectedTextures++;
         if (this.ofConnectedTextures > 3) {
            this.ofConnectedTextures = 1;
         }

         if (this.ofConnectedTextures == 2) {
            this.ay.g.a();
         } else {
            this.ay.e();
         }
      }

      if (var1 == avh.a.WEATHER) {
         this.ofWeather = !this.ofWeather;
         db.getInstance().fK().k("ofWeather", this.ofWeather);
      }

      if (var1 == avh.a.SKY) {
         this.ofSky = !this.ofSky;
         db.getInstance().fK().k("ofSky", this.ofSky);
      }

      if (var1 == avh.a.STARS) {
         this.ofStars = !this.ofStars;
      }

      if (var1 == avh.a.SUN_MOON) {
         this.ofSunMoon = !this.ofSunMoon;
      }

      if (var1 == avh.a.VIGNETTE) {
         this.ofVignette++;
         if (this.ofVignette > 2) {
            this.ofVignette = 0;
         }
      }

      if (var1 == avh.a.CHUNK_UPDATES) {
         this.ofChunkUpdates++;
         if (this.ofChunkUpdates > 5) {
            this.ofChunkUpdates = 1;
         }
      }

      if (var1 == avh.a.CHUNK_UPDATES_DYNAMIC) {
         this.ofChunkUpdatesDynamic = !this.ofChunkUpdatesDynamic;
      }

      if (var1 == avh.a.TIME) {
         this.ofTime++;
         if (this.ofTime > 2) {
            this.ofTime = 0;
         }
      }

      if (var1 == avh.a.CLEAR_WATER) {
         this.ofClearWater = !this.ofClearWater;
         this.updateWaterOpacity();
      }

      if (var1 == avh.a.PROFILER) {
         this.ofProfiler = !this.ofProfiler;
      }

      if (var1 == avh.a.BETTER_SNOW) {
         this.ofBetterSnow = !this.ofBetterSnow;
         this.ay.g.a();
      }

      if (var1 == avh.a.SWAMP_COLORS) {
         this.ofSwampColors = !this.ofSwampColors;
         CustomColors.updateUseDefaultGrassFoliageColors();
         this.ay.g.a();
      }

      if (var1 == avh.a.RANDOM_ENTITIES) {
         this.ofRandomEntities = !this.ofRandomEntities;
         RandomEntities.update();
      }

      if (var1 == avh.a.SMOOTH_BIOMES) {
         this.ofSmoothBiomes = !this.ofSmoothBiomes;
         CustomColors.updateUseDefaultGrassFoliageColors();
         this.ay.g.a();
      }

      if (var1 == avh.a.CUSTOM_FONTS) {
         this.ofCustomFonts = !this.ofCustomFonts;
         this.ay.k.a(Config.getResourceManager());
         this.ay.l.a(Config.getResourceManager());
      }

      if (var1 == avh.a.CUSTOM_COLORS) {
         this.ofCustomColors = !this.ofCustomColors;
         CustomColors.update();
         this.ay.g.a();
      }

      if (var1 == avh.a.CUSTOM_ITEMS) {
         this.ofCustomItems = !this.ofCustomItems;
         this.ay.e();
      }

      if (var1 == avh.a.CUSTOM_SKY) {
         this.ofCustomSky = !this.ofCustomSky;
         CustomSky.update();
      }

      if (var1 == avh.a.SHOW_CAPES) {
         this.ofShowCapes = !this.ofShowCapes;
      }

      if (var1 == avh.a.NATURAL_TEXTURES) {
         this.ofNaturalTextures = !this.ofNaturalTextures;
         NaturalTextures.update();
         this.ay.g.a();
      }

      if (var1 == avh.a.EMISSIVE_TEXTURES) {
         this.ofEmissiveTextures = !this.ofEmissiveTextures;
         this.ay.e();
      }

      if (var1 == avh.a.FAST_MATH) {
         this.ofFastMath = !this.ofFastMath;
         ns.fastMath = this.ofFastMath;
      }

      if (var1 == avh.a.FAST_RENDER) {
         if (!this.ofFastRender && Config.isShaders()) {
            Config.showGuiMessage(Lang.get("of.message.fr.shaders1"), Lang.get("of.message.fr.shaders2"));
            return;
         }

         this.ofFastRender = !this.ofFastRender;
         if (this.ofFastRender) {
            this.ay.o.b();
         }

         Config.updateFramebufferSize();
      }

      if (var1 == avh.a.TRANSLUCENT_BLOCKS) {
         if (this.ofTranslucentBlocks == 0) {
            this.ofTranslucentBlocks = 1;
         } else if (this.ofTranslucentBlocks == 1) {
            this.ofTranslucentBlocks = 2;
         } else if (this.ofTranslucentBlocks == 2) {
            this.ofTranslucentBlocks = 0;
         } else {
            this.ofTranslucentBlocks = 0;
         }

         this.ay.g.a();
      }

      if (var1 == avh.a.LAZY_CHUNK_LOADING) {
         this.ofLazyChunkLoading = !this.ofLazyChunkLoading;
      }

      if (var1 == avh.a.RENDER_REGIONS) {
         this.ofRenderRegions = !this.ofRenderRegions;
         this.ay.g.a();
      }

      if (var1 == avh.a.SMART_ANIMATIONS) {
         this.ofSmartAnimations = !this.ofSmartAnimations;
         this.ay.g.a();
      }

      if (var1 == avh.a.DYNAMIC_FOV) {
         this.ofDynamicFov = !this.ofDynamicFov;
      }

      if (var1 == avh.a.ALTERNATE_BLOCKS) {
         this.ofAlternateBlocks = !this.ofAlternateBlocks;
         this.ay.e();
      }

      if (var1 == avh.a.DYNAMIC_LIGHTS) {
         this.ofDynamicLights = nextValue(this.ofDynamicLights, OF_DYNAMIC_LIGHTS);
         DynamicLights.removeLights(this.ay.g);
      }

      if (var1 == avh.a.SCREENSHOT_SIZE) {
         this.ofScreenshotSize++;
         if (this.ofScreenshotSize > 4) {
            this.ofScreenshotSize = 1;
         }

         if (!bqs.i()) {
            this.ofScreenshotSize = 1;
         }
      }

      if (var1 == avh.a.CUSTOM_ENTITY_MODELS) {
         this.ofCustomEntityModels = !this.ofCustomEntityModels;
         this.ay.e();
      }

      if (var1 == avh.a.CUSTOM_GUIS) {
         this.ofCustomGuis = !this.ofCustomGuis;
         CustomGuis.update();
      }

      if (var1 == avh.a.SHOW_GL_ERRORS) {
         this.ofShowGlErrors = !this.ofShowGlErrors;
      }

      if (var1 == avh.a.HELD_ITEM_TOOLTIPS) {
         this.D = !this.D;
      }

      if (var1 == avh.a.ADVANCED_TOOLTIPS) {
         this.y = !this.y;
      }
   }

   private String getKeyBindingOF(avh.a var1) {
      String var2 = bnq.a(var1.d(), new Object[0]) + ": ";
      if (var2 == null) {
         var2 = var1.d();
      }

      if (var1 == avh.a.f) {
         int var11 = (int)this.a(var1);
         String var4 = bnq.a("options.renderDistance.tiny", new Object[0]);
         byte var5 = 2;
         if (var11 >= 4) {
            var4 = bnq.a("options.renderDistance.short", new Object[0]);
            var5 = 4;
         }

         if (var11 >= 8) {
            var4 = bnq.a("options.renderDistance.normal", new Object[0]);
            var5 = 8;
         }

         if (var11 >= 16) {
            var4 = bnq.a("options.renderDistance.far", new Object[0]);
            var5 = 16;
         }

         if (var11 >= 32) {
            var4 = Lang.get("of.options.renderDistance.extreme");
            var5 = 32;
         }

         if (var11 >= 48) {
            var4 = Lang.get("of.options.renderDistance.insane");
            var5 = 48;
         }

         if (var11 >= 64) {
            var4 = Lang.get("of.options.renderDistance.ludicrous");
            var5 = 64;
         }

         int var6 = this.c - var5;
         String var7 = var4;
         if (var6 > 0) {
            var7 = var4 + "+";
         }

         return var2 + var11 + " " + var7 + "";
      } else if (var1 == avh.a.FOG_FANCY) {
         switch (this.ofFogType) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            case 3:
               return var2 + Lang.getOff();
            default:
               return var2 + Lang.getOff();
         }
      } else if (var1 == avh.a.FOG_START) {
         return var2 + this.ofFogStart;
      } else if (var1 == avh.a.MIPMAP_TYPE) {
         switch (this.ofMipmapType) {
            case 0:
               return var2 + Lang.get("of.options.mipmap.nearest");
            case 1:
               return var2 + Lang.get("of.options.mipmap.linear");
            case 2:
               return var2 + Lang.get("of.options.mipmap.bilinear");
            case 3:
               return var2 + Lang.get("of.options.mipmap.trilinear");
            default:
               return var2 + "of.options.mipmap.nearest";
         }
      } else if (var1 == avh.a.SMOOTH_FPS) {
         return this.ofSmoothFps ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.SMOOTH_WORLD) {
         return this.ofSmoothWorld ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.CLOUDS) {
         switch (this.ofClouds) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            case 3:
               return var2 + Lang.getOff();
            default:
               return var2 + Lang.getDefault();
         }
      } else if (var1 == avh.a.TREES) {
         switch (this.ofTrees) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            case 3:
            default:
               return var2 + Lang.getDefault();
            case 4:
               return var2 + Lang.get("of.general.smart");
         }
      } else if (var1 == avh.a.DROPPED_ITEMS) {
         switch (this.ofDroppedItems) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            default:
               return var2 + Lang.getDefault();
         }
      } else if (var1 == avh.a.RAIN) {
         switch (this.ofRain) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            case 3:
               return var2 + Lang.getOff();
            default:
               return var2 + Lang.getDefault();
         }
      } else if (var1 == avh.a.ANIMATED_WATER) {
         switch (this.ofAnimatedWater) {
            case 1:
               return var2 + Lang.get("of.options.animation.dynamic");
            case 2:
               return var2 + Lang.getOff();
            default:
               return var2 + Lang.getOn();
         }
      } else if (var1 == avh.a.ANIMATED_LAVA) {
         switch (this.ofAnimatedLava) {
            case 1:
               return var2 + Lang.get("of.options.animation.dynamic");
            case 2:
               return var2 + Lang.getOff();
            default:
               return var2 + Lang.getOn();
         }
      } else if (var1 == avh.a.ANIMATED_FIRE) {
         return this.ofAnimatedFire ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.ANIMATED_PORTAL) {
         return this.ofAnimatedPortal ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.ANIMATED_REDSTONE) {
         return this.ofAnimatedRedstone ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.ANIMATED_EXPLOSION) {
         return this.ofAnimatedExplosion ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.ANIMATED_FLAME) {
         return this.ofAnimatedFlame ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.ANIMATED_SMOKE) {
         return this.ofAnimatedSmoke ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.VOID_PARTICLES) {
         return this.ofVoidParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.WATER_PARTICLES) {
         return this.ofWaterParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.PORTAL_PARTICLES) {
         return this.ofPortalParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.POTION_PARTICLES) {
         return this.ofPotionParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.FIREWORK_PARTICLES) {
         return this.ofFireworkParticles ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.DRIPPING_WATER_LAVA) {
         return this.ofDrippingWaterLava ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.ANIMATED_TERRAIN) {
         return this.ofAnimatedTerrain ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.ANIMATED_TEXTURES) {
         return this.ofAnimatedTextures ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.RAIN_SPLASH) {
         return this.ofRainSplash ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.LAGOMETER) {
         return this.ofLagometer ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.SHOW_FPS) {
         return this.ofShowFps ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.AUTOSAVE_TICKS) {
         short var10 = 900;
         if (this.ofAutoSaveTicks <= var10) {
            return var2 + Lang.get("of.options.save.45s");
         } else if (this.ofAutoSaveTicks <= 2 * var10) {
            return var2 + Lang.get("of.options.save.90s");
         } else if (this.ofAutoSaveTicks <= 4 * var10) {
            return var2 + Lang.get("of.options.save.3min");
         } else if (this.ofAutoSaveTicks <= 8 * var10) {
            return var2 + Lang.get("of.options.save.6min");
         } else {
            return this.ofAutoSaveTicks <= 16 * var10 ? var2 + Lang.get("of.options.save.12min") : var2 + Lang.get("of.options.save.24min");
         }
      } else if (var1 == avh.a.BETTER_GRASS) {
         switch (this.ofBetterGrass) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            default:
               return var2 + Lang.getOff();
         }
      } else if (var1 == avh.a.CONNECTED_TEXTURES) {
         switch (this.ofConnectedTextures) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            default:
               return var2 + Lang.getOff();
         }
      } else if (var1 == avh.a.WEATHER) {
         return this.ofWeather ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.SKY) {
         return this.ofSky ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.STARS) {
         return this.ofStars ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.SUN_MOON) {
         return this.ofSunMoon ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.VIGNETTE) {
         switch (this.ofVignette) {
            case 1:
               return var2 + Lang.getFast();
            case 2:
               return var2 + Lang.getFancy();
            default:
               return var2 + Lang.getDefault();
         }
      } else if (var1 == avh.a.CHUNK_UPDATES) {
         return var2 + this.ofChunkUpdates;
      } else if (var1 == avh.a.CHUNK_UPDATES_DYNAMIC) {
         return this.ofChunkUpdatesDynamic ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.TIME) {
         if (this.ofTime == 1) {
            return var2 + Lang.get("of.options.time.dayOnly");
         } else {
            return this.ofTime == 2 ? var2 + Lang.get("of.options.time.nightOnly") : var2 + Lang.getDefault();
         }
      } else if (var1 == avh.a.CLEAR_WATER) {
         return LC.b("Clear Water: Betterframes", new Object[0]);
      } else if (var1 == avh.a.AA_LEVEL) {
         String var9 = "";
         if (this.ofAaLevel != Config.getAntialiasingLevel()) {
            var9 = " (" + Lang.get("of.general.restart") + ")";
         }

         return this.ofAaLevel == 0 ? var2 + Lang.getOff() + var9 : var2 + this.ofAaLevel + var9;
      } else if (var1 == avh.a.AF_LEVEL) {
         return this.ofAfLevel == 1 ? var2 + Lang.getOff() : var2 + this.ofAfLevel;
      } else if (var1 == avh.a.PROFILER) {
         return this.ofProfiler ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.BETTER_SNOW) {
         return this.ofBetterSnow ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.SWAMP_COLORS) {
         return this.ofSwampColors ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.RANDOM_ENTITIES) {
         return this.ofRandomEntities ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.SMOOTH_BIOMES) {
         return this.ofSmoothBiomes ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.CUSTOM_FONTS) {
         return this.ofCustomFonts ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.CUSTOM_COLORS) {
         return this.ofCustomColors ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.CUSTOM_SKY) {
         return this.ofCustomSky ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.SHOW_CAPES) {
         return this.ofShowCapes ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.CUSTOM_ITEMS) {
         return this.ofCustomItems ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.NATURAL_TEXTURES) {
         return this.ofNaturalTextures ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.EMISSIVE_TEXTURES) {
         return this.ofEmissiveTextures ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.FAST_MATH) {
         return this.ofFastMath ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.FAST_RENDER) {
         return this.ofFastRender ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.TRANSLUCENT_BLOCKS) {
         if (this.ofTranslucentBlocks == 1) {
            return var2 + Lang.getFast();
         } else {
            return this.ofTranslucentBlocks == 2 ? var2 + Lang.getFancy() : var2 + Lang.getDefault();
         }
      } else if (var1 == avh.a.LAZY_CHUNK_LOADING) {
         return this.ofLazyChunkLoading ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.RENDER_REGIONS) {
         return this.ofRenderRegions ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.SMART_ANIMATIONS) {
         return this.ofSmartAnimations ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.DYNAMIC_FOV) {
         return this.ofDynamicFov ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.ALTERNATE_BLOCKS) {
         return this.ofAlternateBlocks ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.DYNAMIC_LIGHTS) {
         int var8 = indexOf(this.ofDynamicLights, OF_DYNAMIC_LIGHTS);
         return var2 + a(KEYS_DYNAMIC_LIGHTS, var8);
      } else if (var1 == avh.a.SCREENSHOT_SIZE) {
         return this.ofScreenshotSize <= 1 ? var2 + Lang.getDefault() : var2 + this.ofScreenshotSize + "x";
      } else if (var1 == avh.a.CUSTOM_ENTITY_MODELS) {
         return this.ofCustomEntityModels ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.CUSTOM_GUIS) {
         return this.ofCustomGuis ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.SHOW_GL_ERRORS) {
         return this.ofShowGlErrors ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.FULLSCREEN_MODE) {
         return this.ofFullscreenMode.equals("Default") ? var2 + Lang.getDefault() : var2 + this.ofFullscreenMode;
      } else if (var1 == avh.a.HELD_ITEM_TOOLTIPS) {
         return this.D ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.ADVANCED_TOOLTIPS) {
         return this.y ? var2 + Lang.getOn() : var2 + Lang.getOff();
      } else if (var1 == avh.a.i) {
         float var3 = this.a(var1);
         if (var3 == 0.0F) {
            return var2 + Lang.get("of.options.framerateLimit.vsync");
         } else {
            return var3 == var1.Y ? var2 + bnq.a("options.framerateLimit.max", new Object[0]) : var2 + (int)var3 + " fps";
         }
      } else {
         return null;
      }
   }

   public void loadOfOptions() {
      try {
         File var1 = this.optionsFileOF;
         if (!var1.exists()) {
            var1 = this.bc;
         }

         if (!var1.exists()) {
            return;
         }

         BufferedReader var2 = new BufferedReader(new InputStreamReader(new FileInputStream(var1), "UTF-8"));
         String var3 = "";

         while ((var3 = var2.readLine()) != null) {
            try {
               String[] var4 = var3.split(":");
               if (var4[0].equals("ofRenderDistanceChunks") && var4.length >= 2) {
                  this.c = Integer.valueOf(var4[1]);
                  this.c = Config.limit(this.c, 2, 1024);
               }

               if (var4[0].equals("ofFogType") && var4.length >= 2) {
                  this.ofFogType = Integer.valueOf(var4[1]);
                  this.ofFogType = Config.limit(this.ofFogType, 1, 3);
               }

               if (var4[0].equals("ofFogStart") && var4.length >= 2) {
                  this.ofFogStart = Float.valueOf(var4[1]);
                  if (this.ofFogStart < 0.2F) {
                     this.ofFogStart = 0.2F;
                  }

                  if (this.ofFogStart > 0.81F) {
                     this.ofFogStart = 0.8F;
                  }
               }

               if (var4[0].equals("ofMipmapType") && var4.length >= 2) {
                  this.ofMipmapType = Integer.valueOf(var4[1]);
                  this.ofMipmapType = Config.limit(this.ofMipmapType, 0, 3);
               }

               if (var4[0].equals("ofOcclusionFancy") && var4.length >= 2) {
                  this.ofOcclusionFancy = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofSmoothFps") && var4.length >= 2) {
                  this.ofSmoothFps = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofSmoothWorld") && var4.length >= 2) {
                  this.ofSmoothWorld = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofAoLevel") && var4.length >= 2) {
                  this.ofAoLevel = Float.valueOf(var4[1]);
                  this.ofAoLevel = Config.limit(this.ofAoLevel, 0.0F, 1.0F);
               }

               if (var4[0].equals("ofClouds") && var4.length >= 2) {
                  this.ofClouds = Integer.valueOf(var4[1]);
                  this.ofClouds = Config.limit(this.ofClouds, 0, 3);
                  this.updateRenderClouds();
               }

               if (var4[0].equals("ofCloudsHeight") && var4.length >= 2) {
                  this.ofCloudsHeight = Float.valueOf(var4[1]);
                  this.ofCloudsHeight = Config.limit(this.ofCloudsHeight, 0.0F, 1.0F);
               }

               if (var4[0].equals("ofTrees") && var4.length >= 2) {
                  this.ofTrees = Integer.valueOf(var4[1]);
                  this.ofTrees = limit(this.ofTrees, OF_TREES_VALUES);
               }

               if (var4[0].equals("ofDroppedItems") && var4.length >= 2) {
                  this.ofDroppedItems = Integer.valueOf(var4[1]);
                  this.ofDroppedItems = Config.limit(this.ofDroppedItems, 0, 2);
               }

               if (var4[0].equals("ofRain") && var4.length >= 2) {
                  this.ofRain = Integer.valueOf(var4[1]);
                  this.ofRain = Config.limit(this.ofRain, 0, 3);
               }

               if (var4[0].equals("ofAnimatedWater") && var4.length >= 2) {
                  this.ofAnimatedWater = Integer.valueOf(var4[1]);
                  this.ofAnimatedWater = Config.limit(this.ofAnimatedWater, 0, 2);
               }

               if (var4[0].equals("ofAnimatedLava") && var4.length >= 2) {
                  this.ofAnimatedLava = Integer.valueOf(var4[1]);
                  this.ofAnimatedLava = Config.limit(this.ofAnimatedLava, 0, 2);
               }

               if (var4[0].equals("ofAnimatedFire") && var4.length >= 2) {
                  this.ofAnimatedFire = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofAnimatedPortal") && var4.length >= 2) {
                  this.ofAnimatedPortal = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofAnimatedRedstone") && var4.length >= 2) {
                  this.ofAnimatedRedstone = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofAnimatedExplosion") && var4.length >= 2) {
                  this.ofAnimatedExplosion = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofAnimatedFlame") && var4.length >= 2) {
                  this.ofAnimatedFlame = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofAnimatedSmoke") && var4.length >= 2) {
                  this.ofAnimatedSmoke = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofVoidParticles") && var4.length >= 2) {
                  this.ofVoidParticles = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofWaterParticles") && var4.length >= 2) {
                  this.ofWaterParticles = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofPortalParticles") && var4.length >= 2) {
                  this.ofPortalParticles = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofPotionParticles") && var4.length >= 2) {
                  this.ofPotionParticles = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofFireworkParticles") && var4.length >= 2) {
                  this.ofFireworkParticles = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofDrippingWaterLava") && var4.length >= 2) {
                  this.ofDrippingWaterLava = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofAnimatedTerrain") && var4.length >= 2) {
                  this.ofAnimatedTerrain = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofAnimatedTextures") && var4.length >= 2) {
                  this.ofAnimatedTextures = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofRainSplash") && var4.length >= 2) {
                  this.ofRainSplash = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofLagometer") && var4.length >= 2) {
                  this.ofLagometer = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofShowFps") && var4.length >= 2) {
                  this.ofShowFps = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofAutoSaveTicks") && var4.length >= 2) {
                  this.ofAutoSaveTicks = Integer.valueOf(var4[1]);
                  this.ofAutoSaveTicks = Config.limit(this.ofAutoSaveTicks, 40, 40000);
               }

               if (var4[0].equals("ofBetterGrass") && var4.length >= 2) {
                  this.ofBetterGrass = Integer.valueOf(var4[1]);
                  this.ofBetterGrass = Config.limit(this.ofBetterGrass, 1, 3);
               }

               if (var4[0].equals("ofConnectedTextures") && var4.length >= 2) {
                  this.ofConnectedTextures = Integer.valueOf(var4[1]);
                  this.ofConnectedTextures = Config.limit(this.ofConnectedTextures, 1, 3);
               }

               if (var4[0].equals("ofWeather") && var4.length >= 2) {
                  this.ofWeather = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofSky") && var4.length >= 2) {
                  this.ofSky = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofStars") && var4.length >= 2) {
                  this.ofStars = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofSunMoon") && var4.length >= 2) {
                  this.ofSunMoon = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofVignette") && var4.length >= 2) {
                  this.ofVignette = Integer.valueOf(var4[1]);
                  this.ofVignette = Config.limit(this.ofVignette, 0, 2);
               }

               if (var4[0].equals("ofChunkUpdates") && var4.length >= 2) {
                  this.ofChunkUpdates = Integer.valueOf(var4[1]);
                  this.ofChunkUpdates = Config.limit(this.ofChunkUpdates, 1, 5);
               }

               if (var4[0].equals("ofChunkUpdatesDynamic") && var4.length >= 2) {
                  this.ofChunkUpdatesDynamic = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofTime") && var4.length >= 2) {
                  this.ofTime = Integer.valueOf(var4[1]);
                  this.ofTime = Config.limit(this.ofTime, 0, 2);
               }

               if (var4[0].equals("ofClearWater") && var4.length >= 2) {
                  this.ofClearWater = Boolean.valueOf(var4[1]);
                  this.updateWaterOpacity();
               }

               if (var4[0].equals("ofAaLevel") && var4.length >= 2) {
                  this.ofAaLevel = Integer.valueOf(var4[1]);
                  this.ofAaLevel = Config.limit(this.ofAaLevel, 0, 16);
               }

               if (var4[0].equals("ofAfLevel") && var4.length >= 2) {
                  this.ofAfLevel = Integer.valueOf(var4[1]);
                  this.ofAfLevel = Config.limit(this.ofAfLevel, 1, 16);
               }

               if (var4[0].equals("ofProfiler") && var4.length >= 2) {
                  this.ofProfiler = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofBetterSnow") && var4.length >= 2) {
                  this.ofBetterSnow = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofSwampColors") && var4.length >= 2) {
                  this.ofSwampColors = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofRandomEntities") && var4.length >= 2) {
                  this.ofRandomEntities = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofSmoothBiomes") && var4.length >= 2) {
                  this.ofSmoothBiomes = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofCustomFonts") && var4.length >= 2) {
                  this.ofCustomFonts = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofCustomColors") && var4.length >= 2) {
                  this.ofCustomColors = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofCustomItems") && var4.length >= 2) {
                  this.ofCustomItems = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofCustomSky") && var4.length >= 2) {
                  this.ofCustomSky = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofShowCapes") && var4.length >= 2) {
                  this.ofShowCapes = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofNaturalTextures") && var4.length >= 2) {
                  this.ofNaturalTextures = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofEmissiveTextures") && var4.length >= 2) {
                  this.ofEmissiveTextures = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofLazyChunkLoading") && var4.length >= 2) {
                  this.ofLazyChunkLoading = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofRenderRegions") && var4.length >= 2) {
                  this.ofRenderRegions = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofSmartAnimations") && var4.length >= 2) {
                  this.ofSmartAnimations = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofDynamicFov") && var4.length >= 2) {
                  this.ofDynamicFov = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofAlternateBlocks") && var4.length >= 2) {
                  this.ofAlternateBlocks = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofDynamicLights") && var4.length >= 2) {
                  this.ofDynamicLights = Integer.valueOf(var4[1]);
                  this.ofDynamicLights = limit(this.ofDynamicLights, OF_DYNAMIC_LIGHTS);
               }

               if (var4[0].equals("ofScreenshotSize") && var4.length >= 2) {
                  this.ofScreenshotSize = Integer.valueOf(var4[1]);
                  this.ofScreenshotSize = Config.limit(this.ofScreenshotSize, 1, 4);
               }

               if (var4[0].equals("ofCustomEntityModels") && var4.length >= 2) {
                  this.ofCustomEntityModels = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofCustomGuis") && var4.length >= 2) {
                  this.ofCustomGuis = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofShowGlErrors") && var4.length >= 2) {
                  this.ofShowGlErrors = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofFullscreenMode") && var4.length >= 2) {
                  this.ofFullscreenMode = var4[1];
               }

               if (var4[0].equals("ofFastMath") && var4.length >= 2) {
                  this.ofFastMath = Boolean.valueOf(var4[1]);
                  ns.fastMath = this.ofFastMath;
               }

               if (var4[0].equals("ofFastRender") && var4.length >= 2) {
                  this.ofFastRender = Boolean.valueOf(var4[1]);
               }

               if (var4[0].equals("ofTranslucentBlocks") && var4.length >= 2) {
                  this.ofTranslucentBlocks = Integer.valueOf(var4[1]);
                  this.ofTranslucentBlocks = Config.limit(this.ofTranslucentBlocks, 0, 2);
               }

               if (var4[0].equals("key_" + this.ofKeyBindZoom.g())) {
                  this.ofKeyBindZoom.b(Integer.parseInt(var4[1]));
               }
            } catch (Exception var5) {
               Config.dbg("Skipping bad option: " + var3);
               var5.printStackTrace();
            }
         }

         KeyUtils.fixKeyConflicts(this.ax, new avb[]{this.ofKeyBindZoom});
         avb.b();
         var2.close();
      } catch (Exception var6) {
         Config.warn("Failed to load options");
         var6.printStackTrace();
      }
   }

   public void saveOfOptions() {
      try {
         PrintWriter var1 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(this.optionsFileOF), "UTF-8"));
         var1.println("ofFogType:" + this.ofFogType);
         var1.println("ofFogStart:" + this.ofFogStart);
         var1.println("ofMipmapType:" + this.ofMipmapType);
         var1.println("ofOcclusionFancy:" + this.ofOcclusionFancy);
         var1.println("ofSmoothFps:" + this.ofSmoothFps);
         var1.println("ofSmoothWorld:" + this.ofSmoothWorld);
         var1.println("ofAoLevel:" + this.ofAoLevel);
         var1.println("ofClouds:" + this.ofClouds);
         var1.println("ofCloudsHeight:" + this.ofCloudsHeight);
         var1.println("ofTrees:" + this.ofTrees);
         var1.println("ofDroppedItems:" + this.ofDroppedItems);
         var1.println("ofRain:" + this.ofRain);
         var1.println("ofAnimatedWater:" + this.ofAnimatedWater);
         var1.println("ofAnimatedLava:" + this.ofAnimatedLava);
         var1.println("ofAnimatedFire:" + this.ofAnimatedFire);
         var1.println("ofAnimatedPortal:" + this.ofAnimatedPortal);
         var1.println("ofAnimatedRedstone:" + this.ofAnimatedRedstone);
         var1.println("ofAnimatedExplosion:" + this.ofAnimatedExplosion);
         var1.println("ofAnimatedFlame:" + this.ofAnimatedFlame);
         var1.println("ofAnimatedSmoke:" + this.ofAnimatedSmoke);
         var1.println("ofVoidParticles:" + this.ofVoidParticles);
         var1.println("ofWaterParticles:" + this.ofWaterParticles);
         var1.println("ofPortalParticles:" + this.ofPortalParticles);
         var1.println("ofPotionParticles:" + this.ofPotionParticles);
         var1.println("ofFireworkParticles:" + this.ofFireworkParticles);
         var1.println("ofDrippingWaterLava:" + this.ofDrippingWaterLava);
         var1.println("ofAnimatedTerrain:" + this.ofAnimatedTerrain);
         var1.println("ofAnimatedTextures:" + this.ofAnimatedTextures);
         var1.println("ofRainSplash:" + this.ofRainSplash);
         var1.println("ofLagometer:" + this.ofLagometer);
         var1.println("ofShowFps:" + this.ofShowFps);
         var1.println("ofAutoSaveTicks:" + this.ofAutoSaveTicks);
         var1.println("ofBetterGrass:" + this.ofBetterGrass);
         var1.println("ofConnectedTextures:" + this.ofConnectedTextures);
         var1.println("ofWeather:" + this.ofWeather);
         var1.println("ofSky:" + this.ofSky);
         var1.println("ofStars:" + this.ofStars);
         var1.println("ofSunMoon:" + this.ofSunMoon);
         var1.println("ofVignette:" + this.ofVignette);
         var1.println("ofChunkUpdates:" + this.ofChunkUpdates);
         var1.println("ofChunkUpdatesDynamic:" + this.ofChunkUpdatesDynamic);
         var1.println("ofTime:" + this.ofTime);
         var1.println("ofClearWater:" + this.ofClearWater);
         var1.println("ofAaLevel:" + this.ofAaLevel);
         var1.println("ofAfLevel:" + this.ofAfLevel);
         var1.println("ofProfiler:" + this.ofProfiler);
         var1.println("ofBetterSnow:" + this.ofBetterSnow);
         var1.println("ofSwampColors:" + this.ofSwampColors);
         var1.println("ofRandomEntities:" + this.ofRandomEntities);
         var1.println("ofSmoothBiomes:" + this.ofSmoothBiomes);
         var1.println("ofCustomFonts:" + this.ofCustomFonts);
         var1.println("ofCustomColors:" + this.ofCustomColors);
         var1.println("ofCustomItems:" + this.ofCustomItems);
         var1.println("ofCustomSky:" + this.ofCustomSky);
         var1.println("ofShowCapes:" + this.ofShowCapes);
         var1.println("ofNaturalTextures:" + this.ofNaturalTextures);
         var1.println("ofEmissiveTextures:" + this.ofEmissiveTextures);
         var1.println("ofLazyChunkLoading:" + this.ofLazyChunkLoading);
         var1.println("ofRenderRegions:" + this.ofRenderRegions);
         var1.println("ofSmartAnimations:" + this.ofSmartAnimations);
         var1.println("ofDynamicFov:" + this.ofDynamicFov);
         var1.println("ofAlternateBlocks:" + this.ofAlternateBlocks);
         var1.println("ofDynamicLights:" + this.ofDynamicLights);
         var1.println("ofScreenshotSize:" + this.ofScreenshotSize);
         var1.println("ofCustomEntityModels:" + this.ofCustomEntityModels);
         var1.println("ofCustomGuis:" + this.ofCustomGuis);
         var1.println("ofShowGlErrors:" + this.ofShowGlErrors);
         var1.println("ofFullscreenMode:" + this.ofFullscreenMode);
         var1.println("ofFastMath:" + this.ofFastMath);
         var1.println("ofFastRender:" + this.ofFastRender);
         var1.println("ofTranslucentBlocks:" + this.ofTranslucentBlocks);
         var1.println("key_" + this.ofKeyBindZoom.g() + ":" + this.ofKeyBindZoom.i());
         var1.close();
      } catch (Exception var2) {
         Config.warn("Failed to save options");
         var2.printStackTrace();
      }
   }

   private void updateRenderClouds() {
      switch (this.ofClouds) {
         case 1:
            this.h = 1;
            break;
         case 2:
            this.h = 2;
            break;
         case 3:
            this.h = 0;
            break;
         default:
            if (this.i) {
               this.h = 2;
            } else {
               this.h = 1;
            }
      }
   }

   public void resetSettings() {
      this.c = 8;
      this.d = true;
      this.e = false;
      this.g = (int)avh.a.i.f();
      this.t = false;
      this.updateVSync();
      this.J = 4;
      this.i = true;
      this.j = 2;
      this.h = 2;
      this.aI = 70.0F;
      this.aJ = 0.0F;
      this.aL = 0;
      this.aM = 0;
      this.D = true;
      this.u = false;
      this.aO = false;
      this.ofFogType = 1;
      this.ofFogStart = 0.8F;
      this.ofMipmapType = 0;
      this.ofOcclusionFancy = false;
      this.ofSmartAnimations = false;
      this.ofSmoothFps = false;
      Config.updateAvailableProcessors();
      this.ofSmoothWorld = Config.isSingleProcessor();
      this.ofLazyChunkLoading = false;
      this.ofRenderRegions = false;
      this.ofFastMath = false;
      this.ofFastRender = false;
      this.ofTranslucentBlocks = 0;
      this.ofDynamicFov = true;
      this.ofAlternateBlocks = true;
      this.ofDynamicLights = 3;
      this.ofScreenshotSize = 1;
      this.ofCustomEntityModels = true;
      this.ofCustomGuis = true;
      this.ofShowGlErrors = true;
      this.ofAoLevel = 1.0F;
      this.ofAaLevel = 0;
      this.ofAfLevel = 1;
      this.ofClouds = 0;
      this.ofCloudsHeight = 0.0F;
      this.ofTrees = 0;
      this.ofRain = 0;
      this.ofBetterGrass = 3;
      this.ofAutoSaveTicks = 4000;
      this.ofLagometer = false;
      this.ofShowFps = false;
      this.ofProfiler = false;
      this.ofWeather = true;
      db.getInstance().fK().k("ofWeather", this.ofWeather);
      this.ofSky = true;
      db.getInstance().fK().k("ofSky", this.ofSky);
      this.ofStars = true;
      this.ofSunMoon = true;
      this.ofVignette = 0;
      this.ofChunkUpdates = 1;
      this.ofChunkUpdatesDynamic = false;
      this.ofTime = 0;
      this.ofClearWater = false;
      this.ofBetterSnow = false;
      this.ofFullscreenMode = "Default";
      this.ofSwampColors = true;
      this.ofRandomEntities = true;
      this.ofSmoothBiomes = true;
      this.ofCustomFonts = true;
      this.ofCustomColors = true;
      this.ofCustomItems = true;
      this.ofCustomSky = true;
      this.ofShowCapes = true;
      this.ofConnectedTextures = 2;
      this.ofNaturalTextures = false;
      this.ofEmissiveTextures = true;
      this.ofAnimatedWater = 0;
      this.ofAnimatedLava = 0;
      this.ofAnimatedFire = true;
      this.ofAnimatedPortal = true;
      this.ofAnimatedRedstone = true;
      this.ofAnimatedExplosion = true;
      this.ofAnimatedFlame = true;
      this.ofAnimatedSmoke = true;
      this.ofVoidParticles = true;
      this.ofWaterParticles = true;
      this.ofRainSplash = true;
      this.ofPortalParticles = true;
      this.ofPotionParticles = true;
      this.ofFireworkParticles = true;
      this.ofDrippingWaterLava = true;
      this.ofAnimatedTerrain = true;
      this.ofAnimatedTextures = true;
      Shaders.setShaderPack("OFF");
      Shaders.configAntialiasingLevel = 0;
      Shaders.uninit();
      Shaders.storeConfig();
      this.updateWaterOpacity();
      this.ay.e();
      this.b();
   }

   public void updateVSync() {
      if (SystemUtils.IS_OS_WINDOWS && Display.isCreated()) {
         GL11.glGetError();
      }

      Display.setVSyncEnabled(this.t);
   }

   private void updateWaterOpacity() {
      if (Config.isIntegratedServerRunning()) {
         Config.waterOpacityChanged = true;
      }

      ClearWater.updateWaterOpacity(this, this.ay.f);
   }

   public void setAllAnimations(boolean var1) {
      int var2 = var1 ? 0 : 2;
      this.ofAnimatedWater = var2;
      this.ofAnimatedLava = var2;
      this.ofAnimatedFire = var1;
      this.ofAnimatedPortal = var1;
      this.ofAnimatedRedstone = var1;
      this.ofAnimatedExplosion = var1;
      this.ofAnimatedFlame = var1;
      this.ofAnimatedSmoke = var1;
      this.ofVoidParticles = var1;
      this.ofWaterParticles = var1;
      this.ofRainSplash = var1;
      this.ofPortalParticles = var1;
      this.ofPotionParticles = var1;
      this.ofFireworkParticles = var1;
      this.aM = var1 ? 0 : 2;
      this.ofDrippingWaterLava = var1;
      this.ofAnimatedTerrain = var1;
      this.ofAnimatedTextures = var1;
   }

   private static int nextValue(int var0, int[] var1) {
      int var2 = indexOf(var0, var1);
      if (var2 < 0) {
         return var1[0];
      } else {
         if (++var2 >= var1.length) {
            var2 = 0;
         }

         return var1[var2];
      }
   }

   private static int limit(int var0, int[] var1) {
      int var2 = indexOf(var0, var1);
      return var2 < 0 ? var1[0] : var0;
   }

   private static int indexOf(int var0, int[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2] == var0) {
            return var2;
         }
      }

      return -1;
   }

   public void updateOF() {
      db.iV = aim.F(new aRv());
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
      i("options.framerateLimit", true, false, 0.0F, 260.0F, 5.0F),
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
      S("options.realmsNotifications", false, true),
      FOG_FANCY("of.options.FOG_FANCY", false, false),
      FOG_START("of.options.FOG_START", false, false),
      MIPMAP_TYPE("of.options.MIPMAP_TYPE", true, false, 0.0F, 3.0F, 1.0F),
      SMOOTH_FPS("of.options.SMOOTH_FPS", false, false),
      CLOUDS("of.options.CLOUDS", false, false),
      CLOUD_HEIGHT("of.options.CLOUD_HEIGHT", true, false),
      TREES("of.options.TREES", false, false),
      RAIN("of.options.RAIN", false, false),
      ANIMATED_WATER("of.options.ANIMATED_WATER", false, false),
      ANIMATED_LAVA("of.options.ANIMATED_LAVA", false, false),
      ANIMATED_FIRE("of.options.ANIMATED_FIRE", false, false),
      ANIMATED_PORTAL("of.options.ANIMATED_PORTAL", false, false),
      AO_LEVEL("of.options.AO_LEVEL", true, false),
      LAGOMETER("of.options.LAGOMETER", false, false),
      SHOW_FPS("of.options.SHOW_FPS", false, false),
      AUTOSAVE_TICKS("of.options.AUTOSAVE_TICKS", false, false),
      BETTER_GRASS("of.options.BETTER_GRASS", false, false),
      ANIMATED_REDSTONE("of.options.ANIMATED_REDSTONE", false, false),
      ANIMATED_EXPLOSION("of.options.ANIMATED_EXPLOSION", false, false),
      ANIMATED_FLAME("of.options.ANIMATED_FLAME", false, false),
      ANIMATED_SMOKE("of.options.ANIMATED_SMOKE", false, false),
      WEATHER("of.options.WEATHER", false, false),
      SKY("of.options.SKY", false, false),
      STARS("of.options.STARS", false, false),
      SUN_MOON("of.options.SUN_MOON", false, false),
      VIGNETTE("of.options.VIGNETTE", false, false),
      CHUNK_UPDATES("of.options.CHUNK_UPDATES", false, false),
      CHUNK_UPDATES_DYNAMIC("of.options.CHUNK_UPDATES_DYNAMIC", false, false),
      TIME("of.options.TIME", false, false),
      CLEAR_WATER("of.options.CLEAR_WATER", false, false),
      SMOOTH_WORLD("of.options.SMOOTH_WORLD", false, false),
      VOID_PARTICLES("of.options.VOID_PARTICLES", false, false),
      WATER_PARTICLES("of.options.WATER_PARTICLES", false, false),
      RAIN_SPLASH("of.options.RAIN_SPLASH", false, false),
      PORTAL_PARTICLES("of.options.PORTAL_PARTICLES", false, false),
      POTION_PARTICLES("of.options.POTION_PARTICLES", false, false),
      FIREWORK_PARTICLES("of.options.FIREWORK_PARTICLES", false, false),
      PROFILER("of.options.PROFILER", false, false),
      DRIPPING_WATER_LAVA("of.options.DRIPPING_WATER_LAVA", false, false),
      BETTER_SNOW("of.options.BETTER_SNOW", false, false),
      FULLSCREEN_MODE("of.options.FULLSCREEN_MODE", true, false, 0.0F, Config.getDisplayModes().length, 1.0F),
      ANIMATED_TERRAIN("of.options.ANIMATED_TERRAIN", false, false),
      SWAMP_COLORS("of.options.SWAMP_COLORS", false, false),
      RANDOM_ENTITIES("of.options.RANDOM_ENTITIES", false, false),
      SMOOTH_BIOMES("of.options.SMOOTH_BIOMES", false, false),
      CUSTOM_FONTS("of.options.CUSTOM_FONTS", false, false),
      CUSTOM_COLORS("of.options.CUSTOM_COLORS", false, false),
      SHOW_CAPES("of.options.SHOW_CAPES", false, false),
      CONNECTED_TEXTURES("of.options.CONNECTED_TEXTURES", false, false),
      CUSTOM_ITEMS("of.options.CUSTOM_ITEMS", false, false),
      AA_LEVEL("of.options.AA_LEVEL", true, false, 0.0F, 16.0F, 1.0F),
      AF_LEVEL("of.options.AF_LEVEL", true, false, 1.0F, 16.0F, 1.0F),
      ANIMATED_TEXTURES("of.options.ANIMATED_TEXTURES", false, false),
      NATURAL_TEXTURES("of.options.NATURAL_TEXTURES", false, false),
      EMISSIVE_TEXTURES("of.options.EMISSIVE_TEXTURES", false, false),
      HELD_ITEM_TOOLTIPS("of.options.HELD_ITEM_TOOLTIPS", false, false),
      DROPPED_ITEMS("of.options.DROPPED_ITEMS", false, false),
      LAZY_CHUNK_LOADING("of.options.LAZY_CHUNK_LOADING", false, false),
      CUSTOM_SKY("of.options.CUSTOM_SKY", false, false),
      FAST_MATH("of.options.FAST_MATH", false, false),
      FAST_RENDER("of.options.FAST_RENDER", false, false),
      TRANSLUCENT_BLOCKS("of.options.TRANSLUCENT_BLOCKS", false, false),
      DYNAMIC_FOV("of.options.DYNAMIC_FOV", false, false),
      DYNAMIC_LIGHTS("of.options.DYNAMIC_LIGHTS", false, false),
      ALTERNATE_BLOCKS("of.options.ALTERNATE_BLOCKS", false, false),
      CUSTOM_ENTITY_MODELS("of.options.CUSTOM_ENTITY_MODELS", false, false),
      ADVANCED_TOOLTIPS("of.options.ADVANCED_TOOLTIPS", false, false),
      SCREENSHOT_SIZE("of.options.SCREENSHOT_SIZE", false, false),
      CUSTOM_GUIS("of.options.CUSTOM_GUIS", false, false),
      RENDER_REGIONS("of.options.RENDER_REGIONS", false, false),
      SHOW_GL_ERRORS("of.options.SHOW_GL_ERRORS", false, false),
      SMART_ANIMATIONS("of.options.SMART_ANIMATIONS", false, false);

      private final boolean T;
      private final boolean U;
      private final String V;
      private final float W;
      private float X;
      private float Y;

      public static avh.a a(int var0) {
         for (avh.a var4 : values()) {
            if (var4.c() == var0) {
               return var4;
            }
         }

         return null;
      }

      private a(String var3, boolean var4, boolean var5) {
         this(var3, var4, var5, 0.0F, 1.0F, 0.0F);
      }

      private a(String var3, boolean var4, boolean var5, float var6, float var7, float var8) {
         this.V = var3;
         this.T = var4;
         this.U = var5;
         this.X = var6;
         this.Y = var7;
         this.W = var8;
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
         this.Y = var1;
      }

      public float c(float var1) {
         return ns.a((this.e(var1) - this.X) / (this.Y - this.X), 0.0F, 1.0F);
      }

      public float d(float var1) {
         return this.e(this.X + (this.Y - this.X) * ns.a(var1, 0.0F, 1.0F));
      }

      public float e(float var1) {
         var1 = this.f(var1);
         return ns.a(var1, this.X, this.Y);
      }

      protected float f(float var1) {
         if (this.W > 0.0F) {
            var1 = this.W * Math.round(var1 / this.W);
         }

         return var1;
      }
   }
}
