import java.util.List;

public abstract class azp implements awd.a {
   private static final jy c = new jy("textures/gui/resource_packs.png");
   private static final eu d = new fb("resourcePack.incompatible");
   private static final eu e = new fb("resourcePack.incompatible.old");
   private static final eu f = new fb("resourcePack.incompatible.new");
   protected final ave a;
   protected final azo b;

   public azp(azo var1) {
      this.b = snowman;
      this.a = ave.A();
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      int snowman = this.a();
      if (snowman != 1) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         avp.a(snowman - 1, snowman - 1, snowman + snowman - 9, snowman + snowman + 1, -8978432);
      }

      this.d();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      avp.a(snowman, snowman, 0.0F, 0.0F, 32, 32, 32.0F, 32.0F);
      String snowmanx = this.c();
      String snowmanxx = this.b();
      if ((this.a.t.A || snowman) && this.e()) {
         this.a.P().a(c);
         avp.a(snowman, snowman, snowman + 32, snowman + 32, -1601138544);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         int snowmanxxx = snowman - snowman;
         int snowmanxxxx = snowman - snowman;
         if (snowman < 1) {
            snowmanx = d.d();
            snowmanxx = e.d();
         } else if (snowman > 1) {
            snowmanx = d.d();
            snowmanxx = f.d();
         }

         if (this.f()) {
            if (snowmanxxx < 32) {
               avp.a(snowman, snowman, 0.0F, 32.0F, 32, 32, 256.0F, 256.0F);
            } else {
               avp.a(snowman, snowman, 0.0F, 0.0F, 32, 32, 256.0F, 256.0F);
            }
         } else {
            if (this.g()) {
               if (snowmanxxx < 16) {
                  avp.a(snowman, snowman, 32.0F, 32.0F, 32, 32, 256.0F, 256.0F);
               } else {
                  avp.a(snowman, snowman, 32.0F, 0.0F, 32, 32, 256.0F, 256.0F);
               }
            }

            if (this.h()) {
               if (snowmanxxx < 32 && snowmanxxx > 16 && snowmanxxxx < 16) {
                  avp.a(snowman, snowman, 96.0F, 32.0F, 32, 32, 256.0F, 256.0F);
               } else {
                  avp.a(snowman, snowman, 96.0F, 0.0F, 32, 32, 256.0F, 256.0F);
               }
            }

            if (this.i()) {
               if (snowmanxxx < 32 && snowmanxxx > 16 && snowmanxxxx > 16) {
                  avp.a(snowman, snowman, 64.0F, 32.0F, 32, 32, 256.0F, 256.0F);
               } else {
                  avp.a(snowman, snowman, 64.0F, 0.0F, 32, 32, 256.0F, 256.0F);
               }
            }
         }
      }

      int snowmanxxxxx = this.a.k.a(snowmanx);
      if (snowmanxxxxx > 157) {
         snowmanx = this.a.k.a(snowmanx, 157 - this.a.k.a("...")) + "...";
      }

      this.a.k.a(snowmanx, (float)(snowman + 32 + 2), (float)(snowman + 1), 16777215);
      List<String> snowmanxxxxxx = this.a.k.c(snowmanxx, 157);

      for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < 2 && snowmanxxxxxxx < snowmanxxxxxx.size(); snowmanxxxxxxx++) {
         this.a.k.a(snowmanxxxxxx.get(snowmanxxxxxxx), (float)(snowman + 32 + 2), (float)(snowman + 12 + 10 * snowmanxxxxxxx), 8421504);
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
      List<azp> snowman = this.b.b(this);
      int snowmanx = snowman.indexOf(this);
      return snowmanx > 0 && snowman.get(snowmanx - 1).e();
   }

   protected boolean i() {
      List<azp> snowman = this.b.b(this);
      int snowmanx = snowman.indexOf(this);
      return snowmanx >= 0 && snowmanx < snowman.size() - 1 && snowman.get(snowmanx + 1).e();
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (this.e() && snowman <= 32) {
         if (this.f()) {
            this.b.g();
            int snowman = this.a();
            if (snowman != 1) {
               String snowmanx = bnq.a("resourcePack.incompatible.confirm.title");
               String snowmanxx = bnq.a("resourcePack.incompatible.confirm." + (snowman > 1 ? "new" : "old"));
               this.a.a(new awy(new awx() {
                  @Override
                  public void a(boolean var1, int var2x) {
                     List<azp> snowmanxxx = azp.this.b.b(azp.this);
                     azp.this.a.a(azp.this.b);
                     if (snowman) {
                        snowmanxxx.remove(azp.this);
                        azp.this.b.f().add(0, azp.this);
                     }
                  }
               }, snowmanx, snowmanxx, 0));
            } else {
               this.b.b(this).remove(this);
               this.b.f().add(0, this);
            }

            return true;
         }

         if (snowman < 16 && this.g()) {
            this.b.b(this).remove(this);
            this.b.a().add(0, this);
            this.b.g();
            return true;
         }

         if (snowman > 16 && snowman < 16 && this.h()) {
            List<azp> snowman = this.b.b(this);
            int snowmanx = snowman.indexOf(this);
            snowman.remove(this);
            snowman.add(snowmanx - 1, this);
            this.b.g();
            return true;
         }

         if (snowman > 16 && snowman > 16 && this.i()) {
            List<azp> snowman = this.b.b(this);
            int snowmanx = snowman.indexOf(this);
            snowman.remove(this);
            snowman.add(snowmanx + 1, this);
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
