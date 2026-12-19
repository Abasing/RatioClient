package mc;
public class fz implements ff<fj> {
   public adg a;
   private fz.a[] b;

   public fz() {
   }

   public fz(int var1, short[] var2, amy var3) {
      this.a = new adg(var3.a, var3.b);
      this.b = new fz.a[var1];

      for (int var4 = 0; var4 < this.b.length; var4++) {
         this.b[var4] = new fz.a(var2[var4], var3);
      }
   }

   public void a(em var1) {
      this.a = new adg(var1.readInt(), var1.readInt());
      this.b = new fz.a[var1.e()];

      for (int var2 = 0; var2 < this.b.length; var2++) {
         this.b[var2] = new fz.a(var1.readShort(), (alz)afh.d.a(var1.e()));
      }
   }

   public void b(em var1) {
      var1.writeInt(this.a.a);
      var1.writeInt(this.a.b);
      var1.b(this.b.length);

      for (fz.a var5 : this.b) {
         var1.writeShort(var5.b());
         var1.b(afh.d.b(var5.c()));
      }
   }

   public void a(fj var1) {
      var1.a(this);
   }

   public fz.a[] a() {
      return this.b;
   }

   public class a {
      private final short b;
      private final alz c;

      public a(short var2, alz var3) {
         this.b = var2;
         this.c = var3;
      }

      public a(short var2, amy var3) {
         this.b = var2;
         this.c = var3.g(this.a());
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
