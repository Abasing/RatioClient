import com.google.common.base.Objects;

public class aqe {
   public int a;
   public int b;
   public int c;
   public int d;
   public int e;
   public int f;

   public aqe() {
   }

   public aqe(int[] var1) {
      if (snowman.length == 6) {
         this.a = snowman[0];
         this.b = snowman[1];
         this.c = snowman[2];
         this.d = snowman[3];
         this.e = snowman[4];
         this.f = snowman[5];
      }
   }

   public static aqe a() {
      return new aqe(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
   }

   public static aqe a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, cq var9) {
      switch (snowman) {
         case c:
            return new aqe(snowman + snowman, snowman + snowman, snowman - snowman + 1 + snowman, snowman + snowman - 1 + snowman, snowman + snowman - 1 + snowman, snowman + snowman);
         case d:
            return new aqe(snowman + snowman, snowman + snowman, snowman + snowman, snowman + snowman - 1 + snowman, snowman + snowman - 1 + snowman, snowman + snowman - 1 + snowman);
         case e:
            return new aqe(snowman - snowman + 1 + snowman, snowman + snowman, snowman + snowman, snowman + snowman, snowman + snowman - 1 + snowman, snowman + snowman - 1 + snowman);
         case f:
            return new aqe(snowman + snowman, snowman + snowman, snowman + snowman, snowman + snowman - 1 + snowman, snowman + snowman - 1 + snowman, snowman + snowman - 1 + snowman);
         default:
            return new aqe(snowman + snowman, snowman + snowman, snowman + snowman, snowman + snowman - 1 + snowman, snowman + snowman - 1 + snowman, snowman + snowman - 1 + snowman);
      }
   }

   public static aqe a(int var0, int var1, int var2, int var3, int var4, int var5) {
      return new aqe(Math.min(snowman, snowman), Math.min(snowman, snowman), Math.min(snowman, snowman), Math.max(snowman, snowman), Math.max(snowman, snowman), Math.max(snowman, snowman));
   }

   public aqe(aqe var1) {
      this.a = snowman.a;
      this.b = snowman.b;
      this.c = snowman.c;
      this.d = snowman.d;
      this.e = snowman.e;
      this.f = snowman.f;
   }

   public aqe(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
      this.f = snowman;
   }

   public aqe(df var1, df var2) {
      this.a = Math.min(snowman.n(), snowman.n());
      this.b = Math.min(snowman.o(), snowman.o());
      this.c = Math.min(snowman.p(), snowman.p());
      this.d = Math.max(snowman.n(), snowman.n());
      this.e = Math.max(snowman.o(), snowman.o());
      this.f = Math.max(snowman.p(), snowman.p());
   }

   public aqe(int var1, int var2, int var3, int var4) {
      this.a = snowman;
      this.c = snowman;
      this.d = snowman;
      this.f = snowman;
      this.b = 1;
      this.e = 512;
   }

   public boolean a(aqe var1) {
      return this.d >= snowman.a && this.a <= snowman.d && this.f >= snowman.c && this.c <= snowman.f && this.e >= snowman.b && this.b <= snowman.e;
   }

   public boolean a(int var1, int var2, int var3, int var4) {
      return this.d >= snowman && this.a <= snowman && this.f >= snowman && this.c <= snowman;
   }

   public void b(aqe var1) {
      this.a = Math.min(this.a, snowman.a);
      this.b = Math.min(this.b, snowman.b);
      this.c = Math.min(this.c, snowman.c);
      this.d = Math.max(this.d, snowman.d);
      this.e = Math.max(this.e, snowman.e);
      this.f = Math.max(this.f, snowman.f);
   }

   public void a(int var1, int var2, int var3) {
      this.a += snowman;
      this.b += snowman;
      this.c += snowman;
      this.d += snowman;
      this.e += snowman;
      this.f += snowman;
   }

   public boolean b(df var1) {
      return snowman.n() >= this.a && snowman.n() <= this.d && snowman.p() >= this.c && snowman.p() <= this.f && snowman.o() >= this.b && snowman.o() <= this.e;
   }

   public df b() {
      return new df(this.d - this.a, this.e - this.b, this.f - this.c);
   }

   public int c() {
      return this.d - this.a + 1;
   }

   public int d() {
      return this.e - this.b + 1;
   }

   public int e() {
      return this.f - this.c + 1;
   }

   public df f() {
      return new cj(this.a + (this.d - this.a + 1) / 2, this.b + (this.e - this.b + 1) / 2, this.c + (this.f - this.c + 1) / 2);
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this)
         .add("x0", this.a)
         .add("y0", this.b)
         .add("z0", this.c)
         .add("x1", this.d)
         .add("y1", this.e)
         .add("z1", this.f)
         .toString();
   }

   public ds g() {
      return new ds(new int[]{this.a, this.b, this.c, this.d, this.e, this.f});
   }
}
