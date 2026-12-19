import auh.a;
import com.google.common.base.Predicates;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import net.badlion.a.Mb;
import net.badlion.a.Ny;
import net.badlion.a.R;
import net.badlion.a.VQ;
import net.badlion.a.aCN;
import net.badlion.a.aPS;
import net.badlion.a.aQl;
import net.badlion.a.aaV;
import net.badlion.a.aar;
import net.badlion.a.abS;
import net.badlion.a.abU;
import net.badlion.a.afR;
import net.badlion.a.ahU;
import net.badlion.a.ais;
import net.badlion.a.amV;
import net.badlion.a.bF;
import net.badlion.a.db;
import net.badlion.a.dt;
import net.badlion.a.fB;
import net.badlion.a.fD;
import net.badlion.a.fY;
import net.badlion.a.fZ;
import net.badlion.a.fg;
import net.badlion.a.ga;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.misc.Perspective;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.mods.render.aK;
import net.badlion.clientcommon.mods.render.f;
import net.badlion.clientcommon.util.T;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.optifine.CustomColors;
import net.optifine.GlErrors;
import net.optifine.Lagometer;
import net.optifine.RandomEntities;
import net.optifine.gui.GuiChatOF;
import net.optifine.reflect.Reflector;
import net.optifine.reflect.ReflectorForge;
import net.optifine.reflect.ReflectorResolver;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersRender;
import net.optifine.util.MemoryMonitor;
import net.optifine.util.TextureUtils;
import net.optifine.util.TimedEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3f;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.Project;

public class bfk implements bnj {
   private static final Logger e = LogManager.getLogger();
   private static final jy f = new jy("textures/environment/rain.png");
   private static final jy g = new jy("textures/environment/snow.png");
   public static boolean a;
   public static int b;
   private ave h;
   private final bni i;
   private Random j = new Random();
   private float k;
   public bfn c;
   private final avq l;
   private int m;
   private pk n;
   public nv o = new nv();
   public nv p = new nv();
   private float q = 4.0F;
   private float r = 4.0F;
   private float s;
   private float t;
   private float u;
   private float v;
   private float w;
   private float x;
   private float y;
   private float z;
   private float A;
   private boolean B;
   private boolean C = true;
   private boolean D = true;
   private long E = ave.J();
   private long F;
   public final blz G;
   private final int[] H;
   private final jy I;
   public boolean J;
   private float K;
   private float L;
   private int M;
   private float[] N = new float[1024];
   private float[] O = new float[1024];
   private FloatBuffer P = avd.h(16);
   public float Q;
   public float R;
   public float S;
   private float T;
   private float U;
   private int V = 0;
   private boolean W = false;
   private double X = 1.0;
   private double Y;
   private double Z;
   private blr aa;
   private static final jy[] ab = new jy[]{
      new jy("shaders/post/notch.json"),
      new jy("shaders/post/fxaa.json"),
      new jy("shaders/post/art.json"),
      new jy("shaders/post/bumpy.json"),
      new jy("shaders/post/blobs2.json"),
      new jy("shaders/post/pencil.json"),
      new jy("shaders/post/color_convolve.json"),
      new jy("shaders/post/deconverge.json"),
      new jy("shaders/post/flip.json"),
      new jy("shaders/post/invert.json"),
      new jy("shaders/post/ntsc.json"),
      new jy("shaders/post/outline.json"),
      new jy("shaders/post/phosphor.json"),
      new jy("shaders/post/scan_pincushion.json"),
      new jy("shaders/post/sobel.json"),
      new jy("shaders/post/bits.json"),
      new jy("shaders/post/desaturate.json"),
      new jy("shaders/post/green.json"),
      new jy("shaders/post/blur.json"),
      new jy("shaders/post/wobble.json"),
      new jy("shaders/post/blobs.json"),
      new jy("shaders/post/antialias.json"),
      new jy("shaders/post/creeper.json"),
      new jy("shaders/post/spider.json")
   };
   public static final int d = ab.length;
   private int ac;
   private boolean ad;
   public int ae;
   private boolean initialized = false;
   private adm updatedWorld = null;
   private boolean showDebugInfo = false;
   public boolean fogStandard = false;
   private float clipDistance = 128.0F;
   private long lastServerTime = 0L;
   private int lastServerTicks = 0;
   private int serverWaitTime = 0;
   private int serverWaitTimeCurrent = 0;
   private float avgServerTimeDiff = 0.0F;
   private float avgServerTickDiff = 0.0F;
   private blr[] fxaaShaders = new blr[10];
   private boolean loadVisibleChunks = false;
   private boolean lightmapSet;
   public bia capturedFrustum;
   public boolean lightmap;

   public bfk(ave var1, bni var2) {
      this.ac = d;
      this.ad = false;
      this.ae = 0;
      this.h = var1;
      this.i = var2;
      this.c = var1.ah();
      this.l = new avq(var1.P());
      this.G = new blz(16, 16);
      this.I = var1.P().a("lightMap", this.G);
      this.H = this.G.e();
      this.aa = null;

      for (int var3 = 0; var3 < 32; var3++) {
         for (int var4 = 0; var4 < 32; var4++) {
            float var5 = var4 - 16;
            float var6 = var3 - 16;
            float var7 = ns.c(var5 * var5 + var6 * var6);
            this.N[var3 << 5 | var4] = -var6 / var7;
            this.O[var3 << 5 | var4] = var5 / var7;
         }
      }

      Arrays.fill(this.G.e(), 0, 256, -1);
      this.G.d();
      aF.cGc = this.G.a;
      aF.cFZ = new Vector3f(0.2F, 1.0F, -0.7F);
      aF.cGa = new Vector3f(-0.2F, 1.0F, 0.7F);
   }

   public boolean a() {
      return bqs.O && this.aa != null;
   }

   public void b() {
      if (this.aa != null) {
         this.aa.a();
      }

      this.aa = null;
      this.ac = d;
   }

   public void c() {
      this.ad = !this.ad;
   }

   public void a(pk var1) {
      if (bqs.O) {
         if (this.aa != null) {
            this.aa.a();
         }

         this.aa = null;
         if (var1 instanceof vn) {
            this.a(new jy("shaders/post/creeper.json"));
         } else if (var1 instanceof wc) {
            this.a(new jy("shaders/post/spider.json"));
         } else if (var1 instanceof vo) {
            this.a(new jy("shaders/post/invert.json"));
         }
      }
   }

   public void d() {
      if (bqs.O && this.h.ac() instanceof wn) {
         if (this.aa != null) {
            this.aa.a();
         }

         this.ac = (this.ac + 1) % (ab.length + 1);
         if (this.ac != d) {
            this.a(ab[this.ac]);
         } else {
            this.aa = null;
         }
      }
   }

   private void a(jy var1) {
      if (bqs.i()) {
         try {
            this.aa = new blr(this.h.P(), this.i, this.h.b(), var1);
            this.aa.a(this.h.d, this.h.e);
            this.ad = true;
         } catch (IOException var3) {
            e.warn("Failed to load shader: " + var1, var3);
            this.ac = d;
            this.ad = false;
         } catch (JsonSyntaxException var4) {
            e.warn("Failed to load shader: " + var1, var4);
            this.ac = d;
            this.ad = false;
         }
      }
   }

   public void a(bni var1) {
      if (this.aa != null) {
         this.aa.a();
      }

      this.aa = null;
      if (this.ac != d) {
         this.a(ab[this.ac]);
      } else {
         this.a(this.h.ac());
      }
   }

   public void e() {
      if (bqs.O && blu.b() == null) {
         blu.a();
      }

      this.l();
      this.m();
      this.T = this.U;
      this.r = this.q;
      if (this.h.t.aG) {
         float var1 = this.h.t.a * 0.6F + 0.2F;
         float var2 = var1 * var1 * var1 * 8.0F;
         this.u = this.o.a(this.s, 0.05F * var2);
         this.v = this.p.a(this.t, 0.05F * var2);
         this.w = 0.0F;
         this.s = 0.0F;
         this.t = 0.0F;
      } else {
         this.u = 0.0F;
         this.v = 0.0F;
         this.o.a();
         this.p.a();
      }

      if (this.h.ac() == null) {
         this.h.a(this.h.h);
      }

      pk var11 = this.h.ac();
      double var12 = var11.s;
      double var4 = var11.t + var11.aS();
      double var6 = var11.u;
      float var8 = this.h.f.getLightBrightness(ns.c(var12), ns.c(var4), ns.c(var6));
      float var9 = this.h.t.c / 16.0F;
      var9 = ns.a(var9, 0.0F, 1.0F);
      float var10 = var8 * (1.0F - var9) + var9;
      this.U = this.U + (var10 - this.U) * 0.1F;
      this.m++;
      this.c.a();
      this.o();
      this.A = this.z;
      if (bfc.d) {
         this.z += 0.05F;
         if (this.z > 1.0F) {
            this.z = 1.0F;
         }

         bfc.d = false;
      } else if (this.z > 0.0F) {
         this.z -= 0.0125F;
      }
   }

   public blr f() {
      return this.aa;
   }

   public void a(int var1, int var2) {
      if (bqs.O) {
         if (this.aa != null) {
            this.aa.a(var1, var2);
         }

         this.h.g.a(var1, var2);
      }
   }

