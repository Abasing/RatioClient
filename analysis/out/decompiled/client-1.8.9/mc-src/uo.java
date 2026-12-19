public class uo extends un {
   private float c = 1.0F;

   public uo(adm var1) {
      super(☃);
   }

   public uo(adm var1, cj var2, cq var3) {
      super(☃, ☃);
      this.a(☃);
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
      if (this.b(☃)) {
         return false;
      } else if (!☃.c() && this.o() != null) {
         if (!this.o.D) {
            this.a(☃.j(), false);
            this.a(null);
         }

         return true;
      } else {
         return super.a(☃, ☃);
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
      double ☃ = 16.0;
      ☃ *= 64.0 * this.j;
      return ☃ < ☃ * ☃;
   }

   @Override
   public void b(pk var1) {
      this.a(☃, true);
   }

   public void a(pk var1, boolean var2) {
      if (this.o.Q().b("doEntityDrops")) {
         zx ☃ = this.o();
         if (☃ instanceof wn) {
            wn ☃x = (wn)☃;
            if (☃x.bA.d) {
               this.b(☃);
               return;
            }
         }

         if (☃) {
            this.a(new zx(zy.bP), 0.0F);
         }

         if (☃ != null && this.V.nextFloat() < this.c) {
            ☃ = ☃.k();
            this.b(☃);
            this.a(☃, 0.0F);
         }
      }
   }

   private void b(zx var1) {
      if (☃ != null) {
         if (☃.b() == zy.bd) {
            atg ☃ = ((aab)☃.b()).a(☃, this.o);
            ☃.h.remove("frame-" + this.F());
         }

         ☃.a(null);
      }
   }

   public zx o() {
      return this.H().f(8);
   }

   public void a(zx var1) {
      this.a(☃, true);
   }

   private void a(zx var1, boolean var2) {
      if (☃ != null) {
         ☃ = ☃.k();
         ☃.b = 1;
         ☃.a(this);
      }

      this.H().b(8, ☃);
      this.H().i(8);
      if (☃ && this.a != null) {
         this.o.e(this.a, afi.a);
      }
   }

   public int p() {
      return this.H().a(9);
   }

   public void a(int var1) {
      this.a(☃, true);
   }

   private void a(int var1, boolean var2) {
      this.H().b(9, (byte)(☃ % 8));
      if (☃ && this.a != null) {
         this.o.e(this.a, afi.a);
      }
   }

   @Override
   public void b(dn var1) {
      if (this.o() != null) {
         ☃.a("Item", this.o().b(new dn()));
         ☃.a("ItemRotation", (byte)this.p());
         ☃.a("ItemDropChance", this.c);
      }

      super.b(☃);
   }

   @Override
   public void a(dn var1) {
      dn ☃ = ☃.m("Item");
      if (☃ != null && !☃.c_()) {
         this.a(zx.a(☃), false);
         this.a(☃.d("ItemRotation"), false);
         if (☃.b("ItemDropChance", 99)) {
            this.c = ☃.h("ItemDropChance");
         }

         if (☃.c("Direction")) {
            this.a(this.p() * 2, false);
         }
      }

      super.a(☃);
   }

   @Override
   public boolean e(wn var1) {
      if (this.o() == null) {
         zx ☃ = ☃.bA();
         if (☃ != null && !this.o.D) {
            this.a(☃);
            if (!☃.bA.d && --☃.b <= 0) {
               ☃.bi.a(☃.bi.c, null);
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
