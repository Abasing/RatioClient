import com.google.common.base.Predicate;

public class ais extends afe {
   public static final amm<afe.b> b = amm.a("shape", afe.b.class, new Predicate<afe.b>() {
      public boolean a(afe.b var1) {
         return ☃ != afe.b.j && ☃ != afe.b.i && ☃ != afe.b.g && ☃ != afe.b.h;
      }
   });
   public static final amk N = amk.a("powered");

   protected ais() {
      super(true);
      this.j(this.M.b().a(b, afe.b.a).a(N, false));
   }

   protected boolean a(adm var1, cj var2, alz var3, boolean var4, int var5) {
      if (☃ >= 8) {
         return false;
      } else {
         int ☃ = ☃.n();
         int ☃x = ☃.o();
         int ☃xx = ☃.p();
         boolean ☃xxx = true;
         afe.b ☃xxxx = ☃.b(b);
         switch (☃xxxx) {
            case a:
               if (☃) {
                  ☃xx++;
               } else {
                  ☃xx--;
               }
               break;
            case b:
               if (☃) {
                  ☃--;
               } else {
                  ☃++;
               }
               break;
            case c:
               if (☃) {
                  ☃--;
               } else {
                  ☃++;
                  ☃x++;
                  ☃xxx = false;
               }

               ☃xxxx = afe.b.b;
               break;
            case d:
               if (☃) {
                  ☃--;
                  ☃x++;
                  ☃xxx = false;
               } else {
                  ☃++;
               }

               ☃xxxx = afe.b.b;
               break;
            case e:
               if (☃) {
                  ☃xx++;
               } else {
                  ☃xx--;
                  ☃x++;
                  ☃xxx = false;
               }

               ☃xxxx = afe.b.a;
               break;
            case f:
               if (☃) {
                  ☃xx++;
                  ☃x++;
                  ☃xxx = false;
               } else {
                  ☃xx--;
               }

               ☃xxxx = afe.b.a;
         }

         return this.a(☃, new cj(☃, ☃x, ☃xx), ☃, ☃, ☃xxxx) ? true : ☃xxx && this.a(☃, new cj(☃, ☃x - 1, ☃xx), ☃, ☃, ☃xxxx);
      }
   }

   protected boolean a(adm var1, cj var2, boolean var3, int var4, afe.b var5) {
      alz ☃ = ☃.p(☃);
      if (☃.c() != this) {
         return false;
      } else {
         afe.b ☃x = ☃.b(b);
         if (☃ != afe.b.b || ☃x != afe.b.a && ☃x != afe.b.e && ☃x != afe.b.f) {
            if (☃ != afe.b.a || ☃x != afe.b.b && ☃x != afe.b.c && ☃x != afe.b.d) {
               if (!☃.b(N)) {
                  return false;
               } else {
                  return ☃.z(☃) ? true : this.a(☃, ☃, ☃, ☃, ☃ + 1);
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   @Override
   protected void b(adm var1, cj var2, alz var3, afh var4) {
      boolean ☃ = ☃.b(N);
      boolean ☃x = ☃.z(☃) || this.a(☃, ☃, ☃, true, 0) || this.a(☃, ☃, ☃, false, 0);
      if (☃x != ☃) {
         ☃.a(☃, ☃.a(N, ☃x), 3);
         ☃.c(☃.b(), this);
         if (☃.b(b).c()) {
            ☃.c(☃.a(), this);
         }
      }
   }

   @Override
   public amo<afe.b> n() {
      return b;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(b, afe.b.a(☃ & 7)).a(N, (☃ & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(b).a();
      if (☃.b(N)) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, b, N);
   }
}
