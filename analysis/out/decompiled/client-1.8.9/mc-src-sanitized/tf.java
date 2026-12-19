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
      this.a = snowman;
   }

   public void a(adm var1) {
      this.a = snowman;
   }

   public void a(int var1) {
      this.g = snowman;
      this.m();
      this.l();
      if (snowman % 20 == 0) {
         this.k();
      }

      if (snowman % 30 == 0) {
         this.j();
      }

      int snowman = this.h / 10;
      if (this.l < snowman && this.b.size() > 20 && this.a.s.nextInt(7000) == 0) {
         aui snowmanx = this.a(this.d, 2, 4, 2);
         if (snowmanx != null) {
            ty snowmanxx = new ty(this.a);
            snowmanxx.b(snowmanx.a, snowmanx.b, snowmanx.c);
            this.a.d(snowmanxx);
            this.l++;
         }
      }
   }

   private aui a(cj var1, int var2, int var3, int var4) {
      for (int snowman = 0; snowman < 10; snowman++) {
         cj snowmanx = snowman.a(this.a.s.nextInt(16) - 8, this.a.s.nextInt(6) - 3, this.a.s.nextInt(16) - 8);
         if (this.a(snowmanx) && this.a(new cj(snowman, snowman, snowman), snowmanx)) {
            return new aui(snowmanx.n(), snowmanx.o(), snowmanx.p());
         }
      }

      return null;
   }

   private boolean a(cj var1, cj var2) {
      if (!adm.a(this.a, snowman.b())) {
         return false;
      } else {
         int snowman = snowman.n() - snowman.n() / 2;
         int snowmanx = snowman.p() - snowman.p() / 2;

         for (int snowmanxx = snowman; snowmanxx < snowman + snowman.n(); snowmanxx++) {
            for (int snowmanxxx = snowman.o(); snowmanxxx < snowman.o() + snowman.o(); snowmanxxx++) {
               for (int snowmanxxxx = snowmanx; snowmanxxxx < snowmanx + snowman.p(); snowmanxxxx++) {
                  if (this.a.p(new cj(snowmanxx, snowmanxxx, snowmanxxxx)).c().v()) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   private void j() {
      List<ty> snowman = this.a
         .a(ty.class, new aug(this.d.n() - this.e, this.d.o() - 4, this.d.p() - this.e, this.d.n() + this.e, this.d.o() + 4, this.d.p() + this.e));
      this.l = snowman.size();
   }

   private void k() {
      List<wi> snowman = this.a
         .a(wi.class, new aug(this.d.n() - this.e, this.d.o() - 4, this.d.p() - this.e, this.d.n() + this.e, this.d.o() + 4, this.d.p() + this.e));
      this.h = snowman.size();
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
      return this.d.i(snowman) < this.e * this.e;
   }

   public List<te> f() {
      return this.b;
   }

   public te b(cj var1) {
      te snowman = null;
      int snowmanx = Integer.MAX_VALUE;

      for (te snowmanxx : this.b) {
         int snowmanxxx = snowmanxx.a(snowman);
         if (snowmanxxx < snowmanx) {
            snowman = snowmanxx;
            snowmanx = snowmanxxx;
         }
      }

      return snowman;
   }

   public te c(cj var1) {
      te snowman = null;
      int snowmanx = Integer.MAX_VALUE;

      for (te snowmanxx : this.b) {
         int snowmanxxx = snowmanxx.a(snowman);
         if (snowmanxxx > 256) {
            snowmanxxx *= 1000;
         } else {
            snowmanxxx = snowmanxx.c();
         }

         if (snowmanxxx < snowmanx) {
            snowman = snowmanxx;
            snowmanx = snowmanxxx;
         }
      }

      return snowman;
   }

   public te e(cj var1) {
      if (this.d.i(snowman) > this.e * this.e) {
         return null;
      } else {
         for (te snowman : this.b) {
            if (snowman.d().n() == snowman.n() && snowman.d().p() == snowman.p() && Math.abs(snowman.d().o() - snowman.o()) <= 1) {
               return snowman;
            }
         }

         return null;
      }
   }

   public void a(te var1) {
      this.b.add(snowman);
      this.c = this.c.a(snowman.d());
      this.n();
      this.f = snowman.h();
   }

   public boolean g() {
      return this.b.isEmpty();
   }

   public void a(pr var1) {
      for (tf.a snowman : this.k) {
         if (snowman.a == snowman) {
            snowman.b = this.g;
            return;
         }
      }

      this.k.add(new tf.a(snowman, this.g));
   }

   public pr b(pr var1) {
      double snowman = Double.MAX_VALUE;
      tf.a snowmanx = null;

      for (int snowmanxx = 0; snowmanxx < this.k.size(); snowmanxx++) {
         tf.a snowmanxxx = this.k.get(snowmanxx);
         double snowmanxxxx = snowmanxxx.a.h(snowman);
         if (!(snowmanxxxx > snowman)) {
            snowmanx = snowmanxxx;
            snowman = snowmanxxxx;
         }
      }

      return snowmanx != null ? snowmanx.a : null;
   }

   public wn c(pr var1) {
      double snowman = Double.MAX_VALUE;
      wn snowmanx = null;

      for (String snowmanxx : this.j.keySet()) {
         if (this.d(snowmanxx)) {
            wn snowmanxxx = this.a.a(snowmanxx);
            if (snowmanxxx != null) {
               double snowmanxxxx = snowmanxxx.h(snowman);
               if (!(snowmanxxxx > snowman)) {
                  snowmanx = snowmanxxx;
                  snowman = snowmanxxxx;
               }
            }
         }
      }

      return snowmanx;
   }

   private void l() {
      Iterator<tf.a> snowman = this.k.iterator();

      while (snowman.hasNext()) {
         tf.a snowmanx = snowman.next();
         if (!snowmanx.a.ai() || Math.abs(this.g - snowmanx.b) > 300) {
            snowman.remove();
         }
      }
   }

   private void m() {
      boolean snowman = false;
      boolean snowmanx = this.a.s.nextInt(50) == 0;
      Iterator<te> snowmanxx = this.b.iterator();

      while (snowmanxx.hasNext()) {
         te snowmanxxx = snowmanxx.next();
         if (snowmanx) {
            snowmanxxx.a();
         }

         if (!this.f(snowmanxxx.d()) || Math.abs(this.g - snowmanxxx.h()) > 1200) {
            this.c = this.c.b(snowmanxxx.d());
            snowman = true;
            snowmanxxx.a(true);
            snowmanxx.remove();
         }
      }

      if (snowman) {
         this.n();
      }
   }

   private boolean f(cj var1) {
      afh snowman = this.a.p(snowman).c();
      return snowman instanceof agh ? snowman.t() == arm.d : false;
   }

   private void n() {
      int snowman = this.b.size();
      if (snowman == 0) {
         this.d = new cj(0, 0, 0);
         this.e = 0;
      } else {
         this.d = new cj(this.c.n() / snowman, this.c.o() / snowman, this.c.p() / snowman);
         int snowmanx = 0;

         for (te snowmanxx : this.b) {
            snowmanx = Math.max(snowmanxx.a(this.d), snowmanx);
         }

         this.e = Math.max(32, (int)Math.sqrt(snowmanx) + 1);
      }
   }

   public int a(String var1) {
      Integer snowman = this.j.get(snowman);
      return snowman != null ? snowman : 0;
   }

   public int a(String var1, int var2) {
      int snowman = this.a(snowman);
      int snowmanx = ns.a(snowman + snowman, -30, 10);
      this.j.put(snowman, snowmanx);
      return snowmanx;
   }

   public boolean d(String var1) {
      return this.a(snowman) <= -15;
   }

   public void a(dn var1) {
      this.h = snowman.f("PopSize");
      this.e = snowman.f("Radius");
      this.l = snowman.f("Golems");
      this.f = snowman.f("Stable");
      this.g = snowman.f("Tick");
      this.i = snowman.f("MTick");
      this.d = new cj(snowman.f("CX"), snowman.f("CY"), snowman.f("CZ"));
      this.c = new cj(snowman.f("ACX"), snowman.f("ACY"), snowman.f("ACZ"));
      du snowman = snowman.c("Doors", 10);

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         dn snowmanxx = snowman.b(snowmanx);
         te snowmanxxx = new te(new cj(snowmanxx.f("X"), snowmanxx.f("Y"), snowmanxx.f("Z")), snowmanxx.f("IDX"), snowmanxx.f("IDZ"), snowmanxx.f("TS"));
         this.b.add(snowmanxxx);
      }

      du snowmanx = snowman.c("Players", 10);

      for (int snowmanxx = 0; snowmanxx < snowmanx.c(); snowmanxx++) {
         dn snowmanxxx = snowmanx.b(snowmanxx);
         if (snowmanxxx.c("UUID")) {
            lt snowmanxxxx = MinecraftServer.N().aF();
            GameProfile snowmanxxxxx = snowmanxxxx.a(UUID.fromString(snowmanxxx.j("UUID")));
            if (snowmanxxxxx != null) {
               this.j.put(snowmanxxxxx.getName(), snowmanxxx.f("S"));
            }
         } else {
            this.j.put(snowmanxxx.j("Name"), snowmanxxx.f("S"));
         }
      }
   }

   public void b(dn var1) {
      snowman.a("PopSize", this.h);
      snowman.a("Radius", this.e);
      snowman.a("Golems", this.l);
      snowman.a("Stable", this.f);
      snowman.a("Tick", this.g);
      snowman.a("MTick", this.i);
      snowman.a("CX", this.d.n());
      snowman.a("CY", this.d.o());
      snowman.a("CZ", this.d.p());
      snowman.a("ACX", this.c.n());
      snowman.a("ACY", this.c.o());
      snowman.a("ACZ", this.c.p());
      du snowman = new du();

      for (te snowmanx : this.b) {
         dn snowmanxx = new dn();
         snowmanxx.a("X", snowmanx.d().n());
         snowmanxx.a("Y", snowmanx.d().o());
         snowmanxx.a("Z", snowmanx.d().p());
         snowmanxx.a("IDX", snowmanx.f());
         snowmanxx.a("IDZ", snowmanx.g());
         snowmanxx.a("TS", snowmanx.h());
         snowman.a(snowmanxx);
      }

      snowman.a("Doors", snowman);
      du snowmanx = new du();

      for (String snowmanxx : this.j.keySet()) {
         dn snowmanxxx = new dn();
         lt snowmanxxxx = MinecraftServer.N().aF();
         GameProfile snowmanxxxxx = snowmanxxxx.a(snowmanxx);
         if (snowmanxxxxx != null) {
            snowmanxxx.a("UUID", snowmanxxxxx.getId().toString());
            snowmanxxx.a("S", this.j.get(snowmanxx));
            snowmanx.a(snowmanxxx);
         }
      }

      snowman.a("Players", snowmanx);
   }

   public void h() {
      this.i = this.g;
   }

   public boolean i() {
      return this.i == 0 || this.g - this.i >= 3600;
   }

   public void b(int var1) {
      for (String snowman : this.j.keySet()) {
         this.a(snowman, snowman);
      }
   }

   class a {
      public pr a;
      public int b;

      a(pr var2, int var3) {
         this.a = snowman;
         this.b = snowman;
      }
   }
}
