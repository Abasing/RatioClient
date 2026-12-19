import java.util.List;

public class als extends afh {
   public static final aml a = aml.a("facing");
   public static final amk b = amk.a("extended");
   private final boolean N;

   public als(boolean var1) {
      super(arm.H);
      this.j(this.M.b().a(a, cq.c).a(b, false));
      this.N = snowman;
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
      snowman.a(snowman, snowman.a(a, a(snowman, snowman, snowman)), 2);
      if (!snowman.D) {
         this.e(snowman, snowman, snowman);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!snowman.D) {
         this.e(snowman, snowman, snowman);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (!snowman.D && snowman.s(snowman) == null) {
         this.e(snowman, snowman, snowman);
      }
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, a(snowman, snowman, snowman)).a(b, false);
   }

   private void e(adm var1, cj var2, alz var3) {
      cq snowman = snowman.b(a);
      boolean snowmanx = this.a(snowman, snowman, snowman);
      if (snowmanx && !snowman.b(b)) {
         if (new alw(snowman, snowman, snowman, true).a()) {
            snowman.c(snowman, this, 0, snowman.a());
         }
      } else if (!snowmanx && snowman.b(b)) {
         snowman.a(snowman, snowman.a(b, false), 2);
         snowman.c(snowman, this, 1, snowman.a());
      }
   }

