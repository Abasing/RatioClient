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
      this.r = snowman;
      this.i = snowman;
      this.g = snowman;
      this.h = snowman;
      this.a = snowman;
      this.f = snowman;
      this.k = Lists.newArrayList();
      this.l = false;
      this.m = false;
      this.n = snowman;
      this.o = -1;
      this.p = -1;
      this.q = -1;
      this.s = 0;
   }

   public void a(String var1) {
      this.k.add(bnq.a(snowman));
   }

   public avy a() {
      this.l = true;
      return this;
   }

   public void a(ave var1, int var2, int var3) {
      if (this.j) {
         bfl.l();
         bfl.a(770, 771, 1, 0);
         this.b(snowman, snowman, snowman);
         int snowman = this.h + this.f / 2 + this.s / 2;
         int snowmanx = snowman - this.k.size() * 10 / 2;

         for (int snowmanxx = 0; snowmanxx < this.k.size(); snowmanxx++) {
            if (this.l) {
               this.a(this.r, this.k.get(snowmanxx), this.g + this.a / 2, snowmanx + snowmanxx * 10, this.n);
            } else {
               this.c(this.r, this.k.get(snowmanxx), this.g, snowmanx + snowmanxx * 10, this.n);
            }
         }
      }
   }

   protected void b(ave var1, int var2, int var3) {
      if (this.m) {
         int snowman = this.a + this.s * 2;
         int snowmanx = this.f + this.s * 2;
         int snowmanxx = this.g - this.s;
         int snowmanxxx = this.h - this.s;
         a(snowmanxx, snowmanxxx, snowmanxx + snowman, snowmanxxx + snowmanx, this.o);
         this.a(snowmanxx, snowmanxx + snowman, snowmanxxx, this.p);
         this.a(snowmanxx, snowmanxx + snowman, snowmanxxx + snowmanx, this.q);
         this.b(snowmanxx, snowmanxxx, snowmanxxx + snowmanx, this.p);
         this.b(snowmanxx + snowman, snowmanxxx, snowmanxxx + snowmanx, this.q);
      }
   }
}
