import com.google.common.collect.Maps;
import java.util.Map;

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
   private static final Map<String, jy> j = Maps.newHashMap();

   public bkn(bjl<?> var1) {
      this.a = ☃;
      this.a();
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, 4);
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, 3);
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, 2);
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, 1);
   }

   @Override
   public boolean b() {
      return false;
   }

   private void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      zx ☃ = this.a(☃, ☃);
      if (☃ != null && ☃.b() instanceof yj) {
         yj ☃x = (yj)☃.b();
         T ☃xx = this.a(☃);
         ☃xx.a(this.a.b());
         ☃xx.a(☃, ☃, ☃, ☃);
         this.a(☃xx, ☃);
         boolean ☃xxx = this.b(☃);
         this.a.a(this.a(☃x, ☃xxx));
         switch (☃x.x_()) {
            case a:
               int ☃xxxx = ☃x.b(☃);
               float ☃xxxxx = (☃xxxx >> 16 & 0xFF) / 255.0F;
               float ☃xxxxxx = (☃xxxx >> 8 & 0xFF) / 255.0F;
               float ☃xxxxxxx = (☃xxxx & 0xFF) / 255.0F;
               bfl.c(this.f * ☃xxxxx, this.g * ☃xxxxxx, this.h * ☃xxxxxxx, this.e);
               ☃xx.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
               this.a.a(this.a(☃x, ☃xxx, "overlay"));
            case b:
            case c:
            case d:
            case e:
               bfl.c(this.f, this.g, this.h, this.e);
               ☃xx.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
            default:
               if (!this.i && ☃.w()) {
                  this.a(☃, ☃xx, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
               }
         }
      }
   }

   public zx a(pr var1, int var2) {
      return ☃.q(☃ - 1);
   }

   public T a(int var1) {
      return this.b(☃) ? this.c : this.d;
   }

   private boolean b(int var1) {
      return ☃ == 2;
   }

   private void a(pr var1, T var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      float ☃ = ☃.W + ☃;
      this.a.a(b);
      bfl.l();
      bfl.c(514);
      bfl.a(false);
      float ☃x = 0.5F;
      bfl.c(☃x, ☃x, ☃x, 1.0F);

      for (int ☃xx = 0; ☃xx < 2; ☃xx++) {
         bfl.f();
         bfl.b(768, 1);
         float ☃xxx = 0.76F;
         bfl.c(0.5F * ☃xxx, 0.25F * ☃xxx, 0.8F * ☃xxx, 1.0F);
         bfl.n(5890);
         bfl.D();
         float ☃xxxx = 0.33333334F;
         bfl.a(☃xxxx, ☃xxxx, ☃xxxx);
         bfl.b(30.0F - ☃xx * 60.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(0.0F, ☃ * (0.001F + ☃xx * 0.003F) * 20.0F, 0.0F);
         bfl.n(5888);
         ☃.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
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
      return this.a(☃, ☃, null);
   }

   private jy a(yj var1, boolean var2, String var3) {
      String ☃ = String.format("textures/models/armor/%s_layer_%d%s.png", ☃.x_().c(), ☃ ? 2 : 1, ☃ == null ? "" : String.format("_%s", ☃));
      jy ☃x = j.get(☃);
      if (☃x == null) {
         ☃x = new jy(☃);
         j.put(☃, ☃x);
      }

      return ☃x;
   }

   protected abstract void a();

   protected abstract void a(T var1, int var2);
}