   private boolean a(adm var1, cj var2, cq var3) {
      for (cq snowman : cq.values()) {
         if (snowman != snowman && snowman.b(snowman.a(snowman), snowman)) {
            return true;
         }
      }

      if (snowman.b(snowman, cq.a)) {
         return true;
      } else {
         cj snowmanx = snowman.a();

         for (cq snowmanxx : cq.values()) {
            if (snowmanxx != cq.a && snowman.b(snowmanx.a(snowmanxx), snowmanxx)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, int var4, int var5) {
      cq snowman = snowman.b(a);
      if (!snowman.D) {
         boolean snowmanx = this.a(snowman, snowman, snowman);
         if (snowmanx && snowman == 1) {
            snowman.a(snowman, snowman.a(b, true), 2);
            return false;
         }

         if (!snowmanx && snowman == 0) {
            return false;
         }
      }

      if (snowman == 0) {
         if (!this.a(snowman, snowman, snowman, true)) {
            return false;
         }

         snowman.a(snowman, snowman.a(b, true), 2);
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, "tile.piston.out", 0.5F, snowman.s.nextFloat() * 0.25F + 0.6F);
      } else if (snowman == 1) {
         akw snowmanxx = snowman.s(snowman.a(snowman));
         if (snowmanxx instanceof alu) {
            ((alu)snowmanxx).h();
         }

         snowman.a(snowman, afi.M.Q().a(alv.a, snowman).a(alv.b, this.N ? alt.a.b : alt.a.a), 3);
         snowman.a(snowman, alv.a(this.a(snowman), snowman, false, true));
         if (this.N) {
            cj snowmanxxx = snowman.a(snowman.g() * 2, snowman.h() * 2, snowman.i() * 2);
            afh snowmanxxxx = snowman.p(snowmanxxx).c();
            boolean snowmanxxxxx = false;
            if (snowmanxxxx == afi.M) {
               akw snowmanxxxxxx = snowman.s(snowmanxxx);
               if (snowmanxxxxxx instanceof alu) {
                  alu snowmanxxxxxxx = (alu)snowmanxxxxxx;
                  if (snowmanxxxxxxx.e() == snowman && snowmanxxxxxxx.d()) {
                     snowmanxxxxxxx.h();
                     snowmanxxxxx = true;
                  }
               }
            }

            if (!snowmanxxxxx && snowmanxxxx.t() != arm.a && a(snowmanxxxx, snowman, snowmanxxx, snowman.d(), false) && (snowmanxxxx.k() == 0 || snowmanxxxx == afi.J || snowmanxxxx == afi.F)) {
               this.a(snowman, snowman, snowman, false);
            }
         } else {
            snowman.g(snowman.a(snowman));
         }

         snowman.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, "tile.piston.in", 0.5F, snowman.s.nextFloat() * 0.15F + 0.6F);
      }

      return true;
   }

   @Override
   public void a(adq var1, cj var2) {
      alz snowman = snowman.p(snowman);
      if (snowman.c() == this && snowman.b(b)) {
         float snowmanx = 0.25F;
         cq snowmanxx = snowman.b(a);
         if (snowmanxx != null) {
            switch (snowmanxx) {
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
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      this.a(snowman, snowman);
      return super.a(snowman, snowman, snowman);
   }

   @Override
   public boolean d() {
      return false;
   }

   public static cq b(int var0) {
      int snowman = snowman & 7;
      return snowman > 5 ? null : cq.a(snowman);
   }

   public static cq a(adm var0, cj var1, pr var2) {
      if (ns.e((float)snowman.s - snowman.n()) < 2.0F && ns.e((float)snowman.u - snowman.p()) < 2.0F) {
         double snowman = snowman.t + snowman.aS();
         if (snowman - snowman.o() > 2.0) {
            return cq.b;
         }

         if (snowman.o() - snowman > 0.0) {
            return cq.a;
         }
      }

      return snowman.aP().d();
   }

   public static boolean a(afh var0, adm var1, cj var2, cq var3, boolean var4) {
      if (snowman == afi.Z) {
         return false;
      } else if (!snowman.af().a(snowman)) {
         return false;
      } else if (snowman.o() >= 0 && (snowman != cq.a || snowman.o() != 0)) {
         if (snowman.o() <= snowman.U() - 1 && (snowman != cq.b || snowman.o() != snowman.U() - 1)) {
            if (snowman != afi.J && snowman != afi.F) {
               if (snowman.g(snowman, snowman) == -1.0F) {
                  return false;
               }

               if (snowman.k() == 2) {
                  return false;
               }

               if (snowman.k() == 1) {
                  if (!snowman) {
                     return false;
                  }

                  return true;
               }
            } else if (snowman.p(snowman).b(b)) {
               return false;
            }

            return !(snowman instanceof agq);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean a(adm var1, cj var2, cq var3, boolean var4) {
      if (!snowman) {
         snowman.g(snowman.a(snowman));
      }

      alw snowman = new alw(snowman, snowman, snowman, snowman);
      List<cj> snowmanx = snowman.c();
      List<cj> snowmanxx = snowman.d();
      if (!snowman.a()) {
         return false;
      } else {
         int snowmanxxx = snowmanx.size() + snowmanxx.size();
         afh[] snowmanxxxx = new afh[snowmanxxx];
         cq snowmanxxxxx = snowman ? snowman : snowman.d();

         for (int snowmanxxxxxx = snowmanxx.size() - 1; snowmanxxxxxx >= 0; snowmanxxxxxx--) {
            cj snowmanxxxxxxx = snowmanxx.get(snowmanxxxxxx);
            afh snowmanxxxxxxxx = snowman.p(snowmanxxxxxxx).c();
            snowmanxxxxxxxx.b(snowman, snowmanxxxxxxx, snowman.p(snowmanxxxxxxx), 0);
            snowman.g(snowmanxxxxxxx);
            snowmanxxxx[--snowmanxxx] = snowmanxxxxxxxx;
         }

         for (int snowmanxxxxxx = snowmanx.size() - 1; snowmanxxxxxx >= 0; snowmanxxxxxx--) {
            cj snowmanxxxxxxx = snowmanx.get(snowmanxxxxxx);
            alz snowmanxxxxxxxx = snowman.p(snowmanxxxxxxx);
            afh snowmanxxxxxxxxx = snowmanxxxxxxxx.c();
            int snowmanxxxxxxxxxx = snowmanxxxxxxxxx.c(snowmanxxxxxxxx);
            snowman.g(snowmanxxxxxxx);
            snowmanxxxxxxx = snowmanxxxxxxx.a(snowmanxxxxx);
            snowman.a(snowmanxxxxxxx, afi.M.Q().a(a, snowman), 4);
            snowman.a(snowmanxxxxxxx, alv.a(snowmanxxxxxxxx, snowman, snowman, false));
            snowmanxxxx[--snowmanxxx] = snowmanxxxxxxxxx;
         }

         cj snowmanxxxxxx = snowman.a(snowman);
         if (snowman) {
            alt.a snowmanxxxxxxx = this.N ? alt.a.b : alt.a.a;
            alz snowmanxxxxxxxx = afi.K.Q().a(alt.a, snowman).a(alt.b, snowmanxxxxxxx);
            alz snowmanxxxxxxxxx = afi.M.Q().a(alv.a, snowman).a(alv.b, this.N ? alt.a.b : alt.a.a);
            snowman.a(snowmanxxxxxx, snowmanxxxxxxxxx, 4);
            snowman.a(snowmanxxxxxx, alv.a(snowmanxxxxxxxx, snowman, true, false));
         }

         for (int snowmanxxxxxxx = snowmanxx.size() - 1; snowmanxxxxxxx >= 0; snowmanxxxxxxx--) {
            snowman.c(snowmanxx.get(snowmanxxxxxxx), snowmanxxxx[snowmanxxx++]);
         }

         for (int snowmanxxxxxxx = snowmanx.size() - 1; snowmanxxxxxxx >= 0; snowmanxxxxxxx--) {
            snowman.c(snowmanx.get(snowmanxxxxxxx), snowmanxxxx[snowmanxxx++]);
         }

         if (snowman) {
            snowman.c(snowmanxxxxxx, afi.K);
            snowman.c(snowman, this);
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
      return this.Q().a(a, b(snowman)).a(b, (snowman & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(a).a();
      if (snowman.b(b)) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
