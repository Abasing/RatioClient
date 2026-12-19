import com.google.common.collect.Lists;
import java.util.List;

public abstract class add {
   private int a = 20;
   private String b = "Pig";
   private final List<add.a> c = Lists.newArrayList();
   private add.a d;
   private double e;
   private double f;
   private int g = 200;
   private int h = 800;
   private int i = 4;
   private pk j;
   private int k = 6;
   private int l = 16;
   private int m = 4;

   private String f() {
      if (this.i() == null) {
         if (this.b != null && this.b.equals("Minecart")) {
            this.b = "MinecartRideable";
         }

         return this.b;
      } else {
         return this.i().d;
      }
   }

   public void a(String var1) {
      this.b = snowman;
   }

   private boolean g() {
      cj snowman = this.b();
      return this.a().b(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, this.l);
   }

   public void c() {
      if (this.g()) {
         cj snowman = this.b();
         if (this.a().D) {
            double snowmanx = snowman.n() + this.a().s.nextFloat();
            double snowmanxx = snowman.o() + this.a().s.nextFloat();
            double snowmanxxx = snowman.p() + this.a().s.nextFloat();
            this.a().a(cy.l, snowmanx, snowmanxx, snowmanxxx, 0.0, 0.0, 0.0);
            this.a().a(cy.A, snowmanx, snowmanxx, snowmanxxx, 0.0, 0.0, 0.0);
            if (this.a > 0) {
               this.a--;
            }

            this.f = this.e;
            this.e = (this.e + 1000.0F / (this.a + 200.0F)) % 360.0;
         } else {
            if (this.a == -1) {
               this.h();
            }

            if (this.a > 0) {
               this.a--;
               return;
            }

            boolean snowmanx = false;

            for (int snowmanxx = 0; snowmanxx < this.i; snowmanxx++) {
               pk snowmanxxx = pm.a(this.f(), this.a());
               if (snowmanxxx == null) {
                  return;
               }

               int snowmanxxxx = this.a().a(snowmanxxx.getClass(), new aug(snowman.n(), snowman.o(), snowman.p(), snowman.n() + 1, snowman.o() + 1, snowman.p() + 1).b(this.m, this.m, this.m)).size();
               if (snowmanxxxx >= this.k) {
                  this.h();
                  return;
               }

               double snowmanxxxxx = snowman.n() + (this.a().s.nextDouble() - this.a().s.nextDouble()) * this.m + 0.5;
               double snowmanxxxxxx = snowman.o() + this.a().s.nextInt(3) - 1;
               double snowmanxxxxxxx = snowman.p() + (this.a().s.nextDouble() - this.a().s.nextDouble()) * this.m + 0.5;
               ps snowmanxxxxxxxx = snowmanxxx instanceof ps ? (ps)snowmanxxx : null;
               snowmanxxx.b(snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx, this.a().s.nextFloat() * 360.0F, 0.0F);
               if (snowmanxxxxxxxx == null || snowmanxxxxxxxx.bR() && snowmanxxxxxxxx.bS()) {
                  this.a(snowmanxxx, true);
                  this.a().b(2004, snowman, 0);
                  if (snowmanxxxxxxxx != null) {
                     snowmanxxxxxxxx.y();
                  }

                  snowmanx = true;
               }
            }

            if (snowmanx) {
               this.h();
            }
         }
      }
   }

   private pk a(pk var1, boolean var2) {
      if (this.i() != null) {
         dn snowman = new dn();
         snowman.d(snowman);

         for (String snowmanx : this.i().c.c()) {
            eb snowmanxx = this.i().c.a(snowmanx);
            snowman.a(snowmanx, snowmanxx.b());
         }

         snowman.f(snowman);
         if (snowman.o != null && snowman) {
            snowman.o.d(snowman);
         }

         pk snowmanx = snowman;

         while (snowman.b("Riding", 10)) {
            dn snowmanxx = snowman.m("Riding");
            pk snowmanxxx = pm.a(snowmanxx.j("id"), snowman.o);
            if (snowmanxxx != null) {
               dn snowmanxxxx = new dn();
               snowmanxxx.d(snowmanxxxx);

               for (String snowmanxxxxx : snowmanxx.c()) {
                  eb snowmanxxxxxx = snowmanxx.a(snowmanxxxxx);
                  snowmanxxxx.a(snowmanxxxxx, snowmanxxxxxx.b());
               }

               snowmanxxx.f(snowmanxxxx);
               snowmanxxx.b(snowmanx.s, snowmanx.t, snowmanx.u, snowmanx.y, snowmanx.z);
               if (snowman.o != null && snowman) {
                  snowman.o.d(snowmanxxx);
               }

               snowmanx.a(snowmanxxx);
            }

            snowmanx = snowmanxxx;
            snowman = snowmanxx;
         }
      } else if (snowman instanceof pr && snowman.o != null && snowman) {
         if (snowman instanceof ps) {
            ((ps)snowman).a(snowman.o.E(new cj(snowman)), null);
         }

         snowman.o.d(snowman);
      }

      return snowman;
   }

