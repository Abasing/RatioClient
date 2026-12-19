import java.util.List;

public abstract class azp implements awd.a {
   private static final jy c = new jy("textures/gui/resource_packs.png");
   private static final eu d = new fb("resourcePack.incompatible");
   private static final eu e = new fb("resourcePack.incompatible.old");
   private static final eu f = new fb("resourcePack.incompatible.new");
   protected final ave a;
   protected final azo b;

   public azp(azo var1) {
      this.b = ☃;
      this.a = ave.A();
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      int ☃ = this.a();
      if (☃ != 1) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         avp.a(☃ - 1, ☃ - 1, ☃ + ☃ - 9, ☃ + ☃ + 1, -8978432);
      }

      this.d();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      avp.a(☃, ☃, 0.0F, 0.0F, 32, 32, 32.0F, 32.0F);
      String ☃x = this.c();
      String ☃xx = this.b();
      if ((this.a.t.A || ☃) && this.e()) {
         this.a.P().a(c);
         avp.a(☃, ☃, ☃ + 32, ☃ + 32, -1601138544);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         int ☃xxx = ☃ - ☃;
         int ☃xxxx = ☃ - ☃;
         if (☃ < 1) {
            ☃x = d.d();
            ☃xx = e.d();
         } else if (☃ > 1) {
            ☃x = d.d();
            ☃xx = f.d();
         }

         if (this.f()) {
            if (☃xxx < 32) {
               avp.a(☃, ☃, 0.0F, 32.0F, 32, 32, 256.0F, 256.0F);
            } else {
               avp.a(☃, ☃, 0.0F, 0.0F, 32, 32, 256.0F, 256.0F);
            }
         } else {
            if (this.g()) {
               if (☃xxx < 16) {
                  avp.a(☃, ☃, 32.0F, 32.0F, 32, 32, 256.0F, 256.0F);
               } else {
                  avp.a(☃, ☃, 32.0F, 0.0F, 32, 32, 256.0F, 256.0F);
               }
            }

            if (this.h()) {
               if (☃xxx < 32 && ☃xxx > 16 && ☃xxxx < 16) {
                  avp.a(☃, ☃, 96.0F, 32.0F, 32, 32, 256.0F, 256.0F);
               } else {
                  avp.a(☃, ☃, 96.0F, 0.0F, 32, 32, 256.0F, 256.0F);
               }
            }

            if (this.i()) {
               if (☃xxx < 32 && ☃xxx > 16 && ☃xxxx > 16) {
                  avp.a(☃, ☃, 64.0F, 32.0F, 32, 32, 256.0F, 256.0F);
               } else {
                  avp.a(☃, ☃, 64.0F, 0.0F, 32, 32, 256.0F, 256.0F);
               }
            }
         }
      }

      int ☃xxxxx = this.a.k.a(☃x);
      if (☃xxxxx > 157) {
         ☃x = this.a.k.a(☃x, 157 - this.a.k.a("...")) + "...";
      }

      this.a.k.a(☃x, (float)(☃ + 32 + 2), (float)(☃ + 1), 16777215);
      List<String> ☃xxxxxx = this.a.k.c(☃xx, 157);

      for (int ☃xxxxxxx = 0; ☃xxxxxxx < 2 && ☃xxxxxxx < ☃xxxxxx.size(); ☃xxxxxxx++) {
         this.a.k.a(☃xxxxxx.get(☃xxxxxxx), (float)(☃ + 32 + 2), (float)(☃ + 12 + 10 * ☃xxxxxxx), 8421504);
      }
   }

   protected abstract int a();

   protected abstract String b();

   protected abstract String c();

   protected abstract void d();

   protected boolean e() {
      return true;
   }

   protected boolean f() {
      return !this.b.a(this);
   }

   protected boolean g() {
      return this.b.a(this);
   }

   protected boolean h() {
      List<azp> ☃ = this.b.b(this);
      int ☃x = ☃.indexOf(this);
      return ☃x > 0 && ☃.get(☃x - 1).e();
   }

   protected boolean i() {
      List<azp> ☃ = this.b.b(this);
      int ☃x = ☃.indexOf(this);
      return ☃x >= 0 && ☃x < ☃.size() - 1 && ☃.get(☃x + 1).e();
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (this.e() && ☃ <= 32) {
         if (this.f()) {
            this.b.g();
            int ☃ = this.a();
            if (☃ != 1) {
               String ☃x = bnq.a("resourcePack.incompatible.confirm.title");
               String ☃xx = bnq.a("resourcePack.incompatible.confirm." + (☃ > 1 ? "new" : "old"));
               this.a.a(new awy(new awx() {
                  @Override
                  public void a(boolean var1, int var2x) {
                     List<azp> ☃xxx = azp.this.b.b(azp.this);
                     azp.this.a.a(azp.this.b);
                     if (☃) {
                        ☃xxx.remove(azp.this);
                        azp.this.b.f().add(0, azp.this);
                     }
                  }
               }, ☃x, ☃xx, 0));
            } else {
               this.b.b(this).remove(this);
               this.b.f().add(0, this);
            }

            return true;
         }

         if (☃ < 16 && this.g()) {
            this.b.b(this).remove(this);
            this.b.a().add(0, this);
            this.b.g();
            return true;
         }

         if (☃ > 16 && ☃ < 16 && this.h()) {
            List<azp> ☃ = this.b.b(this);
            int ☃x = ☃.indexOf(this);
            ☃.remove(this);
            ☃.add(☃x - 1, this);
            this.b.g();
            return true;
         }

         if (☃ > 16 && ☃ > 16 && this.i()) {
            List<azp> ☃ = this.b.b(this);
            int ☃x = ☃.indexOf(this);
            ☃.remove(this);
            ☃.add(☃x + 1, this);
            this.b.g();
            return true;
         }
      }

      return false;
   }

   @Override
   public void a(int var1, int var2, int var3) {
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
   }
}
