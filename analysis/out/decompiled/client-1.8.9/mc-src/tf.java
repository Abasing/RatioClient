import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;

public class tf {
   private adm a;
   private final List<te> b = Lists.newArrayList();
   private cj c = cj.a;
   private cj d = cj.a;
   private int e;
   private int f;
   private int g;
   private int h;
   private int i;
   private TreeMap<String, Integer> j = new TreeMap<>();
   private List<tf.a> k = Lists.newArrayList();
   private int l;

   public tf() {
   }

   public tf(adm var1) {
      this.a = ☃;
   }

   public void a(adm var1) {
      this.a = ☃;
   }

   public void a(int var1) {
      this.g = ☃;
      this.m();
      this.l();
      if (☃ % 20 == 0) {
         this.k();
      }

      if (☃ % 30 == 0) {
         this.j();
      }

      int ☃ = this.h / 10;
      if (this.l < ☃ && this.b.size() > 20 && this.a.s.nextInt(7000) == 0) {
         aui ☃x = this.a(this.d, 2, 4, 2);
         if (☃x != null) {
            ty ☃xx = new ty(this.a);
            ☃xx.b(☃x.a, ☃x.b, ☃x.c);
            this.a.d(☃xx);
            this.l++;
         }
      }
   }

   private aui a(cj var1, int var2, int var3, int var4) {
      for (int ☃ = 0; ☃ < 10; ☃++) {
         cj ☃x = ☃.a(this.a.s.nextInt(16) - 8, this.a.s.nextInt(6) - 3, this.a.s.nextInt(16) - 8);
         if (this.a(☃x) && this.a(new cj(☃, ☃, ☃), ☃x)) {
            return new aui(☃x.n(), ☃x.o(), ☃x.p());
         }
      }

      return null;
   }

