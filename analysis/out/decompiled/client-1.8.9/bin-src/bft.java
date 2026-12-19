import java.nio.Buffer;
import java.nio.IntBuffer;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.w;
import org.lwjgl.opengl.GL11;

public class bft extends bfh {
   private double c;
   private double d;
   private double e;
   IntBuffer bufferLists = avd.f(16);

   @Override
   public void a(adf var1) {
      if (this.b) {
         w var2 = db.getInstance().getWrapper().getActiveModProfile().getBedColorChanger();
         if (!Config.isRenderRegions()) {
            for (bht var10 : this.a) {
               bhs var11 = (bhs)var10;
               bfl.E();
               this.a(var10);
               GL11.glCallList(var11.a(var1, var11.g()));
               bfl.F();
            }
         } else {
            int var3 = Integer.MIN_VALUE;
            int var4 = Integer.MIN_VALUE;

            for (bht var6 : this.a) {
               bhs var7 = (bhs)var6;
               if (var3 != var6.regionX || var4 != var6.regionZ) {
                  if (this.bufferLists.position() > 0) {
                     this.drawRegion(var3, var4, this.bufferLists);
                  }

                  var3 = var6.regionX;
                  var4 = var6.regionZ;
               }

               if (this.bufferLists.position() >= this.bufferLists.capacity()) {
                  IntBuffer var8 = avd.f(this.bufferLists.capacity() * 2);
                  ((Buffer)this.bufferLists).flip();
                  var8.put(this.bufferLists);
                  this.bufferLists = var8;
               }

               this.bufferLists.put(var7.a(var1, var7.g()));
            }

            if (this.bufferLists.position() > 0) {
               this.drawRegion(var3, var4, this.bufferLists);
            }
         }

         if (Config.isMultiTexture()) {
            bfl.bindCurrentTexture();
         }

         bfl.G();
         this.a.clear();
      }
   }

   @Override
   public void a(double var1, double var3, double var5) {
      this.c = var1;
      this.d = var3;
      this.e = var5;
      super.a(var1, var3, var5);
   }

   private void drawRegion(int var1, int var2, IntBuffer var3) {
      bfl.E();
      this.preRenderRegion(var1, 0, var2);
      ((Buffer)var3).flip();
      bfl.callLists(var3);
      ((Buffer)var3).clear();
      bfl.F();
   }

   public void preRenderRegion(int var1, int var2, int var3) {
      bfl.b((float)(var1 - this.c), (float)(var2 - this.d), (float)(var3 - this.e));
   }
}
