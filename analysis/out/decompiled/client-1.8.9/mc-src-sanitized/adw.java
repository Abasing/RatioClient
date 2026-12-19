public class adw implements Comparable<adw> {
   private static long d;
   private final afh e;
   public final cj a;
   public long b;
   public int c;
   private long f;

   public adw(cj var1, afh var2) {
      this.f = d++;
      this.a = snowman;
      this.e = snowman;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(snowman instanceof adw)) {
         return false;
      } else {
         adw snowman = (adw)snowman;
         return this.a.equals(snowman.a) && afh.a(this.e, snowman.e);
      }
   }

   @Override
   public int hashCode() {
      return this.a.hashCode();
   }

   public adw a(long var1) {
      this.b = snowman;
      return this;
   }

   public void a(int var1) {
      this.c = snowman;
   }

   public int a(adw var1) {
      if (this.b < snowman.b) {
         return -1;
      } else if (this.b > snowman.b) {
         return 1;
      } else if (this.c != snowman.c) {
         return this.c - snowman.c;
      } else if (this.f < snowman.f) {
         return -1;
      } else {
         return this.f > snowman.f ? 1 : 0;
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
