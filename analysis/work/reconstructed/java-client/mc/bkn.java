package mc;
import net.badlion.a.G;
import net.badlion.a.R;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.f;
import mc.yj.a;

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
         this.a.a(this.a(var11, var13));
         switch (var11.x_()) {
            case a:
               int var14 = var11.b(var10);
               float var15 = (var14 >> 16 & 0xFF) / 255.0F;
               float var16 = (var14 >> 8 & 0xFF) / 255.0F;
               float var17 = (var14 & 0xFF) / 255.0F;
               bfl.c(this.f * var15, this.g * var16, this.h * var17, this.e);
               var12.a(var1, var2, var3, var5, var6, var7, var8);
               this.a.a(this.a(var11, var13, "overlay"));
            case b:
            case c:
            case d:
            case e:
               bfl.c(this.f, this.g, this.h, this.e);
               var12.a(var1, var2, var3, var5, var6, var7, var8);
         }

         if (!this.i && var10.w() && !Wrapper.getInstance().getActiveModProfile().getEnchantGlint().isDisableAllGlints()) {
            f var18 = db.getInstance().getWrapper().getActiveModProfile().getAnimations();
            if (!var18.isEnabled() || var18.bcI().isFalse() || var1.au <= 0) {
               this.renderGlint(var1, (T)var12, var2, var3, var4, var5, var6, var7, var8, var10);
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

   private void renderGlint(pr var1, T var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, zx var10) {
      float var11 = var1.W + var5;
      this.a.a(b);
      bfl.l();
      bfl.c(514);
      bfl.a(false);
      float var12 = 0.5F;
      bfl.c(var12, var12, var12, 1.0F);

      for (int var13 = 0; var13 < 2; var13++) {
         bfl.f();
         bfl.b(768, 1);
         R.setGlintColor(var10);
         bfl.n(5890);
         bfl.D();
         float var14 = 0.33333334F;
         bfl.a(var14, var14, var14);
         bfl.b(30.0F - var13 * 60.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(0.0F, var11 * (0.001F + var13 * 0.003F) * 20.0F, 0.0F);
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

   public jy getArmorResource(pk var1, zx var2, int var3, String var4) {
      return this.a((yj)var2.b(), this.b(var3), var4);
   }
}
