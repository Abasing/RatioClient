import com.google.common.collect.Lists;
import java.util.List;

public class avy extends avp {
   protected int a = 200;
   protected int f = 20;
   public int g;
   public int h;
   private List<String> k;
   public int i;
   private boolean l;
   public boolean j = true;
   private boolean m;
   private int n;
   private int o;
   private int p;
   private int q;
   private avn r;
   private int s;

   public avy(avn var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.r = ☃;
      this.i = ☃;
      this.g = ☃;
      this.h = ☃;
      this.a = ☃;
      this.f = ☃;
      this.k = Lists.newArrayList();
      this.l = false;
      this.m = false;
      this.n = ☃;
      this.o = -1;
      this.p = -1;
      this.q = -1;
      this.s = 0;
   }

   public void a(String var1) {
      this.k.add(bnq.a(☃));
   }

   public avy a() {
      this.l = true;
      return this;
   }

   public void a(ave var1, int var2, int var3) {
      if (this.j) {
         bfl.l();
         bfl.a(770, 771, 1, 0);
         this.b(☃, ☃, ☃);
         int ☃ = this.h + this.f / 2 + this.s / 2;
         int ☃x = ☃ - this.k.size() * 10 / 2;

         for (int ☃xx = 0; ☃xx < this.k.size(); ☃xx++) {
            if (this.l) {
               this.a(this.r, this.k.get(☃xx), this.g + this.a / 2, ☃x + ☃xx * 10, this.n);
            } else {
               this.c(this.r, this.k.get(☃xx), this.g, ☃x + ☃xx * 10, this.n);
            }
         }
      }
   }

   protected void b(ave var1, int var2, int var3) {
      if (this.m) {
         int ☃ = this.a + this.s * 2;
         int ☃x = this.f + this.s * 2;
         int ☃xx = this.g - this.s;
         int ☃xxx = this.h - this.s;
         a(☃xx, ☃xxx, ☃xx + ☃, ☃xxx + ☃x, this.o);
         this.a(☃xx, ☃xx + ☃, ☃xxx, this.p);
         this.a(☃xx, ☃xx + ☃, ☃xxx + ☃x, this.q);
         this.b(☃xx, ☃xxx, ☃xxx + ☃x, this.p);
         this.b(☃xx + ☃, ☃xxx, ☃xxx + ☃x, this.q);
      }
   }
}
