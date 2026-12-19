import cj.a;
import com.google.common.collect.Sets;
import java.util.BitSet;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.aQq;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.c;
import net.badlion.clientcommon.mods.render.w;
import net.optifine.BlockPosM;
import net.optifine.CustomBlockLayers;
import net.optifine.override.ChunkCacheOF;
import net.optifine.reflect.Reflector;
import net.optifine.reflect.ReflectorForge;
import net.optifine.render.AabbFrame;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;
import org.joml.Vector3i;

public class bht {
   protected final adm d;
   private final bfr e;
   public static int a;
   private final cj f = new a();
   public bhq b = bhq.a;
   private final ReentrantLock g = new ReentrantLock();
   private final ReentrantLock h = new ReentrantLock();
   private bhn i = null;
   private final Set<akw> j = Sets.newHashSet();
   private final int k;
   private final bmt[] m;
   public aug c;
   private int n = -1;
   public boolean o = true;
   private EnumMap<cq, cj> p = null;
   private cj[] positionOffsets16 = new cj[cq.n.length];
   public static final adf[] ENUM_WORLD_BLOCK_LAYERS = adf.values();
   private final adf[] blockLayersSingle = new adf[1];
   private final boolean isMipmaps = Config.isMipmaps();
   private static final boolean fixBlockLayer = true;
   private boolean playerUpdate = false;
   public int regionX;
   public int regionZ;
   private final bht[] renderChunksOfset16 = new bht[6];
   private boolean renderChunksOffset16Updated = false;
   private amy chunk;
   private bht[] renderChunkNeighbours = new bht[cq.n.length];
   private bht[] renderChunkNeighboursValid = new bht[cq.n.length];
   private boolean renderChunkNeighboursUpated = false;
   private bfr.a renderInfo = new bfr.a(this, (cq)null, 0);
   public AabbFrame boundingBoxParent;
   private boolean needsImmediateUpdate;

   public bht(adm var1, bfr var2, cj var3, int var4) {
      this.d = var1;
      this.e = var2;
      this.k = var4;
      if (!var3.equals(this.j())) {
         this.a(var3);
      }

      if (bqs.f()) {
         this.m = new bmt[ENUM_WORLD_BLOCK_LAYERS.length];
         boolean var5 = !Config.isRenderRegions();
         Vector3i var6 = new Vector3i(var3.n(), var3.o(), var3.p());

         for (int var7 = 0; var7 < ENUM_WORLD_BLOCK_LAYERS.length; var7++) {
            this.m[var7] = new bmt(bms.a, var5);
            this.m[var7].chunkPos = var6;
         }
      } else {
         this.m = null;
      }
   }

   public boolean a(int var1) {
      if (this.n == var1) {
         return false;
      } else {
         this.n = var1;
         return true;
      }
   }

   public bmt b(int var1) {
      bmt[] var2 = this.m;
      return var2 != null ? var2[var1] : null;
   }

   public void setPosition(int var1, int var2, int var3) {
      this.h();
      ((a)this.f).c(var1, var2, var3);
      if (this.m != null) {
         Vector3i var4 = new Vector3i(var1, var2, var3);

         for (int var5 = 0; var5 < ENUM_WORLD_BLOCK_LAYERS.length; var5++) {
            this.m[var5].chunkPos = var4;
         }
      }

      byte var7 = 8;
      this.regionX = var1 >> var7 << var7;
      this.regionZ = var3 >> var7 << var7;
      this.c = new aug(var1, var2, var3, var1 + 16, var2 + 16, var3 + 16);
      this.m();

      for (int var8 = 0; var8 < this.positionOffsets16.length; var8++) {
         this.positionOffsets16[var8] = null;
      }

      this.renderChunksOffset16Updated = false;
      this.renderChunkNeighboursUpated = false;

      for (int var9 = 0; var9 < this.renderChunkNeighbours.length; var9++) {
         bht var6 = this.renderChunkNeighbours[var9];
         if (var6 != null) {
            var6.renderChunkNeighboursUpated = false;
         }
      }

      this.chunk = null;
      this.boundingBoxParent = null;
   }

   public void a(cj var1) {
      this.setPosition(var1.n(), var1.o(), var1.p());
   }

   public void a(float var1, float var2, float var3, bhn var4) {
      bhq var5 = var4.c();
      if (var5.c() != null && !var5.b(adf.d)) {
         bfd var6 = var4.d().a(adf.d);
         this.a(var6, this.f);
         var6.a(var5.c());
         this.a(adf.d, var1, var2, var3, var6, var5);
      }
   }

