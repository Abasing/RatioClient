import com.google.common.base.Predicate;

public class amc {
   private final adm a;
   private final cj b;
   private final boolean c;
   private alz d;
   private akw e;
   private boolean f;

   public amc(adm var1, cj var2, boolean var3) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
   }

   public alz a() {
      if (this.d == null && (this.c || this.a.e(this.b))) {
         this.d = this.a.p(this.b);
      }

      return this.d;
   }

   public akw b() {
      if (this.e == null && !this.f) {
         this.e = this.a.s(this.b);
         this.f = true;
      }

      return this.e;
   }

   public cj d() {
      return this.b;
   }

   public static Predicate<amc> a(final Predicate<alz> var0) {
      return new Predicate<amc>() {
         public boolean a(amc var1) {
            return ☃ != null && ☃.apply(☃.a());
         }
      };
   }
}