   public void a(float var1) {
      pk var2 = this.h.ac();
      if (var2 != null && this.h.f != null) {
         this.h.A.a("pick");
         this.h.i = null;
         double var3 = this.h.c.d();
         this.h.s = var2.a(var3, var1);
         double var5 = var3;
         aui var7 = var2.e(var1);
         boolean var8 = false;
         byte var9 = 3;
         if (this.h.c.i()) {
            var3 = 6.0;
            var5 = 6.0;
         } else if (var3 > 3.0) {
            var8 = true;
         }

         if (this.h.s != null) {
            var5 = this.h.s.c.f(var7);
         }

         aui var10 = var2.d(var1);
         aui var11 = var7.b(var10.a * var3, var10.b * var3, var10.c * var3);
         this.n = null;
         aui var12 = null;
         float var13 = 1.0F;
         List var14 = this.h
            .f
            .a(
               var2,
               var2.getBoundingBoxMirror().addCoordThis(var10.a * var3, var10.b * var3, var10.c * var3).expandThis(var13, var13, var13),
               Predicates.and(po.d, new bfk$1(this))
            );
         double var15 = var5;
         net.badlion.a.R.removeEntities(var14);

         for (int var17 = 0; var17 < var14.size(); var17++) {
            pk var18 = (pk)var14.get(var17);
            float var19 = var18.ao();
            aug var20 = var18.getBoundingBoxMirror().expandThis(var19, var19, var19);
            auh var21 = var20.a(var7, var11);
            if (var20.a(var7)) {
               if (var15 >= 0.0) {
                  this.n = var18;
                  var12 = var21 == null ? var7 : var21.c;
                  var15 = 0.0;
               }
            } else if (var21 != null) {
               double var22 = var7.f(var21.c);
               if (var22 < var15 || var15 == 0.0) {
                  boolean var24 = false;
                  if (var24 || var18 != var2.m) {
                     this.n = var18;
                     var12 = var21.c;
                     var15 = var22;
                  } else if (var15 == 0.0) {
                     this.n = var18;
                     var12 = var21.c;
                  }
               }
            }
         }

         if (this.n != null && var8 && var7.f(var12) > 3.0) {
            this.n = null;
            this.h.s = new auh(auh.a.a, var12, (cq)null, new cj(var12));
         }

         if (this.n != null && (var15 < var5 || this.h.s == null)) {
            this.h.s = new auh(this.n, var12);
            if (this.n instanceof pr || this.n instanceof uo) {
               this.h.i = this.n;
            }
         }

         this.h.A.b();
      }
   }

   private void l() {
      float var1 = 1.0F;
      if (this.h.ac() instanceof bet) {
         bet var2 = (bet)this.h.ac();
         var1 = var2.o();
      }

      this.y = this.x;
      this.x = this.x + (var1 - this.x) * 0.5F;
      float var3 = aaV.apY();
      if (this.x > var3) {
         this.x = var3;
      }

      if (this.x < 0.1F) {
         this.x = 0.1F;
      }

      aaV.tickFov();
   }

   private float a(float var1, boolean var2) {
      if (this.W) {
         return 90.0F;
      } else {
         afR var3 = db.getInstance().fC();
         if (var3.ayv() && var3.wr() != null && var3.wr().aBO() != null) {
            float var4 = ahU.aBE();
            if (var4 != 0.0F && db.getInstance().getWrapper().getActiveModProfile().getReplay().azn().running) {
               return var4;
            }
         }

         pk var8 = this.h.ac();
         float var5 = 70.0F;
         if (var2) {
            var5 = aaV.getDefaultFOV(this.h.t.aI);
            var5 = aaV.getFov(var5, var1);
            if (Config.isDynamicFov()) {
               var5 *= this.y + (this.x - this.y) * var1;
               var5 = aaV.getFov(var5, var1);
            }
         }

         float var6 = net.badlion.a.R.getZoomModFactor();
         if (var6 == -1.0F) {
            boolean var7 = false;
            if (this.h.m == null) {
               var7 = avh.a(this.h.t.ofKeyBindZoom) && db.getInstance().getWrapper().getActiveModProfile().getZoom().asC();
            }

            if (var7) {
               if (!Config.zoomMode) {
                  Config.zoomMode = true;
                  Config.zoomSmoothCamera = this.h.t.aG;
                  this.h.t.aG = true;
                  this.h.g.ac = true;
               }

               var5 /= 4.0F;
            } else if (Config.zoomMode) {
               Config.zoomMode = false;
               this.h.t.aG = Config.zoomSmoothCamera;
               this.o = new nv();
               this.p = new nv();
               this.h.g.ac = true;
            }
         } else {
            var5 /= var6;
         }

         if (var8 instanceof pr && ((pr)var8).bn() <= 0.0F) {
            float var11 = ((pr)var8).ax + var1;
            var5 /= (1.0F - 500.0F / (var11 + 500.0F)) * 2.0F + 1.0F;
         }

         afh var12 = auz.a(this.h.f, var8, var1);
         if (var12.t() == arm.h) {
            var5 = var5 * 60.0F / 70.0F;
         }

         return var5;
      }
   }

   private void d(float var1) {
      if (this.h.ac() instanceof pr) {
         float var2 = Wrapper.getInstance().getActiveModProfile().getAnimations().bdb();
         if (var2 == 0.0F) {
            return;
         }

         pr var3 = (pr)this.h.ac();
         float var4 = var3.au - var1;
         if (var3.bn() <= 0.0F) {
            float var5 = var3.ax + var1;
            aF.glRotatef(40.0F - 8000.0F / (var5 + 200.0F), 0.0F, 0.0F, 1.0F);
         }

         if (var4 < 0.0F) {
            return;
         }

         var4 /= var3.av;
         var4 = ns.a(var4 * var4 * var4 * var4 * (float) Math.PI);
         var4 *= var2;
         float var9 = var3.aw;
         aF.glRotatef(-var9, 0.0F, 1.0F, 0.0F);
         aF.glRotatef(-var4 * 14.0F, 0.0F, 0.0F, 1.0F);
         aF.glRotatef(var9, 0.0F, 1.0F, 0.0F);
      }
   }

   private void e(float var1) {
      if (this.h.ac() instanceof wn) {
         wn var2 = (wn)this.h.ac();
         float var3 = var2.M - var2.L;
         float var4 = -(var2.M + var3 * var1);
         float var5 = var2.bn + (var2.bo - var2.bn) * var1;
         float var6 = var2.aE + (var2.aF - var2.aE) * var1;
         aF.glTranslatef(ns.a(var4 * (float) Math.PI) * var5 * 0.5F, -Math.abs(ns.b(var4 * (float) Math.PI) * var5), 0.0F);
         aF.glRotatef(ns.a(var4 * (float) Math.PI) * var5 * 3.0F, 0.0F, 0.0F, 1.0F);
         aF.glRotatef(Math.abs(ns.b(var4 * (float) Math.PI - 0.2F) * var5) * 5.0F, 1.0F, 0.0F, 0.0F);
         aF.glRotatef(var6, 1.0F, 0.0F, 0.0F);
      }
   }

   private void f(float var1) {
      this.orientCamera(var1, false);
   }

   private void orientCamera(float var1, boolean var2) {
      pk var3 = this.h.ac();
      float var4 = var3.aS();
      f var5 = Wrapper.getInstance().getActiveModProfile().getAnimations();
      wn var6 = null;
      if (var3 instanceof wn) {
         var6 = (wn)var3;
      }

      if (!var2 && var6 != null && !var6.bJ() && ave.A().h == var3 && var5.isEnabled() && var5.bcM().isTrue()) {
         var5.dl(var3.aS());
         var4 = var5.Zq();
      }

      double var7 = var3.p + (var3.s - var3.p) * var1;
      double var9 = var3.q + (var3.t - var3.q) * var1 + var4;
      double var11 = var3.r + (var3.u - var3.r) * var1;
      if (var3 instanceof pr && ((pr)var3).bJ()) {
         var4 = (float)(var4 + 1.0);
         aF.glTranslatef(0.0F, 0.3F, 0.0F);
         if (!this.h.t.aH) {
            cj var33 = new cj(var3);
            alz var14 = this.h.f.p(var33);
            afh var35 = var14.c();
            if (var35 == afi.C) {
               int var36 = ((cq)var14.b(afg.O)).b();
               aF.glRotatef(var36 * 90, 0.0F, 1.0F, 0.0F);
            }

            aF.glRotatef(var3.A + (var3.y - var3.A) * var1 + 180.0F, 0.0F, -1.0F, 0.0F);
            aF.glRotatef(var3.B + (var3.z - var3.B) * var1, -1.0F, 0.0F, 0.0F);
         }
      } else if (this.h.t.aB > 0) {
         double var13 = this.r + (this.q - this.r) * var1;
         if (this.h.t.aH) {
            aF.glTranslatef(0.0F, 0.0F, (float)(-var13));
         } else {
            float var15 = Perspective.getYaw();
            float var16 = Perspective.getPitch();
            if (this.h.t.aB == 2) {
               var16 += 180.0F;
            }

            double var17 = -ns.a(var15 / 180.0F * (float) Math.PI) * ns.b(var16 / 180.0F * (float) Math.PI) * var13;
            double var19 = ns.b(var15 / 180.0F * (float) Math.PI) * ns.b(var16 / 180.0F * (float) Math.PI) * var13;
            double var21 = -ns.a(var16 / 180.0F * (float) Math.PI) * var13;

            for (int var23 = 0; var23 < 8; var23++) {
               float var24 = (var23 & 1) * 2 - 1;
               float var25 = (var23 >> 1 & 1) * 2 - 1;
               float var26 = (var23 >> 2 & 1) * 2 - 1;
               var24 *= 0.1F;
               var25 *= 0.1F;
               var26 *= 0.1F;
               auh var27 = this.h
                  .f
                  .a(
                     new aui(var7 + var24, var9 + var25, var11 + var26),
                     new aui(var7 - var17 + var24 + var26, var9 - var21 + var25, var11 - var19 + var26),
                     false,
                     true,
                     false
                  );
               if (var27 != null) {
                  double var28 = var27.c.f(new aui(var7, var9, var11));
                  if (var28 < var13) {
                     var13 = var28;
                  }
               }
            }

            if (this.h.t.aB == 2) {
               aF.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
            }

            aF.glRotatef(Perspective.getPitch() - var16, 1.0F, 0.0F, 0.0F);
            aF.glRotatef(Perspective.getYaw() - var15, 0.0F, 1.0F, 0.0F);
            aF.glTranslatef(0.0F, 0.0F, (float)(-var13 * aar.getSmoothProgress(var1)));
            aF.glRotatef(var15 - Perspective.getYaw(), 0.0F, 1.0F, 0.0F);
            aF.glRotatef(var16 - Perspective.getPitch(), 1.0F, 0.0F, 0.0F);
            aui var37 = new aui(var7, var9, var11);
            aui var39 = new aui(var17, var19, var21).a();
            net.badlion.clientcommon.util.T.cDX = var37.a + var39.a * -var13;
            net.badlion.clientcommon.util.T.cDY = var37.b + var39.c * -var13;
            net.badlion.clientcommon.util.T.cDZ = var37.c + var39.b * -var13;
         }
      } else {
         aF.glTranslatef(0.0F, 0.0F, -0.1F);
      }

      if (!this.h.t.aH) {
         Perspective.rotatePitch(var3.B + (var3.z - var3.B) * var1, 1.0F, 0.0F, 0.0F);
         if (var3 instanceof tm) {
            tm var34 = (tm)var3;
            aF.glRotatef(var34.aL + (var34.aK - var34.aL) * var1 + 180.0F, 0.0F, 1.0F, 0.0F);
         } else {
            Perspective.rotateYaw(var3.A + (var3.y - var3.A) * var1 + 180.0F, 0.0F, 1.0F, 0.0F);
         }
      }

      aF.glTranslatef(amV.aOD());
      aF.glTranslatef(0.0F, -var4, 0.0F);
      var7 = var3.p + (var3.s - var3.p) * var1;
      var9 = var3.q + (var3.t - var3.q) * var1 + var4;
      var11 = var3.r + (var3.u - var3.r) * var1;
      this.B = this.h.g.a(var7, var9, var11, var1);
   }

