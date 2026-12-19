import com.google.common.base.Predicate;
import com.google.common.base.Predicates;

public class qy extends rd {
   private static final Predicate<alz> b = amh.a(afi.H).a(akc.a, Predicates.equalTo(akc.a.b));
   private ps c;
   private adm d;
   int a;

   public qy(ps var1) {
      this.c = ☃;
      this.d = ☃.o;
      this.a(7);
   }

   @Override
   public boolean a() {
      if (this.c.bc().nextInt(this.c.j_() ? 50 : 1000) != 0) {
         return false;
      } else {
         cj ☃ = new cj(this.c.s, this.c.t, this.c.u);
         return b.apply(this.d.p(☃)) ? true : this.d.p(☃.b()).c() == afi.c;
      }
   }

   @Override
   public void c() {
      this.a = 40;
      this.d.a(this.c, (byte)10);
      this.c.s().n();
   }

   @Override
   public void d() {
      this.a = 0;
   }

   @Override
   public boolean b() {
      return this.a > 0;
   }

   public int f() {
      return this.a;
   }

   @Override
   public void e() {
      this.a = Math.max(0, this.a - 1);
      if (this.a == 4) {
         cj ☃ = new cj(this.c.s, this.c.t, this.c.u);
         if (b.apply(this.d.p(☃))) {
            if (this.d.Q().b("mobGriefing")) {
               this.d.b(☃, false);
            }

            this.c.v();
         } else {
            cj ☃x = ☃.b();
            if (this.d.p(☃x).c() == afi.c) {
               if (this.d.Q().b("mobGriefing")) {
                  this.d.b(2001, ☃x, afh.a(afi.c));
                  this.d.a(☃x, afi.d.Q(), 2);
               }

               this.c.v();
            }
         }
      }
   }
}
