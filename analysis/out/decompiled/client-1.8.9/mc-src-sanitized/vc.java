import io.netty.buffer.ByteBuf;

public class vc extends va {
   private final adc a = new adc() {
      @Override
      public void h() {
         vc.this.H().b(23, this.l());
         vc.this.H().b(24, eu.a.a(this.k()));
      }

      @Override
      public int i() {
         return 1;
      }

      @Override
      public void a(ByteBuf var1) {
         snowman.writeInt(vc.this.F());
      }

      @Override
      public cj c() {
         return new cj(vc.this.s, vc.this.t + 0.5, vc.this.u);
      }

      @Override
      public aui d() {
         return new aui(vc.this.s, vc.this.t, vc.this.u);
      }

      @Override
      public adm e() {
         return vc.this.o;
      }

      @Override
      public pk f() {
         return vc.this;
      }
   };
   private int b = 0;

   public vc(adm var1) {
      super(snowman);
   }

   public vc(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   protected void h() {
      super.h();
      this.H().a(23, "");
      this.H().a(24, "");
   }

   @Override
   protected void a(dn var1) {
      super.a(snowman);
      this.a.b(snowman);
      this.H().b(23, this.j().l());
      this.H().b(24, eu.a.a(this.j().k()));
   }

   @Override
   protected void b(dn var1) {
      super.b(snowman);
      this.a.a(snowman);
   }

   @Override
   public va.a s() {
      return va.a.g;
   }

   @Override
   public alz u() {
      return afi.bX.Q();
   }

   public adc j() {
      return this.a;
   }

   @Override
   public void a(int var1, int var2, int var3, boolean var4) {
      if (snowman && this.W - this.b >= 4) {
         this.j().a(this.o);
         this.b = this.W;
      }
   }

   @Override
   public boolean e(wn var1) {
      this.a.a(snowman);
      return false;
   }

   @Override
   public void i(int var1) {
      super.i(snowman);
      if (snowman == 24) {
         try {
            this.a.b(eu.a.a(this.H().e(24)));
         } catch (Throwable var3) {
         }
      } else if (snowman == 23) {
         this.a.a(this.H().e(23));
      }
   }
}