   public void a(float var1, int var2) {
      this.k = this.h.t.c * 16;
      if (Config.isFogFancy()) {
         this.k *= 0.95F;
      }

      if (Config.isFogFast()) {
         this.k *= 0.83F;
      }

      aF.matrixMode(5889);
      aF.identity();
      float var3 = 0.07F;
      if (this.h.t.e) {
         aF.glTranslatef(-(var2 * 2 - 1) * var3, 0.0F, 0.0F);
      }

      this.clipDistance = this.k * 2.0F;
      if (this.clipDistance < 173.0F) {
         this.clipDistance = 173.0F;
      }

      if (this.X != 1.0) {
         aF.glTranslatef((float)this.Y, (float)(-this.Z), 0.0F);
         aF.glScaled(this.X, this.X, 1.0);
      }

      aF.glPerspective(this.a(var1, true), (float)this.h.d / this.h.e, 0.05F, this.clipDistance);
      aF.matrixToBuffer(5889);
      aF.matrixMode(5888);
      aF.identity();
      if (this.h.t.e) {
         aF.glTranslatef((var2 * 2 - 1) * 0.1F, 0.0F, 0.0F);
      }

      this.d(var1);
      if (this.h.t.d && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getModelBobbingOnly().isFalse()) {
         this.e(var1);
      }

      float var4 = this.h.h.bI + (this.h.h.bH - this.h.h.bI) * var1;
      if (var4 > 0.0F) {
         byte var5 = 20;
         if (this.h.h.a(pe.k)) {
            var5 = 7;
         }

         float var6 = 5.0F / (var4 * var4 + 5.0F) - var4 * 0.04F;
         var6 *= var6;
         aF.glRotatef((this.m + var1) * var5, 0.0F, 1.0F, 1.0F);
         aF.glScalef(1.0F / var6, 1.0F, 1.0F);
         aF.glRotatef(-(this.m + var1) * var5, 0.0F, 1.0F, 1.0F);
      }

      this.f(var1);
      if (this.W) {
         switch (this.V) {
            case 0:
               aF.glRotatef(90.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 1:
               aF.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 2:
               aF.glRotatef(-90.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 3:
               aF.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
               break;
            case 4:
               aF.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
         }
      }

      aF.matrixToBuffer(5888);
      aF.setLightMatrix();
   }

   private void b(float var1, int var2) {
      this.renderHand(var1, var2, true, true, false);
   }

   public void renderHand(float var1, int var2, boolean var3, boolean var4, boolean var5) {
      if (!this.W) {
         bfl.n(5889);
         bfl.D();
         float var6 = 0.07F;
         if (this.h.t.e) {
            bfl.b(-(var2 * 2 - 1) * var6, 0.0F, 0.0F);
         }

         if (Config.isShaders()) {
            Shaders.applyHandDepth();
         }

         Project.gluPerspective(this.a(var1, false), (float)this.h.d / this.h.e, 0.05F, this.k * 2.0F);
         bfl.n(5888);
         bfl.D();
         if (this.h.t.e) {
            bfl.b((var2 * 2 - 1) * 0.1F, 0.0F, 0.0F);
         }

         boolean var7 = false;
         if (var3) {
            bfl.E();
            this.d(var1);
            if (this.h.t.d) {
               this.e(var1);
            }

            var7 = this.h.ac() instanceof pr && ((pr)this.h.ac()).bJ();
            boolean var8 = !ReflectorForge.renderFirstPersonHand(this.h.g, var1, var2);
            if (var8 && this.h.t.aB == 0 && !var7 && !this.h.t.aA && !this.h.c.a()) {
               this.i();
               if (Config.isShaders()) {
                  ShadersRender.renderItemFP(this.c, var1, var5);
               } else {
                  this.c.a(var1);
               }

               this.h();
            }

            bfl.F();
         }

         if (!var4) {
            return;
         }

         this.h();
         if (this.h.t.aB == 0 && !var7) {
            this.c.b(var1);
            this.d(var1);
         }

         if (this.h.t.d) {
            this.e(var1);
         }
      }
   }

   public void h() {
      bfl.g(bqs.r);
      bfl.x();
      bfl.g(bqs.q);
      if (Config.isShaders()) {
         Shaders.disableLightmap();
      }

      this.lightmap = false;
   }

   public void i() {
      bfl.g(bqs.r);
      if (!this.lightmapSet) {
         this.lightmapSet = true;
         bfl.n(5890);
         bfl.D();
         bfl.a(0.00390625F, 0.00390625F, 0.00390625F);
         bfl.b(8.0F, 8.0F, 8.0F);
         bfl.n(5888);
      }

      if (db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
         this.h.P().a(((aQl)db.getInstance().getWrapper().getActiveModProfile().getFullbright().getFullbrightLightmapTexture()).getResourceLocation());
      } else {
         this.h.P().a(this.I);
      }

      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.w();
      bfl.g(bqs.q);
      if (Config.isShaders()) {
         Shaders.enableLightmap();
      }

      this.lightmap = true;
   }

   private void m() {
      if (!db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
         this.L = (float)(this.L + (Math.random() - Math.random()) * Math.random() * Math.random());
         this.L = (float)(this.L * 0.9);
         this.K = this.K + (this.L - this.K) * 1.0F;
         this.J = true;
      }
   }

   private void g(float var1) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
         if (this.J) {
            this.h.A.a("lightTex");
            bdb var2 = this.h.f;
            if (var2 != null) {
               if (Config.isCustomColors() && CustomColors.updateLightmap(var2, this.K, this.H, this.h.h.a(pe.r), var1)) {
                  this.G.d();
                  this.J = false;
                  this.h.A.b();
                  return;
               }

               float var3 = var2.b(1.0F);
               float var4 = var3 * 0.95F + 0.05F;

               for (int var5 = 0; var5 < 256; var5++) {
                  float var6 = var2.t.p()[var5 / 16] * var4;
                  float var7 = var2.t.p()[var5 % 16] * (this.K * 0.1F + 1.5F);
                  if (var2.ac() > 0) {
                     var6 = var2.t.p()[var5 / 16];
                  }

                  float var8 = var6 * (var3 * 0.65F + 0.35F);
                  float var9 = var6 * (var3 * 0.65F + 0.35F);
                  float var10 = var7 * ((var7 * 0.6F + 0.4F) * 0.6F + 0.4F);
                  float var11 = var7 * (var7 * var7 * 0.6F + 0.4F);
                  float var12 = var8 + var7;
                  float var13 = var9 + var10;
                  float var14 = var6 + var11;
                  var12 = var12 * 0.96F + 0.03F;
                  var13 = var13 * 0.96F + 0.03F;
                  var14 = var14 * 0.96F + 0.03F;
                  if (this.z > 0.0F) {
                     float var15 = this.A + (this.z - this.A) * var1;
                     var12 = var12 * (1.0F - var15) + var12 * 0.7F * var15;
                     var13 = var13 * (1.0F - var15) + var13 * 0.6F * var15;
                     var14 = var14 * (1.0F - var15) + var14 * 0.6F * var15;
                  }

                  if (var2.t.q() == 1) {
                     var12 = 0.22F + var7 * 0.75F;
                     var13 = 0.28F + var10 * 0.75F;
                     var14 = 0.25F + var11 * 0.75F;
                  }

                  if (this.h.h.a(pe.r)) {
                     float var32 = this.a(this.h.h, var1);
                     float var16 = 1.0F / var12;
                     if (var16 > 1.0F / var13) {
                        var16 = 1.0F / var13;
                     }

                     if (var16 > 1.0F / var14) {
                        var16 = 1.0F / var14;
                     }

                     var12 = var12 * (1.0F - var32) + var12 * var16 * var32;
                     var13 = var13 * (1.0F - var32) + var13 * var16 * var32;
                     var14 = var14 * (1.0F - var32) + var14 * var16 * var32;
                  }

                  if (var12 > 1.0F) {
                     var12 = 1.0F;
                  }

                  if (var13 > 1.0F) {
                     var13 = 1.0F;
                  }

                  if (var14 > 1.0F) {
                     var14 = 1.0F;
                  }

                  float var33 = this.h.t.aJ;
                  float var34 = 1.0F - var12;
                  float var17 = 1.0F - var13;
                  float var18 = 1.0F - var14;
                  var34 = 1.0F - var34 * var34 * var34 * var34;
                  var17 = 1.0F - var17 * var17 * var17 * var17;
                  var18 = 1.0F - var18 * var18 * var18 * var18;
                  var12 = var12 * (1.0F - var33) + var34 * var33;
                  var13 = var13 * (1.0F - var33) + var17 * var33;
                  var14 = var14 * (1.0F - var33) + var18 * var33;
                  var12 = var12 * 0.96F + 0.03F;
                  var13 = var13 * 0.96F + 0.03F;
                  var14 = var14 * 0.96F + 0.03F;
                  if (var12 > 1.0F) {
                     var12 = 1.0F;
                  }

                  if (var13 > 1.0F) {
                     var13 = 1.0F;
                  }

                  if (var14 > 1.0F) {
                     var14 = 1.0F;
                  }

                  if (var12 < 0.0F) {
                     var12 = 0.0F;
                  }

                  if (var13 < 0.0F) {
                     var13 = 0.0F;
                  }

                  if (var14 < 0.0F) {
                     var14 = 0.0F;
                  }

                  short var19 = 255;
                  int var20 = (int)(var12 * 255.0F);
                  int var21 = (int)(var13 * 255.0F);
                  int var22 = (int)(var14 * 255.0F);
                  this.H[var5] = var19 << 24 | var20 << 16 | var21 << 8 | var22;
               }

               this.G.d();
               this.J = false;
               this.h.A.b();
            }
         }
      }
   }

