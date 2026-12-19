public class acz {
   private zx a;
   private zx b;
   private zx c;
   private int d;
   private int e;
   private boolean f;

   public acz(dn var1) {
      this.a(snowman);
   }

   public acz(zx var1, zx var2, zx var3) {
      this(snowman, snowman, snowman, 0, 7);
   }

   public acz(zx var1, zx var2, zx var3, int var4, int var5) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
      this.f = true;
   }

   public acz(zx var1, zx var2) {
      this(snowman, null, snowman);
   }

   public acz(zx var1, zw var2) {
      this(snowman, new zx(snowman));
   }

   public zx a() {
      return this.a;
   }

   public zx b() {
      return this.b;
   }

   public boolean c() {
      return this.b != null;
   }

   public zx d() {
      return this.c;
   }

   public int e() {
      return this.d;
   }

   public int f() {
      return this.e;
   }

   public void g() {
      this.d++;
   }

   public void a(int var1) {
      this.e += snowman;
   }

   public boolean h() {
      return this.d >= this.e;
   }

   public void i() {
      this.d = this.e;
   }

   public boolean j() {
      return this.f;
   }

   public void a(dn var1) {
      dn snowman = snowman.m("buy");
      this.a = zx.a(snowman);
      dn snowmanx = snowman.m("sell");
      this.c = zx.a(snowmanx);
      if (snowman.b("buyB", 10)) {
         this.b = zx.a(snowman.m("buyB"));
      }

      if (snowman.b("uses", 99)) {
         this.d = snowman.f("uses");
      }

      if (snowman.b("maxUses", 99)) {
         this.e = snowman.f("maxUses");
      } else {
         this.e = 7;
      }

      if (snowman.b("rewardExp", 1)) {
         this.f = snowman.n("rewardExp");
      } else {
         this.f = true;
      }
   }

   public dn k() {
      dn snowman = new dn();
      snowman.a("buy", this.a.b(new dn()));
      snowman.a("sell", this.c.b(new dn()));
      if (this.b != null) {
         snowman.a("buyB", this.b.b(new dn()));
      }

      snowman.a("uses", this.d);
      snowman.a("maxUses", this.e);
      snowman.a("rewardExp", this.f);
      return snowman;
   }
}
