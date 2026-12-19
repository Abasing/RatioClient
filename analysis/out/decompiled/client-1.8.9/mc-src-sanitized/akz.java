import io.netty.buffer.ByteBuf;

public class akz extends akw {
   private final adc a = new adc() {
      @Override
      public cj c() {
         return akz.this.c;
      }

      @Override
      public aui d() {
         return new aui(akz.this.c.n() + 0.5, akz.this.c.o() + 0.5, akz.this.c.p() + 0.5);
      }

      @Override
      public adm e() {
         return akz.this.z();
      }

      @Override
      public void a(String var1) {
         super.a(snowman);
         akz.this.p_();
      }

      @Override
      public void h() {
         akz.this.z().h(akz.this.c);
      }

      @Override
      public int i() {
         return 0;
      }

      @Override
      public void a(ByteBuf var1) {
         snowman.writeInt(akz.this.c.n());
         snowman.writeInt(akz.this.c.o());
         snowman.writeInt(akz.this.c.p());
      }

      @Override
      public pk f() {
         return null;
      }
   };

   @Override
   public void b(dn var1) {
      super.b(snowman);
      this.a.a(snowman);
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.a.b(snowman);
   }

   @Override
   public ff y_() {
      dn snowman = new dn();
      this.b(snowman);
      return new ft(this.c, 2, snowman);
   }

   @Override
   public boolean F() {
      return true;
   }

   public adc b() {
      return this.a;
   }

   public n c() {
      return this.a.n();
   }
}
