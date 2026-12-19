import java.io.IOException;

public class fz implements ff<fj> {
   private adg a;
   private fz.a[] b;

   public fz() {
   }

   public fz(int var1, short[] var2, amy var3) {
      this.a = new adg(☃.a, ☃.b);
      this.b = new fz.a[☃];

      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         this.b[☃] = new fz.a(☃[☃], ☃);
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = new adg(☃.readInt(), ☃.readInt());
      this.b = new fz.a[☃.e()];

      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         this.b[☃] = new fz.a(☃.readShort(), afh.d.a(☃.e()));
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeInt(this.a.a);
      ☃.writeInt(this.a.b);
      ☃.b(this.b.length);

      for (fz.a ☃ : this.b) {
         ☃.writeShort(☃.b());
         ☃.b(afh.d.b(☃.c()));
      }
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public fz.a[] a() {
      return this.b;
   }

   public class a {
      private final short b;
      private final alz c;

      public a(short var2, alz var3) {
         this.b = ☃;
         this.c = ☃;
      }

      public a(short var2, amy var3) {
         this.b = ☃;
         this.c = ☃.g(this.a());
      }

      public cj a() {
         return new cj(fz.this.a.a(this.b >> 12 & 15, this.b & 255, this.b >> 8 & 15));
      }

      public short b() {
         return this.b;
      }

      public alz c() {
         return this.c;
      }
   }
}