   public float a(pr var1, float var2) {
      if (ais.bhn.shouldOverrideNightVisionBrightness()) {
         return 1.0F;
      } else {
         int var3 = var1.b(pe.r).b();
         return var3 > 200 ? 1.0F : 0.7F + ns.a((var3 - var2) * (float) Math.PI * 0.2F) * 0.3F;
      }
   }

   public void a(float var1, long var2) {
      dt.w("mouse");
      Config.renderPartialTicks = var1;
      this.frameInit();
      boolean var4 = Display.isActive();
      if (!var4 && this.h.t.z && (!this.h.t.A || !Mouse.isButtonDown(1))) {
         if (ave.J() - this.E > 500L) {
            this.h.p();
         }
      } else {
         this.E = ave.J();
      }

      this.h.A.a("mouse");
      if (var4 && ave.a && this.h.w && !Mouse.isInsideWindow()) {
         Mouse.setGrabbed(false);
         Mouse.setCursorPosition(Display.getWidth() / 2, Display.getHeight() / 2);
         Mouse.setGrabbed(true);
      }

      if (this.h.w && var4) {
         this.h.u.c();
         float var5 = this.h.t.a * 0.6F + 0.2F;
         float var6 = var5 * var5 * var5 * 8.0F;
         float var7 = this.h.u.a * var6;
         float var8 = this.h.u.b * var6;
         byte var9 = 1;
         if (this.h.t.b) {
            var9 = -1;
         }

         if (this.h.t.aG) {
            this.s += var7;
            this.t += var8;
            float var10 = var1 - this.w;
            this.w = var1;
            var7 = this.u * var10;
            var8 = this.v * var10;
            Perspective.setAngles(var7, var8 * var9);
         } else {
            this.s = 0.0F;
            this.t = 0.0F;
            Perspective.setAngles(var7, var8 * var9);
         }
      }

      this.h.A.b();
      dt.x("mouse");
      dt.w("render-world");
      if (!this.h.r) {
         a = this.h.t.e;
         avr var21 = new avr(this.h);
         int var22 = var21.a();
         int var24 = var21.b();
         int var26 = Mouse.getX() * var22 / this.h.d;
         int var27 = var24 - Mouse.getY() * var24 / this.h.e - 1;
         int var28 = this.h.t.g;
         if (this.h.f != null) {
            this.h.A.a("level");
            int var11 = Math.min(ave.ai(), var28);
            var11 = Math.max(var11, 60);
            long var12 = System.nanoTime() - var2;
            long var14 = Math.max(1000000000 / var11 / 4 - var12, 0L);
            net.badlion.a.R.resizeFramebuffer1(this.h);
            db.jq.Ng();
            Wrapper.getInstance().getActiveModProfile().passEvent(ga.rP);
            this.b(var1, System.nanoTime() + var14);
            Wrapper.getInstance().getActiveModProfile().passEvent(new fZ());
            net.badlion.a.R.resizeFramebuffer2(this.h);
            if (bqs.O) {
               this.h.g.c();
               if (this.aa != null && this.ad) {
                  bfl.n(5890);
                  bfl.E();
                  bfl.D();
                  this.aa.a(var1);
                  bfl.j();
                  bfl.F();
               }

               net.badlion.a.R.resizeFramebuffer3(this.h);
            }

            this.F = System.nanoTime();
            this.h.A.c("gui");
            dt.w("ingame-gui");
            if (!this.h.t.aA || this.h.m != null) {
               bfl.a(516, 0.1F);
               this.h.q.a(var1);
               if (this.h.t.ofShowFps && !this.h.t.aC) {
                  Config.drawFps();
               }

               if (this.h.t.aC) {
                  Lagometer.showLagometer(var21);
               }
            }

            dt.x("ingame-gui");
            this.h.A.b();
         } else {
            bfl.b(0, 0, this.h.d, this.h.e);
            bfl.n(5889);
            bfl.D();
            bfl.n(5888);
            bfl.D();
            this.j();
            this.F = System.nanoTime();
            bhc.a.e = this.h.P();
            bhc.a.n = this.h.k;
         }

         dt.w("render-gui");
         if (this.h.m != null) {
            bfl.m(256);

            try {
               boolean var30 = db.minecraft.UO().ace();

               try {
                  db.minecraft.UO().dF(db.getInstance().getActiveModProfile().getChat().arK() && this.h.m instanceof awv);
                  if (ais.bia.aVU()) {
                     if (!ais.bia.aVV().aVQ()) {
                        int var32 = var26;
                        int var33 = var27;
                        if (ais.bia.aVV().aVR()) {
                           var33 = -1;
                           var32 = -1;
                        }

                        this.h.m.a(var32, var33, var1);
                     }

                     ais.bia.aVV().a(new aPS(this.h.m), var26, var27, var1);
                  } else {
                     this.h.m.a(var26, var27, var1);
                  }
               } finally {
                  db.minecraft.UO().dF(var30);
               }
            } catch (Throwable var20) {
               b var31 = b.a(var20, "Rendering screen");
               c var13 = var31.a("Screen render details");
               var13.a("Screen name", new bfk$2(this));
               var13.a("Mouse location", new bfk$3(this, var26, var27));
               var13.a("Screen size", new bfk$4(this, var21));
               throw new e(var31);
            }
         }

         dt.x("render-gui");
      }

      dt.x("render-world");
      dt.w("frame-finish");
      db.getInstance().getActiveModProfile().passEvent(new fD());
      this.frameFinish();
      this.waitForServerThread();
      MemoryMonitor.update();
      Lagometer.updateLagometer();
      dt.x("frame-finish");
   }

   public void b(float var1) {
      this.j();
      this.h.q.c(new avr(this.h));
   }

   private boolean n() {
      if (net.badlion.clientcommon.hooks.m.La()) {
         return false;
      } else if (!this.D) {
         return false;
      } else {
         pk var1 = this.h.ac();
         boolean var2 = var1 instanceof wn && !this.h.t.aA;
         if (var2 && !((wn)var1).bA.e) {
            zx var3 = ((wn)var1).bZ();
            if (this.h.s != null && this.h.s.a == auh.a.b) {
               cj var4 = this.h.s.a();
               alz var5 = this.h.f.p(var4);
               afh var6 = var5.c();
               if (this.h.c.l() == adp.a.e) {
                  var2 = ReflectorForge.blockHasTileEntity(var5) && this.h.f.s(var4) instanceof og;
               } else {
                  var2 = var3 != null && (var3.c(var6) || var3.d(var6));
               }
            }
         }

         return var2;
      }
   }

   private void h(float var1) {
      if (this.h.t.aC && !this.h.t.aA && !this.h.h.cq() && !this.h.t.w) {
         pk var2 = this.h.ac();
         aF.matrixMode(5889);
         aF.glPushMatrix();
         aF.identity();
         Project.gluPerspective(90.0F, (float)this.h.d / this.h.e, 0.05F, this.k * 2.0F);
         aF.matrixMode(5888);
         aF.glPushMatrix();
         aF.identity();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         GL11.glLineWidth(1.0F);
         bfl.x();
         bfl.a(false);
         this.orientCamera(var1, true);
         bfl.b(0.0F, var2.aS(), 0.0F);
         bfr.a(new aug(0.0, 0.0, 0.0, 0.005, 1.0E-4, 1.0E-4), 255, 0, 0, 255);
         bfr.a(new aug(0.0, 0.0, 0.0, 1.0E-4, 1.0E-4, 0.005), 0, 0, 255, 255);
         bfr.a(new aug(0.0, 0.0, 0.0, 1.0E-4, 0.0033, 1.0E-4), 0, 255, 0, 255);
         bfl.a(true);
         bfl.w();
         bfl.k();
         aF.glPopMatrix();
         aF.matrixMode(5889);
         aF.glPopMatrix();
      }
   }

   public void b(float var1, long var2) {
      this.g(var1);
      if (this.h.ac() == null) {
         this.h.a(this.h.h);
      }

      this.a(var1);
      if (Config.isShaders()) {
         Shaders.beginRender(this.h, var1, var2);
      }

      bfl.j();
      bfl.d();
      bfl.a(516, 0.1F);
      this.h.A.a("center");
      if (this.h.t.e) {
         b = 0;
         bfl.a(false, true, true, false);
         this.a(0, var1, var2);
         b = 1;
         bfl.a(true, false, false, false);
         this.a(1, var1, var2);
         bfl.a(true, true, true, false);
      } else {
         this.a(2, var1, var2);
      }

      this.h.A.b();
   }

