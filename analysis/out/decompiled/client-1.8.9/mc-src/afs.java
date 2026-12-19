public class afs extends afc {
   public static final aml a = aml.a("facing", cq.c.a);
   public final int b;

   protected afs(int var1) {
      super(arm.d);
      this.j(this.M.b().a(a, cq.c));
      this.b = ☃;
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
      if (☃.p(☃.c()).c() == this) {
         this.a(0.0625F, 0.0F, 0.0F, 0.9375F, 0.875F, 0.9375F);
      } else if (☃.p(☃.d()).c() == this) {
         this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 1.0F);
      } else if (☃.p(☃.e()).c() == this) {
         this.a(0.0F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
      } else if (☃.p(☃.f()).c() == this) {
         this.a(0.0625F, 0.0F, 0.0625F, 1.0F, 0.875F, 0.9375F);
      } else {
         this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.e(☃, ☃, ☃);

      for (cq ☃ : cq.c.a) {
         cj ☃x = ☃.a(☃);
         alz ☃xx = ☃.p(☃x);
         if (☃xx.c() == this) {
            this.e(☃, ☃x, ☃xx);
         }
      }
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, ☃.aP());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      cq ☃ = cq.b(ns.c(☃.y * 4.0F / 360.0F + 0.5) & 3).d();
      ☃ = ☃.a(a, ☃);
      cj ☃x = ☃.c();
      cj ☃xx = ☃.d();
      cj ☃xxx = ☃.e();
      cj ☃xxxx = ☃.f();
      boolean ☃xxxxx = this == ☃.p(☃x).c();
      boolean ☃xxxxxx = this == ☃.p(☃xx).c();
      boolean ☃xxxxxxx = this == ☃.p(☃xxx).c();
      boolean ☃xxxxxxxx = this == ☃.p(☃xxxx).c();
      if (!☃xxxxx && !☃xxxxxx && !☃xxxxxxx && !☃xxxxxxxx) {
         ☃.a(☃, ☃, 3);
      } else if (☃.k() != cq.a.a || !☃xxxxx && !☃xxxxxx) {
         if (☃.k() == cq.a.c && (☃xxxxxxx || ☃xxxxxxxx)) {
            if (☃xxxxxxx) {
               ☃.a(☃xxx, ☃, 3);
            } else {
               ☃.a(☃xxxx, ☃, 3);
            }

            ☃.a(☃, ☃, 3);
         }
      } else {
         if (☃xxxxx) {
            ☃.a(☃x, ☃, 3);
         } else {
            ☃.a(☃xx, ☃, 3);
         }

         ☃.a(☃, ☃, 3);
      }

      if (☃.s()) {
         akw ☃xxxxxxxxx = ☃.s(☃);
         if (☃xxxxxxxxx instanceof aky) {
            ((aky)☃xxxxxxxxx).a(☃.q());
         }
      }
   }

   public alz e(adm var1, cj var2, alz var3) {
      if (☃.D) {
         return ☃;
      } else {
         alz ☃ = ☃.p(☃.c());
         alz ☃x = ☃.p(☃.d());
         alz ☃xx = ☃.p(☃.e());
         alz ☃xxx = ☃.p(☃.f());
         cq ☃xxxx = ☃.b(a);
         afh ☃xxxxx = ☃.c();
         afh ☃xxxxxx = ☃x.c();
         afh ☃xxxxxxx = ☃xx.c();
         afh ☃xxxxxxxx = ☃xxx.c();
         if (☃xxxxx != this && ☃xxxxxx != this) {
            boolean ☃xxxxxxxxx = ☃xxxxx.o();
            boolean ☃xxxxxxxxxx = ☃xxxxxx.o();
            if (☃xxxxxxx == this || ☃xxxxxxxx == this) {
               cj ☃xxxxxxxxxxx = ☃xxxxxxx == this ? ☃.e() : ☃.f();
               alz ☃xxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxx.c());
               alz ☃xxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxx.d());
               ☃xxxx = cq.d;
               cq ☃xxxxxxxxxxxxxx;
               if (☃xxxxxxx == this) {
                  ☃xxxxxxxxxxxxxx = ☃xx.b(a);
               } else {
                  ☃xxxxxxxxxxxxxx = ☃xxx.b(a);
               }

               if (☃xxxxxxxxxxxxxx == cq.c) {
                  ☃xxxx = cq.c;
               }

               afh ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx.c();
               afh ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.c();
               if ((☃xxxxxxxxx || ☃xxxxxxxxxxxxxxx.o()) && !☃xxxxxxxxxx && !☃xxxxxxxxxxxxxxxx.o()) {
                  ☃xxxx = cq.d;
               }

               if ((☃xxxxxxxxxx || ☃xxxxxxxxxxxxxxxx.o()) && !☃xxxxxxxxx && !☃xxxxxxxxxxxxxxx.o()) {
                  ☃xxxx = cq.c;
               }
            }
         } else {
            cj ☃xxxxxxxxx = ☃xxxxx == this ? ☃.c() : ☃.d();
            alz ☃xxxxxxxxxx = ☃.p(☃xxxxxxxxx.e());
            alz ☃xxxxxxxxxxxxxxxxx = ☃.p(☃xxxxxxxxx.f());
            ☃xxxx = cq.f;
            cq ☃xxxxxxxxxxxxxxxxxx;
            if (☃xxxxx == this) {
               ☃xxxxxxxxxxxxxxxxxx = ☃.b(a);
            } else {
               ☃xxxxxxxxxxxxxxxxxx = ☃x.b(a);
            }

            if (☃xxxxxxxxxxxxxxxxxx == cq.e) {
               ☃xxxx = cq.e;
            }

            afh ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxx.c();
            afh ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx.c();
            if ((☃xxxxxxx.o() || ☃xxxxxxxxxxxxxxxxxxx.o()) && !☃xxxxxxxx.o() && !☃xxxxxxxxxxxxxxxxxxxx.o()) {
               ☃xxxx = cq.f;
            }

            if ((☃xxxxxxxx.o() || ☃xxxxxxxxxxxxxxxxxxxx.o()) && !☃xxxxxxx.o() && !☃xxxxxxxxxxxxxxxxxxx.o()) {
               ☃xxxx = cq.e;
            }
         }

         ☃ = ☃.a(a, ☃xxxx);
         ☃.a(☃, ☃, 3);
         return ☃;
      }
   }

   public alz f(adm var1, cj var2, alz var3) {
      cq ☃ = null;

      for (cq ☃x : cq.c.a) {
         alz ☃xx = ☃.p(☃.a(☃x));
         if (☃xx.c() == this) {
            return ☃;
         }

         if (☃xx.c().o()) {
            if (☃ != null) {
               ☃ = null;
               break;
            }

            ☃ = ☃x;
         }
      }

      if (☃ != null) {
         return ☃.a(a, ☃.d());
      } else {
         cq ☃x = ☃.b(a);
         if (☃.p(☃.a(☃x)).c().o()) {
            ☃x = ☃x.d();
         }

         if (☃.p(☃.a(☃x)).c().o()) {
            ☃x = ☃x.e();
         }

         if (☃.p(☃.a(☃x)).c().o()) {
            ☃x = ☃x.d();
         }

         return ☃.a(a, ☃x);
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      int ☃ = 0;
      cj ☃x = ☃.e();
      cj ☃xx = ☃.f();
      cj ☃xxx = ☃.c();
      cj ☃xxxx = ☃.d();
      if (☃.p(☃x).c() == this) {
         if (this.m(☃, ☃x)) {
            return false;
         }

         ☃++;
      }

      if (☃.p(☃xx).c() == this) {
         if (this.m(☃, ☃xx)) {
            return false;
         }

         ☃++;
      }

      if (☃.p(☃xxx).c() == this) {
         if (this.m(☃, ☃xxx)) {
            return false;
         }

         ☃++;
      }

      if (☃.p(☃xxxx).c() == this) {
         if (this.m(☃, ☃xxxx)) {
            return false;
         }

         ☃++;
      }

      return ☃ <= 1;
   }

   private boolean m(adm var1, cj var2) {
      if (☃.p(☃).c() != this) {
         return false;
      } else {
         for (cq ☃ : cq.c.a) {
            if (☃.p(☃.a(☃)).c() == this) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      super.a(☃, ☃, ☃, ☃);
      akw ☃ = ☃.s(☃);
      if (☃ instanceof aky) {
         ☃.E();
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      akw ☃ = ☃.s(☃);
      if (☃ instanceof og) {
         oi.a(☃, ☃, (og)☃);
         ☃.e(☃, this);
      }

      super.b(☃, ☃, ☃);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else {
         oo ☃ = this.f(☃, ☃);
         if (☃ != null) {
            ☃.a((og)☃);
            if (this.b == 0) {
               ☃.b(na.aa);
            } else if (this.b == 1) {
               ☃.b(na.U);
            }
         }

         return true;
      }
   }

   public oo f(adm var1, cj var2) {
      akw ☃ = ☃.s(☃);
      if (!(☃ instanceof aky)) {
         return null;
      } else {
         oo ☃x = (aky)☃;
         if (this.n(☃, ☃)) {
            return null;
         } else {
            for (cq ☃xx : cq.c.a) {
               cj ☃xxx = ☃.a(☃xx);
               afh ☃xxxx = ☃.p(☃xxx).c();
               if (☃xxxx == this) {
                  if (this.n(☃, ☃xxx)) {
                     return null;
                  }

                  akw ☃xxxxx = ☃.s(☃xxx);
                  if (☃xxxxx instanceof aky) {
                     if (☃xx != cq.e && ☃xx != cq.c) {
                        ☃x = new of("container.chestDouble", ☃x, (aky)☃xxxxx);
                     } else {
                        ☃x = new of("container.chestDouble", (aky)☃xxxxx, ☃x);
                     }
                  }
               }
            }

            return ☃x;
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
         int ☃ = 0;
         akw ☃x = ☃.s(☃);
         if (☃x instanceof aky) {
            ☃ = ((aky)☃x).l;
         }

         return ns.a(☃, 0, 15);
      }
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      return ☃ == cq.b ? this.a(☃, ☃, ☃, ☃) : 0;
   }

   private boolean n(adm var1, cj var2) {
      return this.o(☃, ☃) || this.p(☃, ☃);
   }

   private boolean o(adm var1, cj var2) {
      return ☃.p(☃.a()).c().v();
   }

   private boolean p(adm var1, cj var2) {
      for (pk ☃ : ☃.a(ts.class, new aug(☃.n(), ☃.o() + 1, ☃.p(), ☃.n() + 1, ☃.o() + 2, ☃.p() + 1))) {
         ts ☃x = (ts)☃;
         if (☃x.cn()) {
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
      return xi.b(this.f(☃, ☃));
   }

   @Override
   public alz a(int var1) {
      cq ☃ = cq.a(☃);
      if (☃.k() == cq.a.b) {
         ☃ = cq.c;
      }

      return this.Q().a(a, ☃);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
