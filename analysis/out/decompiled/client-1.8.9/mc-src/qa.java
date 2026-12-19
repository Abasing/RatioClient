import java.util.UUID;

public abstract class qa extends tm implements px {
   protected se bm = new se(this);

   public qa(adm var1) {
      super(☃);
      this.cm();
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Byte.valueOf((byte)0));
      this.ac.a(17, "");
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      if (this.b() == null) {
         ☃.a("OwnerUUID", "");
      } else {
         ☃.a("OwnerUUID", this.b());
      }

      ☃.a("Sitting", this.cn());
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      String ☃ = "";
      if (☃.b("OwnerUUID", 8)) {
         ☃ = ☃.j("OwnerUUID");
      } else {
         String ☃x = ☃.j("Owner");
         ☃ = lw.a(☃x);
      }

      if (☃.length() > 0) {
         this.b(☃);
         this.m(true);
      }

      this.bm.a(☃.n("Sitting"));
      this.n(☃.n("Sitting"));
   }

   protected void l(boolean var1) {
      cy ☃ = cy.I;
      if (!☃) {
         ☃ = cy.l;
      }

      for (int ☃x = 0; ☃x < 7; ☃x++) {
         double ☃xx = this.V.nextGaussian() * 0.02;
         double ☃xxx = this.V.nextGaussian() * 0.02;
         double ☃xxxx = this.V.nextGaussian() * 0.02;
         this.o
            .a(
               ☃,
               this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
               this.t + 0.5 + this.V.nextFloat() * this.K,
               this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
               ☃xx,
               ☃xxx,
               ☃xxxx
            );
      }
   }

   @Override
   public void a(byte var1) {
      if (☃ == 7) {
         this.l(true);
      } else if (☃ == 6) {
         this.l(false);
      } else {
         super.a(☃);
      }
   }

   public boolean cl() {
      return (this.ac.a(16) & 4) != 0;
   }

   public void m(boolean var1) {
      byte ☃ = this.ac.a(16);
      if (☃) {
         this.ac.b(16, (byte)(☃ | 4));
      } else {
         this.ac.b(16, (byte)(☃ & -5));
      }

      this.cm();
   }

   protected void cm() {
   }

   public boolean cn() {
      return (this.ac.a(16) & 1) != 0;
   }

   public void n(boolean var1) {
      byte ☃ = this.ac.a(16);
      if (☃) {
         this.ac.b(16, (byte)(☃ | 1));
      } else {
         this.ac.b(16, (byte)(☃ & -2));
      }
   }

   @Override
   public String b() {
      return this.ac.e(17);
   }

   public void b(String var1) {
      this.ac.b(17, ☃);
   }

   public pr co() {
      try {
         UUID ☃ = UUID.fromString(this.b());
         return ☃ == null ? null : this.o.b(☃);
      } catch (IllegalArgumentException var2) {
         return null;
      }
   }

   public boolean e(pr var1) {
      return ☃ == this.co();
   }

   public se cp() {
      return this.bm;
   }

   public boolean a(pr var1, pr var2) {
      return true;
   }

   @Override
   public auq bO() {
      if (this.cl()) {
         pr ☃ = this.co();
         if (☃ != null) {
            return ☃.bO();
         }
      }

      return super.bO();
   }

   @Override
   public boolean c(pr var1) {
      if (this.cl()) {
         pr ☃ = this.co();
         if (☃ == ☃) {
            return true;
         }

         if (☃ != null) {
            return ☃.c(☃);
         }
      }

      return super.c(☃);
   }

   @Override
   public void a(ow var1) {
      if (!this.o.D && this.o.Q().b("showDeathMessages") && this.l_() && this.co() instanceof lf) {
         ((lf)this.co()).a(this.bs().b());
      }

      super.a(☃);
   }
}
