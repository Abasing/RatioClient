import net.badlion.a.G;
import net.badlion.a.K;
import net.badlion.a.MC;
import net.badlion.a.Mv;
import net.badlion.a.Mx;
import net.badlion.a.N;
import net.badlion.a.R;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.f;
import net.badlion.clientcommon.util.aF;
import net.optifine.CustomItems;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersRender;
import org.joml.Vector4f;
import yj.a;

public abstract class bkn<T extends bbo> implements blb<pr> {
   protected static final jy b = new jy("textures/misc/enchanted_item_glint.png");
   protected T c;
   protected T d;
   private final bjl<?> a;
   private float e = 1.0F;
   private float f = 1.0F;
   private float g = 1.0F;
   private float h = 1.0F;
   private boolean i;
   private static final jy[] ARMOR_TEXTURES = new jy[20];

   public bkn(bjl<?> var1) {
      this.a = var1;
      this.a();
   }

   public void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, 4);
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, 3);
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, 2);
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, 1);
   }

   public boolean b() {
      return G.hasLegacyDamageAnimation();
   }

   private void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      zx var10 = this.a(var1, var9);
      if (var10 != null && var10.b() instanceof yj) {
         yj var11 = (yj)var10.b();
         bbo var12 = this.a(var9);
         var12.a(this.a.b());
         var12.a(var1, var2, var3, var4);
         this.a((T)var12, var9);
         boolean var13 = this.b(var9);
         Mx.awT = null;
         jy var14 = this.a(var11, var13);
         if ((!Config.isCustomItems() || !CustomItems.bindCustomArmorTexture(var10, var13 ? 2 : 1, (String)null)) && !aF.cFR) {
            this.a.a(var14);
         }

         boolean var15 = CustomItems.getCustomItemProperties(var10, 3) != null;
         if (!N.dD && Mx.Ok().Og() && K.dr | aF.cFR && K.w(var1) && !var15) {
            String var16 = Mx.awT == null ? var14.toString() : Mx.awT;
            MC var17 = this.addEntityToBatch(var1, var10, var11, var13, var16, var4, var9);
            boolean var18 = var1.au > 0 || var1.ax > 0;
            if (var18 && G.hasLegacyDamageAnimation()) {
               var17.dd(true);
            }

            if (!var17.Ox() && var17.OB()) {
               return;
            }
         }

         if (var15 && aF.cFR) {
            return;
         }

         switch (var11.x_()) {
            case a:
               int var20 = var11.b(var10);
               float var22 = (var20 >> 16 & 0xFF) / 255.0F;
               float var23 = (var20 >> 8 & 0xFF) / 255.0F;
               float var19 = (var20 & 0xFF) / 255.0F;
               if (!aF.cFR) {
                  bfl.c(this.f * var22, this.g * var23, this.h * var19, this.e);
               }

               var12.a(var1, var2, var3, var5, var6, var7, var8);
               if ((!Config.isCustomItems() || !CustomItems.bindCustomArmorTexture(var10, var13 ? 2 : 1, "overlay")) && !aF.cFR) {
                  this.a.a(this.a(var11, var13, "overlay"));
               }
            case b:
            case c:
            case d:
            case e:
               label97: {
                  if (!aF.cFR) {
                     bfl.c(this.f, this.g, this.h, this.e);
                  } else if (var11.x_() == yj.a.a) {
                     break label97;
                  }

                  var12.a(var1, var2, var3, var5, var6, var7, var8);
               }
         }

         if (!this.i
            && var10.w()
            && (!Config.isCustomItems() || !CustomItems.renderCustomArmorEffect(var1, var10, var12, var2, var3, var4, var5, var6, var7, var8))) {
            if (aF.cFR) {
               return;
            }

            if (Wrapper.getInstance().getActiveModProfile().getEnchantGlint().isDisableAllGlints()) {
               return;
            }

            f var21 = db.getInstance().getWrapper().getActiveModProfile().getAnimations();
            if (!var21.isEnabled() || var21.bcI().isFalse() || var1.au <= 0) {
               this.a(var1, (T)var12, var2, var3, var4, var5, var6, var7, var8);
            }
         }
      }
   }

   public zx a(pr var1, int var2) {
      return var1.q(var2 - 1);
   }

   public T a(int var1) {
      return this.b(var1) ? this.c : this.d;
   }

   private boolean b(int var1) {
      return var1 == 2;
   }

   private void a(pr var1, T var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      if (!Config.isShaders() || !Shaders.isShadowPass) {
         float var10 = var1.W + var5;
         this.a.a(b);
         if (Config.isShaders()) {
            ShadersRender.renderEnchantedGlintBegin();
         }

         bfl.l();
         bfl.c(514);
         bfl.a(false);
         float var11 = 0.5F;
         bfl.c(var11, var11, var11, 1.0F);

         for (int var12 = 0; var12 < 2; var12++) {
            bfl.f();
            bfl.b(768, 1);
            R.setGlintColor();
            bfl.n(5890);
            bfl.D();
            float var13 = 0.33333334F;
            bfl.a(var13, var13, var13);
            bfl.b(30.0F - var12 * 60.0F, 0.0F, 0.0F, 1.0F);
            bfl.b(0.0F, var10 * (0.001F + var12 * 0.003F) * 20.0F, 0.0F);
            bfl.n(5888);
            var2.a(var1, var3, var4, var6, var7, var8, var9);
         }

         bfl.n(5890);
         bfl.D();
         bfl.n(5888);
         bfl.e();
         bfl.a(true);
         bfl.c(515);
         bfl.k();
         if (Config.isShaders()) {
            ShadersRender.renderEnchantedGlintEnd();
         }
      }
   }

   private jy a(yj var1, boolean var2) {
      return this.a(var1, var2, (String)null);
   }

   private jy a(yj var1, boolean var2, String var3) {
      a var4 = var1.x_();
      int var5 = 4 * var4.ordinal();
      if (var2) {
         var5 += 2;
      }

      if (var3 != null) {
         var5++;
      }

      jy var6 = ARMOR_TEXTURES[var5];
      if (var6 == null) {
         String var7 = "textures/models/armor/" + var4.c() + "_layer_" + (var2 ? 2 : 1) + (var3 == null ? "" : "_" + var3) + ".png";
         var6 = ARMOR_TEXTURES[var5] = new jy(var7);
      }

      return var6;
   }

   protected abstract void a();

   protected abstract void a(T var1, int var2);

   protected T getArmorModelHook(pr var1, zx var2, int var3, T var4) {
      return (T)var4;
   }

   public jy getArmorResource(pk var1, zx var2, int var3, String var4) {
      yj var5 = (yj)var2.b();
      return this.a(var5, this.b(var3), var4);
   }

   private MC addEntityToBatch(pr var1, zx var2, yj var3, boolean var4, String var5, float var6, int var7) {
      MC var8 = Mx.Ok().Oh().Ph().bS(var7 - 1);
      Class var9 = this.getClass();
      bbo var10 = var4 ? this.c : this.d;
      if (var8 != null && !var8.Oy()) {
         var5 = var8.getTexture();
         return Mx.Ok().a(var9, null, var5, null, false, 0.0F, Mv.values[var7 - 1]);
      } else {
         String var11 = var3.x_() == yj.a.a ? this.a(var3, var4, "overlay").toString() : null;
         Vector4f var12 = new Vector4f(this.f, this.g, this.h, this.e);
         float var13 = var1.W + var6;
         boolean var14 = aF.cFR;
         aF.cFR = false;
         if (var11 != null && (!Config.isCustomItems() || !CustomItems.bindCustomArmorTexture(var2, var4 ? 2 : 1, "overlay"))) {
            int var15 = var3.b(var2);
            float var16 = (var15 >> 16 & 0xFF) / 255.0F;
            float var17 = (var15 >> 8 & 0xFF) / 255.0F;
            float var18 = (var15 & 0xFF) / 255.0F;
            var12 = new Vector4f(this.f * var16, this.g * var17, this.h * var18, this.e);
         }

         aF.cFR = var14;
         boolean var20 = var2.w();
         if (this.a instanceof bln && ((bln)this.a).a) {
            var5 = var5 + "::/::slim";
         }

         return K.a(var10, var9, null, var5, var12, var20, var13, Mv.values[var7 - 1]);
      }
   }
}
