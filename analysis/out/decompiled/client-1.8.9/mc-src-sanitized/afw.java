import java.util.Random;

public class afw extends afc {
   public static final amk a = amk.a("triggered");

   public afw() {
      super(arm.f, arn.q);
      this.j(this.M.b().a(a, false));
   }

   @Override
   public akw a(adm var1, int var2) {
      return new akz();
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!snowman.D) {
         boolean snowman = snowman.z(snowman);
         boolean snowmanx = snowman.b(a);
         if (snowman && !snowmanx) {
            snowman.a(snowman, snowman.a(a, true), 4);
            snowman.a(snowman, this, this.a(snowman));
         } else if (!snowman && snowmanx) {
            snowman.a(snowman, snowman.a(a, false), 4);
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      akw snowman = snowman.s(snowman);
      if (snowman instanceof akz) {
         ((akz)snowman).b().a(snowman);
         snowman.e(snowman, this);
      }
   }

   @Override
   public int a(adm var1) {
      return 1;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      akw snowman = snowman.s(snowman);
      return snowman instanceof akz ? ((akz)snowman).b().a(snowman) : false;
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      akw snowman = snowman.s(snowman);
      return snowman instanceof akz ? ((akz)snowman).b().j() : 0;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      akw snowman = snowman.s(snowman);
      if (snowman instanceof akz) {
         adc snowmanx = ((akz)snowman).b();
         if (snowman.s()) {
            snowmanx.b(snowman.q());
         }

         if (!snowman.D) {
            snowmanx.a(snowman.Q().b("sendCommandFeedback"));
         }
      }
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (snowman & 1) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      if (snowman.b(a)) {
         snowman |= 1;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, false);
   }
}
