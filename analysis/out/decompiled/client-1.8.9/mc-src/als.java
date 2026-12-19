import java.util.List;

public class als extends afh {
   public static final aml a = aml.a("facing");
   public static final amk b = amk.a("extended");
   private final boolean N;

   public als(boolean var1) {
      super(arm.H);
      this.j(this.M.b().a(a, cq.c).a(b, false));
      this.N = ☃;
      this.a(i);
      this.c(0.5F);
      this.a(yz.d);
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      ☃.a(☃, ☃.a(a, a(☃, ☃, ☃)), 2);
      if (!☃.D) {
         this.e(☃, ☃, ☃);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!☃.D) {
         this.e(☃, ☃, ☃);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (!☃.D && ☃.s(☃) == null) {
         this.e(☃, ☃, ☃);
      }
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, a(☃, ☃, ☃)).a(b, false);
   }

   private void e(adm var1, cj var2, alz var3) {
      cq ☃ = ☃.b(a);
      boolean ☃x = this.a(☃, ☃, ☃);
      if (☃x && !☃.b(b)) {
         if (new alw(☃, ☃, ☃, true).a()) {
            ☃.c(☃, this, 0, ☃.a());
         }
      } else if (!☃x && ☃.b(b)) {
         ☃.a(☃, ☃.a(b, false), 2);
         ☃.c(☃, this, 1, ☃.a());
      }
   }

