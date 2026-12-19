import com.google.common.collect.Lists;
import java.util.BitSet;
import java.util.List;
import net.badlion.a.bN;
import net.optifine.SmartAnimations;
import net.optifine.render.VboRegion;
import org.lwjgl.opengl.GL11;

public abstract class bfh {
   public double c;
   public double d;
   public double e;
   protected List<bht> a = Lists.newArrayListWithCapacity(17424);
   protected boolean b;
   private BitSet animatedSpritesRendered;
   private final BitSet animatedSpritesCached = new BitSet();

   public void a(double var1, double var3, double var5) {
      this.b = true;
      this.a.clear();
      this.c = var1;
      this.d = var3;
      this.e = var5;
      if (SmartAnimations.isActive()) {
         if (this.animatedSpritesRendered != null) {
            SmartAnimations.spritesRendered(this.animatedSpritesRendered);
         } else {
            this.animatedSpritesRendered = this.animatedSpritesCached;
         }

         this.animatedSpritesRendered.clear();
      } else if (this.animatedSpritesRendered != null) {
         SmartAnimations.spritesRendered(this.animatedSpritesRendered);
         this.animatedSpritesRendered = null;
      }
   }

   public void a(bht var1) {
      cj var2 = var1.j();
      bfl.b((float)(var2.n() - this.c), (float)(var2.o() - this.d), (float)(var2.p() - this.e));
   }

   public void a(bht var1, adf var2) {
      this.a.add(var1);
      if (this.animatedSpritesRendered != null) {
         BitSet var3 = var1.b.getAnimatedSprites(var2);
         if (var3 != null) {
            this.animatedSpritesRendered.or(var3);
         }
      }
   }

   public abstract void a(adf var1);

   public void renderChunkLayer(List<?> var1, Object var2, Object var3) {
      bN var5 = (bN)var2;
      adf var6 = (adf)var3;
      int var7 = Integer.MIN_VALUE;
      int var8 = Integer.MIN_VALUE;
      VboRegion var9 = null;

      for (bht var11 : var1) {
         bmt var12 = var11.b(var6.ordinal());
         VboRegion var13 = var12.getVboRegion();
         if (var13 != var9 || var7 != var11.regionX || var8 != var11.regionZ) {
            if (var9 != null) {
               this.drawRegion(var7, var8, var9, var5);
            }

            var7 = var11.regionX;
            var8 = var11.regionZ;
            var9 = var13;
         }

         var12.a(7);
      }

      if (var9 != null) {
         this.drawRegion(var7, var8, var9, var5);
      }
   }

   private void drawRegion(int var1, int var2, VboRegion var3, bN var4) {
      bfl.E();
      this.preRenderRegion(var1, 0, var2, var4);
      var3.finishDraw(this);
      bfl.F();
   }

   public void setupArrayPointers() {
      GL11.glVertexPointer(3, 5126, 28, 0L);
      GL11.glColorPointer(4, 5121, 28, 12L);
      GL11.glTexCoordPointer(2, 5126, 28, 16L);
      bqs.l(bqs.r);
      GL11.glTexCoordPointer(2, 5122, 28, 24L);
      bqs.l(bqs.q);
   }

   public void preRenderRegion(int var1, int var2, int var3, bN var4) {
      try {
         bfl.b((float)(var1 - var4.c), (float)(var2 - var4.d), (float)(var3 - var4.e));
      } catch (Throwable var6) {
         var6.printStackTrace();
      }
   }
}
