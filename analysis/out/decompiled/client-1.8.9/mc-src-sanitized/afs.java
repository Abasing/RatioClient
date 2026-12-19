public class afs extends afc {
   public static final aml a = aml.a("facing", cq.c.a);
   public final int b;

   protected afs(int var1) {
      super(arm.d);
      this.j(this.M.b().a(a, cq.c));
      this.b = snowman;
      this.a(yz.c);
      this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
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
   public int b() {
      return 2;
   }

   @Override
   public void a(adq var1, cj var2) {
      if (snowman.p(snowman.c()).c() == this) {
         this.a(0.0625F, 0.0F, 0.0F, 0.9375F, 0.875F, 0.9375F);
      } else if (snowman.p(snowman.d()).c() == this) {
         this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 1.0F);
      } else if (snowman.p(snowman.e()).c() == this) {
         this.a(0.0F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
      } else if (snowman.p(snowman.f()).c() == this) {
         this.a(0.0625F, 0.0F, 0.0625F, 1.0F, 0.875F, 0.9375F);
      } else {
         this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.e(snowman, snowman, snowman);

      for (cq snowman : cq.c.a) {
         cj snowmanx = snowman.a(snowman);
         alz snowmanxx = snowman.p(snowmanx);
         if (snowmanxx.c() == this) {
            this.e(snowman, snowmanx, snowmanxx);
         }
      }
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, snowman.aP());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      cq snowman = cq.b(ns.c(snowman.y * 4.0F / 360.0F + 0.5) & 3).d();
      snowman = snowman.a(a, snowman);
      cj snowmanx = snowman.c();
      cj snowmanxx = snowman.d();
      cj snowmanxxx = snowman.e();
      cj snowmanxxxx = snowman.f();
      boolean snowmanxxxxx = this == snowman.p(snowmanx).c();
      boolean snowmanxxxxxx = this == snowman.p(snowmanxx).c();
      boolean snowmanxxxxxxx = this == snowman.p(snowmanxxx).c();
      boolean snowmanxxxxxxxx = this == snowman.p(snowmanxxxx).c();
      if (!snowmanxxxxx && !snowmanxxxxxx && !snowmanxxxxxxx && !snowmanxxxxxxxx) {
         snowman.a(snowman, snowman, 3);
      } else if (snowman.k() != cq.a.a || !snowmanxxxxx && !snowmanxxxxxx) {
         if (snowman.k() == cq.a.c && (snowmanxxxxxxx || snowmanxxxxxxxx)) {
            if (snowmanxxxxxxx) {
               snowman.a(snowmanxxx, snowman, 3);
            } else {
               snowman.a(snowmanxxxx, snowman, 3);
            }

            snowman.a(snowman, snowman, 3);
         }
      } else {
         if (snowmanxxxxx) {
            snowman.a(snowmanx, snowman, 3);
         } else {
            snowman.a(snowmanxx, snowman, 3);
         }

         snowman.a(snowman, snowman, 3);
      }

      if (snowman.s()) {
         akw snowmanxxxxxxxxx = snowman.s(snowman);
         if (snowmanxxxxxxxxx instanceof aky) {
            ((aky)snowmanxxxxxxxxx).a(snowman.q());
         }
      }
   }

   public alz e(adm var1, cj var2, alz var3) {
      if (snowman.D) {
         return snowman;
      } else {
         alz snowman = snowman.p(snowman.c());
         alz snowmanx = snowman.p(snowman.d());
         alz snowmanxx = snowman.p(snowman.e());
         alz snowmanxxx = snowman.p(snowman.f());
         cq snowmanxxxx = snowman.b(a);
         afh snowmanxxxxx = snowman.c();
         afh snowmanxxxxxx = snowmanx.c();
         afh snowmanxxxxxxx = snowmanxx.c();
         afh snowmanxxxxxxxx = snowmanxxx.c();
         if (snowmanxxxxx != this && snowmanxxxxxx != this) {
            boolean snowmanxxxxxxxxx = snowmanxxxxx.o();
            boolean snowmanxxxxxxxxxx = snowmanxxxxxx.o();
            if (snowmanxxxxxxx == this || snowmanxxxxxxxx == this) {
               cj snowmanxxxxxxxxxxx = snowmanxxxxxxx == this ? snowman.e() : snowman.f();
               alz snowmanxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxx.c());
               alz snowmanxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxx.d());
               snowmanxxxx = cq.d;
               cq snowmanxxxxxxxxxxxxxx;
               if (snowmanxxxxxxx == this) {
                  snowmanxxxxxxxxxxxxxx = snowmanxx.b(a);
               } else {
                  snowmanxxxxxxxxxxxxxx = snowmanxxx.b(a);
               }

               if (snowmanxxxxxxxxxxxxxx == cq.c) {
                  snowmanxxxx = cq.c;
               }

               afh snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.c();
               afh snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.c();
               if ((snowmanxxxxxxxxx || snowmanxxxxxxxxxxxxxxx.o()) && !snowmanxxxxxxxxxx && !snowmanxxxxxxxxxxxxxxxx.o()) {
                  snowmanxxxx = cq.d;
               }

               if ((snowmanxxxxxxxxxx || snowmanxxxxxxxxxxxxxxxx.o()) && !snowmanxxxxxxxxx && !snowmanxxxxxxxxxxxxxxx.o()) {
                  snowmanxxxx = cq.c;
               }
            }
         } else {
            cj snowmanxxxxxxxxx = snowmanxxxxx == this ? snowman.c() : snowman.d();
            alz snowmanxxxxxxxxxx = snowman.p(snowmanxxxxxxxxx.e());
            alz snowmanxxxxxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxx.f());
            snowmanxxxx = cq.f;
            cq snowmanxxxxxxxxxxxxxxxxxx;
            if (snowmanxxxxx == this) {
               snowmanxxxxxxxxxxxxxxxxxx = snowman.b(a);
            } else {
               snowmanxxxxxxxxxxxxxxxxxx = snowmanx.b(a);
            }

            if (snowmanxxxxxxxxxxxxxxxxxx == cq.e) {
               snowmanxxxx = cq.e;
            }

            afh snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx.c();
            afh snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx.c();
            if ((snowmanxxxxxxx.o() || snowmanxxxxxxxxxxxxxxxxxxx.o()) && !snowmanxxxxxxxx.o() && !snowmanxxxxxxxxxxxxxxxxxxxx.o()) {
               snowmanxxxx = cq.f;
            }

            if ((snowmanxxxxxxxx.o() || snowmanxxxxxxxxxxxxxxxxxxxx.o()) && !snowmanxxxxxxx.o() && !snowmanxxxxxxxxxxxxxxxxxxx.o()) {
               snowmanxxxx = cq.e;
            }
         }

         snowman = snowman.a(a, snowmanxxxx);
         snowman.a(snowman, snowman, 3);
         return snowman;
      }
   }

   public alz f(adm var1, cj var2, alz var3) {
      cq snowman = null;

      for (cq snowmanx : cq.c.a) {
         alz snowmanxx = snowman.p(snowman.a(snowmanx));
         if (snowmanxx.c() == this) {
            return snowman;
         }

         if (snowmanxx.c().o()) {
            if (snowman != null) {
               snowman = null;
               break;
            }

            snowman = snowmanx;
         }
      }

      if (snowman != null) {
         return snowman.a(a, snowman.d());
      } else {
         cq snowmanx = snowman.b(a);
         if (snowman.p(snowman.a(snowmanx)).c().o()) {
            snowmanx = snowmanx.d();
         }

         if (snowman.p(snowman.a(snowmanx)).c().o()) {
            snowmanx = snowmanx.e();
         }

         if (snowman.p(snowman.a(snowmanx)).c().o()) {
            snowmanx = snowmanx.d();
         }

         return snowman.a(a, snowmanx);
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      int snowman = 0;
      cj snowmanx = snowman.e();
      cj snowmanxx = snowman.f();
      cj snowmanxxx = snowman.c();
      cj snowmanxxxx = snowman.d();
      if (snowman.p(snowmanx).c() == this) {
         if (this.m(snowman, snowmanx)) {
            return false;
         }

         snowman++;
      }

      if (snowman.p(snowmanxx).c() == this) {
         if (this.m(snowman, snowmanxx)) {
            return false;
         }

         snowman++;
      }

      if (snowman.p(snowmanxxx).c() == this) {
         if (this.m(snowman, snowmanxxx)) {
            return false;
         }

         snowman++;
      }

      if (snowman.p(snowmanxxxx).c() == this) {
         if (this.m(snowman, snowmanxxxx)) {
            return false;
         }

         snowman++;
      }

      return snowman <= 1;
   }

   private boolean m(adm var1, cj var2) {
      if (snowman.p(snowman).c() != this) {
         return false;
      } else {
         for (cq snowman : cq.c.a) {
            if (snowman.p(snowman.a(snowman)).c() == this) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      super.a(snowman, snowman, snowman, snowman);
      akw snowman = snowman.s(snowman);
      if (snowman instanceof aky) {
         snowman.E();
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      akw snowman = snowman.s(snowman);
      if (snowman instanceof og) {
         oi.a(snowman, snowman, (og)snowman);
         snowman.e(snowman, this);
      }

      super.b(snowman, snowman, snowman);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else {
         oo snowman = this.f(snowman, snowman);
         if (snowman != null) {
            snowman.a((og)snowman);
            if (this.b == 0) {
               snowman.b(na.aa);
            } else if (this.b == 1) {
               snowman.b(na.U);
            }
         }

         return true;
      }
   }

   public oo f(adm var1, cj var2) {
      akw snowman = snowman.s(snowman);
      if (!(snowman instanceof aky)) {
         return null;
      } else {
         oo snowmanx = (aky)snowman;
         if (this.n(snowman, snowman)) {
            return null;
         } else {
            for (cq snowmanxx : cq.c.a) {
               cj snowmanxxx = snowman.a(snowmanxx);
               afh snowmanxxxx = snowman.p(snowmanxxx).c();
               if (snowmanxxxx == this) {
                  if (this.n(snowman, snowmanxxx)) {
                     return null;
                  }

                  akw snowmanxxxxx = snowman.s(snowmanxxx);
                  if (snowmanxxxxx instanceof aky) {
                     if (snowmanxx != cq.e && snowmanxx != cq.c) {
                        snowmanx = new of("container.chestDouble", snowmanx, (aky)snowmanxxxxx);
                     } else {
                        snowmanx = new of("container.chestDouble", (aky)snowmanxxxxx, snowmanx);
                     }
                  }
               }
            }

            return snowmanx;
         }
      }
   }

   @Override
   public akw a(adm var1, int var2) {
      return new aky();
   }

   @Override
   public boolean i() {
      return this.b == 1;
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      if (!this.i()) {
         return 0;
      } else {
         int snowman = 0;
         akw snowmanx = snowman.s(snowman);
         if (snowmanx instanceof aky) {
            snowman = ((aky)snowmanx).l;
         }

         return ns.a(snowman, 0, 15);
      }
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      return snowman == cq.b ? this.a(snowman, snowman, snowman, snowman) : 0;
   }

   private boolean n(adm var1, cj var2) {
      return this.o(snowman, snowman) || this.p(snowman, snowman);
   }

   private boolean o(adm var1, cj var2) {
      return snowman.p(snowman.a()).c().v();
   }

   private boolean p(adm var1, cj var2) {
      for (pk snowman : snowman.a(ts.class, new aug(snowman.n(), snowman.o() + 1, snowman.p(), snowman.n() + 1, snowman.o() + 2, snowman.p() + 1))) {
         ts snowmanx = (ts)snowman;
         if (snowmanx.cn()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      return xi.b(this.f(snowman, snowman));
   }

   @Override
   public alz a(int var1) {
      cq snowman = cq.a(snowman);
      if (snowman.k() == cq.a.b) {
         snowman = cq.c;
      }

      return this.Q().a(a, snowman);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
