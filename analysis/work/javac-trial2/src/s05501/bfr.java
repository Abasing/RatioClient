import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import net.badlion.a.LE;
import net.badlion.a.Mx;
import net.badlion.a.P;
import net.badlion.a.X;
import net.badlion.a.XG;
import net.badlion.a.aKl;
import net.badlion.a.aQl;
import net.badlion.a.aQt;
import net.badlion.a.aS;
import net.badlion.a.abS;
import net.badlion.a.agf;
import net.badlion.a.ais;
import net.badlion.a.ana;
import net.badlion.a.anb;
import net.badlion.a.asw;
import net.badlion.a.awC;
import net.badlion.a.awE;
import net.badlion.a.cI;
import net.badlion.a.db;
import net.badlion.a.dt;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.misc.BlockOverlay;
import net.badlion.clientcommon.hooks.d;
import net.badlion.clientcommon.manager.buffer.c;
import net.badlion.clientcommon.util.h;
import net.badlion.clientcommon.util.v;
import net.optifine.CustomColors;
import net.optifine.CustomSky;
import net.optifine.DynamicLights;
import net.optifine.Lagometer;
import net.optifine.RandomEntities;
import net.optifine.SmartAnimations;
import net.optifine.model.BlockModelUtils;
import net.optifine.reflect.Reflector;
import net.optifine.render.ChunkVisibility;
import net.optifine.render.CloudRenderer;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersRender;
import net.optifine.shaders.ShadowUtils;
import net.optifine.shaders.gui.GuiShaderOptions;
import net.optifine.util.ChunkUtils;
import net.optifine.util.RenderChunkUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3i;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class bfr implements ado, bnj {
   private static final Logger b = LogManager.getLogger();
   private static final jy c = new jy("textures/environment/moon_phases.png");
   private static final jy d = new jy("textures/environment/sun.png");
   private static final jy e = new jy("textures/environment/clouds.png");
   private static final jy f = new jy("textures/environment/end_sky.png");
   private static final jy g = new jy("textures/misc/forcefield.png");
   public final ave h;
   private final bmj i;
   private final biu j;
   private bdb k;
   public Set<bht> l = Sets.newLinkedHashSet();
   private List<bfr.a> m = Lists.newArrayListWithCapacity(69696);
   private final Set<akw> n = Sets.newHashSet();
   public bga o;
   private int p = -1;
   private int q = -1;
   private int r = -1;
   private bmu s;
   private bmt t;
   private bmt u;
   private bmt v;
   private int w;
   public final Map<Integer, kw> x = Maps.newHashMap();
   private final Map<cj, bpj> y = Maps.newHashMap();
   private final bmi[] z = new bmi[10];
   private bfw A;
   private blr B;
   private double C = Double.MIN_VALUE;
   private double D = Double.MIN_VALUE;
   private double E = Double.MIN_VALUE;
   private int F = Integer.MIN_VALUE;
   private int G = Integer.MIN_VALUE;
   private int H = Integer.MIN_VALUE;
   private double I = Double.MIN_VALUE;
   private double J = Double.MIN_VALUE;
   private double K = Double.MIN_VALUE;
   private double L = Double.MIN_VALUE;
   private double M = Double.MIN_VALUE;
   private final bho N = new bho();
   private bfh O;
   private int P = -1;
   private int Q = 2;
   private int R;
   private int S;
   private int T;
   private boolean U = false;
   private bid V;
   private final Vector4f[] W = new Vector4f[8];
   private final bqr X = new bqr();
   private boolean Y = false;
   bhu a;
   private double Z;
   private double aa;
   private double ab;
   public boolean ac = true;
   private CloudRenderer cloudRenderer;
   public pk renderedEntity;
   public Set chunksToResortTransparency = new LinkedHashSet();
   public Set chunksToUpdateForced = new LinkedHashSet();
   private Deque visibilityDeque = new ArrayDeque();
   private List<bfr.a> renderInfosEntities = new ArrayList<>(1024);
   private List<bfr.a> renderInfosTileEntities = new ArrayList<>(1024);
   private List renderInfosNormal = new ArrayList(1024);
   private List renderInfosEntitiesNormal = new ArrayList(1024);
   private List renderInfosTileEntitiesNormal = new ArrayList(1024);
   private List renderInfosShadow = new ArrayList(1024);
   private List renderInfosEntitiesShadow = new ArrayList(1024);
   private List renderInfosTileEntitiesShadow = new ArrayList(1024);
   private int renderDistance = 0;
   private int renderDistanceSq = 0;
   private static final Set SET_ALL_FACINGS = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(cq.n)));
   private int countTileEntitiesRendered;
   private amv worldChunkProvider = null;
   private nq worldChunkProviderMap = null;
   private int countLoadedChunksPrev = 0;
   private RenderEnv renderEnv = new RenderEnv(afi.a.Q(), new cj(0, 0, 0));
   public boolean renderOverlayDamaged = false;
   public boolean renderOverlayEyes = false;
   private boolean firstWorldLoad = false;
   private static int renderEntitiesCounter = 0;
   public c tileEntityData;
   public boolean renderingTileEntities = false;
   public boolean forciblyLoading;

   public bfr(ave var1) {
      this.cloudRenderer = new CloudRenderer(var1);
      this.h = var1;
      this.j = var1.af();
      this.i = var1.P();
      this.i.a(g);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      bfl.i(0);
      this.n();
      this.Y = bqs.f();
      if (this.Y) {
         this.O = new bfy();
         this.a = new bhv();
      } else {
         this.O = new bft();
         this.a = new bhr();
      }

      this.s = new bmu();
      this.s.a(new bmv(0, bmv.a.a, bmv.b.a, 3));
      this.q();
      this.p();
      this.o();
      if (aKl.cKt) {
         this.tileEntityData = new c("te-vbo", false);
      }
   }

   public void a(bni var1) {
      db.jo.Qi();
      this.n();
   }

   private void n() {
      bmh var1 = this.h.T();

      for (int var2 = 0; var2 < this.z.length; var2++) {
         this.z[var2] = var1.a("minecraft:blocks/destroy_stage_" + var2);
      }
   }

   public void b() {
      if (bqs.O) {
         if (blu.b() == null) {
            blu.a();
         }

         jy var1 = new jy("shaders/post/entity_outline.json");

         try {
            this.B = new blr(this.h.P(), this.h.Q(), this.h.b(), var1);
            this.B.a(this.h.d, this.h.e);
            this.A = this.B.a("final");
         } catch (IOException var3) {
            b.warn("Failed to load shader: " + var1, var3);
            this.B = null;
            this.A = null;
         } catch (JsonSyntaxException var4) {
            b.warn("Failed to load shader: " + var1, var4);
            this.B = null;
            this.A = null;
         }
      } else {
         this.B = null;
         this.A = null;
      }
   }

   public void c() {
      if (this.d()) {
         bfl.l();
         bfl.a(770, 771, 0, 1);
         this.A.a(this.h.d, this.h.e, false);
         bfl.k();
         bfl.j();
      }
   }

   protected boolean d() {
      if (Config.isFastRender() || Config.isShaders() || Config.isAntialiasing()) {
         return false;
      } else if (this.A == null || this.B == null || this.h.h == null) {
         return false;
      } else if (!asw.isOnSkyblock()) {
         return this.h.h.v() && this.h.t.ar.d();
      } else {
         ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         return var1.isEnabled() && (var1.aCy() || var1.glowingDungeonTeammates.isTrue() || var1.realLividTracker.isTrue());
      }
   }

   private void o() {
      bfx var1 = bfx.a();
      bfd var2 = var1.c();
      if (this.v != null) {
         this.v.c();
      }

      if (this.r >= 0) {
         avd.b(this.r);
         this.r = -1;
      }

      if (this.Y) {
         this.v = new bmt(this.s);
         this.a(var2, -16.0F, true);
         var2.e();
         var2.b();
         this.v.a(var2.f());
      } else {
         this.r = avd.a(1);
         GL11.glNewList(this.r, 4864);
         this.a(var2, -16.0F, true);
         var1.b();
         GL11.glEndList();
      }
   }

   private void p() {
      bfx var1 = bfx.a();
      bfd var2 = var1.c();
      if (this.u != null) {
         this.u.c();
      }

      if (this.q >= 0) {
         avd.b(this.q);
         this.q = -1;
      }

      if (this.Y) {
         this.u = new bmt(this.s);
         this.a(var2, 16.0F, false);
         var2.e();
         var2.b();
         this.u.a(var2.f());
      } else {
         this.q = avd.a(1);
         GL11.glNewList(this.q, 4864);
         this.a(var2, 16.0F, false);
         var1.b();
         GL11.glEndList();
      }
   }

   private void a(bfd var1, float var2, boolean var3) {
      byte var4 = 64;
      byte var5 = 6;
      var1.a(7, bms.e);
      int var6 = (this.renderDistance / 64 + 1) * 64 + 64;

      for (int var7 = -var6; var7 <= var6; var7 += 64) {
         for (int var8 = -var6; var8 <= var6; var8 += 64) {
            float var9 = var7;
            float var10 = var7 + 64;
            if (var3) {
               var10 = var7;
               var9 = var7 + 64;
            }

            var1.b((double)var9, (double)var2, (double)var8).d();
            var1.b((double)var10, (double)var2, (double)var8).d();
            var1.b((double)var10, (double)var2, (double)(var8 + 64)).d();
            var1.b((double)var9, (double)var2, (double)(var8 + 64)).d();
         }
      }
   }

   private void q() {
      bfx var1 = bfx.a();
      bfd var2 = var1.c();
      if (this.t != null) {
         this.t.c();
      }

      if (this.p >= 0) {
         avd.b(this.p);
         this.p = -1;
      }

      if (this.Y) {
         this.t = new bmt(this.s);
         this.a(var2);
         var2.e();
         var2.b();
         this.t.a(var2.f());
      } else {
         this.p = avd.a(1);
         bfl.E();
         GL11.glNewList(this.p, 4864);
         this.a(var2);
         var1.b();
         GL11.glEndList();
         bfl.F();
      }
   }

   private void a(bfd var1) {
      Random var2 = new Random(10842L);
      var1.a(7, bms.e);

      for (int var3 = 0; var3 < 1500; var3++) {
         double var4 = var2.nextFloat() * 2.0F - 1.0F;
         double var6 = var2.nextFloat() * 2.0F - 1.0F;
         double var8 = var2.nextFloat() * 2.0F - 1.0F;
         double var10 = 0.15F + var2.nextFloat() * 0.1F;
         double var12 = var4 * var4 + var6 * var6 + var8 * var8;
         if (var12 < 1.0 && var12 > 0.01) {
            var12 = 1.0 / Math.sqrt(var12);
            var4 *= var12;
            var6 *= var12;
            var8 *= var12;
            double var14 = var4 * 100.0;
            double var16 = var6 * 100.0;
            double var18 = var8 * 100.0;
            double var20 = Math.atan2(var4, var8);
            double var22 = Math.sin(var20);
            double var24 = Math.cos(var20);
            double var26 = Math.atan2(Math.sqrt(var4 * var4 + var8 * var8), var6);
            double var28 = Math.sin(var26);
            double var30 = Math.cos(var26);
            double var32 = var2.nextDouble() * Math.PI * 2.0;
            double var34 = Math.sin(var32);
            double var36 = Math.cos(var32);

            for (int var38 = 0; var38 < 4; var38++) {
               double var39 = 0.0;
               double var41 = ((var38 & 2) - 1) * var10;
               double var43 = ((var38 + 1 & 2) - 1) * var10;
               double var45 = 0.0;
               double var47 = var41 * var36 - var43 * var34;
               double var49 = var43 * var36 + var41 * var34;
               double var51 = var47 * var28 + 0.0 * var30;
               double var53 = 0.0 * var28 - var47 * var30;
               double var55 = var53 * var22 - var49 * var24;
               double var57 = var49 * var22 + var53 * var24;
               var1.b(var14 + var55, var16 + var51, var18 + var57).d();
            }
         }
      }
   }

   public void a(bdb var1) {
      net.badlion.clientcommon.util.v.a(net.badlion.clientcommon.util.v.b.cDo);
      if (this.k != null) {
         this.k.b(this);
      }

      this.C = Double.MIN_VALUE;
      this.D = Double.MIN_VALUE;
      this.E = Double.MIN_VALUE;
      this.F = Integer.MIN_VALUE;
      this.G = Integer.MIN_VALUE;
      this.H = Integer.MIN_VALUE;
      this.j.a(var1);
      this.k = var1;
      if (Config.isDynamicLights()) {
         DynamicLights.clear();
      }

      ChunkVisibility.reset();
      this.worldChunkProvider = null;
      this.worldChunkProviderMap = null;
      this.renderEnv.reset((alz)null, (cj)null);
      Shaders.checkWorldChanged(this.k);
      if (var1 != null) {
         var1.a(this);
         this.a();
      } else {
         this.l.clear();
         this.clearRenderInfos();
         if (this.o != null) {
            this.o.a();
         }

         this.o = null;
      }
   }

   public void a() {
      if (this.k != null) {
         awC var1 = awE.ckT.getRenderSchematic();
         if (var1 != null) {
            var1.refresh();
         }

         net.badlion.clientcommon.hooks.d.aoA = true;
         this.ac = true;
         afi.t.b(Config.isTreesFancy());
         afi.u.b(Config.isTreesFancy());
         bgf.updateAoLightValue();
         if (Config.isDynamicLights()) {
            DynamicLights.clear();
         }

         SmartAnimations.update();
         this.P = this.h.t.c;
         this.renderDistance = this.P * 16;
         this.renderDistanceSq = this.renderDistance * this.renderDistance;
         boolean var2 = this.Y;
         this.Y = bqs.f();
         if (var2 && !this.Y) {
            this.O = new bft();
            this.a = new bhr();
         } else if (!var2 && this.Y) {
            this.O = new bfy();
            this.a = new bhv();
         }

         this.q();
         this.p();
         this.o();
         if (this.o != null) {
            this.o.a();
         }

         this.e();
         synchronized (this.n) {
            this.n.clear();
         }

         this.o = new bga(this.k, this.h.t.c, this, this.a);
         if (this.k != null) {
            pk var6 = this.h.ac();
            if (var6 != null) {
               this.o.a(var6.s, var6.u);
            }
         }

         this.Q = 2;
      }

      if (this.h.h == null) {
         this.firstWorldLoad = true;
      }
   }

   protected void e() {
      this.l.clear();
      this.N.b();
   }

   public void a(int var1, int var2) {
      if (bqs.O && this.B != null) {
         this.B.a(var1, var2);
      }
   }

   public void a(pk var1, bia var2, float var3) {
      byte var4 = 0;
      if (this.Q > 0) {
         if (var4 > 0) {
            return;
         }

         this.Q--;
      } else {
         double var5 = var1.p + (var1.s - var1.p) * var3;
         double var7 = var1.q + (var1.t - var1.q) * var3;
         double var9 = var1.r + (var1.u - var1.r) * var3;
         this.k.B.a("prepare");
         dt.w("prepare");
         bhc.a.a(this.k, this.h.P(), this.h.k, this.h.ac(), var3);
         this.j.a(this.k, this.h.k, this.h.ac(), this.h.i, this.h.t, var3);
         renderEntitiesCounter++;
         if (var4 == 0) {
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.countTileEntitiesRendered = 0;
         }

         pk var11 = this.h.ac();
         double var12 = var11.P + (var11.s - var11.P) * var3;
         double var14 = var11.Q + (var11.t - var11.Q) * var3;
         double var16 = var11.R + (var11.u - var11.R) * var3;
         bhc.b = var12;
         bhc.c = var14;
         bhc.d = var16;
         this.j.a(var12, var14, var16);
         this.h.o.i();
         dt.x("prepare");
         this.k.B.c("global");
         List var18 = this.k.E();
         this.R = var18.size();
         if (Config.isFogOff() && this.h.o.fogStandard) {
            bfl.n();
         }

         biu var19 = this.j;
         bdb var20 = this.k;
         ave var21 = this.h;
         int var22 = var21.t.aB;
         bew var23 = var21.h;
         dt.w("weather");
         List var24 = var20.k;

         for (int var25 = 0; var25 < var24.size(); var25++) {
            pk var26 = (pk)var24.get(var25);
            this.S++;
            if (var26.h(var5, var7, var9)) {
               var19.a(var26, var3);
            }
         }

         dt.x("weather");
         if (this.d()) {
            bfl.c(519);
            bfl.n();
            this.A.f();
            this.A.a(false);
            var20.B.c("entityOutlines");
            dt.w("outline");
            avc.a();
            var19.c(true);
            boolean var39 = var11 instanceof pr && ((pr)var11).bJ();
            boolean var41 = this.h.t.ar.d();

            for (int var27 = 0; var27 < var18.size(); var27++) {
               pk var28 = (pk)var18.get(var27);
               boolean var29 = var28.h(var5, var7, var9) && (var28.ah || var2.a(var28.aR()) || var28.l == this.h.h);
               if (var29) {
                  boolean var30 = false;
                  if (asw.isOnSkyblock()) {
                     if (!aS.a(var21, var28)) {
                        continue;
                     }

                     var30 = true;
                  } else if (!var41 || !(var28 instanceof wn)) {
                     continue;
                  }

                  if (var28 != var11 || var22 != 0 || var39) {
                     var19.a(var28, var3);
                  }

                  if (var30) {
                     aS.dT();
                  }
               }
            }

            var19.c(false);
            avc.b();
            bfl.a(false);
            this.B.a(var3);
            bfl.e();
            bfl.a(true);
            var21.b().a(false);
            bfl.m();
            bfl.l();
            bfl.g();
            bfl.c(515);
            bfl.j();
            bfl.d();
            dt.x("outline");
         }

         var20.B.c("entities");
         dt.w("entities");
         Mx.Ok().dc(true);
         boolean var40 = Config.isShaders();
         if (var40) {
            Shaders.beginEntities();
         }

         bjg.updateItemRenderDistance();
         boolean var42 = var21.t.i;
         var21.t.i = Config.isDroppedItemsFancy();
         boolean var43 = Shaders.isShadowPass && !var23.v();
         int var44 = this.S;
         boolean var45 = var11 instanceof pr && ((pr)var11).bJ();
         int var46 = 0;

         for (int var31 = var18.size(); var46 < var31; var46++) {
            pk var32 = (pk)var18.get(var46);
            boolean var33;
            if (var22 > 0 && var32 == var11) {
               aug var34 = var32.aR();
               var32.a(var34.a(var34.c(-var32.s + var32.P, -var32.t + var32.Q, -var32.u + var32.R)));
               var33 = var19.a(var32, var2, var5, var7, var9) || var32.l == var23;
               var32.a(var34);
            } else {
               var33 = var19.a(var32, var2, var5, var7, var9) || var32.l == var23;
            }

            if (var33) {
               if ((var32 != var11 || var43 || var22 != 0 || var45)
                  && (var32.t < 0.0 || var32.t >= 256.0 || var20.isBlockLoaded(ns.c(var32.s), ns.c(var32.t), ns.c(var32.u)))) {
                  var44++;
                  this.renderedEntity = var32;
                  if (var40) {
                     Shaders.nextEntity(var32);
                  }

                  var19.a(var32, var3);
                  this.renderedEntity = null;
               }
            } else if (var32 instanceof xd) {
               this.renderedEntity = var32;
               if (var40) {
                  Shaders.nextEntity(var32);
               }

               var19.b(var32, var3);
               this.renderedEntity = null;
            }
         }

         this.S = var44;
         Mx.Ok().render();
         Mx.Ok().dc(false);
         net.badlion.a.X.cY().finish();
         net.badlion.a.P.cV().finish();
         if (!Shaders.isShadowPass) {
            db.getInstance().fc().JM();
         }

         this.h.t.i = var42;
         if (var40) {
            Shaders.endEntities();
            Shaders.beginBlockEntities();
         }

         dt.x("entities");
         this.k.B.c("blockentities");
         avc.b();
         bhj.updateTextRenderDistance();
         dt.w("render-tile-entities");
         this.startTileEntities();

         for (bfr.a var52 : this.renderInfosTileEntities) {
            List var55 = var52.a.g().b();
            if (!var55.isEmpty()) {
               bhc var58 = bhc.a;
               int var60 = 0;

               for (int var35 = var55.size(); var60 < var35; var60++) {
                  akw var36 = (akw)var55.get(var60);
                  if (!(var36 instanceof alo) || !db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getDisableSkulls().getValue()) {
                     if (var40) {
                        Shaders.nextBlockEntity(var36);
                     }

                     var58.a(var36, var3, -1);
                     this.countTileEntitiesRendered++;
                  }
               }
            }
         }

         this.finishTileEntities();
         if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations()) {
            boolean var48 = net.badlion.clientcommon.util.h.cCx;
            net.badlion.clientcommon.util.h.cCx = true;
            db.jn.b(net.badlion.clientcommon.util.bk.b.SIGN);
            net.badlion.clientcommon.util.h.cCx = var48;
         }

         if (db.kH == null) {
            db.kH = new LE();
         }

         if (LE.Mm()) {
            bfl.g(33985);
            if (db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
               this.h.P().a(((aQl)db.getInstance().getWrapper().getActiveModProfile().getFullbright().getFullbrightLightmapTexture()).getResourceLocation());
            } else {
               bfl.i(ave.A().o.G.b());
            }

            bfl.g(33984);
            bmh var49 = ave.A().T();
            bfl.i(var49.b());
            var49.b(false, false);
            db.kH.render();
            var49.a();
         }

         dt.x("render-tile-entities");
         dt.w("set-tile-entities");
         this.startTileEntities();
         synchronized (this.n) {
            for (akw var56 : this.n) {
               if (var40) {
                  Shaders.nextBlockEntity(var56);
               }

               bhc.a.a(var56, var3, -1);
            }
         }

         this.finishTileEntities();
         dt.x("set-tile-entities");
         dt.w("destroy-progress");
         this.renderOverlayDamaged = true;
         this.s();

         for (anb var54 : this.getRenderedDamagedBlocks()) {
            cj var57 = (cj)var54.kB().ajl();
            akw var59 = this.k.s(var57);
            if (var59 instanceof aky) {
               aky var61 = (aky)var59;
               if (var61.h != null) {
                  var57 = var57.a(cq.e);
                  var59 = this.k.s(var57);
               } else if (var61.f != null) {
                  var57 = var57.a(cq.c);
                  var59 = this.k.s(var57);
               }
            }

            afh var62 = this.k.p(var57).c();
            boolean var63 = var59 != null && (var62 instanceof afs || var62 instanceof agp || var62 instanceof ajl || var62 instanceof ajm);
            if (var63) {
               if (var40) {
                  Shaders.nextBlockEntity(var59);
               }

               bhc.a.a(var59, var3, var54.aPp());
            }
         }

         this.t();
         this.renderOverlayDamaged = false;
         if (var40) {
            Shaders.endBlockEntities();
         }

         renderEntitiesCounter--;
         this.h.o.h();
         this.h.A.b();
         dt.x("destroy-progress");
      }
   }

   public String f() {
      int var1 = this.o.f.length;
      int var2 = 0;

      for (bfr.a var4 : this.m) {
         bhq var5 = var4.a.b;
         if (var5 != bhq.a && !var5.a()) {
            var2++;
         }
      }

      return String.format("C: %d/%d %sD: %d, %s", var2, var1, this.h.G ? "(s) " : "", this.P, this.N.a());
   }

   public String g() {
      return "E: " + this.S + "/" + this.R + ", B: " + this.T + ", I: " + (this.R - this.T - this.S) + ", " + Config.getVersionDebug();
   }

   public void a(pk var1, double var2, bia var4, int var5, boolean var6) {
      if (this.h.t.c != this.P) {
         this.a();
      }

      var6 |= db.getInstance().fC().wr().aBP();
      this.k.B.a("camera");
      double var7 = var1.s - this.C;
      double var9 = var1.t - this.D;
      double var11 = var1.u - this.E;
      if (this.F != var1.ae || this.G != var1.af || this.H != var1.ag || var7 * var7 + var9 * var9 + var11 * var11 > 16.0) {
         this.C = var1.s;
         this.D = var1.t;
         this.E = var1.u;
         this.F = var1.ae;
         this.G = var1.af;
         this.H = var1.ag;
         if (db.jq.Ne() && !Config.modifiesChunkRendering() && db.jq.Ni() != null) {
            int var13 = this.P;
            if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()
               && net.badlion.clientcommon.hooks.d.SERVER_VIEW_DISTANCE != -1) {
               var13 = Math.min(var13, net.badlion.clientcommon.hooks.d.SERVER_VIEW_DISTANCE);
            }

            Vector3i var14 = new Vector3i(var1.ae - var13, 0, var1.ag - var13);
            Vector3i var15 = new Vector3i(var1.ae + var13, 0, var1.ag + var13);
            db.jq.Ni().a(var14, var15);
         }

         this.o.a(var1.s, var1.u);
      }

      if (Config.isDynamicLights()) {
         DynamicLights.update(this);
      }

      this.k.B.c("renderlistcamera");
      double var43 = var1.P + (var1.s - var1.P) * var2;
      double var44 = var1.Q + (var1.t - var1.Q) * var2;
      double var17 = var1.R + (var1.u - var1.R) * var2;
      this.O.a(var43, var44, var17);
      this.k.B.c("cull");
      if (this.V != null) {
         bic var19 = new bic(this.V);
         var19.a(this.X.a, this.X.b, this.X.c);
         var4 = var19;
      }

      this.h.A.c("culling");
      int var45 = ns.c(var43);
      int var20 = ns.c(var44 + var1.aS());
      int var21 = ns.c(var17);
      bht var22 = this.o.getRenderChunk(var45, var20, var21);
      this.ac = this.ac || !this.l.isEmpty();
      this.I = var1.s;
      this.J = var1.t;
      this.K = var1.u;
      this.L = var1.z;
      this.M = var1.y;
      if (Shaders.isShadowPass) {
         this.m = this.renderInfosShadow;
         this.renderInfosEntities = this.renderInfosEntitiesShadow;
         this.renderInfosTileEntities = this.renderInfosTileEntitiesShadow;
      } else {
         this.m = this.renderInfosNormal;
         this.renderInfosEntities = this.renderInfosEntitiesNormal;
         this.renderInfosTileEntities = this.renderInfosTileEntitiesNormal;
      }

      if (net.badlion.clientcommon.hooks.d.a(var1.s, var1.t, var1.u, var1.y, var1.z, this.ac, this.h.t.aB > 0)) {
         this.h.A.b();
      } else {
         this.ac = true;
         boolean var23 = this.V != null;
         this.h.A.c("update");
         Lagometer.timerVisibility.start();
         int var24 = this.getCountLoadedChunks();
         if (var24 != this.countLoadedChunksPrev) {
            this.countLoadedChunksPrev = var24;
            this.ac = true;
         }

         int var25 = 256;
         if (!ChunkVisibility.isFinished()) {
            this.ac = true;
         }

         if (!var23 && this.ac && Config.isIntegratedServerRunning()) {
            var25 = ChunkVisibility.getMaxChunkY(this.k, var1, this.P);
         }

         bht var26 = this.o.getRenderChunk(ns.c(var1.s), ns.c(var1.t), ns.c(var1.u));
         if (Shaders.isShadowPass && !var23 && this.ac) {
            this.clearRenderInfos();
            if (var26 != null && var26.j().o() > var25) {
               this.renderInfosEntities.add(var26.getRenderInfo());
            }

            Iterator var27 = ShadowUtils.makeShadowChunkIterator(this.k, var2, var1, this.P, this.o);

            while (var27.hasNext()) {
               bht var28 = (bht)var27.next();
               if (var28 != null && var28.j().o() <= var25) {
                  bfr.a var29 = var28.getRenderInfo();
                  if (!var28.b.a() || var28.l()) {
                     this.m.add(var29);
                  }

                  if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()
                     || ChunkUtils.hasEntities(var28.getChunk())) {
                     this.renderInfosEntities.add(var29);
                  }

                  if (var28.g().b().size() > 0) {
                     this.renderInfosTileEntities.add(var29);
                  }
               }
            }
         }

         if (!var23 && this.ac && !Shaders.isShadowPass) {
            this.ac = false;
            this.clearRenderInfos();
            this.visibilityDeque.clear();
            Deque var46 = this.visibilityDeque;
            boolean var49 = this.h.G;
            bht var52 = this.o.getRenderChunk(ns.c(var1.s), ns.c(Math.min(248.0, Math.max(0.0, var1.t))), ns.c(var1.u));
            if (var22 != null && var22.j().o() <= var25) {
               bfr.a var55 = new bfr.a(var22, (cq)null, 0);
               if (var6 && this.k.getBlockState(var45, var20, var21).c().c()) {
                  var49 = false;
               }

               var22.a(var5);
               var46.add(var55);
               if (this.h.t.aB > 0 && var52 != null && !var52.equals(var22)) {
                  var52.a(var5);
                  var46.add(new bfr.a(var52, null, 0));
               }
            } else {
               int var30 = var20 > 0 ? Math.min(var25, 248) : 8;
               if (var26 != null) {
                  this.renderInfosEntities.add(var26.getRenderInfo());
               }

               for (int var31 = -this.P; var31 <= this.P; var31++) {
                  for (int var32 = -this.P; var32 <= this.P; var32++) {
                     bht var33 = this.o.getRenderChunk((var31 << 4) + 8, var30, (var32 << 4) + 8);
                     if (var33 != null && var33.isBoundingBoxInFrustum((bia)var4, var5)) {
                        var33.a(var5);
                        bfr.a var34 = var33.getRenderInfo();
                        var34.initialize((cq)null, 0);
                        var46.add(var34);
                     }
                  }
               }

               if (this.h.t.aB > 0 && var52 != null && !var4.a(var52.c)) {
                  var52.a(var5);
                  var46.add(new bfr.a(var52, null, 0));
               }
            }

            this.h.A.a("iteration");
            boolean var56 = Config.isFogOn();

            while (!var46.isEmpty()) {
               bfr.a var58 = (bfr.a)var46.poll();
               bht var60 = var58.a;
               cq var62 = var58.b;
               bhq var63 = var60.b;
               if (!var63.a() || var60.l()) {
                  this.m.add(var58);
               }

               if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()
                  || ChunkUtils.hasEntities(var60.getChunk())) {
                  this.renderInfosEntities.add(var58);
               }

               if (var63.b().size() > 0) {
                  this.renderInfosTileEntities.add(var58);
               }

               for (cq var38 : var49 ? ChunkVisibility.getFacingsNotOpposite(var58.c) : cq.n) {
                  if (!var49 || var62 == null || var63.a(var62.d(), var38)) {
                     bht var39 = this.getRenderChunkOffset(var45, var20, var21, var60, var38, var56, var25);
                     if (var39 != null && var39.a(var5) && var39.isBoundingBoxInFrustum((bia)var4, var5) && Wrapper.getInstance().shouldRenderChunk(var39)) {
                        int var40 = var58.c | 1 << var38.ordinal();
                        bfr.a var41 = var39.getRenderInfo();
                        var41.initialize(var38, var40);
                        var46.add(var41);
                     }
                  }
               }
            }

            this.h.A.b();
         }

         this.h.A.c("captureFrustum");
         if (this.U) {
            this.a(var43, var44, var17);
            this.U = false;
         }

         Lagometer.timerVisibility.end();
         if (Shaders.isShadowPass) {
            Shaders.mcProfilerEndSection();
         } else {
            if (agf.aAa()) {
               this.l.clear();

               for (bfr.a var51 : this.m) {
                  bht var54 = var51.a;
                  if (var54.o || var54.b == null || var54.b == bhq.a) {
                     this.ac = true;
                     this.N.b(var54);
                     if (var54.b != null && var54.b != bhq.a) {
                        var54.o = false;
                     } else {
                        var54.o = true;
                     }
                  }
               }

               this.N.e();
               return;
            }

            this.h.A.c("rebuildNear");
            this.N.e();
            Set var47 = this.l;
            this.l = Sets.newLinkedHashSet();
            Lagometer.timerChunkUpdate.start();

            for (bfr.a var53 : this.m) {
               bht var57 = var53.a;
               if (var57.l() || !var47.isEmpty() && var47.contains(var57)) {
                  this.ac = true;
                  cj var59 = var57.j();
                  boolean var61 = XG.d(var45, var20, var21, var59.n() + 8, var59.o() + 8, var59.p() + 8) < 768.0;
                  if (!var61) {
                     this.l.add(var57);
                  } else if (!var57.isPlayerUpdate()) {
                     this.chunksToUpdateForced.add(var57);
                  } else {
                     this.h.A.a("build near");
                     this.N.b(var57);
                     var57.clearNeedsUpdate();
                     this.h.A.b();
                  }
               }
            }

            Lagometer.timerChunkUpdate.end();
            this.l.addAll(var47);
            this.h.A.b();
         }
      }
   }

   private boolean a(cj var1, bht var2) {
      cj var3 = var2.j();
      return ns.a(var1.n() - var3.n()) > 16 ? false : (ns.a(var1.o() - var3.o()) > 16 ? false : ns.a(var1.p() - var3.p()) <= 16);
   }

   private Set<cq> c(cj var1) {
      bhw var2 = new bhw();
      cj var3 = new cj(var1.n() >> 4 << 4, var1.o() >> 4 << 4, var1.p() >> 4 << 4);
      amy var4 = this.k.f(var3);

      for (cj.a var6 : cj.b(var3, var3.a(15, 15, 15))) {
         if (var4.a(var6).c()) {
            var2.a(var6);
         }
      }

      return var2.b(var1);
   }

   private bht getRenderChunkOffset(int var1, int var2, int var3, bht var4, cq var5, boolean var6, int var7) {
      bht var8 = var4.getRenderChunkNeighbour(var5);
      if (var8 == null) {
         return null;
      } else if (var8.j().o() > var7) {
         return null;
      } else {
         if (var6) {
            cj var9 = var8.j();
            int var10 = var1 - var9.n();
            int var11 = var3 - var9.p();
            int var12 = var10 * var10 + var11 * var11;
            if (var12 > this.renderDistanceSq) {
               return null;
            }
         }

         return var8;
      }
   }

   private void a(double var1, double var3, double var5) {
      this.V = new bib();
      ((bib)this.V).b();
      bqq var7 = new bqq(this.V.c);
      var7.transpose();
      bqq var8 = new bqq(this.V.b);
      var8.transpose();
      bqq var9 = new bqq();
      bqq.mul(var8, var7, var9);
      var9.invert();
      this.X.a = var1;
      this.X.b = var3;
      this.X.c = var5;
      this.W[0] = new Vector4f(-1.0F, -1.0F, -1.0F, 1.0F);
      this.W[1] = new Vector4f(1.0F, -1.0F, -1.0F, 1.0F);
      this.W[2] = new Vector4f(1.0F, 1.0F, -1.0F, 1.0F);
      this.W[3] = new Vector4f(-1.0F, 1.0F, -1.0F, 1.0F);
      this.W[4] = new Vector4f(-1.0F, -1.0F, 1.0F, 1.0F);
      this.W[5] = new Vector4f(1.0F, -1.0F, 1.0F, 1.0F);
      this.W[6] = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);
      this.W[7] = new Vector4f(-1.0F, 1.0F, 1.0F, 1.0F);

      for (int var10 = 0; var10 < 8; var10++) {
         bqq.transform(var9, this.W[var10], this.W[var10]);
         this.W[var10].x = this.W[var10].x / this.W[var10].w;
         this.W[var10].y = this.W[var10].y / this.W[var10].w;
         this.W[var10].z = this.W[var10].z / this.W[var10].w;
         this.W[var10].w = 1.0F;
      }
   }

   protected Vector3f a(pk var1, double var2) {
      float var4 = (float)(var1.B + (var1.z - var1.B) * var2);
      float var5 = (float)(var1.A + (var1.y - var1.A) * var2);
      if (ave.A().t.aB == 2) {
         var4 += 180.0F;
      }

      float var6 = ns.b(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = ns.a(-var5 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var8 = -ns.b(-var4 * (float) (Math.PI / 180.0));
      float var9 = ns.a(-var4 * (float) (Math.PI / 180.0));
      return new Vector3f(var7 * var8, var9, var6 * var8);
   }

   public int a(adf var1, double var2, int var4, pk var5) {
      avc.a();
      if (var1 == adf.d && !Shaders.isShadowPass) {
         this.h.A.a("translucent_sort");
         double var6 = var5.s - this.Z;
         double var8 = var5.t - this.aa;
         double var10 = var5.u - this.ab;
         if (var6 * var6 + var8 * var8 + var10 * var10 > 1.0) {
            this.Z = var5.s;
            this.aa = var5.t;
            this.ab = var5.u;
            int var12 = 0;
            this.chunksToResortTransparency.clear();
            List var13 = this.m;
            int var14 = 0;

            for (int var15 = var13.size(); var14 < var15; var14++) {
               bfr.a var16 = (bfr.a)var13.get(var14);
               if (var12 == 16) {
                  break;
               }

               if (var16.a.b.d(var1) && var12++ < 15) {
                  this.chunksToResortTransparency.add(var16.a);
               }
            }
         }

         this.h.A.b();
      }

      this.h.A.a("filterempty");
      int var17 = 0;
      boolean var7 = var1 == adf.d;
      int var18 = var7 ? this.m.size() - 1 : 0;
      int var9 = var7 ? -1 : this.m.size();
      int var19 = var7 ? -1 : 1;

      for (int var11 = var18; var11 != var9; var11 += var19) {
         bht var20 = this.m.get(var11).a;
         if (!var20.g().b(var1)) {
            var17++;
            this.O.a(var20, var1);
         }
      }

      if (var17 == 0) {
         this.h.A.b();
         return var17;
      } else {
         if (Config.isFogOff() && this.h.o.fogStandard) {
            bfl.n();
         }

         this.h.A.c("render_" + var1);
         this.a(var1);
         this.h.A.b();
         return var17;
      }
   }

   private void a(adf var1) {
      this.h.o.i();
      if (bqs.f() && (!db.jq.Ne() || Config.modifiesChunkRendering())) {
         GL11.glEnableClientState(32884);
         bqs.l(bqs.q);
         GL11.glEnableClientState(32888);
         bqs.l(bqs.r);
         GL11.glEnableClientState(32888);
         bqs.l(bqs.q);
         GL11.glEnableClientState(32886);
      }

      if (Config.isShaders()) {
         ShadersRender.preRenderChunkLayer(var1);
      }

      this.O.a(var1);
      if (Config.isShaders()) {
         ShadersRender.postRenderChunkLayer(var1);
      }

      if (bqs.f() && (!db.jq.Ne() || Config.modifiesChunkRendering())) {
         for (bmv var3 : bms.a.h()) {
            bmv.b var4 = var3.b();
            int var5 = var3.d();
            switch (var4) {
               case a:
                  GL11.glDisableClientState(32884);
                  break;
               case d:
                  bqs.l(bqs.q + var5);
                  GL11.glDisableClientState(32888);
                  bqs.l(bqs.q);
                  break;
               case c:
                  GL11.glDisableClientState(32886);
                  bfl.G();
            }
         }
      }

      this.h.o.h();
   }

   private void a(Iterator<kw> var1) {
      while (var1.hasNext()) {
         kw var2 = (kw)var1.next();
         int var3 = var2.d();
         if (this.w - var3 > 400) {
            var1.remove();
         }
      }
   }

   public void j() {
      if (Config.isShaders()) {
         if (Keyboard.isKeyDown(61) && Keyboard.isKeyDown(24)) {
            GuiShaderOptions var1 = new GuiShaderOptions((axu)null, Config.getGameSettings());
            Config.getMinecraft().a(var1);
         }

         if (Keyboard.isKeyDown(61) && Keyboard.isKeyDown(19)) {
            Shaders.uninit();
            Shaders.loadShaderPack();
         }
      }

      this.w++;
      if (this.w % 20 == 0) {
         this.a(this.x.values().iterator());
      }
   }

   private void r() {
      if (Config.isSkyEnabled()) {
         bfl.n();
         bfl.c();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         avc.a();
         bfl.a(false);
         this.i.a(f);
         bfx var1 = bfx.a();
         bfd var2 = var1.c();

         for (int var3 = 0; var3 < 6; var3++) {
            bfl.E();
            if (var3 == 1) {
               bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var3 == 2) {
               bfl.b(-90.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var3 == 3) {
               bfl.b(180.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var3 == 4) {
               bfl.b(90.0F, 0.0F, 0.0F, 1.0F);
            }

            if (var3 == 5) {
               bfl.b(-90.0F, 0.0F, 0.0F, 1.0F);
            }

            var2.a(7, bms.i);
            int var4 = 40;
            int var5 = 40;
            int var6 = 40;
            if (Config.isCustomColors()) {
               aui var7 = new aui(var4 / 255.0, var5 / 255.0, var6 / 255.0);
               var7 = CustomColors.getWorldSkyColor(var7, this.k, this.h.ac(), 0.0F);
               var4 = (int)(var7.a * 255.0);
               var5 = (int)(var7.b * 255.0);
               var6 = (int)(var7.c * 255.0);
            }

            var2.b(-100.0, -100.0, -100.0).a(0.0, 0.0).b(var4, var5, var6, 255).d();
            var2.b(-100.0, -100.0, 100.0).a(0.0, 16.0).b(var4, var5, var6, 255).d();
            var2.b(100.0, -100.0, 100.0).a(16.0, 16.0).b(var4, var5, var6, 255).d();
            var2.b(100.0, -100.0, -100.0).a(16.0, 0.0).b(var4, var5, var6, 255).d();
            var1.b();
            bfl.F();
         }

         bfl.a(true);
         bfl.w();
         bfl.d();
         bfl.k();
      }
   }

   public void a(float var1, int var2) {
      if (this.h.f.t.q() == 1) {
         this.r();
      } else if (this.h.f.t.d()) {
         abS var3 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
         if (var3.isEnabled()) {
            if (var3.ash() == net.badlion.a.abS.a.NETHER) {
               bfl.k();
               return;
            }

            if (var3.ash() == net.badlion.a.abS.a.END) {
               this.r();
            }
         }

         bfl.x();
         boolean var4 = Config.isShaders();
         if (var4) {
            Shaders.disableTexture2D();
         }

         aui var5 = this.k.a(this.h.ac(), var1);
         var5 = CustomColors.getSkyColor(var5, this.h.f, this.h.ac().s, this.h.ac().t + 1.0, this.h.ac().u);
         if (var4) {
            Shaders.setSkyColor(var5);
         }

         float var6 = (float)var5.a;
         float var7 = (float)var5.b;
         float var8 = (float)var5.c;
         if (var2 != 2) {
            float var9 = (var6 * 30.0F + var7 * 59.0F + var8 * 11.0F) / 100.0F;
            float var10 = (var6 * 30.0F + var7 * 70.0F) / 100.0F;
            float var11 = (var6 * 30.0F + var8 * 70.0F) / 100.0F;
            var6 = var9;
            var7 = var10;
            var8 = var11;
         }

         bfl.c(var6, var7, var8);
         bfx var22 = bfx.a();
         bfd var23 = var22.c();
         bfl.a(false);
         bfl.m();
         if (var4) {
            Shaders.enableFog();
         }

         bfl.c(var6, var7, var8);
         if (var4) {
            Shaders.preSkyList();
         }

         if (Config.isSkyEnabled()) {
            if (this.Y) {
               this.u.a();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.u.a(7);
               this.u.b();
               GL11.glDisableClientState(32884);
            } else {
               bfl.o(this.q);
            }
         }

         bfl.n();
         if (var4) {
            Shaders.disableFog();
         }

         bfl.c();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         avc.a();
         float[] var24 = this.k.t.a(this.k.c(var1), var1);
         if (var24 != null && Config.isSunMoonEnabled()) {
            bfl.x();
            if (var4) {
               Shaders.disableTexture2D();
            }

            bfl.j(7425);
            bfl.E();
            bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
            bfl.b(ns.a(this.k.d(var1)) < 0.0F ? 180.0F : 0.0F, 0.0F, 0.0F, 1.0F);
            bfl.b(90.0F, 0.0F, 0.0F, 1.0F);
            float var12 = var24[0];
            float var13 = var24[1];
            float var14 = var24[2];
            if (var2 != 2) {
               float var15 = (var12 * 30.0F + var13 * 59.0F + var14 * 11.0F) / 100.0F;
               float var16 = (var12 * 30.0F + var13 * 70.0F) / 100.0F;
               float var17 = (var12 * 30.0F + var14 * 70.0F) / 100.0F;
               var12 = var15;
               var13 = var16;
               var14 = var17;
            }

            var23.a(6, bms.f);
            var23.b(0.0, 100.0, 0.0).a(var12, var13, var14, var24[3]).d();
            byte var30 = 16;

            for (int var33 = 0; var33 <= 16; var33++) {
               float var35 = var33 * (float) Math.PI * 2.0F / 16.0F;
               float var18 = ns.a(var35);
               float var19 = ns.b(var35);
               var23.b((double)(var18 * 120.0F), (double)(var19 * 120.0F), (double)(-var19 * 40.0F * var24[3])).a(var24[0], var24[1], var24[2], 0.0F).d();
            }

            var22.b();
            bfl.F();
            bfl.j(7424);
         }

         bfl.w();
         if (var4) {
            Shaders.enableTexture2D();
         }

         bfl.a(770, 1, 1, 0);
         bfl.E();
         float var25 = 1.0F - this.k.j(var1);
         bfl.c(1.0F, 1.0F, 1.0F, var25);
         bfl.b(-90.0F, 0.0F, 1.0F, 0.0F);
         CustomSky.renderSky(this.k, this.i, var1);
         if (var4) {
            Shaders.preCelestialRotate();
         }

         bfl.b(this.k.c(var1) * 360.0F, 1.0F, 0.0F, 0.0F);
         if (var4) {
            Shaders.postCelestialRotate();
         }

         float var26 = 30.0F;
         if (Config.isSunTexture()) {
            this.i.a(d);
            var23.a(7, bms.g);
            var23.b((double)(-var26), 100.0, (double)(-var26)).a(0.0, 0.0).d();
            var23.b((double)var26, 100.0, (double)(-var26)).a(1.0, 0.0).d();
            var23.b((double)var26, 100.0, (double)var26).a(1.0, 1.0).d();
            var23.b((double)(-var26), 100.0, (double)var26).a(0.0, 1.0).d();
            var22.b();
         }

         var26 = 20.0F;
         if (Config.isMoonTexture()) {
            this.i.a(c);
            int var28 = this.k.x();
            int var31 = var28 % 4;
            int var34 = var28 / 4 % 2;
            float var36 = (var31 + 0) / 4.0F;
            float var38 = (var34 + 0) / 2.0F;
            float var40 = (var31 + 1) / 4.0F;
            float var20 = (var34 + 1) / 2.0F;
            var23.a(7, bms.g);
            var23.b((double)(-var26), -100.0, (double)var26).a((double)var40, (double)var20).d();
            var23.b((double)var26, -100.0, (double)var26).a((double)var36, (double)var20).d();
            var23.b((double)var26, -100.0, (double)(-var26)).a((double)var36, (double)var38).d();
            var23.b((double)(-var26), -100.0, (double)(-var26)).a((double)var40, (double)var38).d();
            var22.b();
         }

         bfl.x();
         if (var4) {
            Shaders.disableTexture2D();
         }

         float var29 = this.k.g(var1) * var25;
         if (var29 > 0.0F && Config.isStarsEnabled() && !CustomSky.hasSkyLayers(this.k)) {
            bfl.c(var29, var29, var29, var29);
            if (this.Y) {
               this.t.a();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.t.a(7);
               this.t.b();
               GL11.glDisableClientState(32884);
            } else {
               bfl.o(this.p);
            }
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.k();
         bfl.d();
         bfl.m();
         if (var4) {
            Shaders.enableFog();
         }

         bfl.F();
         bfl.x();
         if (var4) {
            Shaders.disableTexture2D();
         }

         bfl.c(0.0F, 0.0F, 0.0F);
         double var32 = this.h.h.e(var1).b - this.k.X();
         if (var32 < 0.0) {
            bfl.E();
            bfl.b(0.0F, 12.0F, 0.0F);
            if (this.Y) {
               this.v.a();
               GL11.glEnableClientState(32884);
               GL11.glVertexPointer(3, 5126, 12, 0L);
               this.v.a(7);
               this.v.b();
               GL11.glDisableClientState(32884);
            } else {
               bfl.o(this.r);
            }

            bfl.F();
            float var37 = 1.0F;
            float var39 = -((float)(var32 + 65.0));
            float var41 = -1.0F;
            var23.a(7, bms.f);
            var23.b(-1.0, (double)var39, 1.0).b(0, 0, 0, 255).d();
            var23.b(1.0, (double)var39, 1.0).b(0, 0, 0, 255).d();
            var23.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var23.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var23.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var23.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var23.b(1.0, (double)var39, -1.0).b(0, 0, 0, 255).d();
            var23.b(-1.0, (double)var39, -1.0).b(0, 0, 0, 255).d();
            var23.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var23.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var23.b(1.0, (double)var39, 1.0).b(0, 0, 0, 255).d();
            var23.b(1.0, (double)var39, -1.0).b(0, 0, 0, 255).d();
            var23.b(-1.0, (double)var39, -1.0).b(0, 0, 0, 255).d();
            var23.b(-1.0, (double)var39, 1.0).b(0, 0, 0, 255).d();
            var23.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var23.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var23.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var23.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var23.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
            var23.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
            var22.b();
         }

         if (this.k.t.g()) {
            bfl.c(var6 * 0.2F + 0.04F, var7 * 0.2F + 0.04F, var8 * 0.6F + 0.1F);
         } else {
            bfl.c(var6, var7, var8);
         }

         if (this.h.t.c <= 4) {
            bfl.c(this.h.o.Q, this.h.o.R, this.h.o.S);
         }

         bfl.E();
         bfl.b(0.0F, -((float)(var32 - 16.0)), 0.0F);
         if (Config.isSkyEnabled()) {
            if (this.Y) {
               this.v.a();
               bfl.glEnableClientState(32884);
               bfl.glVertexPointer(3, 5126, 12, 0);
               this.v.a(7);
               this.v.b();
               bfl.glDisableClientState(32884);
            } else {
               bfl.o(this.r);
            }
         }

         bfl.F();
         bfl.w();
         if (var4) {
            Shaders.enableTexture2D();
         }

         bfl.a(true);
      }
   }

   public void b(float var1, int var2) {
      abS var3 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
      if (!Config.isCloudsOff() && (!var3.isEnabled() || var3.ash() == net.badlion.a.abS.a.REGULAR) && this.h.f.t.d()) {
         if (Config.isShaders()) {
            Shaders.beginClouds();
         }

         bfx var4 = bfx.a();
         bfd var5 = var4.c();
         bfl.p();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         aui var6 = this.k.e(var1);
         float var7 = (float)(this.h.ac().Q + (this.h.ac().t - this.h.ac().Q) * var1);
         float var8 = (float)var6.a;
         float var9 = (float)var6.b;
         float var10 = (float)var6.c;
         float var11 = this.k.t.f() - var7 + 0.33F;
         if (var2 != 2) {
            float var12 = (var8 * 30.0F + var9 * 59.0F + var10 * 11.0F) / 100.0F;
            float var13 = (var8 * 30.0F + var9 * 70.0F) / 100.0F;
            float var14 = (var8 * 30.0F + var10 * 70.0F) / 100.0F;
            var8 = var12;
            var9 = var13;
            var10 = var14;
         }

         double var23 = this.w + var1;
         double var24 = this.h.ac().p + (this.h.ac().s - this.h.ac().p) * var1 + var23 * 0.03F;
         double var16 = this.h.ac().r + (this.h.ac().u - this.h.ac().r) * var1 + 3.96;
         byte var18 = 12;
         float var19 = var18 * 256.0F;
         int var20 = ns.c(var24 / var19);
         int var21 = ns.c(var16 / var19);
         var24 -= var20 * var19;
         var16 -= var21 * var19;
         this.i.a(e);
         if (Config.isCloudsFancy()) {
            for (int var22 = 0; var22 < 2; var22++) {
               if (var22 == 0) {
                  bfl.a(false, false, false, false);
               } else {
                  switch (var2) {
                     case 0:
                        bfl.a(false, true, true, true);
                        break;
                     case 1:
                        bfl.a(true, false, false, true);
                        break;
                     case 2:
                        bfl.a(true, true, true, true);
                  }
               }

               cI.a(var5, (float)var24, var11, (float)var16, var8, var9, var10, true, var18);
            }
         } else {
            cI.a(var5, (float)var24, var11, (float)var16, var8, var9, var10, false, var18);
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.k();
         bfl.o();
         if (Config.isShaders()) {
            Shaders.endClouds();
         }
      }
   }

   public boolean a(double var1, double var3, double var5, float var7) {
      return false;
   }

   public void a(long var1) {
      var1 = (long)(var1 + 1.0E8);
      this.ac = this.ac | this.N.a(var1);
      if (this.chunksToUpdateForced.size() > 0) {
         Iterator var3 = this.chunksToUpdateForced.iterator();

         while (var3.hasNext()) {
            bht var4 = (bht)var3.next();
            if (!this.N.a(var4)) {
               break;
            }

            var4.clearNeedsUpdate();
            var3.remove();
            this.l.remove(var4);
            this.chunksToResortTransparency.remove(var4);
         }
      }

      if (this.chunksToResortTransparency.size() > 0) {
         Iterator var13 = this.chunksToResortTransparency.iterator();
         if (var13.hasNext()) {
            bht var15 = (bht)var13.next();
            if (this.N.c(var15)) {
               var13.remove();
            }
         }
      }

      double var14 = 0.0;
      int var5 = !agf.aAa() && this.forciblyLoading ? Integer.MAX_VALUE : Config.getUpdatesPerFrame();
      if (var5 != 0) {
         if (!this.l.isEmpty()) {
            Iterator var6 = this.l.iterator();

            while (var6.hasNext()) {
               bht var7 = (bht)var6.next();
               boolean var8 = var7.isChunkRegionEmpty();
               boolean var9;
               if (!agf.aAa() && (var7.needsImmediateUpdate() || !var8)) {
                  var9 = this.N.a(var7);
               } else {
                  var9 = this.N.b(var7);
               }

               if (!var9) {
                  break;
               }

               var7.clearNeedsUpdate();
               var6.remove();
               if (!var8) {
                  double var10 = 2.0 * RenderChunkUtils.getRelativeBufferSize(var7);
                  var14 += var10;
                  if (var14 > var5) {
                     break;
                  }
               }
            }
         }
      }
   }

   public void a(pk var1, float var2) {
      bfx var3 = bfx.a();
      bfd var4 = var3.c();
      ams var5 = this.k.af();
      double var6 = this.h.t.c * 16;
      if (var1.s >= var5.d() - var6 || var1.s <= var5.b() + var6 || var1.u >= var5.e() - var6 || var1.u <= var5.c() + var6) {
         if (Config.isShaders()) {
            Shaders.pushProgram();
            Shaders.useProgram(Shaders.ProgramTexturedLit);
         }

         double var8 = 1.0 - var5.a(var1) / var6;
         var8 = Math.pow(var8, 4.0);
         double var10 = var1.P + (var1.s - var1.P) * var2;
         double var12 = var1.Q + (var1.t - var1.Q) * var2;
         double var14 = var1.R + (var1.u - var1.R) * var2;
         bfl.l();
         bfl.a(770, 1, 1, 0);
         this.i.a(g);
         bfl.a(false);
         bfl.E();
         int var16 = var5.a().a();
         float var17 = (var16 >> 16 & 0xFF) / 255.0F;
         float var18 = (var16 >> 8 & 0xFF) / 255.0F;
         float var19 = (var16 & 0xFF) / 255.0F;
         bfl.c(var17, var18, var19, (float)var8);
         bfl.a(-3.0F, -3.0F);
         bfl.q();
         bfl.a(516, 0.1F);
         bfl.d();
         bfl.p();
         float var20 = (float)(ave.J() % 3000L) / 3000.0F;
         float var21 = 0.0F;
         float var22 = 0.0F;
         float var23 = 128.0F;
         var4.a(7, bms.g);
         var4.c(-var10, -var12, -var14);
         double var24 = Math.max((double)ns.c(var14 - var6), var5.c());
         double var26 = Math.min((double)ns.f(var14 + var6), var5.e());
         if (var10 > var5.d() - var6) {
            float var28 = 0.0F;

            for (double var29 = var24; var29 < var26; var28 += 0.5F) {
               double var31 = Math.min(1.0, var26 - var29);
               float var33 = (float)var31 * 0.5F;
               var4.b(var5.d(), 256.0, var29).a((double)(var20 + var28), (double)(var20 + 0.0F)).d();
               var4.b(var5.d(), 256.0, var29 + var31).a((double)(var20 + var33 + var28), (double)(var20 + 0.0F)).d();
               var4.b(var5.d(), 0.0, var29 + var31).a((double)(var20 + var33 + var28), (double)(var20 + 128.0F)).d();
               var4.b(var5.d(), 0.0, var29).a((double)(var20 + var28), (double)(var20 + 128.0F)).d();
               var29++;
            }
         }

         if (var10 < var5.b() + var6) {
            float var37 = 0.0F;

            for (double var40 = var24; var40 < var26; var37 += 0.5F) {
               double var43 = Math.min(1.0, var26 - var40);
               float var46 = (float)var43 * 0.5F;
               var4.b(var5.b(), 256.0, var40).a((double)(var20 + var37), (double)(var20 + 0.0F)).d();
               var4.b(var5.b(), 256.0, var40 + var43).a((double)(var20 + var46 + var37), (double)(var20 + 0.0F)).d();
               var4.b(var5.b(), 0.0, var40 + var43).a((double)(var20 + var46 + var37), (double)(var20 + 128.0F)).d();
               var4.b(var5.b(), 0.0, var40).a((double)(var20 + var37), (double)(var20 + 128.0F)).d();
               var40++;
            }
         }

         var24 = Math.max((double)ns.c(var10 - var6), var5.b());
         var26 = Math.min((double)ns.f(var10 + var6), var5.d());
         if (var14 > var5.e() - var6) {
            float var38 = 0.0F;

            for (double var41 = var24; var41 < var26; var38 += 0.5F) {
               double var44 = Math.min(1.0, var26 - var41);
               float var47 = (float)var44 * 0.5F;
               var4.b(var41, 256.0, var5.e()).a((double)(var20 + var38), (double)(var20 + 0.0F)).d();
               var4.b(var41 + var44, 256.0, var5.e()).a((double)(var20 + var47 + var38), (double)(var20 + 0.0F)).d();
               var4.b(var41 + var44, 0.0, var5.e()).a((double)(var20 + var47 + var38), (double)(var20 + 128.0F)).d();
               var4.b(var41, 0.0, var5.e()).a((double)(var20 + var38), (double)(var20 + 128.0F)).d();
               var41++;
            }
         }

         if (var14 < var5.c() + var6) {
            float var39 = 0.0F;

            for (double var42 = var24; var42 < var26; var39 += 0.5F) {
               double var45 = Math.min(1.0, var26 - var42);
               float var48 = (float)var45 * 0.5F;
               var4.b(var42, 256.0, var5.c()).a((double)(var20 + var39), (double)(var20 + 0.0F)).d();
               var4.b(var42 + var45, 256.0, var5.c()).a((double)(var20 + var48 + var39), (double)(var20 + 0.0F)).d();
               var4.b(var42 + var45, 0.0, var5.c()).a((double)(var20 + var48 + var39), (double)(var20 + 128.0F)).d();
               var4.b(var42, 0.0, var5.c()).a((double)(var20 + var39), (double)(var20 + 128.0F)).d();
               var42++;
            }
         }

         var3.b();
         var4.c(0.0, 0.0, 0.0);
         bfl.o();
         bfl.c();
         bfl.a(0.0F, 0.0F);
         bfl.r();
         bfl.d();
         bfl.a(770, 771, 1, 0);
         bfl.k();
         bfl.F();
         bfl.a(true);
         if (Config.isShaders()) {
            Shaders.popProgram();
         }
      }
   }

   private void s() {
      bfl.a(774, 768, 1, 0);
      bfl.l();
      bfl.c(1.0F, 1.0F, 1.0F, 0.5F);
      bfl.a(-1.0F, -10.0F);
      bfl.q();
      bfl.a(516, 0.1F);
      bfl.d();
      bfl.E();
      if (Config.isShaders()) {
         ShadersRender.beginBlockDamage();
      }
   }

   private void t() {
      bfl.c();
      bfl.a(0.0F, 0.0F);
      bfl.r();
      bfl.d();
      bfl.a(true);
      bfl.F();
      if (Config.isShaders()) {
         ShadersRender.endBlockDamage();
      }
   }

   public void a(bfx var1, bfd var2, pk var3, float var4) {
      double var5 = var3.P + (var3.s - var3.P) * var4;
      double var7 = var3.Q + (var3.t - var3.Q) * var4;
      double var9 = var3.R + (var3.u - var3.R) * var4;
      Collection var11 = this.getRenderedDamagedBlocks();
      if (!var11.isEmpty()) {
         this.i.a(bmh.g);
         this.s();
         var2.a(7, bms.a);
         var2.c(-var5, -var7, -var9);
         var2.c();
         Iterator var12 = var11.iterator();

         while (var12.hasNext()) {
            anb var13 = (anb)var12.next();
            cj var14 = (cj)var13.kB().ajl();
            double var15 = var14.n() - var5;
            double var17 = var14.o() - var7;
            double var19 = var14.p() - var9;
            afh var21 = this.k.p(var14).c();
            boolean var22 = !(var21 instanceof afs) && !(var21 instanceof agp) && !(var21 instanceof ajl) && !(var21 instanceof ajm);
            if (var22) {
               if (var15 * var15 + var17 * var17 + var19 * var19 > 1024.0) {
                  var12.remove();
               } else {
                  alz var23 = this.k.p(var14);
                  if (var23.c().t() != arm.a) {
                     int var24 = var13.aPp();
                     bmi var25 = this.z[var24];
                     bgd var26 = this.h.ae();
                     var26.a(var23, var14, var25, this.k);
                  }
               }
            }
         }

         var1.b();
         var2.c(0.0, 0.0, 0.0);
         this.t();
      }
   }

   public void a(wn var1, auh var2, int var3, float var4) {
      if (!BlockOverlay.drawSelectionBox(var2, var3) && var3 == 0 && var2.a == auh.a.b) {
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.c(0.0F, 0.0F, 0.0F, 0.4F);
         GL11.glLineWidth(2.0F);
         bfl.x();
         if (Config.isShaders()) {
            Shaders.disableTexture2D();
         }

         bfl.a(false);
         float var5 = 0.002F;
         cj var6 = var2.a();
         afh var7 = this.k.p(var6).c();
         if (var7.t() != arm.a && this.k.af().a(var6)) {
            var7.a(this.k, var6);
            double var8 = var1.P + (var1.s - var1.P) * var4;
            double var10 = var1.Q + (var1.t - var1.Q) * var4;
            double var12 = var1.R + (var1.u - var1.R) * var4;
            aug var14 = var7.b(this.k, var6);
            afh.a var15 = var7.R();
            if (var15 != afh.a.a) {
               var14 = BlockModelUtils.getOffsetBoundingBox(var14, var15, var6);
            }

            a(var14.b(0.002F, 0.002F, 0.002F).c(-var8, -var10, -var12));
         }

         bfl.a(true);
         bfl.w();
         if (Config.isShaders()) {
            Shaders.enableTexture2D();
         }

         bfl.k();
      }
   }

   public static void a(aug var0) {
      bfx var1 = bfx.a();
      bfd var2 = var1.c();
      var2.a(3, bms.e);
      var2.b(var0.a, var0.b, var0.c).d();
      var2.b(var0.d, var0.b, var0.c).d();
      var2.b(var0.d, var0.b, var0.f).d();
      var2.b(var0.a, var0.b, var0.f).d();
      var2.b(var0.a, var0.b, var0.c).d();
      var1.b();
      var2.a(3, bms.e);
      var2.b(var0.a, var0.e, var0.c).d();
      var2.b(var0.d, var0.e, var0.c).d();
      var2.b(var0.d, var0.e, var0.f).d();
      var2.b(var0.a, var0.e, var0.f).d();
      var2.b(var0.a, var0.e, var0.c).d();
      var1.b();
      var2.a(1, bms.e);
      var2.b(var0.a, var0.b, var0.c).d();
      var2.b(var0.a, var0.e, var0.c).d();
      var2.b(var0.d, var0.b, var0.c).d();
      var2.b(var0.d, var0.e, var0.c).d();
      var2.b(var0.d, var0.b, var0.f).d();
      var2.b(var0.d, var0.e, var0.f).d();
      var2.b(var0.a, var0.b, var0.f).d();
      var2.b(var0.a, var0.e, var0.f).d();
      var1.b();
   }

   public static void a(aug var0, int var1, int var2, int var3, int var4) {
      bfx var5 = bfx.a();
      bfd var6 = var5.c();
      var6.a(3, bms.f);
      var6.b(var0.a, var0.b, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.b, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.b, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.b, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.b, var0.c).b(var1, var2, var3, var4).d();
      var5.b();
      var6.a(3, bms.f);
      var6.b(var0.a, var0.e, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.e, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.e, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.e, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.e, var0.c).b(var1, var2, var3, var4).d();
      var5.b();
      var6.a(1, bms.f);
      var6.b(var0.a, var0.b, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.e, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.b, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.e, var0.c).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.b, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.d, var0.e, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.b, var0.f).b(var1, var2, var3, var4).d();
      var6.b(var0.a, var0.e, var0.f).b(var1, var2, var3, var4).d();
      var5.b();
   }

   private void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.o.a(var1, var2, var3, var4, var5, var6);
   }

   public void a(cj var1) {
      int var2 = var1.n();
      int var3 = var1.o();
      int var4 = var1.p();
      this.b(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
   }

   public void b(cj var1) {
      int var2 = var1.n();
      int var3 = var1.o();
      int var4 = var1.p();
      this.b(var2 - 1, var3 - 1, var4 - 1, var2 + 1, var3 + 1, var4 + 1);
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.b(var1 - 1, var2 - 1, var3 - 1, var4 + 1, var5 + 1, var6 + 1);
   }

   public void a(String var1, cj var2) {
      bpj var3 = this.y.get(var2);
      if (var3 != null) {
         this.h.W().b(var3);
         this.y.remove(var2);
      }

      if (var1 != null) {
         aak var4 = aak.b(var1);
         if (var4 != null) {
            this.h.q.a(var4.g());
         }

         bpf var5 = bpf.a(new jy(var1), var2.n(), var2.o(), var2.p());
         this.y.put(var2, var5);
         this.h.W().a(var5);
      }
   }

   public void a(String var1, double var2, double var4, double var6, float var8, float var9) {
   }

   public void a(wn var1, String var2, double var3, double var5, double var7, float var9, float var10) {
   }

   public void a(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      try {
         this.b(var1, var2, var3, var5, var7, var9, var11, var13, var15);
      } catch (Throwable var19) {
         b var17 = b.a(var19, "Exception while adding particle");
         c var18 = var17.a("Particle being added");
         var18.a("ID", var1);
         if (var15 != null) {
            var18.a("Parameters", var15);
         }

         var18.a("Position", new bfr$1(this, var3, var5, var7));
         throw new e(var17);
      }
   }

   private void a(cy var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      this.a(var1.c(), var1.e(), var2, var4, var6, var8, var10, var12, var14);
   }

   private beb b(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      if (this.h != null && this.h.ac() != null && this.h.j != null) {
         int var16 = this.h.t.aM;
         if (var16 == 1 && this.k.s.nextInt(3) == 0) {
            var16 = 2;
         }

         double var17 = this.h.ac().s - var3;
         double var19 = this.h.ac().t - var5;
         double var21 = this.h.ac().u - var7;
         if (var1 == cy.c.c() && !Config.isAnimatedExplosion()) {
            return null;
         } else if (var1 == cy.b.c() && !Config.isAnimatedExplosion()) {
            return null;
         } else if (var1 == cy.a.c() && !Config.isAnimatedExplosion()) {
            return null;
         } else if (var1 == cy.h.c() && !Config.isWaterParticles()) {
            return null;
         } else if (var1 == cy.i.c() && !Config.isVoidParticles()) {
            return null;
         } else if (var1 == cy.l.c() && !Config.isAnimatedSmoke()) {
            return null;
         } else if (var1 == cy.m.c() && !Config.isAnimatedSmoke()) {
            return null;
         } else if (var1 == cy.p.c() && !Config.isPotionParticles()) {
            return null;
         } else if (var1 == cy.q.c() && !Config.isPotionParticles()) {
            return null;
         } else if (var1 == cy.n.c() && !Config.isPotionParticles()) {
            return null;
         } else if (var1 == cy.o.c() && !Config.isPotionParticles()) {
            return null;
         } else if (var1 == cy.r.c() && !Config.isPotionParticles()) {
            return null;
         } else if (var1 == cy.y.c() && !Config.isPortalParticles()) {
            return null;
         } else if (var1 == cy.A.c() && !Config.isAnimatedFlame()) {
            return null;
         } else if (var1 == cy.E.c() && !Config.isAnimatedRedstone()) {
            return null;
         } else if (var1 == cy.s.c() && !Config.isDrippingWaterLava()) {
            return null;
         } else if (var1 == cy.t.c() && !Config.isDrippingWaterLava()) {
            return null;
         } else if (var1 == cy.d.c() && !Config.isFireworkParticles()) {
            return null;
         } else {
            if (!var2) {
               double var23 = 256.0;
               if (var1 == cy.j.c()) {
                  var23 = 38416.0;
               }

               if (var17 * var17 + var19 * var19 + var21 * var21 > var23) {
                  return null;
               }

               if (var16 > 1) {
                  return null;
               }
            }

            beb var25 = this.h.j.a(var1, var3, var5, var7, var9, var11, var13, var15);
            if (var1 == cy.e.c()) {
               CustomColors.updateWaterFX(var25, this.k, var3, var5, var7, this.renderEnv);
            }

            if (var1 == cy.f.c()) {
               CustomColors.updateWaterFX(var25, this.k, var3, var5, var7, this.renderEnv);
            }

            if (var1 == cy.N.c()) {
               CustomColors.updateWaterFX(var25, this.k, var3, var5, var7, this.renderEnv);
            }

            if (var1 == cy.w.c()) {
               CustomColors.updateMyceliumFX(var25);
            }

            if (var1 == cy.y.c()) {
               CustomColors.updatePortalFX(var25);
            }

            if (var1 == cy.E.c()) {
               CustomColors.updateReddustFX(var25, this.k, var3, var5, var7);
            }

            return var25;
         }
      } else {
         return null;
      }
   }

   public void a(pk var1) {
      RandomEntities.entityLoaded(var1, this.k);
      if (Config.isDynamicLights()) {
         DynamicLights.entityAdded(var1, this);
      }
   }

   public void b(pk var1) {
      RandomEntities.entityUnloaded(var1, this.k);
      if (Config.isDynamicLights()) {
         DynamicLights.entityRemoved(var1, this);
      }

      db.getInstance().getWrapper().getActiveModProfile().getOofMod().axv().p(var1.getBadlionEntity());
   }

   public void k() {
   }

   public void a(int var1, cj var2, int var3) {
      switch (var1) {
         case 1013:
         case 1018:
            if (this.h.ac() != null) {
               double var4 = var2.n() - this.h.ac().s;
               double var6 = var2.o() - this.h.ac().t;
               double var8 = var2.p() - this.h.ac().u;
               double var10 = Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
               double var12 = this.h.ac().s;
               double var14 = this.h.ac().t;
               double var16 = this.h.ac().u;
               if (var10 > 0.0) {
                  var12 += var4 / var10 * 2.0;
                  var14 += var6 / var10 * 2.0;
                  var16 += var8 / var10 * 2.0;
               }

               if (var1 == 1013) {
                  this.k.a(var12, var14, var16, "mob.wither.spawn", 1.0F, 1.0F, false);
               } else {
                  this.k.a(var12, var14, var16, "mob.enderdragon.end", 5.0F, 1.0F, false);
               }
            }
      }
   }

   public void a(wn var1, int var2, cj var3, int var4) {
      Random var5 = this.k.s;
      switch (var2) {
         case 1000:
            this.k.a(var3, "random.click", 1.0F, 1.0F, false);
            break;
         case 1001:
            this.k.a(var3, "random.click", 1.0F, 1.2F, false);
            break;
         case 1002:
            this.k.a(var3, "random.bow", 1.0F, 1.2F, false);
            break;
         case 1003:
            this.k.a(var3, "random.door_open", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1004:
            this.k.a(var3, "random.fizz", 0.5F, 2.6F + (var5.nextFloat() - var5.nextFloat()) * 0.8F, false);
            break;
         case 1005:
            if (zw.b(var4) instanceof aak) {
               this.k.a(var3, "records." + ((aak)zw.b(var4)).a);
            } else {
               this.k.a(var3, (String)null);
            }
            break;
         case 1006:
            this.k.a(var3, "random.door_close", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1007:
            this.k.a(var3, "mob.ghast.charge", 10.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1008:
            this.k.a(var3, "mob.ghast.fireball", 10.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1009:
            this.k.a(var3, "mob.ghast.fireball", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1010:
            this.k.a(var3, "mob.zombie.wood", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1011:
            this.k.a(var3, "mob.zombie.metal", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1012:
            this.k.a(var3, "mob.zombie.woodbreak", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1014:
            this.k.a(var3, "mob.wither.shoot", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1015:
            this.k.a(var3, "mob.bat.takeoff", 0.05F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1016:
            this.k.a(var3, "mob.zombie.infect", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1017:
            this.k.a(var3, "mob.zombie.unfect", 2.0F, (var5.nextFloat() - var5.nextFloat()) * 0.2F + 1.0F, false);
            break;
         case 1020:
            this.k.a(var3, "random.anvil_break", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1021:
            this.k.a(var3, "random.anvil_use", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 1022:
            this.k.a(var3, "random.anvil_land", 0.3F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2000:
            int var6 = var4 % 3 - 1;
            int var7 = var4 / 3 % 3 - 1;
            double var8 = var3.n() + var6 * 0.6 + 0.5;
            double var10 = var3.o() + 0.5;
            double var12 = var3.p() + var7 * 0.6 + 0.5;

            for (int var39 = 0; var39 < 10; var39++) {
               double var40 = var5.nextDouble() * 0.2 + 0.01;
               double var41 = var8 + var6 * 0.01 + (var5.nextDouble() - 0.5) * var7 * 0.5;
               double var42 = var10 + (var5.nextDouble() - 0.5) * 0.5;
               double var44 = var12 + var7 * 0.01 + (var5.nextDouble() - 0.5) * var6 * 0.5;
               double var45 = var6 * var40 + var5.nextGaussian() * 0.01;
               double var46 = -0.03 + var5.nextGaussian() * 0.01;
               double var48 = var7 * var40 + var5.nextGaussian() * 0.01;
               this.a(cy.l, var41, var42, var44, var45, var46, var48);
            }

            return;
         case 2001:
            afh var14 = afh.c(var4 & 4095);
            if (var14.t() != arm.a) {
               this.h.W().a(new bpf(new jy(var14.H.a()), (var14.H.d() + 1.0F) / 2.0F, var14.H.e() * 0.8F, var3.n() + 0.5F, var3.o() + 0.5F, var3.p() + 0.5F));
            }

            this.h.j.a(var3, var14.a(var4 >> 12 & 0xFF));
            break;
         case 2002:
            double var15 = var3.n();
            double var17 = var3.o();
            double var19 = var3.p();

            for (int var21 = 0; var21 < 8; var21++) {
               this.a(cy.K, var15, var17, var19, var5.nextGaussian() * 0.15, var5.nextDouble() * 0.2, var5.nextGaussian() * 0.15, zw.b(zy.bz), var4);
            }

            int var43 = zy.bz.g(var4);
            float var22 = (var43 >> 16 & 0xFF) / 255.0F;
            float var23 = (var43 >> 8 & 0xFF) / 255.0F;
            float var24 = (var43 >> 0 & 0xFF) / 255.0F;
            cy var25 = cy.n;
            if (zy.bz.h(var4)) {
               var25 = cy.o;
            }

            for (int var47 = 0; var47 < 100; var47++) {
               double var27 = var5.nextDouble() * 4.0;
               double var29 = var5.nextDouble() * Math.PI * 2.0;
               double var31 = Math.cos(var29) * var27;
               double var51 = 0.01 + var5.nextDouble() * 0.5;
               double var52 = Math.sin(var29) * var27;
               beb var53 = this.b(var25.c(), var25.e(), var15 + var31 * 0.1, var17 + 0.3, var19 + var52 * 0.1, var31, var51, var52);
               if (var53 != null) {
                  float var38 = 0.75F + var5.nextFloat() * 0.25F;
                  var53.b(var22 * var38, var23 * var38, var24 * var38);
                  var53.a((float)var27);
               }
            }

            this.k.a(var3, "game.potion.smash", 1.0F, this.k.s.nextFloat() * 0.1F + 0.9F, false);
            break;
         case 2003:
            double var26 = var3.n() + 0.5;
            double var28 = var3.o();
            double var30 = var3.p() + 0.5;

            for (int var49 = 0; var49 < 8; var49++) {
               this.a(cy.K, var26, var28, var30, var5.nextGaussian() * 0.15, var5.nextDouble() * 0.2, var5.nextGaussian() * 0.15, zw.b(zy.bH));
            }

            for (double var50 = 0.0; var50 < Math.PI * 2; var50 += Math.PI / 20) {
               this.a(cy.y, var26 + Math.cos(var50) * 5.0, var28 - 0.4, var30 + Math.sin(var50) * 5.0, Math.cos(var50) * -5.0, 0.0, Math.sin(var50) * -5.0);
               this.a(cy.y, var26 + Math.cos(var50) * 5.0, var28 - 0.4, var30 + Math.sin(var50) * 5.0, Math.cos(var50) * -7.0, 0.0, Math.sin(var50) * -7.0);
            }

            return;
         case 2004:
            for (int var32 = 0; var32 < 20; var32++) {
               double var33 = var3.n() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               double var35 = var3.o() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               double var37 = var3.p() + 0.5 + (this.k.s.nextFloat() - 0.5) * 2.0;
               this.k.a(cy.l, var33, var35, var37, 0.0, 0.0, 0.0, new int[0]);
               this.k.a(cy.A, var33, var35, var37, 0.0, 0.0, 0.0, new int[0]);
            }

            return;
         case 2005:
            ze.a(this.k, var3, var4);
      }
   }

   public void b(int var1, cj var2, int var3) {
      if (var3 >= 0 && var3 < 10) {
         kw var4 = this.x.get(var1);
         if (var4 == null || var4.b().n() != var2.n() || var4.b().o() != var2.o() || var4.b().p() != var2.p()) {
            var4 = new kw(var1, var2);
            this.x.put(var1, var4);
         }

         var4.a(var3);
         var4.b(this.w);
      } else {
         this.x.remove(var1);
      }
   }

   public void m() {
      this.ac = true;
   }

   public boolean hasNoChunkUpdates() {
      return this.l.isEmpty() && this.N.hasChunkUpdates();
   }

   public void resetClouds() {
      this.cloudRenderer.reset();
   }

   public int getCountRenderers() {
      return this.o.f.length;
   }

   public int getCountActiveRenderers() {
      return this.m.size();
   }

   public int getCountEntitiesRendered() {
      return this.S;
   }

   public int getCountTileEntitiesRendered() {
      return this.countTileEntitiesRendered;
   }

   public int getCountLoadedChunks() {
      if (this.k == null) {
         return 0;
      } else {
         amv var1 = this.k.N();
         if (var1 == null) {
            return 0;
         } else {
            if (var1 != this.worldChunkProvider) {
               this.worldChunkProvider = var1;
               this.worldChunkProviderMap = (nq)Reflector.getFieldValue(var1, Reflector.ChunkProviderClient_chunkMapping);
            }

            return this.worldChunkProviderMap == null ? 0 : this.worldChunkProviderMap.a();
         }
      }
   }

   public int getCountChunksToUpdate() {
      return this.l.size();
   }

   public bht getRenderChunk(cj var1) {
      return this.o.a(var1);
   }

   public bdb getWorld() {
      return this.k;
   }

   private void clearRenderInfos() {
      dt.w("clear-render-info");
      if (renderEntitiesCounter > 0) {
         this.m = new ArrayList<>(this.m.size() + 16);
         this.renderInfosEntities = new ArrayList<>(this.renderInfosEntities.size() + 16);
         this.renderInfosTileEntities = new ArrayList<>(this.renderInfosTileEntities.size() + 16);
      } else {
         this.m.clear();
         this.renderInfosEntities.clear();
         this.renderInfosTileEntities.clear();
      }

      dt.x("clear-render-info");
   }

   public void onPlayerPositionSet() {
      if (this.firstWorldLoad) {
         this.a();
         this.firstWorldLoad = false;
      }
   }

   public void pauseChunkUpdates() {
      if (this.N != null) {
         this.N.pauseChunkUpdates();
      }
   }

   public void resumeChunkUpdates() {
      if (this.N != null) {
         this.N.resumeChunkUpdates();
      }
   }

   public void a(Collection<akw> var1, Collection<akw> var2) {
      synchronized (this.n) {
         this.n.removeAll(var1);
         this.n.addAll(var2);
      }
   }

   public void startTileEntities() {
      if (this.tileEntityData != null) {
         this.renderingTileEntities = true;
         GL15.glBindBuffer(34962, this.tileEntityData.Mx());
         GL11.glVertexPointer(3, 5126, 24, 0L);
         GL11.glEnableClientState(32884);
         GL11.glTexCoordPointer(2, 5126, 24, 12L);
         GL11.glEnableClientState(32888);
         GL11.glNormalPointer(5120, 24, 20L);
         GL11.glEnableClientState(32885);
      }
   }

   public void finishTileEntities() {
      if (this.tileEntityData != null) {
         GL11.glDisableClientState(32884);
         GL11.glDisableClientState(32888);
         GL11.glDisableClientState(32885);
         GL15.glBindBuffer(34962, 0);
         this.renderingTileEntities = false;
      }
   }

   public Collection<anb> getRenderedDamagedBlocks() {
      Collection var1 = this.x.values().stream().map(var0 -> new anb(new aQt(var0.b()), var0.c())).collect(Collectors.toList());
      return ana.aPn().s(var1);
   }

   public static class a {
      final bht a;
      cq b;
      int c;

      public a(bht var1, cq var2, int var3) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
      }

      public void setFacingBit(byte var1, cq var2) {
         this.c = this.c | var1 | 1 << var2.ordinal();
      }

      public boolean isFacingBit(cq var1) {
         return (this.c & 1 << var1.ordinal()) > 0;
      }

      private void initialize(cq var1, int var2) {
         this.b = var1;
         this.c = var2;
      }
   }
}
