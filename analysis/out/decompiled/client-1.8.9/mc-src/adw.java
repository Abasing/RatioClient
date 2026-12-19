public class adw implements Comparable<adw> {
   private static long d;
   private final afh e;
   public final cj a;
   public long b;
   public int c;
   private long f;

   public adw(cj var1, afh var2) {
      this.f = d++;
      this.a = ☃;
      this.e = ☃;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(☃ instanceof adw)) {
         return false;
      } else {
         adw ☃ = (adw)☃;
         return this.a.equals(☃.a) && afh.a(this.e, ☃.e);
      }
   }

   @Override
   public int hashCode() {
      return this.a.hashCode();
   }

   public adw a(long var1) {
      this.b = ☃;
      return this;
   }

   public void a(int var1) {
      this.c = ☃;
   }

   public int a(adw var1) {
      if (this.b < ☃.b) {
         return -1;
      } else if (this.b > ☃.b) {
         return 1;
      } else if (this.c != ☃.c) {
         return this.c - ☃.c;
      } else if (this.f < ☃.f) {
         return -1;
      } else {
         return this.f > ☃.f ? 1 : 0;
      }
   }

   @Override
   public String toString() {
      return afh.a(this.e) + ": " + this.a + ", " + this.b + ", " + this.c + ", " + this.f;
   }

   public afh a() {
      return this.e;
   }
}
