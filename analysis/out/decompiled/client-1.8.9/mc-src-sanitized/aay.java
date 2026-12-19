import com.google.common.collect.Multimap;

public class aay extends zw {
   private float a;
   private final zw.a b;

   public aay(zw.a var1) {
      this.b = snowman;
      this.h = 1;
      this.d(snowman.a());
      this.a(yz.j);
      this.a = 4.0F + snowman.c();
   }

   public float g() {
      return this.b.c();
   }

   @Override
   public float a(zx var1, afh var2) {
      if (snowman == afi.G) {
         return 15.0F;
      } else {
         arm snowman = snowman.t();
         return snowman != arm.k && snowman != arm.l && snowman != arm.v && snowman != arm.j && snowman != arm.C ? 1.0F : 1.5F;
      }
   }

   @Override
   public boolean a(zx var1, pr var2, pr var3) {
      snowman.a(1, snowman);
      return true;
   }

   @Override
   public boolean a(zx var1, adm var2, afh var3, cj var4, pr var5) {
      if (snowman.g(snowman, snowman) != 0.0) {
         snowman.a(2, snowman);
      }

      return true;
   }

   @Override
   public boolean w_() {
      return true;
   }

   @Override
   public aba e(zx var1) {
      return aba.d;
   }

   @Override
   public int d(zx var1) {
      return 72000;
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      snowman.a(snowman, this.d(snowman));
      return snowman;
   }

   @Override
   public boolean b(afh var1) {
      return snowman == afi.G;
   }

   @Override
   public int b() {
      return this.b.e();
   }

   public String h() {
      return this.b.toString();
   }

   @Override
   public boolean a(zx var1, zx var2) {
      return this.b.f() == snowman.b() ? true : super.a(snowman, snowman);
   }

   @Override
   public Multimap<String, qd> i() {
      Multimap<String, qd> snowman = super.i();
      snowman.put(vy.e.a(), new qd(f, "Weapon modifier", this.a, 0));
      return snowman;
   }
}
