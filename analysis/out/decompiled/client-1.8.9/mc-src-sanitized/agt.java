import java.util.List;

public class agt extends afh {
   public static final amk a = amk.a("north");
   public static final amk b = amk.a("east");
   public static final amk N = amk.a("south");
   public static final amk O = amk.a("west");

   public agt(arm var1) {
      this(snowman, snowman.r());
   }

   public agt(arm var1, arn var2) {
      super(snowman, snowman);
      this.j(this.M.b().a(a, false).a(b, false).a(N, false).a(O, false));
      this.a(yz.c);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      boolean snowman = this.e(snowman, snowman.c());
      boolean snowmanx = this.e(snowman, snowman.d());
      boolean snowmanxx = this.e(snowman, snowman.e());
      boolean snowmanxxx = this.e(snowman, snowman.f());
      float snowmanxxxx = 0.375F;
      float snowmanxxxxx = 0.625F;
      float snowmanxxxxxx = 0.375F;
      float snowmanxxxxxxx = 0.625F;
      if (snowman) {
         snowmanxxxxxx = 0.0F;
      }

      if (snowmanx) {
         snowmanxxxxxxx = 1.0F;
      }

      if (snowman || snowmanx) {
         this.a(snowmanxxxx, 0.0F, snowmanxxxxxx, snowmanxxxxx, 1.5F, snowmanxxxxxxx);
         super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }

      snowmanxxxxxx = 0.375F;
      snowmanxxxxxxx = 0.625F;
      if (snowmanxx) {
         snowmanxxxx = 0.0F;
      }

      if (snowmanxxx) {
         snowmanxxxxx = 1.0F;
      }

      if (snowmanxx || snowmanxxx || !snowman && !snowmanx) {
         this.a(snowmanxxxx, 0.0F, snowmanxxxxxx, snowmanxxxxx, 1.5F, snowmanxxxxxxx);
         super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }

      if (snowman) {
         snowmanxxxxxx = 0.0F;
      }

      if (snowmanx) {
         snowmanxxxxxxx = 1.0F;
      }

      this.a(snowmanxxxx, 0.0F, snowmanxxxxxx, snowmanxxxxx, 1.0F, snowmanxxxxxxx);
   }

   @Override
   public void a(adq var1, cj var2) {
      boolean snowman = this.e(snowman, snowman.c());
      boolean snowmanx = this.e(snowman, snowman.d());
      boolean snowmanxx = this.e(snowman, snowman.e());
      boolean snowmanxxx = this.e(snowman, snowman.f());
      float snowmanxxxx = 0.375F;
      float snowmanxxxxx = 0.625F;
      float snowmanxxxxxx = 0.375F;
      float snowmanxxxxxxx = 0.625F;
      if (snowman) {
         snowmanxxxxxx = 0.0F;
      }

      if (snowmanx) {
         snowmanxxxxxxx = 1.0F;
      }

      if (snowmanxx) {
         snowmanxxxx = 0.0F;
      }

      if (snowmanxxx) {
         snowmanxxxxx = 1.0F;
      }

      this.a(snowmanxxxx, 0.0F, snowmanxxxxxx, snowmanxxxxx, 1.0F, snowmanxxxxxxx);
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean b(adq var1, cj var2) {
      return false;
   }

   public boolean e(adq var1, cj var2) {
      afh snowman = snowman.p(snowman).c();
      if (snowman == afi.cv) {
         return false;
      } else if ((!(snowman instanceof agt) || snowman.J != this.J) && !(snowman instanceof agu)) {
         return snowman.J.k() && snowman.d() ? snowman.J != arm.C : false;
      } else {
         return true;
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return true;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      return snowman.D ? true : zz.a(snowman, snowman, snowman);
   }

   @Override
   public int c(alz var1) {
      return 0;
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return snowman.a(a, this.e(snowman, snowman.c())).a(b, this.e(snowman, snowman.f())).a(N, this.e(snowman, snowman.d())).a(O, this.e(snowman, snowman.e()));
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, O, N);
   }
}