   public void b(float var1, float var2, float var3, bhn var4) {
      bhq var5 = new bhq();
      boolean var6 = true;
      cj var7 = new cj(this.f);
      cj var8 = var7.a(15, 15, 15);
      var4.f().lock();

      try {
         if (var4.a() != bhn.a.b) {
            return;
         }

         var4.a(var5);
      } finally {
         var4.f().unlock();
      }

      bhw var9 = new bhw();
      HashSet var10 = Sets.newHashSet();
      net.badlion.clientcommon.hooks.c.aoz.remove(new Vector3i(this.f.n() >> 4, this.f.o() / 16, this.f.p() >> 4));
      if (!this.isChunkRegionEmpty(var7)) {
         a++;
         ChunkCacheOF var11 = this.makeChunkCacheOF(var7);
         var11.renderStart();
         boolean[] var12 = new boolean[ENUM_WORLD_BLOCK_LAYERS.length];
         bgd var13 = ave.A().ae();
         boolean var14 = false;
         boolean var15 = false;
         w var16 = Wrapper.getInstance().getActiveModProfile().getBedColorChanger();

         for (BlockPosM var18 : BlockPosM.getAllInBoxMutable(var7, var8)) {
            alz var19 = var11.p(var18);
            afh var20 = var19.c();
            if (var20.c()) {
               var9.a(var18);
            }

            boolean var21 = var16.gi(var20 instanceof afg);
            if (ReflectorForge.blockHasTileEntity(var19) || var21) {
               Object var22;
               if (var21) {
                  cj var23 = new cj(var18);
                  var22 = new aQq(zd.o, var23, this.d);
                  var5.a((akw)var22);
                  var10.add(var22);
               } else {
                  var22 = var11.s(new cj(var18));
               }

               bhd var43 = bhc.a.b((akw)var22);
               if (var22 != null && var43 != null) {
                  var5.a((akw)var22);
                  if (var43.a()) {
                     var10.add(var22);
                  }
               }
            }

            if (!var21) {
               adf[] var42;
               if (var14) {
                  var42 = ENUM_WORLD_BLOCK_LAYERS;
               } else {
                  var42 = this.blockLayersSingle;
                  var42[0] = var20.m();
               }

               for (int var44 = 0; var44 < var42.length; var44++) {
                  adf var24 = var42[var44];
                  if (var14) {
                     boolean var25 = Reflector.callBoolean(var20, Reflector.ForgeBlock_canRenderInLayer, new Object[]{var24});
                     if (!var25) {
                        continue;
                     }
                  }

                  if (var15) {
                     Reflector.callVoid(Reflector.ForgeHooksClient_setRenderLayer, new Object[]{var24});
                  }

                  var24 = this.fixBlockLayer(var19, var24);
                  int var46 = var24.ordinal();
                  if (var20.b() != -1) {
                     bfd var26 = var4.d().a(var46);
                     var26.setBlockLayer(var24);
                     RenderEnv var27 = var26.getRenderEnv(var19, var18);
                     var27.setRegionRenderCacheBuilder(var4.d());
                     if (!var5.d(var24)) {
                        var5.c(var24);
                        this.a(var26, var7);
                     }

                     var12[var46] |= var13.a(var19, var18, var11, var26);
                     if (var27.isOverlaysRendered()) {
                        this.postRenderOverlays(var4.d(), var5, var12);
                        var27.setOverlaysRendered(false);
                     }
                  }
               }

               if (var15) {
                  Reflector.callVoid(Reflector.ForgeHooksClient_setRenderLayer, new Object[]{null});
               }
            }
         }

         for (adf var40 : ENUM_WORLD_BLOCK_LAYERS) {
            if (var12[var40.ordinal()]) {
               var5.a(var40);
            }

            if (var5.d(var40)) {
               if (Config.isShaders()) {
                  SVertexBuilder.calcNormalChunkLayer(var4.d().a(var40));
               }

               bfd var41 = var4.d().a(var40);
               this.a(var40, var1, var2, var3, var41, var5);
               if (var41.animatedSprites != null) {
                  var5.setAnimatedSprites(var40, (BitSet)var41.animatedSprites.clone());
               }
            } else {
               var5.setAnimatedSprites(var40, (BitSet)null);
            }
         }

         var11.renderFinish();
      }

      var5.a(var9.a());
      this.g.lock();

      try {
         HashSet var35 = Sets.newHashSet(var10);
         HashSet var36 = Sets.newHashSet(this.j);
         var35.removeAll(this.j);
         var36.removeAll(var10);
         this.j.clear();
         this.j.addAll(var10);
         this.e.a(var36, var35);
      } finally {
         this.g.unlock();
      }
   }

   protected void b() {
      this.g.lock();

      try {
         if (this.i != null && this.i.a() != bhn.a.d) {
            this.i.e();
            this.i = null;
         }
      } finally {
         this.g.unlock();
      }
   }

   public ReentrantLock c() {
      return this.g;
   }

