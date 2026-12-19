import java.io.IOException;

public class fz implements ff<fj> {
   private adg a;
   private fz.a[] b;

   public fz() {
   }

   public fz(int var1, short[] var2, amy var3) {
      this.a = new adg(snowman.a, snowman.b);
      this.b = new fz.a[snowman];

      for (int snowman = 0; snowman < this.b.length; snowman++) {
         this.b[snowman] = new fz.a(snowman[snowman], snowman);
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = new adg(snowman.readInt(), snowman.readInt());
      this.b = new fz.a[snowman.e()];

      for (int snowman = 0; snowman < this.b.length; snowman++) {
         this.b[snowman] = new fz.a(snowman.readShort(), afh.d.a(snowman.e()));
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeInt(this.a.a);
      snowman.writeInt(this.a.b);
      snowman.b(this.b.length);

      for (fz.a snowman : this.b) {
         snowman.writeShort(snowman.b());
         snowman.b(afh.d.b(snowman.c()));
      }
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public fz.a[] a() {
      return this.b;
   }

   public class a {
      private final short b;
      private final alz c;

      public a(short var2, alz var3) {
         this.b = snowman;
         this.c = snowman;
      }

      public a(short var2, amy var3) {
         this.b = snowman;
         this.c = snowman.g(this.a());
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