   private void a(int var1, float var2, long var3) {
      dt.w("pass-1");
      boolean var5 = Config.isShaders();
      if (db.kG == null) {
         db.kG = new Ny();
      }

      if (var5) {
         Shaders.beginRenderPass(var1, var2, var3);
      }

      bfr var6 = this.h.g;
      bec var7 = this.h.j;
      boolean var8 = this.n();
      bfl.o();
      this.h.A.c("clear");
      if (var5) {
         Shaders.setViewport(0, 0, this.h.d, this.h.e);
      } else {
         aF.viewport(0, 0, this.h.d, this.h.e);
      }

      db.getInstance().fY().start();
      this.i(var2);
      bfl.m(16640);
      if (var5) {
         Shaders.clearRenderBuffer();
      }

      dt.x("pass-1");
      dt.w("pass-2");
      this.h.A.c("camera");
      this.a(var2, var1);
      if (var5) {
         Shaders.setCamera(var2);
      }

      auz.a(this.h.h, this.h.t.aB == 2);
      this.h.A.c("frustum");
      bid var9 = bib.a();
      this.h.A.c("culling");
      var9.disabled = Config.isShaders() && !Shaders.isFrustumCulling();
      bic var10 = new bic(var9);
      pk var11 = this.h.ac();
      double var12 = var11.P + (var11.s - var11.P) * var2;
      double var14 = var11.Q + (var11.t - var11.Q) * var2;
      double var16 = var11.R + (var11.u - var11.R) * var2;
      if (var5) {
         ShadersRender.setFrustrumPosition(var10, var12, var14, var16);
      } else {
         var10.a(var12, var14, var16);
      }

      this.capturedFrustum = var10;
      dt.x("pass-2");
      dt.w("pass-3");
      if ((Config.isSkyEnabled() || Config.isSunMoonEnabled() || Config.isStarsEnabled()) && !Shaders.isShadowPass) {
         aF.glTranslatef(amV.aOD().negate(amV.bzl));
         this.a(-1, var2);
         this.h.A.c("sky");
         aF.matrixMode(5889);
         aF.identity();
         aF.glPerspective(this.a(var2, true), (float)this.h.d / this.h.e, 0.05F, this.clipDistance);
         aF.matrixMode(5888);
         if (var5) {
            Shaders.beginSky();
         }

         var6.a(var2, var1);
         if (var5) {
            Shaders.endSky();
         }

         aF.matrixMode(5889);
         aF.identity();
         aF.glPerspective(this.a(var2, true), (float)this.h.d / this.h.e, 0.05F, this.clipDistance);
         aF.matrixMode(5888);
         aF.glTranslatef(amV.aOD());
      } else {
         bfl.k();
      }

      this.a(0, var2);
      bfl.j(7425);
      if (var11.t + var11.aS() < 128.0 + this.h.t.ofCloudsHeight * 128.0F) {
         this.a(var6, var2, var1);
      }

      dt.x("pass-3");
      dt.w("pass-4");
      this.h.A.c("prepareterrain");
      this.a(0, var2);
      this.h.P().a(bmh.g);
      avc.a();
      this.h.A.c("terrain_setup");
      this.checkLoadVisibleChunks(var11, var2, var10, this.h.h.v());
      dt.w("setup-terrain");
      if (var5) {
         ShadersRender.setupTerrain(var6, var11, var2, var10, this.ae++, this.h.h.v());
      } else {
         var6.a(var11, var2, var10, this.ae++, this.h.h.v());
      }

      dt.x("setup-terrain");
      dt.x("pass-4");
      dt.w("pass-5");
      if (var1 == 0 || var1 == 2) {
         this.h.A.c("updatechunks");
         Lagometer.timerChunkUpload.start();
         this.h.g.a(var3);
         Lagometer.timerChunkUpload.end();
      }

      dt.x("pass-5");
      dt.w("pass-6");
      this.h.A.c("terrain");
      Lagometer.timerTerrain.start();
      if (this.h.t.ofSmoothFps && var1 > 0) {
         this.h.A.c("finish");
         GL11.glFinish();
         this.h.A.c("terrain");
      }

      dt.x("pass-6");
      dt.w("pass-7");
      bfl.n(5888);
      bfl.E();
      bfl.c();
      if (var5) {
         ShadersRender.beginTerrainSolid();
      }

      Mb.Nb().setup();
      var6.a(adf.a, var2, var1, var11);
      bfl.d();
      if (var5) {
         ShadersRender.beginTerrainCutoutMipped();
      }

      this.h.P().b(bmh.g).b(false, this.h.t.J > 0);
      var6.a(adf.b, var2, var1, var11);
      this.h.P().b(bmh.g).a();
      this.h.P().b(bmh.g).b(false, false);
      if (var5) {
         ShadersRender.beginTerrainCutout();
      }

      var6.a(adf.c, var2, var1, var11);
      this.h.P().b(bmh.g).a();
      if (var5) {
         ShadersRender.endTerrain();
      }

      Lagometer.timerTerrain.end();
      dt.x("pass-7");
      dt.w("pass-8");
      bfl.j(7424);
      bfl.a(516, 0.1F);
      if (!var6.getRenderedDamagedBlocks().isEmpty()) {
         this.h.A.c("destroyProgress");
         bfl.l();
         bfl.a(770, 1, 1, 0);
         this.h.P().b(bmh.g).b(false, false);
         aF.matrixMode(5889);
         aF.glPushMatrix();
         aF.glScalef(1.0F, 1.0F, 0.999F);
         aF.matrixMode(5888);
         var6.a(bfx.a(), bfx.a().c(), var11, var2);
         aF.matrixMode(5889);
         aF.glPopMatrix();
         aF.matrixMode(5888);
         this.h.P().b(bmh.g).a();
         bfl.k();
      }

      if (!this.W) {
         bfl.n(5888);
         bfl.F();
         bfl.E();
         avc.b();
         this.h.A.c("entities");
         Wrapper.getInstance().getActiveModProfile().passEvent(fB.ro);
         var6.a(var11, var10, var2);
         avc.a();
         this.h();
         bfl.n(5888);
         bfl.F();
         bfl.E();
         if (var8 && this.h.s != null && var11.a(arm.h)) {
            wn var18 = (wn)var11;
            bfl.c();
            this.h.A.c("outline");
            var6.a(var18, this.h.s, 0, var2);
            bfl.d();
         }
      }

      dt.x("pass-8");
      dt.w("pass-9");
      dt.w("nameTagManager");
      db.kG.render();
      dt.x("nameTagManager");
      Wrapper.getInstance().getActiveModProfile().passEvent(fB.rp);
      bfl.n(5888);
      bfl.F();
      if (var8 && this.h.s != null && !var11.a(arm.h)) {
         wn var19 = (wn)var11;
         bfl.c();
         this.h.A.c("outline");
         if (!this.h.t.aA) {
            var6.a(var19, this.h.s, 0, var2);
         }

         bfl.d();
      }

      Wrapper.getInstance().getActiveModProfile().passEvent(new fg());
      bfl.a(770, 771, 1, 0);
      bfl.k();
      if (!this.W) {
         this.i();
         this.h.A.c("litParticles");
         dt.w("particles");
         if (var5) {
            Shaders.beginLitParticles();
         }

         var7.b(var11, var2);
         avc.a();
         this.a(0, var2);
         this.h.A.c("particles");
         db.ju.LK();
         if (var5) {
            Shaders.beginParticles();
         }

         var7.a(var11, var2);
         if (var5) {
            Shaders.endParticles();
         }

         db.ju.LN();
         dt.x("particles");
         this.h();
      }

      bfl.a(false);
      if (Config.isShaders()) {
         bfl.a(Shaders.isRainDepth());
      }

      bfl.o();
      this.h.A.c("weather");
      dt.w("rain-snow");
      if (var5) {
         Shaders.beginWeather();
      }

      this.c(var2);
      if (var5) {
         Shaders.endWeather();
      }

      dt.x("rain-snow");
      dt.w("world-border");
      bfl.a(true);
      var6.a(var11, var2);
      dt.x("world-border");
      if (var5) {
         ShadersRender.renderHand0(this, var2, var1);
         Shaders.preWater();
      }

      bfl.k();
      bfl.o();
      bfl.a(770, 771, 1, 0);
      bfl.a(516, 0.1F);
      this.a(0, var2);
      bfl.l();
      bfl.a(false);
      this.h.P().a(bmh.g);
      bfl.j(7425);
      this.h.A.c("translucent");
      dt.w("translucent-layer");
      if (var5) {
         Shaders.beginWater();
      }

      var6.a(adf.d, var2, var1, var11);
      if (var5) {
         Shaders.endWater();
      }

      dt.x("translucent-layer");
      bfl.j(7424);
      bfl.a(true);
      bfl.o();
      bfl.k();
      bfl.n();
      if (var11.t + var11.aS() >= 128.0 + this.h.t.ofCloudsHeight * 128.0F) {
         this.h.A.c("aboveClouds");
         dt.w("clouds");
         this.a(var6, var2, var1);
         dt.x("clouds");
      }

      dt.x("pass-9");
      dt.w("pass-blc");
      dt.w("worldRenderEvent");
      db.iW.adY();
      Wrapper.getInstance().getActiveModProfile().passEvent(new fY());
      dt.x("worldRenderEvent");
      dt.w("schematica");
      bF.INSTANCE.onRenderWorldLast(var2);
      dt.x("schematica");
      dt.x("pass-blc");
      dt.w("pass-hand");
      db.getInstance().fY().render();
      this.h.A.c("hand");
      if (this.C && !Shaders.isShadowPass && net.badlion.clientcommon.hooks.m.EntityRendererShouldRenderHand()) {
         if (var5) {
            ShadersRender.renderHand1(this, var2, var1);
            Shaders.renderCompositeFinal();
         }

         bfl.m(256);
         if (var5) {
            ShadersRender.renderFPOverlay(this, var2, var1);
         } else {
            this.b(var2, var1);
         }

         this.h(var2);
      }

      if (var5) {
         Shaders.endRender();
      }

      dt.x("pass-hand");
   }