   public bhn d() {
      this.g.lock();

      bhn var1;
      try {
         this.b();
         this.i = new bhn(this, bhn.b.a);
         var1 = this.i;
      } finally {
         this.g.unlock();
      }

      return var1;
   }

   public bhn e() {
      this.g.lock();

      Object var3;
      try {
         if (this.i == null || this.i.a() != bhn.a.a) {
            if (this.i != null && this.i.a() != bhn.a.d) {
               this.i.e();
               this.i = null;
            }

            this.i = new bhn(this, bhn.b.b);
            this.i.a(this.b);
            return this.i;
         }

         Object var2 = null;
         var3 = var2;
      } finally {
         this.g.unlock();
      }

      return (bhn)var3;
   }

   protected void a(bfd var1, cj var2) {
      var1.a(7, bms.a);
      if (Config.isRenderRegions()) {
         byte var3 = 8;
         int var4 = var2.n() >> var3 << var3;
         int var5 = var2.o() >> var3 << var3;
         int var6 = var2.p() >> var3 << var3;
         var4 = this.regionX;
         var6 = this.regionZ;
         var1.c((double)(-var4), (double)(-var5), (double)(-var6));
      } else {
         var1.c((double)(-var2.n()), (double)(-var2.o()), (double)(-var2.p()));
      }
   }

   protected void a(adf var1, float var2, float var3, float var4, bfd var5, bhq var6) {
      if (var1 == adf.d && !var6.b(var1)) {
         var5.a(var2, var3, var4);
         var6.a(var5.a());
      }

      var5.e();
   }

   private void m() {
   }

   public void f() {
      bfl.b(-8.0F, -8.0F, -8.0F);
      bfl.a(1.000001F, 1.000001F, 1.000001F);
      bfl.b(8.0F, 8.0F, 8.0F);
   }

   public bhq g() {
      return this.b;
   }

   public void a(bhq var1) {
      this.h.lock();

      try {
         this.b = var1;
      } finally {
         this.h.unlock();
      }
   }

   public void h() {
      this.b();
      this.b = bhq.a;
   }

   public void a() {
      this.h();
      if (this.m != null) {
         for (int var1 = 0; var1 < ENUM_WORLD_BLOCK_LAYERS.length; var1++) {
            this.m[var1].c();
         }
      }
   }

   public cj j() {
      return this.f;
   }

   public void a(boolean var1) {
      boolean var2 = Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().hasChunkBuildOptimizations18();
      if (!var2) {
         this.o = var1;
         if (var1) {
            if (this.isWorldPlayerUpdate()) {
               this.playerUpdate = true;
            }
         } else {
            this.playerUpdate = false;
         }
      } else {
         if (this.o) {
            var1 |= this.needsImmediateUpdate;
         }

         this.o = true;
         this.needsImmediateUpdate = var1;
         if (this.isWorldPlayerUpdate()) {
            this.playerUpdate = true;
         }
      }
   }

   public void clearNeedsUpdate() {
      this.o = false;
      boolean var1 = Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().hasChunkBuildOptimizations18();
      if (var1) {
         this.needsImmediateUpdate = false;
         this.playerUpdate = false;
      }
   }

   public boolean needsImmediateUpdate() {
      boolean var1 = Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().hasChunkBuildOptimizations18();
      return var1 ? false : this.o && this.needsImmediateUpdate;
   }

   public boolean l() {
      return this.o;
   }

   public cj a(cq var1) {
      return this.getPositionOffset16(var1);
   }

   public cj getPositionOffset16(cq var1) {
      int var2 = var1.a();
      cj var3 = this.positionOffsets16[var2];
      if (var3 == null) {
         var3 = this.j().a(var1, 16);
         this.positionOffsets16[var2] = var3;
      }

      return var3;
   }

   private boolean isWorldPlayerUpdate() {
      if (this.d instanceof bdb) {
         bdb var1 = (bdb)this.d;
         return var1.isPlayerUpdate();
      } else {
         return false;
      }
   }

   public boolean isPlayerUpdate() {
      return this.playerUpdate;
   }

   protected bff createRegionRenderCache(adm var1, cj var2, cj var3, int var4) {
      return new bff(var1, var2, var3, var4);
   }

   private adf fixBlockLayer(alz var1, adf var2) {
      if (CustomBlockLayers.isActive()) {
         adf var3 = CustomBlockLayers.getRenderLayer(var1);
         if (var3 != null) {
            return var3;
         }
      }

      if (this.isMipmaps) {
         if (var2 == adf.c) {
            afh var4 = var1.c();
            if (var4 instanceof ajb) {
               return var2;
            }

            if (var4 instanceof afo) {
               return var2;
            }

            return adf.b;
         }
      } else if (var2 == adf.b) {
         return adf.c;
      }

      return var2;
   }