   private boolean a(adm var1, cj var2, cq var3) {
      for (cq ☃ : cq.values()) {
         if (☃ != ☃ && ☃.b(☃.a(☃), ☃)) {
            return true;
         }
      }

      if (☃.b(☃, cq.a)) {
         return true;
      } else {
         cj ☃x = ☃.a();

         for (cq ☃xx : cq.values()) {
            if (☃xx != cq.a && ☃.b(☃x.a(☃xx), ☃xx)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, int var4, int var5) {
      cq ☃ = ☃.b(a);
      if (!☃.D) {
         boolean ☃x = this.a(☃, ☃, ☃);
         if (☃x && ☃ == 1) {
            ☃.a(☃, ☃.a(b, true), 2);
            return false;
         }

         if (!☃x && ☃ == 0) {
            return false;
         }
      }

      if (☃ == 0) {
         if (!this.a(☃, ☃, ☃, true)) {
            return false;
         }

         ☃.a(☃, ☃.a(b, true), 2);
         ☃.a(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, "tile.piston.out", 0.5F, ☃.s.nextFloat() * 0.25F + 0.6F);
      } else if (☃ == 1) {
         akw ☃xx = ☃.s(☃.a(☃));
         if (☃xx instanceof alu) {
            ((alu)☃xx).h();
         }

         ☃.a(☃, afi.M.Q().a(alv.a, ☃).a(alv.b, this.N ? alt.a.b : alt.a.a), 3);
         ☃.a(☃, alv.a(this.a(☃), ☃, false, true));
         if (this.N) {
            cj ☃xxx = ☃.a(☃.g() * 2, ☃.h() * 2, ☃.i() * 2);
            afh ☃xxxx = ☃.p(☃xxx).c();
            boolean ☃xxxxx = false;
            if (☃xxxx == afi.M) {
               akw ☃xxxxxx = ☃.s(☃xxx);
               if (☃xxxxxx instanceof alu) {
                  alu ☃xxxxxxx = (alu)☃xxxxxx;
                  if (☃xxxxxxx.e() == ☃ && ☃xxxxxxx.d()) {
                     ☃xxxxxxx.h();
                     ☃xxxxx = true;
                  }
               }
            }

            if (!☃xxxxx && ☃xxxx.t() != arm.a && a(☃xxxx, ☃, ☃xxx, ☃.d(), false) && (☃xxxx.k() == 0 || ☃xxxx == afi.J || ☃xxxx == afi.F)) {
               this.a(☃, ☃, ☃, false);
            }
         } else {
            ☃.g(☃.a(☃));
         }

         ☃.a(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, "tile.piston.in", 0.5F, ☃.s.nextFloat() * 0.15F + 0.6F);
      }

      return true;
   }

   @Override
   public void a(adq var1, cj var2) {
      alz ☃ = ☃.p(☃);
      if (☃.c() == this && ☃.b(b)) {
         float ☃x = 0.25F;
         cq ☃xx = ☃.b(a);
         if (☃xx != null) {
            switch (☃xx) {
               case a:
                  this.a(0.0F, 0.25F, 0.0F, 1.0F, 1.0F, 1.0F);
                  break;
               case b:
                  this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.75F, 1.0F);
                  break;
               case c:
                  this.a(0.0F, 0.0F, 0.25F, 1.0F, 1.0F, 1.0F);
                  break;
               case d:
                  this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.75F);
                  break;
               case e:
                  this.a(0.25F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
                  break;
               case f:
                  this.a(0.0F, 0.0F, 0.0F, 0.75F, 1.0F, 1.0F);
            }
         }
      } else {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   @Override
   public void j() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      this.a(☃, ☃);
      return super.a(☃, ☃, ☃);
   }

   @Override
   public boolean d() {
      return false;
   }

   public static cq b(int var0) {
      int ☃ = ☃ & 7;
      return ☃ > 5 ? null : cq.a(☃);
   }

   public static cq a(adm var0, cj var1, pr var2) {
      if (ns.e((float)☃.s - ☃.n()) < 2.0F && ns.e((float)☃.u - ☃.p()) < 2.0F) {
         double ☃ = ☃.t + ☃.aS();
         if (☃ - ☃.o() > 2.0) {
            return cq.b;
         }

         if (☃.o() - ☃ > 0.0) {
            return cq.a;
         }
      }

      return ☃.aP().d();
   }

   public static boolean a(afh var0, adm var1, cj var2, cq var3, boolean var4) {
      if (☃ == afi.Z) {
         return false;
      } else if (!☃.af().a(☃)) {
         return false;
      } else if (☃.o() >= 0 && (☃ != cq.a || ☃.o() != 0)) {
         if (☃.o() <= ☃.U() - 1 && (☃ != cq.b || ☃.o() != ☃.U() - 1)) {
            if (☃ != afi.J && ☃ != afi.F) {
               if (☃.g(☃, ☃) == -1.0F) {
                  return false;
               }

               if (☃.k() == 2) {
                  return false;
               }

               if (☃.k() == 1) {
                  if (!☃) {
                     return false;
                  }

                  return true;
               }
            } else if (☃.p(☃).b(b)) {
               return false;
            }

            return !(☃ instanceof agq);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean a(adm var1, cj var2, cq var3, boolean var4) {
      if (!☃) {
         ☃.g(☃.a(☃));
      }

      alw ☃ = new alw(☃, ☃, ☃, ☃);
      List<cj> ☃x = ☃.c();
      List<cj> ☃xx = ☃.d();
      if (!☃.a()) {
         return false;
      } else {
         int ☃xxx = ☃x.size() + ☃xx.size();
         afh[] ☃xxxx = new afh[☃xxx];
         cq ☃xxxxx = ☃ ? ☃ : ☃.d();

         for (int ☃xxxxxx = ☃xx.size() - 1; ☃xxxxxx >= 0; ☃xxxxxx--) {
            cj ☃xxxxxxx = ☃xx.get(☃xxxxxx);
            afh ☃xxxxxxxx = ☃.p(☃xxxxxxx).c();
            ☃xxxxxxxx.b(☃, ☃xxxxxxx, ☃.p(☃xxxxxxx), 0);
            ☃.g(☃xxxxxxx);
            ☃xxxx[--☃xxx] = ☃xxxxxxxx;
         }

         for (int ☃xxxxxx = ☃x.size() - 1; ☃xxxxxx >= 0; ☃xxxxxx--) {
            cj ☃xxxxxxx = ☃x.get(☃xxxxxx);
            alz ☃xxxxxxxx = ☃.p(☃xxxxxxx);
            afh ☃xxxxxxxxx = ☃xxxxxxxx.c();
            int ☃xxxxxxxxxx = ☃xxxxxxxxx.c(☃xxxxxxxx);
            ☃.g(☃xxxxxxx);
            ☃xxxxxxx = ☃xxxxxxx.a(☃xxxxx);
            ☃.a(☃xxxxxxx, afi.M.Q().a(a, ☃), 4);
            ☃.a(☃xxxxxxx, alv.a(☃xxxxxxxx, ☃, ☃, false));
            ☃xxxx[--☃xxx] = ☃xxxxxxxxx;
         }

         cj ☃xxxxxx = ☃.a(☃);
         if (☃) {
            alt.a ☃xxxxxxx = this.N ? alt.a.b : alt.a.a;
            alz ☃xxxxxxxx = afi.K.Q().a(alt.a, ☃).a(alt.b, ☃xxxxxxx);
            alz ☃xxxxxxxxx = afi.M.Q().a(alv.a, ☃).a(alv.b, this.N ? alt.a.b : alt.a.a);
            ☃.a(☃xxxxxx, ☃xxxxxxxxx, 4);
            ☃.a(☃xxxxxx, alv.a(☃xxxxxxxx, ☃, true, false));
         }

         for (int ☃xxxxxxx = ☃xx.size() - 1; ☃xxxxxxx >= 0; ☃xxxxxxx--) {
            ☃.c(☃xx.get(☃xxxxxxx), ☃xxxx[☃xxx++]);
         }

         for (int ☃xxxxxxx = ☃x.size() - 1; ☃xxxxxxx >= 0; ☃xxxxxxx--) {
            ☃.c(☃x.get(☃xxxxxxx), ☃xxxx[☃xxx++]);
         }

         if (☃) {
            ☃.c(☃xxxxxx, afi.K);
            ☃.c(☃, this);
         }

         return true;
      }
   }

   @Override
   public alz b(alz var1) {
      return this.Q().a(a, cq.b);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, b(☃)).a(b, (☃ & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(a).a();
      if (☃.b(b)) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
