import com.google.common.base.Predicate;

public class ais extends afe {
   public static final amm<afe.b> b = amm.a("shape", afe.b.class, new Predicate<afe.b>() {
      public boolean a(afe.b var1) {
         return snowman != afe.b.j && snowman != afe.b.i && snowman != afe.b.g && snowman != afe.b.h;
      }
   });
   public static final amk N = amk.a("powered");

   protected ais() {
      super(true);
      this.j(this.M.b().a(b, afe.b.a).a(N, false));
   }

   protected boolean a(adm var1, cj var2, alz var3, boolean var4, int var5) {
      if (snowman >= 8) {
         return false;
      } else {
         int snowman = snowman.n();
         int snowmanx = snowman.o();
         int snowmanxx = snowman.p();
         boolean snowmanxxx = true;
         afe.b snowmanxxxx = snowman.b(b);
         switch (snowmanxxxx) {
            case a:
               if (snowman) {
                  snowmanxx++;
               } else {
                  snowmanxx--;
               }
               break;
            case b:
               if (snowman) {
                  snowman--;
               } else {
                  snowman++;
               }
               break;
            case c:
               if (snowman) {
                  snowman--;
               } else {
                  snowman++;
                  snowmanx++;
                  snowmanxxx = false;
               }

               snowmanxxxx = afe.b.b;
               break;
            case d:
               if (snowman) {
                  snowman--;
                  snowmanx++;
                  snowmanxxx = false;
               } else {
                  snowman++;
               }

               snowmanxxxx = afe.b.b;
               break;
            case e:
               if (snowman) {
                  snowmanxx++;
               } else {
                  snowmanxx--;
                  snowmanx++;
                  snowmanxxx = false;
               }

               snowmanxxxx = afe.b.a;
               break;
            case f:
               if (snowman) {
                  snowmanxx++;
                  snowmanx++;
                  snowmanxxx = false;
               } else {
                  snowmanxx--;
               }

               snowmanxxxx = afe.b.a;
         }

         return this.a(snowman, new cj(snowman, snowmanx, snowmanxx), snowman, snowman, snowmanxxxx) ? true : snowmanxxx && this.a(snowman, new cj(snowman, snowmanx - 1, snowmanxx), snowman, snowman, snowmanxxxx);
      }
   }

   protected boolean a(adm var1, cj var2, boolean var3, int var4, afe.b var5) {
      alz snowman = snowman.p(snowman);
      if (snowman.c() != this) {
         return false;
      } else {
         afe.b snowmanx = snowman.b(b);
         if (snowman != afe.b.b || snowmanx != afe.b.a && snowmanx != afe.b.e && snowmanx != afe.b.f) {
            if (snowman != afe.b.a || snowmanx != afe.b.b && snowmanx != afe.b.c && snowmanx != afe.b.d) {
               if (!snowman.b(N)) {
                  return false;
               } else {
                  return snowman.z(snowman) ? true : this.a(snowman, snowman, snowman, snowman, snowman + 1);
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
      boolean snowman = snowman.b(N);
      boolean snowmanx = snowman.z(snowman) || this.a(snowman, snowman, snowman, true, 0) || this.a(snowman, snowman, snowman, false, 0);
      if (snowmanx != snowman) {
         snowman.a(snowman, snowman.a(N, snowmanx), 3);
         snowman.c(snowman.b(), this);
         if (snowman.b(b).c()) {
            snowman.c(snowman.a(), this);
         }
      }
   }

   @Override
   public amo<afe.b> n() {
      return b;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(b, afe.b.a(snowman & 7)).a(N, (snowman & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(b).a();
      if (snowman.b(N)) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, b, N);
   }
}
