public class ahq extends afc {
   public static final amk a = amk.a("has_record");

   protected ahq() {
      super(arm.d, arn.l);
      this.j(this.M.b().a(a, false));
      this.a(yz.c);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.b(a)) {
         this.e(☃, ☃, ☃);
         ☃ = ☃.a(a, false);
         ☃.a(☃, ☃, 2);
         return true;
      } else {
         return false;
      }
   }

   public void a(adm var1, cj var2, alz var3, zx var4) {
      if (!☃.D) {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof ahq.a) {
            ((ahq.a)☃).a(new zx(☃.b(), 1, ☃.i()));
            ☃.a(☃, ☃.a(a, true), 2);
         }
      }
   }

   private void e(adm var1, cj var2, alz var3) {
      if (!☃.D) {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof ahq.a) {
            ahq.a ☃x = (ahq.a)☃;
            zx ☃xx = ☃x.a();
            if (☃xx != null) {
               ☃.b(1005, ☃, 0);
               ☃.a(☃, null);
               ☃x.a(null);
               float ☃xxx = 0.7F;
               double ☃xxxx = ☃.s.nextFloat() * ☃xxx + (1.0F - ☃xxx) * 0.5;
               double ☃xxxxx = ☃.s.nextFloat() * ☃xxx + (1.0F - ☃xxx) * 0.2 + 0.6;
               double ☃xxxxxx = ☃.s.nextFloat() * ☃xxx + (1.0F - ☃xxx) * 0.5;
               zx ☃xxxxxxx = ☃xx.k();
               uz ☃xxxxxxxx = new uz(☃, ☃.n() + ☃xxxx, ☃.o() + ☃xxxxx, ☃.p() + ☃xxxxxx, ☃xxxxxxx);
               ☃xxxxxxxx.p();
               ☃.d(☃xxxxxxxx);
            }
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      this.e(☃, ☃, ☃);
      super.b(☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (!☃.D) {
         super.a(☃, ☃, ☃, ☃, 0);
      }
   }

   @Override
   public akw a(adm var1, int var2) {
      return new ahq.a();
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      akw ☃ = ☃.s(☃);
      if (☃ instanceof ahq.a) {
         zx ☃x = ((ahq.a)☃).a();
         if (☃x != null) {
            return zw.b(☃x.b()) + 1 - zw.b(zy.cq);
         }
      }

      return 0;
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ☃ > 0);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a) ? 1 : 0;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   public static class a extends akw {
      private zx a;

      @Override
      public void a(dn var1) {
         super.a(☃);
         if (☃.b("RecordItem", 10)) {
            this.a(zx.a(☃.m("RecordItem")));
         } else if (☃.f("Record") > 0) {
            this.a(new zx(zw.b(☃.f("Record")), 1, 0));
         }
      }

      @Override
      public void b(dn var1) {
         super.b(☃);
         if (this.a() != null) {
            ☃.a("RecordItem", this.a().b(new dn()));
         }
      }

      public zx a() {
         return this.a;
      }

      public void a(zx var1) {
         this.a = ☃;
         this.p_();
      }
   }
}
