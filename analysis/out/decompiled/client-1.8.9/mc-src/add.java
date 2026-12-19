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
      this.b = ☃;
   }

   private boolean g() {
      cj ☃ = this.b();
      return this.a().b(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, this.l);
   }

   public void c() {
      if (this.g()) {
         cj ☃ = this.b();
         if (this.a().D) {
            double ☃x = ☃.n() + this.a().s.nextFloat();
            double ☃xx = ☃.o() + this.a().s.nextFloat();
            double ☃xxx = ☃.p() + this.a().s.nextFloat();
            this.a().a(cy.l, ☃x, ☃xx, ☃xxx, 0.0, 0.0, 0.0);
            this.a().a(cy.A, ☃x, ☃xx, ☃xxx, 0.0, 0.0, 0.0);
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

            boolean ☃x = false;

            for (int ☃xx = 0; ☃xx < this.i; ☃xx++) {
               pk ☃xxx = pm.a(this.f(), this.a());
               if (☃xxx == null) {
                  return;
               }

               int ☃xxxx = this.a().a(☃xxx.getClass(), new aug(☃.n(), ☃.o(), ☃.p(), ☃.n() + 1, ☃.o() + 1, ☃.p() + 1).b(this.m, this.m, this.m)).size();
               if (☃xxxx >= this.k) {
                  this.h();
                  return;
               }

               double ☃xxxxx = ☃.n() + (this.a().s.nextDouble() - this.a().s.nextDouble()) * this.m + 0.5;
               double ☃xxxxxx = ☃.o() + this.a().s.nextInt(3) - 1;
               double ☃xxxxxxx = ☃.p() + (this.a().s.nextDouble() - this.a().s.nextDouble()) * this.m + 0.5;
               ps ☃xxxxxxxx = ☃xxx instanceof ps ? (ps)☃xxx : null;
               ☃xxx.b(☃xxxxx, ☃xxxxxx, ☃xxxxxxx, this.a().s.nextFloat() * 360.0F, 0.0F);
               if (☃xxxxxxxx == null || ☃xxxxxxxx.bR() && ☃xxxxxxxx.bS()) {
                  this.a(☃xxx, true);
                  this.a().b(2004, ☃, 0);
                  if (☃xxxxxxxx != null) {
                     ☃xxxxxxxx.y();
                  }

                  ☃x = true;
               }
            }

            if (☃x) {
               this.h();
            }
         }
      }
   }

   private pk a(pk var1, boolean var2) {
      if (this.i() != null) {
         dn ☃ = new dn();
         ☃.d(☃);

         for (String ☃x : this.i().c.c()) {
            eb ☃xx = this.i().c.a(☃x);
            ☃.a(☃x, ☃xx.b());
         }

         ☃.f(☃);
         if (☃.o != null && ☃) {
            ☃.o.d(☃);
         }

         pk ☃x = ☃;

         while (☃.b("Riding", 10)) {
            dn ☃xx = ☃.m("Riding");
            pk ☃xxx = pm.a(☃xx.j("id"), ☃.o);
            if (☃xxx != null) {
               dn ☃xxxx = new dn();
               ☃xxx.d(☃xxxx);

               for (String ☃xxxxx : ☃xx.c()) {
                  eb ☃xxxxxx = ☃xx.a(☃xxxxx);
                  ☃xxxx.a(☃xxxxx, ☃xxxxxx.b());
               }

               ☃xxx.f(☃xxxx);
               ☃xxx.b(☃x.s, ☃x.t, ☃x.u, ☃x.y, ☃x.z);
               if (☃.o != null && ☃) {
                  ☃.o.d(☃xxx);
               }

               ☃x.a(☃xxx);
            }

            ☃x = ☃xxx;
            ☃ = ☃xx;
         }
      } else if (☃ instanceof pr && ☃.o != null && ☃) {
         if (☃ instanceof ps) {
            ((ps)☃).a(☃.o.E(new cj(☃)), null);
         }

         ☃.o.d(☃);
      }

      return ☃;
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
      this.b = ☃.j("EntityId");
      this.a = ☃.e("Delay");
      this.c.clear();
      if (☃.b("SpawnPotentials", 9)) {
         du ☃ = ☃.c("SpawnPotentials", 10);

         for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
            this.c.add(new add.a(☃.b(☃x)));
         }
      }

      if (☃.b("SpawnData", 10)) {
         this.a(new add.a(☃.m("SpawnData"), this.b));
      } else {
         this.a(null);
      }

      if (☃.b("MinSpawnDelay", 99)) {
         this.g = ☃.e("MinSpawnDelay");
         this.h = ☃.e("MaxSpawnDelay");
         this.i = ☃.e("SpawnCount");
      }

      if (☃.b("MaxNearbyEntities", 99)) {
         this.k = ☃.e("MaxNearbyEntities");
         this.l = ☃.e("RequiredPlayerRange");
      }

      if (☃.b("SpawnRange", 99)) {
         this.m = ☃.e("SpawnRange");
      }

      if (this.a() != null) {
         this.j = null;
      }
   }

   public void b(dn var1) {
      String ☃ = this.f();
      if (!nx.b(☃)) {
         ☃.a("EntityId", ☃);
         ☃.a("Delay", (short)this.a);
         ☃.a("MinSpawnDelay", (short)this.g);
         ☃.a("MaxSpawnDelay", (short)this.h);
         ☃.a("SpawnCount", (short)this.i);
         ☃.a("MaxNearbyEntities", (short)this.k);
         ☃.a("RequiredPlayerRange", (short)this.l);
         ☃.a("SpawnRange", (short)this.m);
         if (this.i() != null) {
            ☃.a("SpawnData", this.i().c.b());
         }

         if (this.i() != null || this.c.size() > 0) {
            du ☃x = new du();
            if (this.c.size() > 0) {
               for (add.a ☃xx : this.c) {
                  ☃x.a(☃xx.a());
               }
            } else {
               ☃x.a(this.i().a());
            }

            ☃.a("SpawnPotentials", ☃x);
         }
      }
   }

   public pk a(adm var1) {
      if (this.j == null) {
         pk ☃ = pm.a(this.f(), ☃);
         if (☃ != null) {
            ☃ = this.a(☃, false);
            this.j = ☃;
         }
      }

      return this.j;
   }

   public boolean b(int var1) {
      if (☃ == 1 && this.a().D) {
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
      this.d = ☃;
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
         this(☃.m("Properties"), ☃.j("Type"), ☃.f("Weight"));
      }

      public a(dn var2, String var3) {
         this(☃, ☃, 1);
      }

      private a(dn var2, String var3, int var4) {
         super(☃);
         if (☃.equals("Minecart")) {
            if (☃ != null) {
               ☃ = va.a.a(☃.f("Type")).b();
            } else {
               ☃ = "MinecartRideable";
            }
         }

         this.c = ☃;
         this.d = ☃;
      }

      public dn a() {
         dn ☃ = new dn();
         ☃.a("Properties", this.c);
         ☃.a("Type", this.d);
         ☃.a("Weight", this.a);
         return ☃;
      }
   }
}
