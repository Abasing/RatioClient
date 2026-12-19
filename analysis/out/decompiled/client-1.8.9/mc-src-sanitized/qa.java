import java.util.UUID;

public abstract class qa extends tm implements px {
   protected se bm = new se(this);

   public qa(adm var1) {
      super(snowman);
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
      super.b(snowman);
      if (this.b() == null) {
         snowman.a("OwnerUUID", "");
      } else {
         snowman.a("OwnerUUID", this.b());
      }

      snowman.a("Sitting", this.cn());
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      String snowman = "";
      if (snowman.b("OwnerUUID", 8)) {
         snowman = snowman.j("OwnerUUID");
      } else {
         String snowmanx = snowman.j("Owner");
         snowman = lw.a(snowmanx);
      }

      if (snowman.length() > 0) {
         this.b(snowman);
         this.m(true);
      }

      this.bm.a(snowman.n("Sitting"));
      this.n(snowman.n("Sitting"));
   }

   protected void l(boolean var1) {
      cy snowman = cy.I;
      if (!snowman) {
         snowman = cy.l;
      }

      for (int snowmanx = 0; snowmanx < 7; snowmanx++) {
         double snowmanxx = this.V.nextGaussian() * 0.02;
         double snowmanxxx = this.V.nextGaussian() * 0.02;
         double snowmanxxxx = this.V.nextGaussian() * 0.02;
         this.o
            .a(
               snowman,
               this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
               this.t + 0.5 + this.V.nextFloat() * this.K,
               this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
               snowmanxx,
               snowmanxxx,
               snowmanxxxx
            );
      }
   }

   @Override
   public void a(byte var1) {
      if (snowman == 7) {
         this.l(true);
      } else if (snowman == 6) {
         this.l(false);
      } else {
         super.a(snowman);
      }
   }

   public boolean cl() {
      return (this.ac.a(16) & 4) != 0;
   }

   public void m(boolean var1) {
      byte snowman = this.ac.a(16);
      if (snowman) {
         this.ac.b(16, (byte)(snowman | 4));
      } else {
         this.ac.b(16, (byte)(snowman & -5));
      }

      this.cm();
   }

   protected void cm() {
   }

   public boolean cn() {
      return (this.ac.a(16) & 1) != 0;
   }

   public void n(boolean var1) {
      byte snowman = this.ac.a(16);
      if (snowman) {
         this.ac.b(16, (byte)(snowman | 1));
      } else {
         this.ac.b(16, (byte)(snowman & -2));
      }
   }

   @Override
   public String b() {
      return this.ac.e(17);
   }

   public void b(String var1) {
      this.ac.b(17, snowman);
   }

   public pr co() {
      try {
         UUID snowman = UUID.fromString(this.b());
         return snowman == null ? null : this.o.b(snowman);
      } catch (IllegalArgumentException var2) {
         return null;
      }
   }

   public boolean e(pr var1) {
      return snowman == this.co();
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
         pr snowman = this.co();
         if (snowman != null) {
            return snowman.bO();
         }
      }

      return super.bO();
   }

   @Override
   public boolean c(pr var1) {
      if (this.cl()) {
         pr snowman = this.co();
         if (snowman == snowman) {
            return true;
         }

         if (snowman != null) {
            return snowman.c(snowman);
         }
      }

      return super.c(snowman);
   }

   @Override
   public void a(ow var1) {
      if (!this.o.D && this.o.Q().b("showDeathMessages") && this.l_() && this.co() instanceof lf) {
         ((lf)this.co()).a(this.bs().b());
      }

      super.a(snowman);
   }
}