   private void h() {
      if (this.h <= this.g) {
         this.a = this.g;
      } else {
         this.a = this.g + this.a().s.nextInt(this.h - this.g);
      }

      if (this.c.size() > 0) {
         this.a(oa.a(this.a().s, this.c));
      }

      this.a(1);
   }

   public void a(dn var1) {
      this.b = snowman.j("EntityId");
      this.a = snowman.e("Delay");
      this.c.clear();
      if (snowman.b("SpawnPotentials", 9)) {
         du snowman = snowman.c("SpawnPotentials", 10);

         for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
            this.c.add(new add.a(snowman.b(snowmanx)));
         }
      }

      if (snowman.b("SpawnData", 10)) {
         this.a(new add.a(snowman.m("SpawnData"), this.b));
      } else {
         this.a(null);
      }

      if (snowman.b("MinSpawnDelay", 99)) {
         this.g = snowman.e("MinSpawnDelay");
         this.h = snowman.e("MaxSpawnDelay");
         this.i = snowman.e("SpawnCount");
      }

      if (snowman.b("MaxNearbyEntities", 99)) {
         this.k = snowman.e("MaxNearbyEntities");
         this.l = snowman.e("RequiredPlayerRange");
      }

      if (snowman.b("SpawnRange", 99)) {
         this.m = snowman.e("SpawnRange");
      }

      if (this.a() != null) {
         this.j = null;
      }
   }

   public void b(dn var1) {
      String snowman = this.f();
      if (!nx.b(snowman)) {
         snowman.a("EntityId", snowman);
         snowman.a("Delay", (short)this.a);
         snowman.a("MinSpawnDelay", (short)this.g);
         snowman.a("MaxSpawnDelay", (short)this.h);
         snowman.a("SpawnCount", (short)this.i);
         snowman.a("MaxNearbyEntities", (short)this.k);
         snowman.a("RequiredPlayerRange", (short)this.l);
         snowman.a("SpawnRange", (short)this.m);
         if (this.i() != null) {
            snowman.a("SpawnData", this.i().c.b());
         }

         if (this.i() != null || this.c.size() > 0) {
            du snowmanx = new du();
            if (this.c.size() > 0) {
               for (add.a snowmanxx : this.c) {
                  snowmanx.a(snowmanxx.a());
               }
            } else {
               snowmanx.a(this.i().a());
            }

            snowman.a("SpawnPotentials", snowmanx);
         }
      }
   }

   public pk a(adm var1) {
      if (this.j == null) {
         pk snowman = pm.a(this.f(), snowman);
         if (snowman != null) {
            snowman = this.a(snowman, false);
            this.j = snowman;
         }
      }

      return this.j;
   }

   public boolean b(int var1) {
      if (snowman == 1 && this.a().D) {
         this.a = this.g;
         return true;
      } else {
         return false;
      }
   }

   private add.a i() {
      return this.d;
   }

   public void a(add.a var1) {
      this.d = snowman;
   }

   public abstract void a(int var1);

   public abstract adm a();

   public abstract cj b();

   public double d() {
      return this.e;
   }

   public double e() {
      return this.f;
   }

   public class a extends oa.a {
      private final dn c;
      private final String d;

      public a(dn var2) {
         this(snowman.m("Properties"), snowman.j("Type"), snowman.f("Weight"));
      }

      public a(dn var2, String var3) {
         this(snowman, snowman, 1);
      }

      private a(dn var2, String var3, int var4) {
         super(snowman);
         if (snowman.equals("Minecart")) {
            if (snowman != null) {
               snowman = va.a.a(snowman.f("Type")).b();
            } else {
               snowman = "MinecartRideable";
            }
         }

         this.c = snowman;
         this.d = snowman;
      }

      public dn a() {
         dn snowman = new dn();
         snowman.a("Properties", this.c);
         snowman.a("Type", this.d);
         snowman.a("Weight", this.a);
         return snowman;
      }
   }
}
