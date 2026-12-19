import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Random;

public class tv extends tm {
   private final xp bm = new xp(new xi() {
      @Override
      public boolean a(wn var1) {
         return false;
      }
   }, 2, 1);
   private static final Map<zd, float[]> bo = Maps.newEnumMap(zd.class);
   private int bp;
   private qy bq = new qy(this);

   public static float[] a(zd var0) {
      return bo.get(snowman);
   }

   public tv(adm var1) {
      super(snowman);
      this.a(0.9F, 1.3F);
      ((sv)this.s()).a(true);
      this.i.a(0, new ra(this));
      this.i.a(1, new rv(this, 1.25));
      this.i.a(2, new qv(this, 1.0));
      this.i.a(3, new sh(this, 1.1, zy.O, false));
      this.i.a(4, new rc(this, 1.1));
      this.i.a(5, this.bq);
      this.i.a(6, new rz(this, 1.0));
      this.i.a(7, new ri(this, wn.class, 6.0F));
      this.i.a(8, new ry(this));
      this.bm.a(0, new zx(zy.aW, 1, 0));
      this.bm.a(1, new zx(zy.aW, 1, 0));
   }

   @Override
   protected void E() {
      this.bp = this.bq.f();
      super.E();
   }

   @Override
   public void m() {
      if (this.o.D) {
         this.bp = Math.max(0, this.bp - 1);
      }

      super.m();
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(8.0);
      this.a(vy.d).a(0.23F);
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, new Byte((byte)0));
   }

   @Override
   protected void b(boolean var1, int var2) {
      if (!this.cm()) {
         this.a(new zx(zw.a(afi.L), 1, this.cl().a()), 0.0F);
      }

      int snowman = this.V.nextInt(2) + 1 + this.V.nextInt(1 + snowman);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         if (this.at()) {
            this.a(zy.bn, 1);
         } else {
            this.a(zy.bm, 1);
         }
      }
   }

   @Override
   protected zw A() {
      return zw.a(afi.L);
   }

   @Override
   public void a(byte var1) {
      if (snowman == 10) {
         this.bp = 40;
      } else {
         super.a(snowman);
      }
   }

   public float p(float var1) {
      if (this.bp <= 0) {
         return 0.0F;
      } else if (this.bp >= 4 && this.bp <= 36) {
         return 1.0F;
      } else {
         return this.bp < 4 ? (this.bp - snowman) / 4.0F : -(this.bp - 40 - snowman) / 4.0F;
      }
   }

   public float q(float var1) {
      if (this.bp > 4 && this.bp <= 36) {
         float snowman = (this.bp - 4 - snowman) / 32.0F;
         return (float) (Math.PI / 5) + 0.21991149F * ns.a(snowman * 28.7F);
      } else {
         return this.bp > 0 ? (float) (Math.PI / 5) : this.z / (180.0F / (float)Math.PI);
      }
   }

   @Override
   public boolean a(wn var1) {
      zx snowman = snowman.bi.h();
      if (snowman != null && snowman.b() == zy.be && !this.cm() && !this.j_()) {
         if (!this.o.D) {
            this.l(true);
            int snowmanx = 1 + this.V.nextInt(3);

            for (int snowmanxx = 0; snowmanxx < snowmanx; snowmanxx++) {
               uz snowmanxxx = this.a(new zx(zw.a(afi.L), 1, this.cl().a()), 1.0F);
               snowmanxxx.w = snowmanxxx.w + this.V.nextFloat() * 0.05F;
               snowmanxxx.v = snowmanxxx.v + (this.V.nextFloat() - this.V.nextFloat()) * 0.1F;
               snowmanxxx.x = snowmanxxx.x + (this.V.nextFloat() - this.V.nextFloat()) * 0.1F;
            }
         }

         snowman.a(1, snowman);
         this.a("mob.sheep.shear", 1.0F, 1.0F);
      }

      return super.a(snowman);
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("Sheared", this.cm());
      snowman.a("Color", (byte)this.cl().a());
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.l(snowman.n("Sheared"));
      this.b(zd.b(snowman.d("Color")));
   }

   @Override
   protected String z() {
      return "mob.sheep.say";
   }

   @Override
   protected String bo() {
      return "mob.sheep.say";
   }

   @Override
   protected String bp() {
      return "mob.sheep.say";
   }

   @Override
   protected void a(cj var1, afh var2) {
      this.a("mob.sheep.step", 0.15F, 1.0F);
   }

   public zd cl() {
      return zd.b(this.ac.a(16) & 15);
   }

   public void b(zd var1) {
      byte snowman = this.ac.a(16);
      this.ac.b(16, (byte)(snowman & 240 | snowman.a() & 15));
   }

   public boolean cm() {
      return (this.ac.a(16) & 16) != 0;
   }

   public void l(boolean var1) {
      byte snowman = this.ac.a(16);
      if (snowman) {
         this.ac.b(16, (byte)(snowman | 16));
      } else {
         this.ac.b(16, (byte)(snowman & -17));
      }
   }

   public static zd a(Random var0) {
      int snowman = snowman.nextInt(100);
      if (snowman < 5) {
         return zd.p;
      } else if (snowman < 10) {
         return zd.h;
      } else if (snowman < 15) {
         return zd.i;
      } else if (snowman < 18) {
         return zd.m;
      } else {
         return snowman.nextInt(500) == 0 ? zd.g : zd.a;
      }
   }

   public tv b(ph var1) {
      tv snowman = (tv)snowman;
      tv snowmanx = new tv(this.o);
      snowmanx.b(this.a(this, snowman));
      return snowmanx;
   }

   @Override
   public void v() {
      this.l(false);
      if (this.j_()) {
         this.a(60);
      }
   }

   @Override
   public pu a(ok var1, pu var2) {
      snowman = super.a(snowman, snowman);
      this.b(a(this.o.s));
      return snowman;
   }

   private zd a(tm var1, tm var2) {
      int snowman = ((tv)snowman).cl().b();
      int snowmanx = ((tv)snowman).cl().b();
      this.bm.a(0).b(snowman);
      this.bm.a(1).b(snowmanx);
      zx snowmanxx = abt.a().a(this.bm, ((tv)snowman).o);
      int snowmanxxx;
      if (snowmanxx != null && snowmanxx.b() == zy.aW) {
         snowmanxxx = snowmanxx.i();
      } else {
         snowmanxxx = this.o.s.nextBoolean() ? snowman : snowmanx;
      }

      return zd.a(snowmanxxx);
   }

   @Override
   public float aS() {
      return 0.95F * this.K;
   }

   static {
      bo.put(zd.a, new float[]{1.0F, 1.0F, 1.0F});
      bo.put(zd.b, new float[]{0.85F, 0.5F, 0.2F});
      bo.put(zd.c, new float[]{0.7F, 0.3F, 0.85F});
      bo.put(zd.d, new float[]{0.4F, 0.6F, 0.85F});
      bo.put(zd.e, new float[]{0.9F, 0.9F, 0.2F});
      bo.put(zd.f, new float[]{0.5F, 0.8F, 0.1F});
      bo.put(zd.g, new float[]{0.95F, 0.5F, 0.65F});
      bo.put(zd.h, new float[]{0.3F, 0.3F, 0.3F});
      bo.put(zd.i, new float[]{0.6F, 0.6F, 0.6F});
      bo.put(zd.j, new float[]{0.3F, 0.5F, 0.6F});
      bo.put(zd.k, new float[]{0.5F, 0.25F, 0.7F});
      bo.put(zd.l, new float[]{0.2F, 0.3F, 0.7F});
      bo.put(zd.m, new float[]{0.4F, 0.3F, 0.2F});
      bo.put(zd.n, new float[]{0.4F, 0.5F, 0.2F});
      bo.put(zd.o, new float[]{0.6F, 0.2F, 0.2F});
      bo.put(zd.p, new float[]{0.1F, 0.1F, 0.1F});
   }
}
