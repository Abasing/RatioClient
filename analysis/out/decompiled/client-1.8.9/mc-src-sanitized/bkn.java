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
      this.a = snowman;
      this.a();
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, 4);
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, 3);
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, 2);
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, 1);
   }

   @Override
   public boolean b() {
      return false;
   }

   private void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      zx snowman = this.a(snowman, snowman);
      if (snowman != null && snowman.b() instanceof yj) {
         yj snowmanx = (yj)snowman.b();
         T snowmanxx = this.a(snowman);
         snowmanxx.a(this.a.b());
         snowmanxx.a(snowman, snowman, snowman, snowman);
         this.a(snowmanxx, snowman);
         boolean snowmanxxx = this.b(snowman);
         this.a.a(this.a(snowmanx, snowmanxxx));
         switch (snowmanx.x_()) {
            case a:
               int snowmanxxxx = snowmanx.b(snowman);
               float snowmanxxxxx = (snowmanxxxx >> 16 & 0xFF) / 255.0F;
               float snowmanxxxxxx = (snowmanxxxx >> 8 & 0xFF) / 255.0F;
               float snowmanxxxxxxx = (snowmanxxxx & 0xFF) / 255.0F;
               bfl.c(this.f * snowmanxxxxx, this.g * snowmanxxxxxx, this.h * snowmanxxxxxxx, this.e);
               snowmanxx.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
               this.a.a(this.a(snowmanx, snowmanxxx, "overlay"));
            case b:
            case c:
            case d:
            case e:
               bfl.c(this.f, this.g, this.h, this.e);
               snowmanxx.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
            default:
               if (!this.i && snowman.w()) {
                  this.a(snowman, snowmanxx, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
               }
         }
      }
   }

   public zx a(pr var1, int var2) {
      return snowman.q(snowman - 1);
   }

   public T a(int var1) {
      return this.b(snowman) ? this.c : this.d;
   }

   private boolean b(int var1) {
      return snowman == 2;
   }

   private void a(pr var1, T var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      float snowman = snowman.W + snowman;
      this.a.a(b);
      bfl.l();
      bfl.c(514);
      bfl.a(false);
      float snowmanx = 0.5F;
      bfl.c(snowmanx, snowmanx, snowmanx, 1.0F);

      for (int snowmanxx = 0; snowmanxx < 2; snowmanxx++) {
         bfl.f();
         bfl.b(768, 1);
         float snowmanxxx = 0.76F;
         bfl.c(0.5F * snowmanxxx, 0.25F * snowmanxxx, 0.8F * snowmanxxx, 1.0F);
         bfl.n(5890);
         bfl.D();
         float snowmanxxxx = 0.33333334F;
         bfl.a(snowmanxxxx, snowmanxxxx, snowmanxxxx);
         bfl.b(30.0F - snowmanxx * 60.0F, 0.0F, 0.0F, 1.0F);
         bfl.b(0.0F, snowman * (0.001F + snowmanxx * 0.003F) * 20.0F, 0.0F);
         bfl.n(5888);
         snowman.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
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
      return this.a(snowman, snowman, null);
   }

   private jy a(yj var1, boolean var2, String var3) {
      String snowman = String.format("textures/models/armor/%s_layer_%d%s.png", snowman.x_().c(), snowman ? 2 : 1, snowman == null ? "" : String.format("_%s", snowman));
      jy snowmanx = j.get(snowman);
      if (snowmanx == null) {
         snowmanx = new jy(snowman);
         j.put(snowman, snowmanx);
      }

      return snowmanx;
   }

   protected abstract void a();

   protected abstract void a(T var1, int var2);
}