   private void postRenderOverlays(bfg var1, bhq var2, boolean[] var3) {
      this.postRenderOverlay(adf.c, var1, var2, var3);
      this.postRenderOverlay(adf.b, var1, var2, var3);
      this.postRenderOverlay(adf.d, var1, var2, var3);
   }

   private void postRenderOverlay(adf var1, bfg var2, bhq var3, boolean[] var4) {
      bfd var5 = var2.a(var1);
      if (var5.isDrawing()) {
         var3.c(var1);
         var4[var1.ordinal()] = true;
      }
   }

   private ChunkCacheOF makeChunkCacheOF(cj var1) {
      cj var2 = var1.a(-1, -1, -1);
      cj var3 = var1.a(16, 16, 16);
      bff var4 = this.createRegionRenderCache(this.d, var2, var3, 1);
      return new ChunkCacheOF(var4, var2, var3, 1);
   }

   public bht getRenderChunkOffset16(bga var1, cq var2) {
      if (!this.renderChunksOffset16Updated) {
         for (int var3 = 0; var3 < cq.n.length; var3++) {
            cq var4 = cq.n[var3];
            cj var5 = this.a(var4);
            this.renderChunksOfset16[var3] = var1.a(var5);
         }

         this.renderChunksOffset16Updated = true;
      }

      return this.renderChunksOfset16[var2.ordinal()];
   }

   public amy getChunk() {
      return this.getChunk(this.f);
   }

   private amy getChunk(cj var1) {
      amy var2 = this.chunk;
      if (var2 != null && var2.o()) {
         return var2;
      } else {
         var2 = this.d.f(var1);
         this.chunk = var2;
         return var2;
      }
   }

   public boolean isChunkRegionEmpty() {
      return this.isChunkRegionEmpty(this.f);
   }

   private boolean isChunkRegionEmpty(cj var1) {
      int var2 = var1.o();
      int var3 = var2 + 15;
      return this.getChunk(var1).c(var2, var3);
   }

   public void setRenderChunkNeighbour(cq var1, bht var2) {
      this.renderChunkNeighbours[var1.ordinal()] = var2;
      this.renderChunkNeighboursValid[var1.ordinal()] = var2;
   }

   public bht getRenderChunkNeighbour(cq var1) {
      if (!this.renderChunkNeighboursUpated) {
         this.updateRenderChunkNeighboursValid();
      }

      return this.renderChunkNeighboursValid[var1.ordinal()];
   }

   public bfr.a getRenderInfo() {
      return this.renderInfo;
   }

   private void updateRenderChunkNeighboursValid() {
      int var1 = this.j().n();
      int var2 = this.j().p();
      int var3 = cq.c.ordinal();
      int var4 = cq.d.ordinal();
      int var5 = cq.e.ordinal();
      int var6 = cq.f.ordinal();
      this.renderChunkNeighboursValid[var3] = this.renderChunkNeighbours[var3].j().p() == var2 - 16 ? this.renderChunkNeighbours[var3] : null;
      this.renderChunkNeighboursValid[var4] = this.renderChunkNeighbours[var4].j().p() == var2 + 16 ? this.renderChunkNeighbours[var4] : null;
      this.renderChunkNeighboursValid[var5] = this.renderChunkNeighbours[var5].j().n() == var1 - 16 ? this.renderChunkNeighbours[var5] : null;
      this.renderChunkNeighboursValid[var6] = this.renderChunkNeighbours[var6].j().n() == var1 + 16 ? this.renderChunkNeighbours[var6] : null;
      this.renderChunkNeighboursUpated = true;
   }

   public boolean isBoundingBoxInFrustum(bia var1, int var2) {
      return this.getBoundingBoxParent().isBoundingBoxInFrustumFully(var1, var2) ? true : var1.a(this.c);
   }

   public AabbFrame getBoundingBoxParent() {
      if (this.boundingBoxParent == null) {
         cj var1 = this.j();
         int var2 = var1.n();
         int var3 = var1.o();
         int var4 = var1.p();
         byte var5 = 5;
         int var6 = var2 >> var5 << var5;
         int var7 = var3 >> var5 << var5;
         int var8 = var4 >> var5 << var5;
         if (var6 != var2 || var7 != var3 || var8 != var4) {
            AabbFrame var9 = this.e.getRenderChunk(new cj(var6, var7, var8)).getBoundingBoxParent();
            if (var9 != null && var9.a == var6 && var9.b == var7 && var9.c == var8) {
               this.boundingBoxParent = var9;
            }
         }

         if (this.boundingBoxParent == null) {
            int var10 = 1 << var5;
            this.boundingBoxParent = new AabbFrame(var6, var7, var8, var6 + var10, var7 + var10, var8 + var10);
         }
      }

      return this.boundingBoxParent;
   }

   @Override
   public String toString() {
      return "pos: " + this.j() + ", frameIndex: " + this.n;
   }
}