   private void a(bfr var1, float var2, int var3) {
      if (this.h.t.c >= 4 && !Config.isCloudsOff() && Shaders.shouldRenderClouds(this.h.t)) {
         this.h.A.c("clouds");
         aF.matrixMode(5889);
         aF.identity();
         aF.glPerspective(this.a(var2, true), (float)this.h.d / this.h.e, 0.05F, this.clipDistance * 4.0F);
         aF.matrixMode(5888);
         aF.glPushMatrix();
         this.a(0, var2);
         var1.b(var2, var3);
         bfl.n();
         aF.glPopMatrix();
         aF.matrixMode(5889);
         aF.identity();
         aF.glPerspective(this.a(var2, true), (float)this.h.d / this.h.e, 0.05F, this.clipDistance);
         aF.matrixMode(5888);
      }
   }

   private void o() {
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().isWeather().booleanValue()) {
         abU var1 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
         float var2 = this.h.f.j(1.0F);
         if (!Config.isRainFancy()) {
            var2 /= 2.0F;
         }

         if (var2 != 0.0F && Config.isRainSplash()) {
            this.j.setSeed(this.m * 312987231L);
            pk var3 = this.h.ac();
            bdb var4 = this.h.f;
            cj var5 = new cj(var3);
            byte var6 = 10;
            double var7 = 0.0;
            double var9 = 0.0;
            double var11 = 0.0;
            int var13 = 0;
            int var14 = (int)(100.0F * var2 * var2);
            if (this.h.t.aM == 1) {
               var14 >>= 1;
            } else if (this.h.t.aM == 2) {
               var14 = 0;
            }

            for (int var15 = 0; var15 < var14; var15++) {
               cj var16 = var4.q(var5.a(this.j.nextInt(var6) - this.j.nextInt(var6), 0, this.j.nextInt(var6) - this.j.nextInt(var6)));
               ady var17 = var4.b(var16);
               cj var18 = var16.b();
               afh var19 = var4.p(var18).c();
               if (var1.asn() || !var1.aso() && var16.o() <= var5.o() + var6 && var16.o() >= var5.o() - var6 && var17.e() && var17.a(var16) >= 0.15F) {
                  double var20 = this.j.nextDouble();
                  double var22 = this.j.nextDouble();
                  if (var19.t() == arm.i) {
                     this.h.f.a(cy.l, var16.n() + var20, var16.o() + 0.1F - var19.D(), var16.p() + var22, 0.0, 0.0, 0.0, new int[0]);
                  } else if (var19.t() != arm.a) {
                     var19.a(var4, var18);
                     if (this.j.nextInt(++var13) == 0) {
                        var7 = var18.n() + var20;
                        var9 = var18.o() + 0.1F + var19.E() - 1.0;
                        var11 = var18.p() + var22;
                     }

                     this.h.f.a(cy.N, var18.n() + var20, var18.o() + 0.1F + var19.E(), var18.p() + var22, 0.0, 0.0, 0.0, new int[0]);
                  }
               }
            }

            if (var13 > 0 && this.j.nextInt(3) < this.M++) {
               this.M = 0;
               if (var9 > var5.o() + 1 && var4.getPrecipitationHeight(var5.n(), var5.p()) > ns.d(var5.o())) {
                  this.h.f.a(var7, var9, var11, "ambient.weather.rain", 0.1F, 0.5F, false);
               } else {
                  this.h.f.a(var7, var9, var11, "ambient.weather.rain", 0.2F, 1.0F, false);
               }
            }
         }
      }
   }

   protected void c(float var1) {
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().isWeather().booleanValue()) {
         abU var2 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
         float var3 = this.h.f.j(var1);
         if (var3 > 0.0F) {
            if (Config.isRainOff()) {
               return;
            }

            this.i();
            pk var4 = this.h.ac();
            bdb var5 = this.h.f;
            int var6 = ns.c(var4.s);
            int var7 = ns.c(var4.t);
            int var8 = ns.c(var4.u);
            bfx var9 = bfx.a();
            bfd var10 = var9.c();
            bfl.p();
            GL11.glNormal3f(0.0F, 1.0F, 0.0F);
            bfl.l();
            bfl.a(770, 771, 1, 0);
            bfl.a(516, 0.1F);
            double var11 = var4.P + (var4.s - var4.P) * var1;
            double var13 = var4.Q + (var4.t - var4.Q) * var1;
            double var15 = var4.R + (var4.u - var4.R) * var1;
            int var17 = ns.c(var13);
            byte var18 = 5;
            if (Config.isRainFancy()) {
               var18 = 10;
            }

            byte var19 = -1;
            float var20 = this.m + var1;
            var10.c(-var11, -var13, -var15);
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            cj.a var21 = new cj.a();

            for (int var22 = var8 - var18; var22 <= var8 + var18; var22++) {
               for (int var23 = var6 - var18; var23 <= var6 + var18; var23++) {
                  int var24 = (var22 - var8 + 16) * 32 + var23 - var6 + 16;
                  double var25 = this.N[var24] * 0.5;
                  double var27 = this.O[var24] * 0.5;
                  var21.c(var23, 0, var22);
                  ady var29 = var5.b(var21);
                  if (var29.e() || var29.d() || var2.asl()) {
                     aCN var30 = var2.ask();
                     float var31 = var30.bqZ();
                     float var32 = var30.bra();
                     float var33 = var30.brb();
                     if (var30.brj()) {
                        var31 = (net.badlion.clientcommon.util.W.getChromaColor(var30.brd(), var23, var22) >> 16 & 0xFF) / 255.0F;
                        var32 = (net.badlion.clientcommon.util.W.getChromaColor(var30.brd(), var22, var23) >> 8 & 0xFF) / 255.0F;
                        var33 = (net.badlion.clientcommon.util.W.getChromaColor(var30.brd(), var23, var22) & 0xFF) / 255.0F;
                     }

                     int var34 = var5.getPrecipitationHeight(var23, var22);
                     int var35 = var7 - var18;
                     int var36 = var7 + var18;
                     if (var35 < var34) {
                        var35 = var34;
                     }

                     if (var36 < var34) {
                        var36 = var34;
                     }

                     int var37 = var34;
                     if (var34 < var17) {
                        var37 = var17;
                     }

                     if (var35 != var36) {
                        this.j.setSeed(var23 * var23 * 3121 + var23 * 45238971 ^ var22 * var22 * 418711 + var22 * 13761);
                        var21.c(var23, var35, var22);
                        float var38 = var29.a(var21);
                        if ((var2.aso() || !(var5.v().a(var38, var34) >= 0.15F)) && !var2.asn()) {
                           if (var19 != 1) {
                              if (var19 >= 0) {
                                 var9.b();
                              }

                              var19 = 1;
                              this.h.P().a(g);
                              var10.a(7, bms.d);
                           }

                           double var54 = ((this.m & 511) + var1) / 512.0F;
                           double var55 = this.j.nextDouble() + var20 * 0.01 * (float)this.j.nextGaussian();
                           double var56 = this.j.nextDouble() + var20 * (float)this.j.nextGaussian() * 0.001;
                           double var57 = var23 + 0.5F - var4.s;
                           double var59 = var22 + 0.5F - var4.u;
                           float var60 = ns.a(var57 * var57 + var59 * var59) / var18;
                           float var50 = ((1.0F - var60 * var60) * 0.3F + 0.5F) * var3;
                           var21.c(var23, var37, var22);
                           int var51 = (var5.b(var21, 0) * 3 + 15728880) / 4;
                           int var52 = var51 >> 16 & 65535;
                           int var53 = var51 & 65535;
                           var50 *= var30.getAlpha();
                           var10.b(var23 - var25 + 0.5, (double)var35, var22 - var27 + 0.5)
                              .a(0.0 + var55, var35 * 0.25 + var54 + var56)
                              .a(var31, var32, var33, var50)
                              .a(var52, var53)
                              .d();
                           var10.b(var23 + var25 + 0.5, (double)var35, var22 + var27 + 0.5)
                              .a(1.0 + var55, var35 * 0.25 + var54 + var56)
                              .a(var31, var32, var33, var50)
                              .a(var52, var53)
                              .d();
                           var10.b(var23 + var25 + 0.5, (double)var36, var22 + var27 + 0.5)
                              .a(1.0 + var55, var36 * 0.25 + var54 + var56)
                              .a(var31, var32, var33, var50)
                              .a(var52, var53)
                              .d();
                           var10.b(var23 - var25 + 0.5, (double)var36, var22 - var27 + 0.5)
                              .a(0.0 + var55, var36 * 0.25 + var54 + var56)
                              .a(var31, var32, var33, var50)
                              .a(var52, var53)
                              .d();
                        } else {
                           if (var19 != 0) {
                              if (var19 >= 0) {
                                 var9.b();
                              }

                              var19 = 0;
                              this.h.P().a(f);
                              var10.a(7, bms.d);
                           }

                           double var39 = ((double)(this.m + var23 * var23 * 3121 + var23 * 45238971 + var22 * var22 * 418711 + var22 * 13761 & 31) + var1)
                              / 32.0
                              * (3.0 + this.j.nextDouble());
                           double var41 = var23 + 0.5F - var4.s;
                           double var43 = var22 + 0.5F - var4.u;
                           float var45 = ns.a(var41 * var41 + var43 * var43) / var18;
                           float var46 = ((1.0F - var45 * var45) * 0.5F + 0.5F) * var3;
                           var21.c(var23, var37, var22);
                           int var47 = var5.b(var21, 0);
                           int var48 = var47 >> 16 & 65535;
                           int var49 = var47 & 65535;
                           var46 *= var30.getAlpha();
                           var10.b(var23 - var25 + 0.5, (double)var35, var22 - var27 + 0.5)
                              .a(0.0, var35 * 0.25 + var39)
                              .a(var31, var32, var33, var46)
                              .a(var48, var49)
                              .d();
                           var10.b(var23 + var25 + 0.5, (double)var35, var22 + var27 + 0.5)
                              .a(1.0, var35 * 0.25 + var39)
                              .a(var31, var32, var33, var46)
                              .a(var48, var49)
                              .d();
                           var10.b(var23 + var25 + 0.5, (double)var36, var22 + var27 + 0.5)
                              .a(1.0, var36 * 0.25 + var39)
                              .a(var31, var32, var33, var46)
                              .a(var48, var49)
                              .d();
                           var10.b(var23 - var25 + 0.5, (double)var36, var22 - var27 + 0.5)
                              .a(0.0, var36 * 0.25 + var39)
                              .a(var31, var32, var33, var46)
                              .a(var48, var49)
                              .d();
                        }
                     }
                  }
               }
            }

            if (var19 >= 0) {
               var9.b();
            }

            var10.c(0.0, 0.0, 0.0);
            bfl.o();
            bfl.k();
            bfl.a(516, 0.1F);
            this.h();
         }
      }
   }

   public void j() {
      avr var1 = new avr(this.h);
      bfl.m(256);
      bfl.n(5889);
      bfl.D();
      bfl.a(0.0, var1.c(), var1.d(), 0.0, 1000.0, 3000.0);
      bfl.n(5888);
      bfl.D();
      bfl.b(0.0F, 0.0F, -2000.0F);
   }

   private void i(float var1) {
      bdb var2 = this.h.f;
      pk var3 = this.h.ac();
      float var4 = 0.25F + 0.75F * this.h.t.c / 32.0F;
      var4 = 1.0F - (float)Math.pow(var4, 0.25);
      aui var5 = this.getSkyColor(var2, var1);
      float var6 = (float)var5.a;
      float var7 = (float)var5.b;
      float var8 = (float)var5.c;
      aui var9 = this.getFogColor(var1);
      this.Q = (float)var9.a;
      this.R = (float)var9.b;
      this.S = (float)var9.c;
      if (aK.bew().bev()) {
         bfl.a(this.Q, this.R, this.S, 0.0F);
      } else {
         abS var10 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
         if ((!var10.isEnabled() || var10.ash() == net.badlion.a.abS.a.REGULAR) && this.h.t.c >= 4) {
            double var11 = -1.0;
            aui var13 = ns.a(var2.d(var1)) > 0.0F ? new aui(var11, 0.0, 0.0) : new aui(1.0, 0.0, 0.0);
            float var14 = (float)var3.d(var1).b(var13);
            if (var14 < 0.0F) {
               var14 = 0.0F;
            }

            if (var14 > 0.0F) {
               float[] var15 = var2.t.a(var2.c(var1), var1);
               if (var15 != null) {
                  var14 *= var15[3];
                  this.Q = this.Q * (1.0F - var14) + var15[0] * var14;
                  this.R = this.R * (1.0F - var14) + var15[1] * var14;
                  this.S = this.S * (1.0F - var14) + var15[2] * var14;
               }
            }
         }

         this.Q = this.Q + (var6 - this.Q) * var4;
         this.R = this.R + (var7 - this.R) * var4;
         this.S = this.S + (var8 - this.S) * var4;
         float var21 = var2.j(var1);
         if (var21 > 0.0F) {
            float var12 = 1.0F - var21 * 0.5F;
            float var23 = 1.0F - var21 * 0.4F;
            this.Q *= var12;
            this.R *= var12;
            this.S *= var23;
         }

         float var22 = var2.h(var1);
         if (var22 > 0.0F) {
            float var24 = 1.0F - var22 * 0.5F;
            this.Q *= var24;
            this.R *= var24;
            this.S *= var24;
         }

         afh var25 = auz.a(this.h.f, var3, var1);
         if (this.B) {
            aui var27 = var2.e(var1);
            this.Q = (float)var27.a;
            this.R = (float)var27.b;
            this.S = (float)var27.c;
         } else if (var25.t() == arm.h) {
            float var28 = ack.a(var3) * 0.2F;
            var28 = Config.limit(var28, 0.0F, 0.6F);
            if (var3 instanceof pr && ((pr)var3).a(pe.o)) {
               var28 = var28 * 0.3F + 0.6F;
            }

            this.Q = 0.02F + var28;
            this.R = 0.02F + var28;
            this.S = 0.2F + var28;
            aui var32 = CustomColors.getUnderwaterColor(this.h.f, this.h.ac().s, this.h.ac().t + 1.0, this.h.ac().u);
            if (var32 != null) {
               this.Q = (float)var32.a;
               this.R = (float)var32.b;
               this.S = (float)var32.c;
            }
         } else if (var25.t() == arm.i) {
            this.Q = 0.6F;
            this.R = 0.1F;
            this.S = 0.0F;
            aui var30 = CustomColors.getUnderlavaColor(this.h.f, this.h.ac().s, this.h.ac().t + 1.0, this.h.ac().u);
            if (var30 != null) {
               this.Q = (float)var30.a;
               this.R = (float)var30.b;
               this.S = (float)var30.c;
            }
         }

         float var31 = this.T + (this.U - this.T) * var1;
         this.Q *= var31;
         this.R *= var31;
         this.S *= var31;
         double var33 = (var3.Q + (var3.t - var3.Q) * var1) * var2.t.j();
         if (var3 instanceof pr && ((pr)var3).a(pe.q)) {
            int var17 = ((pr)var3).b(pe.q).b();
            if (var17 < 20) {
               var33 *= 1.0F - var17 / 20.0F;
            } else {
               var33 = 0.0;
            }
         }

         if (var33 < 1.0) {
            if (var33 < 0.0) {
               var33 = 0.0;
            }

            var33 *= var33;
            this.Q = (float)(this.Q * var33);
            this.R = (float)(this.R * var33);
            this.S = (float)(this.S * var33);
         }

         if (this.z > 0.0F) {
            float var35 = this.A + (this.z - this.A) * var1;
            this.Q = this.Q * (1.0F - var35) + this.Q * 0.7F * var35;
            this.R = this.R * (1.0F - var35) + this.R * 0.6F * var35;
            this.S = this.S * (1.0F - var35) + this.S * 0.6F * var35;
         }

         if (var3 instanceof pr && ((pr)var3).a(pe.r)) {
            float var36 = this.a((pr)var3, var1);
            float var18 = 1.0F / this.Q;
            if (var18 > 1.0F / this.R) {
               var18 = 1.0F / this.R;
            }

            if (var18 > 1.0F / this.S) {
               var18 = 1.0F / this.S;
            }

            if (Float.isInfinite(var18)) {
               var18 = Math.nextAfter(var18, 0.0);
            }

            this.Q = this.Q * (1.0F - var36) + this.Q * var18 * var36;
            this.R = this.R * (1.0F - var36) + this.R * var18 * var36;
            this.S = this.S * (1.0F - var36) + this.S * var18 * var36;
         }

         if (this.h.t.e) {
            float var37 = (this.Q * 30.0F + this.R * 59.0F + this.S * 11.0F) / 100.0F;
            float var38 = (this.Q * 30.0F + this.R * 70.0F) / 100.0F;
            float var19 = (this.Q * 30.0F + this.S * 70.0F) / 100.0F;
            this.Q = var37;
            this.R = var38;
            this.S = var19;
         }

         Shaders.setClearColor(this.Q, this.R, this.S, 0.0F);
      }
   }

   private void a(int var1, float var2) {
      this.fogStandard = false;
      pk var3 = this.h.ac();
      boolean var4 = false;
      if (var3 instanceof wn) {
         var4 = ((wn)var3).bA.d;
      }

      VQ.y(this.Q, this.R, this.S, 1.0F);
      GL11.glFog(2918, this.a(this.Q, this.R, this.S, 1.0F));
      GL11.glNormal3f(0.0F, -1.0F, 0.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      afh var5 = auz.a(this.h.f, var3, var2);
      float var6 = -1.0F;
      if (var6 >= 0.0F) {
         bfl.a(var6);
      } else if (var3 instanceof pr && ((pr)var3).a(pe.q)) {
         float var11 = 5.0F;
         int var8 = ((pr)var3).b(pe.q).b();
         if (var8 < 20) {
            var11 = 5.0F + (this.k - 5.0F) * (1.0F - var8 / 20.0F);
         }

         bfl.d(9729);
         if (var1 == -1) {
            bfl.b(0.0F);
            bfl.c(var11 * 0.8F);
         } else {
            bfl.b(var11 * 0.25F);
            bfl.c(var11);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance && Config.isFogFancy()) {
            GL11.glFogi(34138, 34139);
         }
      } else if (this.B) {
         bfl.d(2048);
         bfl.a(0.1F);
      } else if (var5.t() == arm.h) {
         Wrapper.getInstance().getActiveModProfile().getClearWater().setupWaterFog(var3);
      } else if (var5.t() == arm.i) {
         bfl.d(2048);
         bfl.a(2.0F);
      } else {
         float var7 = this.k;
         var7 = aK.bew().dr(var7);
         this.fogStandard = true;
         bfl.d(9729);
         if (var1 == -1) {
            bfl.b(0.0F);
            bfl.c(var7);
         } else {
            bfl.b(aK.bew().dq(var7 * Config.getFogStart()));
            bfl.c(var7);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance) {
            if (Config.isFogFancy()) {
               GL11.glFogi(34138, 34139);
            }

            if (Config.isFogFast()) {
               GL11.glFogi(34138, 34140);
            }
         }

         if (this.h.f.t.b((int)var3.s, (int)var3.u)) {
            bfl.b(aK.bew().ds(var7));
            bfl.c(aK.bew().dt(var7));
         }
      }

      bfl.g();
      bfl.m();
      bfl.a(1028, 4608);
   }

   private FloatBuffer a(float var1, float var2, float var3, float var4) {
      if (Config.isShaders()) {
         Shaders.setFogColor(var1, var2, var3);
      }

      ((Buffer)this.P).clear();
      this.P.put(var1).put(var2).put(var3).put(var4);
      ((Buffer)this.P).flip();
      return this.P;
   }

   public avq k() {
      return this.l;
   }

   private void waitForServerThread() {
      this.serverWaitTimeCurrent = 0;
      if (!Config.isSmoothWorld() || !Config.isSingleProcessor()) {
         this.lastServerTime = 0L;
         this.lastServerTicks = 0;
      } else if (this.h.E()) {
         bpo var1 = this.h.G();
         if (var1 != null) {
            boolean var2 = this.h.V();
            if (!var2 && !(this.h.m instanceof axs)) {
               if (this.serverWaitTime > 0) {
                  Lagometer.timerServer.start();
                  Config.sleep(this.serverWaitTime);
                  Lagometer.timerServer.end();
                  this.serverWaitTimeCurrent = this.serverWaitTime;
               }

               long var3 = System.nanoTime() / 1000000L;
               if (this.lastServerTime != 0L && this.lastServerTicks != 0) {
                  long var5 = var3 - this.lastServerTime;
                  if (var5 < 0L) {
                     this.lastServerTime = var3;
                     var5 = 0L;
                  }

                  if (var5 >= 50L) {
                     this.lastServerTime = var3;
                     int var7 = var1.at();
                     int var8 = var7 - this.lastServerTicks;
                     if (var8 < 0) {
                        this.lastServerTicks = var7;
                        var8 = 0;
                     }

                     if (var8 < 1 && this.serverWaitTime < 100) {
                        this.serverWaitTime += 2;
                     }

                     if (var8 > 1 && this.serverWaitTime > 0) {
                        this.serverWaitTime--;
                     }

                     this.lastServerTicks = var7;
                  }
               } else {
                  this.lastServerTime = var3;
                  this.lastServerTicks = var1.at();
                  this.avgServerTickDiff = 1.0F;
                  this.avgServerTimeDiff = 50.0F;
               }
            } else {
               if (this.h.m instanceof axs) {
                  Config.sleep(20L);
               }

               this.lastServerTime = 0L;
               this.lastServerTicks = 0;
            }
         }
      }
   }

   private void frameInit() {
      GlErrors.frameStart();
      if (!this.initialized) {
         ReflectorResolver.resolve();
         TextureUtils.registerResourceListener();
         if (Config.getBitsOs() == 64 && Config.getBitsJre() == 32) {
            Config.setNotify64BitJava(true);
         }

         this.initialized = true;
      }

      Config.checkDisplayMode();
      bdb var1 = this.h.f;
      if (var1 != null) {
         if (Config.getNewRelease() != null) {
            String var2 = "HD_U".replace("HD_U", "HD Ultra").replace("L", "Light");
            String var3 = var2 + " " + Config.getNewRelease();
            fa var4 = new fa(bnq.a("of.message.newVersion", new Object[]{"§n" + var3 + "§r"}));
            var4.a(new ez().a(new et(et.a.a, "https://optifine.net/downloads")));
            this.h.q.d().a(var4);
            Config.setNewRelease((String)null);
         }

         if (Config.isNotify64BitJava()) {
            Config.setNotify64BitJava(false);
            fa var5 = new fa(bnq.a("of.message.java64Bit", new Object[0]));
            this.h.q.d().a(var5);
         }
      }

      if (this.h.m instanceof aya) {
         this.updateMainMenu((aya)this.h.m);
      }

      if (this.updatedWorld != var1) {
         RandomEntities.worldChanged(this.updatedWorld, var1);
         Config.updateThreadPriorities();
         this.lastServerTime = 0L;
         this.lastServerTicks = 0;
         this.updatedWorld = var1;
      }

      if (!this.setFxaaShader(Shaders.configAntialiasingLevel)) {
         Shaders.configAntialiasingLevel = 0;
      }

      if (this.h.m != null && this.h.m.getClass() == awv.class) {
         this.h.a(new GuiChatOF((awv)this.h.m));
      }
   }

   private void frameFinish() {
      if (this.h.f != null
         && Config.isShowGlErrors()
         && TimedEvent.isActive("CheckGlErrorFrameFinish", 10000L)
         && Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getCheckGlError().isTrue()) {
         int var1 = bfl.glGetError();
         if (var1 != 0 && GlErrors.isEnabled(var1)) {
            String var2 = Config.getGlErrorString(var1);
            fa var3 = new fa(bnq.a("of.message.openglError", new Object[]{var1, var2}));
            this.h.q.d().a(var3);
         }
      }
   }

   private void updateMainMenu(aya var1) {
      try {
         String var2 = null;
         Calendar var3 = Calendar.getInstance();
         var3.setTime(new Date());
         int var4 = var3.get(5);
         int var5 = var3.get(2) + 1;
         if (var4 == 8 && var5 == 4) {
            var2 = "Happy birthday, OptiFine!";
         }

         if (var4 == 14 && var5 == 8) {
            var2 = "Happy birthday, sp614x!";
         }

         if (var2 == null) {
            return;
         }

         Reflector.setFieldValue(var1, Reflector.GuiMainMenu_splashText, var2);
      } catch (Throwable var6) {
      }
   }

   public boolean setFxaaShader(int var1) {
      if (!bqs.i()) {
         return false;
      } else if (this.aa != null && this.aa != this.fxaaShaders[2] && this.aa != this.fxaaShaders[4]) {
         return true;
      } else if (var1 != 2 && var1 != 4) {
         if (this.aa == null) {
            return true;
         } else {
            this.aa.a();
            this.aa = null;
            return true;
         }
      } else if (this.aa != null && this.aa == this.fxaaShaders[var1]) {
         return true;
      } else if (this.h.f == null) {
         return true;
      } else {
         this.a(new jy("shaders/post/fxaa_of_" + var1 + "x.json"));
         this.fxaaShaders[var1] = this.aa;
         return this.ad;
      }
   }

   private void checkLoadVisibleChunks(pk var1, float var2, bia var3, boolean var4) {
      int var5 = 201435902;
      if (this.loadVisibleChunks) {
         this.loadVisibleChunks = false;
         this.loadAllVisibleChunks(var1, var2, var3, var4);
         this.h.q.d().c(var5);
      }

      if (Keyboard.isKeyDown(61) && Keyboard.isKeyDown(38)) {
         if (this.h.m != null) {
            return;
         }

         this.loadVisibleChunks = true;
         fa var6 = new fa(bnq.a("of.message.loadingVisibleChunks", new Object[0]));
         this.h.q.d().a(var6, var5);
      }
   }

   private void loadAllVisibleChunks(pk var1, double var2, bia var4, boolean var5) {
      int var6 = this.h.t.ofChunkUpdates;
      boolean var7 = this.h.t.ofLazyChunkLoading;

      try {
         this.h.t.ofChunkUpdates = 1000;
         this.h.t.ofLazyChunkLoading = false;
         bfr var8 = Config.getRenderGlobal();
         int var9 = var8.getCountLoadedChunks();
         long var10 = System.currentTimeMillis();
         Config.dbg("Loading visible chunks");
         long var12 = System.currentTimeMillis() + 5000L;
         int var14 = 0;
         boolean var15 = false;
         var8.forciblyLoading = true;

         do {
            var15 = false;

            for (int var16 = 0; var16 < 100; var16++) {
               var8.ac = true;
               var8.a(var1, var2, var4, this.ae++, var5);
               if (!var8.hasNoChunkUpdates()) {
                  var15 = true;
               }

               var14 += var8.getCountChunksToUpdate();

               while (!var8.hasNoChunkUpdates()) {
                  var8.a(System.nanoTime() + 1000000000L);
               }

               var14 -= var8.getCountChunksToUpdate();
               if (!var15) {
                  break;
               }
            }

            if (var8.getCountLoadedChunks() != var9) {
               var15 = true;
               var9 = var8.getCountLoadedChunks();
            }

            if (System.currentTimeMillis() > var12) {
               Config.log("Chunks loaded: " + var14);
               var12 = System.currentTimeMillis() + 5000L;
            }
         } while (var15);

         Config.log("Chunks loaded: " + var14);
         Config.log("Finished loading visible chunks");
         bht.a = 0;
      } finally {
         this.h.t.ofChunkUpdates = var6;
         this.h.t.ofLazyChunkLoading = var7;
         this.h.g.forciblyLoading = false;
      }
   }

   private aui getFogColor(float var1) {
      aCN var2 = aK.bew().beu();
      if (var2 != null) {
         return new aui(var2.bqZ(), var2.bra(), var2.brb());
      } else {
         abS var3 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
         bdb var4 = this.h.f;
         pk var5 = this.h.ac();
         if (var5 == null) {
            return new aui(1.0, 1.0, 1.0);
         } else if (var3.isEnabled() && var4.t.q() == 0) {
            if (var3.ash() == net.badlion.a.abS.a.NETHER) {
               return new ann().b(var4.c(var1), var1);
            } else if (var3.ash() == net.badlion.a.abS.a.REGULAR) {
               return new ano().b(var4.c(var1), var1);
            } else if (var3.ash() == net.badlion.a.abS.a.END) {
               return new anp().b(var4.c(var1), var1);
            } else {
               aui var7 = var4.f(var1);
               return CustomColors.getWorldFogColor(var7, var4, var5, var1);
            }
         } else {
            aui var6 = var4.f(var1);
            return CustomColors.getWorldFogColor(var6, var4, var5, var1);
         }
      }
   }

   private aui getSkyColor(adm var1, float var2) {
      abS var3 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
      pk var4 = this.h.ac();
      if (var4 == null) {
         return new aui(1.0, 1.0, 1.0);
      } else if (var3.isEnabled() && var1.t.q() == 0) {
         if (var3.ash() == net.badlion.a.abS.a.NETHER) {
            return new aui(0.0, 0.0, 0.0);
         } else {
            aui var6 = var1.a(var4, var2);
            return CustomColors.getWorldSkyColor(var6, var1, var4, var2);
         }
      } else {
         aui var5 = var1.a(var4, var2);
         return CustomColors.getWorldSkyColor(var5, var1, var4, var2);
      }
   }
}
