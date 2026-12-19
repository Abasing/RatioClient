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
         super.a(☃);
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
         ☃.writeInt(akz.this.c.n());
         ☃.writeInt(akz.this.c.o());
         ☃.writeInt(akz.this.c.p());
      }

      @Override
      public pk f() {
         return null;
      }
   };

   @Override
   public void b(dn var1) {
      super.b(☃);
      this.a.a(☃);
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.a.b(☃);
   }

   @Override
   public ff y_() {
      dn ☃ = new dn();
      this.b(☃);
      return new ft(this.c, 2, ☃);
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
