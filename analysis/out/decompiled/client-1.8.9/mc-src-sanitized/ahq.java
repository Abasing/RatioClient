public class ahq extends afc {
   public static final amk a = amk.a("has_record");

   protected ahq() {
      super(arm.d, arn.l);
      this.j(this.M.b().a(a, false));
      this.a(yz.c);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.b(a)) {
         this.e(snowman, snowman, snowman);
         snowman = snowman.a(a, false);
         snowman.a(snowman, snowman, 2);
         return true;
      } else {
         return false;
      }
   }

   public void a(adm var1, cj var2, alz var3, zx var4) {
      if (!snowman.D) {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof ahq.a) {
            ((ahq.a)snowman).a(new zx(snowman.b(), 1, snowman.i()));
            snowman.a(snowman, snowman.a(a, true), 2);
         }
      }
   }

   private void e(adm var1, cj var2, alz var3) {
      if (!snowman.D) {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof ahq.a) {
            ahq.a snowmanx = (ahq.a)snowman;
            zx snowmanxx = snowmanx.a();
            if (snowmanxx != null) {
               snowman.b(1005, snowman, 0);
               snowman.a(snowman, null);
               snowmanx.a(null);
               float snowmanxxx = 0.7F;
               double snowmanxxxx = snowman.s.nextFloat() * snowmanxxx + (1.0F - snowmanxxx) * 0.5;
               double snowmanxxxxx = snowman.s.nextFloat() * snowmanxxx + (1.0F - snowmanxxx) * 0.2 + 0.6;
               double snowmanxxxxxx = snowman.s.nextFloat() * snowmanxxx + (1.0F - snowmanxxx) * 0.5;
               zx snowmanxxxxxxx = snowmanxx.k();
               uz snowmanxxxxxxxx = new uz(snowman, snowman.n() + snowmanxxxx, snowman.o() + snowmanxxxxx, snowman.p() + snowmanxxxxxx, snowmanxxxxxxx);
               snowmanxxxxxxxx.p();
               snowman.d(snowmanxxxxxxxx);
            }
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      this.e(snowman, snowman, snowman);
      super.b(snowman, snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (!snowman.D) {
         super.a(snowman, snowman, snowman, snowman, 0);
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
      akw snowman = snowman.s(snowman);
      if (snowman instanceof ahq.a) {
         zx snowmanx = ((ahq.a)snowman).a();
         if (snowmanx != null) {
            return zw.b(snowmanx.b()) + 1 - zw.b(zy.cq);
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
      return this.Q().a(a, snowman > 0);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a) ? 1 : 0;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   public static class a extends akw {
      private zx a;

      @Override
      public void a(dn var1) {
         super.a(snowman);
         if (snowman.b("RecordItem", 10)) {
            this.a(zx.a(snowman.m("RecordItem")));
         } else if (snowman.f("Record") > 0) {
            this.a(new zx(zw.b(snowman.f("Record")), 1, 0));
         }
      }

      @Override
      public void b(dn var1) {
         super.b(snowman);
         if (this.a() != null) {
            snowman.a("RecordItem", this.a().b(new dn()));
         }
      }

      public zx a() {
         return this.a;
      }

      public void a(zx var1) {
         this.a = snowman;
         this.p_();
      }
   }
}
