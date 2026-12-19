import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import net.optifine.render.VboRegion;
import org.lwjgl.opengl.ARBVertexBufferObject;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GLContext;

public class bga {
   protected final bfr a;
   protected final adm b;
   protected int c;
   protected int d;
   protected int e;
   public bht[] f;
   private Map<adg, VboRegion[]> mapVboRegions = new HashMap<>();

   public bga(adm var1, int var2, bfr var3, bhu var4) {
      this.a = var3;
      this.b = var1;
      this.a(var2);
      this.a(var4);
   }

   protected void a(bhu var1) {
      int var2 = this.d * this.c * this.e;
      this.f = new bht[var2];
      int var3 = 0;
      ContextCapabilities var4 = GLContext.getCapabilities();
      boolean var5 = !var4.OpenGL15 && var4.GL_ARB_vertex_buffer_object;
      boolean var6 = Config.isVbo() && Config.isRenderRegions();
      IntBuffer var7 = var6 ? avd.f(384) : null;
      if (var7 != null) {
         if (var5) {
            ARBVertexBufferObject.glGenBuffersARB(var7);
         } else {
            GL15.glGenBuffers(var7);
         }
      }

      int var8 = this.c;
      int var9 = this.d;
      int var10 = this.e;

      for (int var11 = 0; var11 < var8; var11++) {
         for (int var12 = 0; var12 < var9; var12++) {
            for (int var13 = 0; var13 < var10; var13++) {
               int var14 = (var13 * var8 + var11) * var9 + var12;
               bht var15 = var1.a(this.b, this.a, cj.a, var3++);
               var15.setPosition(var12 * 16, var11 * 16, var13 * 16);
               this.f[var14] = var15;
               if (var7 != null) {
                  this.updateVboRegion(var15, var7);
               }
            }
         }
      }

      if (var7 != null) {
         if (var5) {
            ARBVertexBufferObject.glDeleteBuffersARB(var7);
         } else {
            GL15.glDeleteBuffers(var7);
         }
      }

      for (int var20 = 0; var20 < this.f.length; var20++) {
         bht var21 = this.f[var20];
         cj var22 = var21.j();
         int var23 = var22.n();
         int var24 = var22.o();
         int var16 = var22.p();

         for (int var17 = 0; var17 < cq.n.length; var17++) {
            cq var18 = cq.n[var17];
            bht var19 = this.getRenderChunk(var23 + var18.g() * 16, var24 + var18.h() * 16, var16 + var18.i() * 16);
            var21.setRenderChunkNeighbour(var18, var19);
         }
      }
   }

   public void a() {
      for (bht var4 : this.f) {
         var4.a();
      }

      this.deleteVboRegions();
   }

   protected void a(int var1) {
      int var2 = var1 * 2 + 1;
      this.d = var2;
      this.c = 16;
      this.e = var2;
   }

   public void a(double var1, double var3) {
      int var5 = ns.c(var1) - 8;
      int var6 = ns.c(var3) - 8;
      int var7 = this.d * 16;

      for (int var8 = 0; var8 < this.d; var8++) {
         int var9 = this.a(var5, var7, var8);

         for (int var10 = 0; var10 < this.e; var10++) {
            int var11 = this.a(var6, var7, var10);

            for (int var12 = 0; var12 < this.c; var12++) {
               int var13 = var12 * 16;
               bht var14 = this.f[(var10 * this.c + var12) * this.d + var8];
               cj var15 = var14.j();
               if (var15.n() != var9 || var15.o() != var13 || var15.p() != var11) {
                  var14.setPosition(var9, var13, var11);
               }
            }
         }
      }
   }

   private int a(int var1, int var2, int var3) {
      int var4 = var3 * 16;
      int var5 = var4 - var1 + var2 / 2;
      if (var5 < 0) {
         var5 -= var2 - 1;
      }

      return var4 - var5 / var2 * var2;
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = ns.a(var1, 16);
      int var8 = ns.a(var2, 16);
      int var9 = ns.a(var3, 16);
      int var10 = ns.a(var4, 16);
      int var11 = ns.a(var5, 16);
      int var12 = ns.a(var6, 16);

      for (int var13 = var7; var13 <= var10; var13++) {
         int var14 = var13 % this.d;
         if (var14 < 0) {
            var14 += this.d;
         }

         for (int var15 = var8; var15 <= var11; var15++) {
            int var16 = var15 % this.c;
            if (var16 < 0) {
               var16 += this.c;
            }

            for (int var17 = var9; var17 <= var12; var17++) {
               int var18 = var17 % this.e;
               if (var18 < 0) {
                  var18 += this.e;
               }

               int var19 = (var18 * this.c + var16) * this.d + var14;
               bht var20 = this.f[var19];
               var20.a(true);
            }
         }
      }
   }

   public bht getRenderChunk(int var1, int var2, int var3) {
      int var4 = var1 >> 4;
      int var5 = var2 >> 4;
      int var6 = var3 >> 4;
      if (var5 >= 0 && var5 < this.c) {
         var4 %= this.d;
         if (var4 < 0) {
            var4 += this.d;
         }

         var6 %= this.e;
         if (var6 < 0) {
            var6 += this.e;
         }

         int var7 = (var6 * this.c + var5) * this.d + var4;
         return this.f[var7];
      } else {
         return null;
      }
   }

   public bht a(cj var1) {
      return this.getRenderChunk(var1.n(), var1.o(), var1.p());
   }

   private void updateVboRegion(bht var1, IntBuffer var2) {
      cj var3 = var1.j();
      int var4 = var3.n() >> 8 << 8;
      int var5 = var3.p() >> 8 << 8;
      adg var6 = new adg(var4, var5);
      adf[] var7 = bht.ENUM_WORLD_BLOCK_LAYERS;
      VboRegion[] var8 = this.mapVboRegions.get(var6);
      if (var8 == null) {
         var8 = new VboRegion[var7.length];

         for (int var12 = 0; var12 < var7.length; var12++) {
            var8[var12] = new VboRegion(var7[var12], var2.get());
            var1.b(var12).setVboRegion(var8[var12]);
         }

         this.mapVboRegions.put(var6, var8);
      } else {
         for (int var9 = 0; var9 < var7.length; var9++) {
            VboRegion var10 = var8[var9];
            var1.b(var9).setVboRegion(var10);
         }
      }
   }

   public void deleteVboRegions() {
      for (adg var2 : this.mapVboRegions.keySet()) {
         VboRegion[] var3 = this.mapVboRegions.get(var2);

         for (int var4 = 0; var4 < var3.length; var4++) {
            VboRegion var5 = var3[var4];
            if (var5 != null) {
               var5.deleteGlBuffers();
            }

            var3[var4] = null;
         }
      }

      this.mapVboRegions.clear();
   }
}
