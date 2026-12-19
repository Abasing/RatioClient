public class uo extends un {
   private float c = 1.0F;

   public uo(adm var1) {
      super(snowman);
   }

   public uo(adm var1, cj var2, cq var3) {
      super(snowman, snowman);
      this.a(snowman);
   }

   @Override
   protected void h() {
      this.H().a(8, 5);
      this.H().a(9, Byte.valueOf((byte)0));
   }

   @Override
   public float ao() {
      return 0.0F;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else if (!snowman.c() && this.o() != null) {
         if (!this.o.D) {
            this.a(snowman.j(), false);
            this.a(null);
         }

         return true;
      } else {
         return super.a(snowman, snowman);
      }
   }

   @Override
   public int l() {
      return 12;
   }

   @Override
   public int m() {
      return 12;
   }

   @Override
   public boolean a(double var1) {
      double snowman = 16.0;
      snowman *= 64.0 * this.j;
      return snowman < snowman * snowman;
   }

   @Override
   public void b(pk var1) {
      this.a(snowman, true);
   }

   public void a(pk var1, boolean var2) {
      if (this.o.Q().b("doEntityDrops")) {
         zx snowman = this.o();
         if (snowman instanceof wn) {
            wn snowmanx = (wn)snowman;
            if (snowmanx.bA.d) {
               this.b(snowman);
               return;
            }
         }

         if (snowman) {
            this.a(new zx(zy.bP), 0.0F);
         }

         if (snowman != null && this.V.nextFloat() < this.c) {
            snowman = snowman.k();
            this.b(snowman);
            this.a(snowman, 0.0F);
         }
      }
   }

   private void b(zx var1) {
      if (snowman != null) {
         if (snowman.b() == zy.bd) {
            atg snowman = ((aab)snowman.b()).a(snowman, this.o);
            snowman.h.remove("frame-" + this.F());
         }

         snowman.a(null);
      }
   }

   public zx o() {
      return this.H().f(8);
   }

   public void a(zx var1) {
      this.a(snowman, true);
   }

   private void a(zx var1, boolean var2) {
      if (snowman != null) {
         snowman = snowman.k();
         snowman.b = 1;
         snowman.a(this);
      }

      this.H().b(8, snowman);
      this.H().i(8);
      if (snowman && this.a != null) {
         this.o.e(this.a, afi.a);
      }
   }

   public int p() {
      return this.H().a(9);
   }

   public void a(int var1) {
      this.a(snowman, true);
   }

   private void a(int var1, boolean var2) {
      this.H().b(9, (byte)(snowman % 8));
      if (snowman && this.a != null) {
         this.o.e(this.a, afi.a);
      }
   }

   @Override
   public void b(dn var1) {
      if (this.o() != null) {
         snowman.a("Item", this.o().b(new dn()));
         snowman.a("ItemRotation", (byte)this.p());
         snowman.a("ItemDropChance", this.c);
      }

      super.b(snowman);
   }

   @Override
   public void a(dn var1) {
      dn snowman = snowman.m("Item");
      if (snowman != null && !snowman.c_()) {
         this.a(zx.a(snowman), false);
         this.a(snowman.d("ItemRotation"), false);
         if (snowman.b("ItemDropChance", 99)) {
            this.c = snowman.h("ItemDropChance");
         }

         if (snowman.c("Direction")) {
            this.a(this.p() * 2, false);
         }
      }

      super.a(snowman);
   }

   @Override
   public boolean e(wn var1) {
      if (this.o() == null) {
         zx snowman = snowman.bA();
         if (snowman != null && !this.o.D) {
            this.a(snowman);
            if (!snowman.bA.d && --snowman.b <= 0) {
               snowman.bi.a(snowman.bi.c, null);
            }
         }
      } else if (!this.o.D) {
         this.a(this.p() + 1);
      }

      return true;
   }

   public int q() {
      return this.o() == null ? 0 : this.p() % 8 + 1;
   }
}
