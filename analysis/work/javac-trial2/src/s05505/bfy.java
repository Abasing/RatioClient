import java.util.ArrayList;
import java.util.List;
import net.badlion.a.LU;
import net.badlion.a.cM;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.w;
import net.optifine.render.VboRegion;
import net.optifine.shaders.ShadersRender;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;

public class bfy extends bfh {
   private double c;
   private double d;
   private double e;
   private final List<Vector3i> vertexBuffers = new ArrayList<>();

   @Override
   public void a(adf var1) {
      if (this.b) {
         w var2 = db.getInstance().getWrapper().getActiveModProfile().getBedColorChanger();
         List var3 = this.a;
         if (!Config.isRenderRegions()) {
            boolean var12 = db.jq.Ne() && !Config.modifiesChunkRendering();
            if (var12) {
               LU var14 = db.jq.Ni();
               List var16 = this.vertexBuffers;
               var16.clear();
               int var18 = 0;

               for (int var20 = var3.size(); var18 < var20; var18++) {
                  bht var21 = (bht)var3.get(var18);
                  bmt var22 = var21.b(var1.ordinal());
                  if (var22.chunkPos != null) {
                     var16.add(var22.chunkPos);
                  }
               }

               var14.a(var16, var1.ordinal(), this.c, this.d, this.e);
               bfl.G();
               var3.clear();
               return;
            }

            int var13 = 0;

            for (int var15 = var3.size(); var13 < var15; var13++) {
               bht var17 = (bht)var3.get(var13);
               bmt var19 = var17.b(var1.ordinal());
               bfl.E();
               this.a(var17);
               var17.f();
               var19.a();
               this.a();
               if (var19.faceVertexCount != null
                  && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()
                  && cM.eQ()) {
                  var19.drawArraysCulled(var17.j(), 7);
               } else {
                  var19.a(7);
               }

               bfl.F();
            }
         } else {
            int var4 = Integer.MIN_VALUE;
            int var5 = Integer.MIN_VALUE;
            VboRegion var6 = null;
            int var7 = 0;

            for (int var8 = var3.size(); var7 < var8; var7++) {
               bht var9 = (bht)var3.get(var7);
               bmt var10 = var9.b(var1.ordinal());
               VboRegion var11 = var10.getVboRegion();
               if (var11 != var6 || var4 != var9.regionX || var5 != var9.regionZ) {
                  if (var6 != null) {
                     this.drawRegion(var4, var5, var6);
                  }

                  var4 = var9.regionX;
                  var5 = var9.regionZ;
                  var6 = var11;
               }

               var10.a(7);
            }

            if (var6 != null) {
               this.drawRegion(var4, var5, var6);
            }
         }

         bqs.g(bqs.R, 0);
         bfl.G();
         this.a.clear();
      }
   }

   public void a() {
      if (Config.isShaders()) {
         ShadersRender.setupArrayPointersVbo();
      } else {
         GL11.glVertexPointer(3, 5126, 28, 0L);
         GL11.glColorPointer(4, 5121, 28, 12L);
         GL11.glTexCoordPointer(2, 5126, 28, 16L);
         bqs.l(bqs.r);
         GL11.glTexCoordPointer(2, 5122, 28, 24L);
         bqs.l(bqs.q);
      }
   }

   @Override
   public void a(double var1, double var3, double var5) {
      this.c = var1;
      this.d = var3;
      this.e = var5;
      super.a(var1, var3, var5);
   }

   private void drawRegion(int var1, int var2, VboRegion var3) {
      bfl.E();
      this.preRenderRegion(var1, 0, var2);
      var3.finishDraw(this);
      bfl.F();
   }

   public void preRenderRegion(int var1, int var2, int var3) {
      bfl.b((float)(var1 - this.c), (float)(var2 - this.d), (float)(var3 - this.e));
   }
}