   private boolean a(cj var1, cj var2) {
      if (!adm.a(this.a, ☃.b())) {
         return false;
      } else {
         int ☃ = ☃.n() - ☃.n() / 2;
         int ☃x = ☃.p() - ☃.p() / 2;

         for (int ☃xx = ☃; ☃xx < ☃ + ☃.n(); ☃xx++) {
            for (int ☃xxx = ☃.o(); ☃xxx < ☃.o() + ☃.o(); ☃xxx++) {
               for (int ☃xxxx = ☃x; ☃xxxx < ☃x + ☃.p(); ☃xxxx++) {
                  if (this.a.p(new cj(☃xx, ☃xxx, ☃xxxx)).c().v()) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   private void j() {
      List<ty> ☃ = this.a
         .a(ty.class, new aug(this.d.n() - this.e, this.d.o() - 4, this.d.p() - this.e, this.d.n() + this.e, this.d.o() + 4, this.d.p() + this.e));
      this.l = ☃.size();
   }

   private void k() {
      List<wi> ☃ = this.a
         .a(wi.class, new aug(this.d.n() - this.e, this.d.o() - 4, this.d.p() - this.e, this.d.n() + this.e, this.d.o() + 4, this.d.p() + this.e));
      this.h = ☃.size();
      if (this.h == 0) {
         this.j.clear();
      }
   }

   public cj a() {
      return this.d;
   }

   public int b() {
      return this.e;
   }

   public int c() {
      return this.b.size();
   }

   public int d() {
      return this.g - this.f;
   }

   public int e() {
      return this.h;
   }

   public boolean a(cj var1) {
      return this.d.i(☃) < this.e * this.e;
   }

   public List<te> f() {
      return this.b;
   }

   public te b(cj var1) {
      te ☃ = null;
      int ☃x = Integer.MAX_VALUE;

      for (te ☃xx : this.b) {
         int ☃xxx = ☃xx.a(☃);
         if (☃xxx < ☃x) {
            ☃ = ☃xx;
            ☃x = ☃xxx;
         }
      }

      return ☃;
   }

   public te c(cj var1) {
      te ☃ = null;
      int ☃x = Integer.MAX_VALUE;

      for (te ☃xx : this.b) {
         int ☃xxx = ☃xx.a(☃);
         if (☃xxx > 256) {
            ☃xxx *= 1000;
         } else {
            ☃xxx = ☃xx.c();
         }

         if (☃xxx < ☃x) {
            ☃ = ☃xx;
            ☃x = ☃xxx;
         }
      }

      return ☃;
   }

   public te e(cj var1) {
      if (this.d.i(☃) > this.e * this.e) {
         return null;
      } else {
         for (te ☃ : this.b) {
            if (☃.d().n() == ☃.n() && ☃.d().p() == ☃.p() && Math.abs(☃.d().o() - ☃.o()) <= 1) {
               return ☃;
            }
         }

         return null;
      }
   }

   public void a(te var1) {
      this.b.add(☃);
      this.c = this.c.a(☃.d());
      this.n();
      this.f = ☃.h();
   }

   public boolean g() {
      return this.b.isEmpty();
   }

   public void a(pr var1) {
      for (tf.a ☃ : this.k) {
         if (☃.a == ☃) {
            ☃.b = this.g;
            return;
         }
      }

      this.k.add(new tf.a(☃, this.g));
   }

   public pr b(pr var1) {
      double ☃ = Double.MAX_VALUE;
      tf.a ☃x = null;

      for (int ☃xx = 0; ☃xx < this.k.size(); ☃xx++) {
         tf.a ☃xxx = this.k.get(☃xx);
         double ☃xxxx = ☃xxx.a.h(☃);
         if (!(☃xxxx > ☃)) {
            ☃x = ☃xxx;
            ☃ = ☃xxxx;
         }
      }

      return ☃x != null ? ☃x.a : null;
   }

   public wn c(pr var1) {
      double ☃ = Double.MAX_VALUE;
      wn ☃x = null;

      for (String ☃xx : this.j.keySet()) {
         if (this.d(☃xx)) {
            wn ☃xxx = this.a.a(☃xx);
            if (☃xxx != null) {
               double ☃xxxx = ☃xxx.h(☃);
               if (!(☃xxxx > ☃)) {
                  ☃x = ☃xxx;
                  ☃ = ☃xxxx;
               }
            }
         }
      }

      return ☃x;
   }

   private void l() {
      Iterator<tf.a> ☃ = this.k.iterator();

      while (☃.hasNext()) {
         tf.a ☃x = ☃.next();
         if (!☃x.a.ai() || Math.abs(this.g - ☃x.b) > 300) {
            ☃.remove();
         }
      }
   }

   private void m() {
      boolean ☃ = false;
      boolean ☃x = this.a.s.nextInt(50) == 0;
      Iterator<te> ☃xx = this.b.iterator();

      while (☃xx.hasNext()) {
         te ☃xxx = ☃xx.next();
         if (☃x) {
            ☃xxx.a();
         }

         if (!this.f(☃xxx.d()) || Math.abs(this.g - ☃xxx.h()) > 1200) {
            this.c = this.c.b(☃xxx.d());
            ☃ = true;
            ☃xxx.a(true);
            ☃xx.remove();
         }
      }

      if (☃) {
         this.n();
      }
   }

   private boolean f(cj var1) {
      afh ☃ = this.a.p(☃).c();
      return ☃ instanceof agh ? ☃.t() == arm.d : false;
   }

   private void n() {
      int ☃ = this.b.size();
      if (☃ == 0) {
         this.d = new cj(0, 0, 0);
         this.e = 0;
      } else {
         this.d = new cj(this.c.n() / ☃, this.c.o() / ☃, this.c.p() / ☃);
         int ☃x = 0;

         for (te ☃xx : this.b) {
            ☃x = Math.max(☃xx.a(this.d), ☃x);
         }

         this.e = Math.max(32, (int)Math.sqrt(☃x) + 1);
      }
   }

   public int a(String var1) {
      Integer ☃ = this.j.get(☃);
      return ☃ != null ? ☃ : 0;
   }

   public int a(String var1, int var2) {
      int ☃ = this.a(☃);
      int ☃x = ns.a(☃ + ☃, -30, 10);
      this.j.put(☃, ☃x);
      return ☃x;
   }

   public boolean d(String var1) {
      return this.a(☃) <= -15;
   }

   public void a(dn var1) {
      this.h = ☃.f("PopSize");
      this.e = ☃.f("Radius");
      this.l = ☃.f("Golems");
      this.f = ☃.f("Stable");
      this.g = ☃.f("Tick");
      this.i = ☃.f("MTick");
      this.d = new cj(☃.f("CX"), ☃.f("CY"), ☃.f("CZ"));
      this.c = new cj(☃.f("ACX"), ☃.f("ACY"), ☃.f("ACZ"));
      du ☃ = ☃.c("Doors", 10);

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         dn ☃xx = ☃.b(☃x);
         te ☃xxx = new te(new cj(☃xx.f("X"), ☃xx.f("Y"), ☃xx.f("Z")), ☃xx.f("IDX"), ☃xx.f("IDZ"), ☃xx.f("TS"));
         this.b.add(☃xxx);
      }

      du ☃x = ☃.c("Players", 10);

      for (int ☃xx = 0; ☃xx < ☃x.c(); ☃xx++) {
         dn ☃xxx = ☃x.b(☃xx);
         if (☃xxx.c("UUID")) {
            lt ☃xxxx = MinecraftServer.N().aF();
            GameProfile ☃xxxxx = ☃xxxx.a(UUID.fromString(☃xxx.j("UUID")));
            if (☃xxxxx != null) {
               this.j.put(☃xxxxx.getName(), ☃xxx.f("S"));
            }
         } else {
            this.j.put(☃xxx.j("Name"), ☃xxx.f("S"));
         }
      }
   }

   public void b(dn var1) {
      ☃.a("PopSize", this.h);
      ☃.a("Radius", this.e);
      ☃.a("Golems", this.l);
      ☃.a("Stable", this.f);
      ☃.a("Tick", this.g);
      ☃.a("MTick", this.i);
      ☃.a("CX", this.d.n());
      ☃.a("CY", this.d.o());
      ☃.a("CZ", this.d.p());
      ☃.a("ACX", this.c.n());
      ☃.a("ACY", this.c.o());
      ☃.a("ACZ", this.c.p());
      du ☃ = new du();

      for (te ☃x : this.b) {
         dn ☃xx = new dn();
         ☃xx.a("X", ☃x.d().n());
         ☃xx.a("Y", ☃x.d().o());
         ☃xx.a("Z", ☃x.d().p());
         ☃xx.a("IDX", ☃x.f());
         ☃xx.a("IDZ", ☃x.g());
         ☃xx.a("TS", ☃x.h());
         ☃.a(☃xx);
      }

      ☃.a("Doors", ☃);
      du ☃x = new du();

      for (String ☃xx : this.j.keySet()) {
         dn ☃xxx = new dn();
         lt ☃xxxx = MinecraftServer.N().aF();
         GameProfile ☃xxxxx = ☃xxxx.a(☃xx);
         if (☃xxxxx != null) {
            ☃xxx.a("UUID", ☃xxxxx.getId().toString());
            ☃xxx.a("S", this.j.get(☃xx));
            ☃x.a(☃xxx);
         }
      }

      ☃.a("Players", ☃x);
   }

   public void h() {
      this.i = this.g;
   }

   public boolean i() {
      return this.i == 0 || this.g - this.i >= 3600;
   }

   public void b(int var1) {
      for (String ☃ : this.j.keySet()) {
         this.a(☃, ☃);
      }
   }

   class a {
      public pr a;
      public int b;

      a(pr var2, int var3) {
         this.a = ☃;
         this.b = ☃;
      }
   }
}
