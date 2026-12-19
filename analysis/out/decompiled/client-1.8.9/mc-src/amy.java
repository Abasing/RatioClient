import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class amy {
   private static final Logger c = LogManager.getLogger();
   private final amz[] d = new amz[16];
   private final byte[] e = new byte[256];
   private final int[] f = new int[256];
   private final boolean[] g = new boolean[256];
   private boolean h;
   private final adm i;
   private final int[] j;
   public final int a;
   public final int b;
   private boolean k;
   private final Map<cj, akw> l = Maps.newHashMap();
   private final ne<pk>[] m;
   private boolean n;
   private boolean o;
   private boolean p;
   private boolean q;
   private boolean r;
   private long s;
   private int t;
   private long u;
   private int v = 4096;
   private ConcurrentLinkedQueue<cj> w = Queues.newConcurrentLinkedQueue();

   public amy(adm var1, int var2, int var3) {
      this.m = new ne[16];
      this.i = ☃;
      this.a = ☃;
      this.b = ☃;
      this.j = new int[256];

      for (int ☃ = 0; ☃ < this.m.length; ☃++) {
         this.m[☃] = new ne<>(pk.class);
      }

      Arrays.fill(this.f, -999);
      Arrays.fill(this.e, (byte)-1);
   }

   public amy(adm var1, ans var2, int var3, int var4) {
      this(☃, ☃, ☃);
      int ☃ = 256;
      boolean ☃x = !☃.t.o();

      for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
         for (int ☃xxx = 0; ☃xxx < 16; ☃xxx++) {
            for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
               int ☃xxxxx = ☃xx * ☃ * 16 | ☃xxx * ☃ | ☃xxxx;
               alz ☃xxxxxx = ☃.a(☃xxxxx);
               if (☃xxxxxx.c().t() != arm.a) {
                  int ☃xxxxxxx = ☃xxxx >> 4;
                  if (this.d[☃xxxxxxx] == null) {
                     this.d[☃xxxxxxx] = new amz(☃xxxxxxx << 4, ☃x);
                  }

                  this.d[☃xxxxxxx].a(☃xx, ☃xxxx & 15, ☃xxx, ☃xxxxxx);
               }
            }
         }
      }
   }

   public boolean a(int var1, int var2) {
      return ☃ == this.a && ☃ == this.b;
   }

   public int f(cj var1) {
      return this.b(☃.n() & 15, ☃.p() & 15);
   }

   public int b(int var1, int var2) {
      return this.j[☃ << 4 | ☃];
   }

   public int g() {
      for (int ☃ = this.d.length - 1; ☃ >= 0; ☃--) {
         if (this.d[☃] != null) {
            return this.d[☃].d();
         }
      }

      return 0;
   }

   public amz[] h() {
      return this.d;
   }

   protected void a() {
      int ☃ = this.g();
      this.t = Integer.MAX_VALUE;

      for (int ☃x = 0; ☃x < 16; ☃x++) {
         for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
            this.f[☃x + (☃xx << 4)] = -999;

            for (int ☃xxx = ☃ + 16; ☃xxx > 0; ☃xxx--) {
               afh ☃xxxx = this.f(☃x, ☃xxx - 1, ☃xx);
               if (☃xxxx.p() != 0) {
                  this.j[☃xx << 4 | ☃x] = ☃xxx;
                  if (☃xxx < this.t) {
                     this.t = ☃xxx;
                  }
                  break;
               }
            }
         }
      }

      this.q = true;
   }

   public void b() {
      int ☃ = this.g();
      this.t = Integer.MAX_VALUE;

      for (int ☃x = 0; ☃x < 16; ☃x++) {
         for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
            this.f[☃x + (☃xx << 4)] = -999;

            for (int ☃xxx = ☃ + 16; ☃xxx > 0; ☃xxx--) {
               if (this.e(☃x, ☃xxx - 1, ☃xx) != 0) {
                  this.j[☃xx << 4 | ☃x] = ☃xxx;
                  if (☃xxx < this.t) {
                     this.t = ☃xxx;
                  }
                  break;
               }
            }

            if (!this.i.t.o()) {
               int ☃xxxx = 15;
               int ☃xxxxx = ☃ + 16 - 1;

               while (true) {
                  int ☃xxxxxx = this.e(☃x, ☃xxxxx, ☃xx);
                  if (☃xxxxxx == 0 && ☃xxxx != 15) {
                     ☃xxxxxx = 1;
                  }

                  ☃xxxx -= ☃xxxxxx;
                  if (☃xxxx > 0) {
                     amz ☃xxxxxxx = this.d[☃xxxxx >> 4];
                     if (☃xxxxxxx != null) {
                        ☃xxxxxxx.a(☃x, ☃xxxxx & 15, ☃xx, ☃xxxx);
                        this.i.n(new cj((this.a << 4) + ☃x, ☃xxxxx, (this.b << 4) + ☃xx));
                     }
                  }

                  if (--☃xxxxx <= 0 || ☃xxxx <= 0) {
                     break;
                  }
               }
            }
         }
      }

      this.q = true;
   }

   private void d(int var1, int var2) {
      this.g[☃ + ☃ * 16] = true;
      this.k = true;
   }

   private void h(boolean var1) {
      this.i.B.a("recheckGaps");
      if (this.i.a(new cj(this.a * 16 + 8, 0, this.b * 16 + 8), 16)) {
         for (int ☃ = 0; ☃ < 16; ☃++) {
            for (int ☃x = 0; ☃x < 16; ☃x++) {
               if (this.g[☃ + ☃x * 16]) {
                  this.g[☃ + ☃x * 16] = false;
                  int ☃xx = this.b(☃, ☃x);
                  int ☃xxx = this.a * 16 + ☃;
                  int ☃xxxx = this.b * 16 + ☃x;
                  int ☃xxxxx = Integer.MAX_VALUE;

                  for (cq ☃xxxxxx : cq.c.a) {
                     ☃xxxxx = Math.min(☃xxxxx, this.i.b(☃xxx + ☃xxxxxx.g(), ☃xxxx + ☃xxxxxx.i()));
                  }

                  this.c(☃xxx, ☃xxxx, ☃xxxxx);

                  for (cq ☃xxxxxx : cq.c.a) {
                     this.c(☃xxx + ☃xxxxxx.g(), ☃xxxx + ☃xxxxxx.i(), ☃xx);
                  }

                  if (☃) {
                     this.i.B.b();
                     return;
                  }
               }
            }
         }

         this.k = false;
      }

      this.i.B.b();
   }

   private void c(int var1, int var2, int var3) {
      int ☃ = this.i.m(new cj(☃, 0, ☃)).o();
      if (☃ > ☃) {
         this.a(☃, ☃, ☃, ☃ + 1);
      } else if (☃ < ☃) {
         this.a(☃, ☃, ☃, ☃ + 1);
      }
   }

   private void a(int var1, int var2, int var3, int var4) {
      if (☃ > ☃ && this.i.a(new cj(☃, 0, ☃), 16)) {
         for (int ☃ = ☃; ☃ < ☃; ☃++) {
            this.i.c(ads.a, new cj(☃, ☃, ☃));
         }

         this.q = true;
      }
   }

   private void d(int var1, int var2, int var3) {
      int ☃ = this.j[☃ << 4 | ☃] & 0xFF;
      int ☃x = ☃;
      if (☃ > ☃) {
         ☃x = ☃;
      }

      while (☃x > 0 && this.e(☃, ☃x - 1, ☃) == 0) {
         ☃x--;
      }

      if (☃x != ☃) {
         this.i.a(☃ + this.a * 16, ☃ + this.b * 16, ☃x, ☃);
         this.j[☃ << 4 | ☃] = ☃x;
         int ☃xx = this.a * 16 + ☃;
         int ☃xxx = this.b * 16 + ☃;
         if (!this.i.t.o()) {
            if (☃x < ☃) {
               for (int ☃xxxx = ☃x; ☃xxxx < ☃; ☃xxxx++) {
                  amz ☃xxxxx = this.d[☃xxxx >> 4];
                  if (☃xxxxx != null) {
                     ☃xxxxx.a(☃, ☃xxxx & 15, ☃, 15);
                     this.i.n(new cj((this.a << 4) + ☃, ☃xxxx, (this.b << 4) + ☃));
                  }
               }
            } else {
               for (int ☃xxxxx = ☃; ☃xxxxx < ☃x; ☃xxxxx++) {
                  amz ☃xxxxxx = this.d[☃xxxxx >> 4];
                  if (☃xxxxxx != null) {
                     ☃xxxxxx.a(☃, ☃xxxxx & 15, ☃, 0);
                     this.i.n(new cj((this.a << 4) + ☃, ☃xxxxx, (this.b << 4) + ☃));
                  }
               }
            }

            int ☃xxxxxx = 15;

            while (☃x > 0 && ☃xxxxxx > 0) {
               int ☃xxxxxxx = this.e(☃, --☃x, ☃);
               if (☃xxxxxxx == 0) {
                  ☃xxxxxxx = 1;
               }

               ☃xxxxxx -= ☃xxxxxxx;
               if (☃xxxxxx < 0) {
                  ☃xxxxxx = 0;
               }

               amz ☃xxxxxxxx = this.d[☃x >> 4];
               if (☃xxxxxxxx != null) {
                  ☃xxxxxxxx.a(☃, ☃x & 15, ☃, ☃xxxxxx);
               }
            }
         }

         int ☃xxxxxx = this.j[☃ << 4 | ☃];
         int ☃xxxxxxxx = ☃;
         int ☃xxxxxxxxx = ☃xxxxxx;
         if (☃xxxxxx < ☃) {
            ☃xxxxxxxx = ☃xxxxxx;
            ☃xxxxxxxxx = ☃;
         }

         if (☃xxxxxx < this.t) {
            this.t = ☃xxxxxx;
         }

         if (!this.i.t.o()) {
            for (cq ☃xxxxxxxxxx : cq.c.a) {
               this.a(☃xx + ☃xxxxxxxxxx.g(), ☃xxx + ☃xxxxxxxxxx.i(), ☃xxxxxxxx, ☃xxxxxxxxx);
            }

            this.a(☃xx, ☃xxx, ☃xxxxxxxx, ☃xxxxxxxxx);
         }

         this.q = true;
      }
   }

   public int b(cj var1) {
      return this.a(☃).p();
   }

   private int e(int var1, int var2, int var3) {
      return this.f(☃, ☃, ☃).p();
   }

   private afh f(int var1, int var2, int var3) {
      afh ☃ = afi.a;
      if (☃ >= 0 && ☃ >> 4 < this.d.length) {
         amz ☃x = this.d[☃ >> 4];
         if (☃x != null) {
            try {
               ☃ = ☃x.b(☃, ☃ & 15, ☃);
            } catch (Throwable var8) {
               b ☃xx = b.a(var8, "Getting block");
               throw new e(☃xx);
            }
         }
      }

      return ☃;
   }

   public afh a(final int var1, final int var2, final int var3) {
      try {
         return this.f(☃ & 15, ☃, ☃ & 15);
      } catch (e var6) {
         c ☃ = var6.a().a("Block being got");
         ☃.a("Location", new Callable<String>() {
            public String a() throws Exception {
               return c.a(new cj(amy.this.a * 16 + ☃, ☃, amy.this.b * 16 + ☃));
            }
         });
         throw var6;
      }
   }

   public afh a(final cj var1) {
      try {
         return this.f(☃.n() & 15, ☃.o(), ☃.p() & 15);
      } catch (e var4) {
         c ☃ = var4.a().a("Block being got");
         ☃.a("Location", new Callable<String>() {
            public String a() throws Exception {
               return c.a(☃);
            }
         });
         throw var4;
      }
   }

   public alz g(final cj var1) {
      if (this.i.G() == adr.g) {
         alz ☃ = null;
         if (☃.o() == 60) {
            ☃ = afi.cv.Q();
         }

         if (☃.o() == 70) {
            ☃ = anu.b(☃.n(), ☃.p());
         }

         return ☃ == null ? afi.a.Q() : ☃;
      } else {
         try {
            if (☃.o() >= 0 && ☃.o() >> 4 < this.d.length) {
               amz ☃x = this.d[☃.o() >> 4];
               if (☃x != null) {
                  int ☃xx = ☃.n() & 15;
                  int ☃xxx = ☃.o() & 15;
                  int ☃xxxx = ☃.p() & 15;
                  return ☃x.a(☃xx, ☃xxx, ☃xxxx);
               }
            }

            return afi.a.Q();
         } catch (Throwable var6) {
            b ☃x = b.a(var6, "Getting block state");
            c ☃xx = ☃x.a("Block being got");
            ☃xx.a("Location", new Callable<String>() {
               public String a() throws Exception {
                  return c.a(☃);
               }
            });
            throw new e(☃x);
         }
      }
   }

   private int g(int var1, int var2, int var3) {
      if (☃ >> 4 >= this.d.length) {
         return 0;
      } else {
         amz ☃ = this.d[☃ >> 4];
         return ☃ != null ? ☃.c(☃, ☃ & 15, ☃) : 0;
      }
   }

   public int c(cj var1) {
      return this.g(☃.n() & 15, ☃.o(), ☃.p() & 15);
   }

   public alz a(cj var1, alz var2) {
      int ☃ = ☃.n() & 15;
      int ☃x = ☃.o();
      int ☃xx = ☃.p() & 15;
      int ☃xxx = ☃xx << 4 | ☃;
      if (☃x >= this.f[☃xxx] - 1) {
         this.f[☃xxx] = -999;
      }

      int ☃xxxx = this.j[☃xxx];
      alz ☃xxxxx = this.g(☃);
      if (☃xxxxx == ☃) {
         return null;
      } else {
         afh ☃xxxxxx = ☃.c();
         afh ☃xxxxxxx = ☃xxxxx.c();
         amz ☃xxxxxxxx = this.d[☃x >> 4];
         boolean ☃xxxxxxxxx = false;
         if (☃xxxxxxxx == null) {
            if (☃xxxxxx == afi.a) {
               return null;
            }

            ☃xxxxxxxx = this.d[☃x >> 4] = new amz(☃x >> 4 << 4, !this.i.t.o());
            ☃xxxxxxxxx = ☃x >= ☃xxxx;
         }

         ☃xxxxxxxx.a(☃, ☃x & 15, ☃xx, ☃);
         if (☃xxxxxxx != ☃xxxxxx) {
            if (!this.i.D) {
               ☃xxxxxxx.b(this.i, ☃, ☃xxxxx);
            } else if (☃xxxxxxx instanceof agq) {
               this.i.t(☃);
            }
         }

         if (☃xxxxxxxx.b(☃, ☃x & 15, ☃xx) != ☃xxxxxx) {
            return null;
         } else {
            if (☃xxxxxxxxx) {
               this.b();
            } else {
               int ☃xxxxxxxxxx = ☃xxxxxx.p();
               int ☃xxxxxxxxxxx = ☃xxxxxxx.p();
               if (☃xxxxxxxxxx > 0) {
                  if (☃x >= ☃xxxx) {
                     this.d(☃, ☃x + 1, ☃xx);
                  }
               } else if (☃x == ☃xxxx - 1) {
                  this.d(☃, ☃x, ☃xx);
               }

               if (☃xxxxxxxxxx != ☃xxxxxxxxxxx && (☃xxxxxxxxxx < ☃xxxxxxxxxxx || this.a(ads.a, ☃) > 0 || this.a(ads.b, ☃) > 0)) {
                  this.d(☃, ☃xx);
               }
            }

            if (☃xxxxxxx instanceof agq) {
               akw ☃xxxxxxxxxxxx = this.a(☃, amy.a.c);
               if (☃xxxxxxxxxxxx != null) {
                  ☃xxxxxxxxxxxx.E();
               }
            }

            if (!this.i.D && ☃xxxxxxx != ☃xxxxxx) {
               ☃xxxxxx.c(this.i, ☃, ☃);
            }

            if (☃xxxxxx instanceof agq) {
               akw ☃xxxxxxxxxxxx = this.a(☃, amy.a.c);
               if (☃xxxxxxxxxxxx == null) {
                  ☃xxxxxxxxxxxx = ((agq)☃xxxxxx).a(this.i, ☃xxxxxx.c(☃));
                  this.i.a(☃, ☃xxxxxxxxxxxx);
               }

               if (☃xxxxxxxxxxxx != null) {
                  ☃xxxxxxxxxxxx.E();
               }
            }

            this.q = true;
            return ☃xxxxx;
         }
      }
   }

   public int a(ads var1, cj var2) {
      int ☃ = ☃.n() & 15;
      int ☃x = ☃.o();
      int ☃xx = ☃.p() & 15;
      amz ☃xxx = this.d[☃x >> 4];
      if (☃xxx == null) {
         return this.d(☃) ? ☃.c : 0;
      } else if (☃ == ads.a) {
         return this.i.t.o() ? 0 : ☃xxx.d(☃, ☃x & 15, ☃xx);
      } else {
         return ☃ == ads.b ? ☃xxx.e(☃, ☃x & 15, ☃xx) : ☃.c;
      }
   }

   public void a(ads var1, cj var2, int var3) {
      int ☃ = ☃.n() & 15;
      int ☃x = ☃.o();
      int ☃xx = ☃.p() & 15;
      amz ☃xxx = this.d[☃x >> 4];
      if (☃xxx == null) {
         ☃xxx = this.d[☃x >> 4] = new amz(☃x >> 4 << 4, !this.i.t.o());
         this.b();
      }

      this.q = true;
      if (☃ == ads.a) {
         if (!this.i.t.o()) {
            ☃xxx.a(☃, ☃x & 15, ☃xx, ☃);
         }
      } else if (☃ == ads.b) {
         ☃xxx.b(☃, ☃x & 15, ☃xx, ☃);
      }
   }

   public int a(cj var1, int var2) {
      int ☃ = ☃.n() & 15;
      int ☃x = ☃.o();
      int ☃xx = ☃.p() & 15;
      amz ☃xxx = this.d[☃x >> 4];
      if (☃xxx == null) {
         return !this.i.t.o() && ☃ < ads.a.c ? ads.a.c - ☃ : 0;
      } else {
         int ☃xxxx = this.i.t.o() ? 0 : ☃xxx.d(☃, ☃x & 15, ☃xx);
         ☃xxxx -= ☃;
         int ☃xxxxx = ☃xxx.e(☃, ☃x & 15, ☃xx);
         if (☃xxxxx > ☃xxxx) {
            ☃xxxx = ☃xxxxx;
         }

         return ☃xxxx;
      }
   }

   public void a(pk var1) {
      this.r = true;
      int ☃ = ns.c(☃.s / 16.0);
      int ☃x = ns.c(☃.u / 16.0);
      if (☃ != this.a || ☃x != this.b) {
         c.warn("Wrong location! (" + ☃ + ", " + ☃x + ") should be (" + this.a + ", " + this.b + "), " + ☃, new Object[]{☃});
         ☃.J();
      }

      int ☃xx = ns.c(☃.t / 16.0);
      if (☃xx < 0) {
         ☃xx = 0;
      }

      if (☃xx >= this.m.length) {
         ☃xx = this.m.length - 1;
      }

      ☃.ad = true;
      ☃.ae = this.a;
      ☃.af = ☃xx;
      ☃.ag = this.b;
      this.m[☃xx].add(☃);
   }

   public void b(pk var1) {
      this.a(☃, ☃.af);
   }

   public void a(pk var1, int var2) {
      if (☃ < 0) {
         ☃ = 0;
      }

      if (☃ >= this.m.length) {
         ☃ = this.m.length - 1;
      }

      this.m[☃].remove(☃);
   }

   public boolean d(cj var1) {
      int ☃ = ☃.n() & 15;
      int ☃x = ☃.o();
      int ☃xx = ☃.p() & 15;
      return ☃x >= this.j[☃xx << 4 | ☃];
   }

   private akw i(cj var1) {
      afh ☃ = this.a(☃);
      return !☃.z() ? null : ((agq)☃).a(this.i, this.c(☃));
   }

   public akw a(cj var1, amy.a var2) {
      akw ☃ = this.l.get(☃);
      if (☃ == null) {
         if (☃ == amy.a.a) {
            ☃ = this.i(☃);
            this.i.a(☃, ☃);
         } else if (☃ == amy.a.b) {
            this.w.add(☃);
         }
      } else if (☃.x()) {
         this.l.remove(☃);
         return null;
      }

      return ☃;
   }

   public void a(akw var1) {
      this.a(☃.v(), ☃);
      if (this.h) {
         this.i.a(☃);
      }
   }

   public void a(cj var1, akw var2) {
      ☃.a(this.i);
      ☃.a(☃);
      if (this.a(☃) instanceof agq) {
         if (this.l.containsKey(☃)) {
            this.l.get(☃).y();
         }

         ☃.D();
         this.l.put(☃, ☃);
      }
   }

   public void e(cj var1) {
      if (this.h) {
         akw ☃ = this.l.remove(☃);
         if (☃ != null) {
            ☃.y();
         }
      }
   }

   public void c() {
      this.h = true;
      this.i.a(this.l.values());

      for (int ☃ = 0; ☃ < this.m.length; ☃++) {
         for (pk ☃x : this.m[☃]) {
            ☃x.ah();
         }

         this.i.b(this.m[☃]);
      }
   }

   public void d() {
      this.h = false;

      for (akw ☃ : this.l.values()) {
         this.i.b(☃);
      }

      for (int ☃ = 0; ☃ < this.m.length; ☃++) {
         this.i.c(this.m[☃]);
      }
   }

   public void e() {
      this.q = true;
   }

   public void a(pk var1, aug var2, List<pk> var3, Predicate<? super pk> var4) {
      int ☃ = ns.c((☃.b - 2.0) / 16.0);
      int ☃x = ns.c((☃.e + 2.0) / 16.0);
      ☃ = ns.a(☃, 0, this.m.length - 1);
      ☃x = ns.a(☃x, 0, this.m.length - 1);

      for (int ☃xx = ☃; ☃xx <= ☃x; ☃xx++) {
         if (!this.m[☃xx].isEmpty()) {
            for (pk ☃xxx : this.m[☃xx]) {
               if (☃xxx.aR().b(☃) && ☃xxx != ☃) {
                  if (☃ == null || ☃.apply(☃xxx)) {
                     ☃.add(☃xxx);
                  }

                  pk[] ☃xxxx = ☃xxx.aB();
                  if (☃xxxx != null) {
                     for (int ☃xxxxx = 0; ☃xxxxx < ☃xxxx.length; ☃xxxxx++) {
                        ☃xxx = ☃xxxx[☃xxxxx];
                        if (☃xxx != ☃ && ☃xxx.aR().b(☃) && (☃ == null || ☃.apply(☃xxx))) {
                           ☃.add(☃xxx);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public <T extends pk> void a(Class<? extends T> var1, aug var2, List<T> var3, Predicate<? super T> var4) {
      int ☃ = ns.c((☃.b - 2.0) / 16.0);
      int ☃x = ns.c((☃.e + 2.0) / 16.0);
      ☃ = ns.a(☃, 0, this.m.length - 1);
      ☃x = ns.a(☃x, 0, this.m.length - 1);

      for (int ☃xx = ☃; ☃xx <= ☃x; ☃xx++) {
         for (T ☃xxx : this.m[☃xx].c(☃)) {
            if (☃xxx.aR().b(☃) && (☃ == null || ☃.apply(☃xxx))) {
               ☃.add(☃xxx);
            }
         }
      }
   }

   public boolean a(boolean var1) {
      if (☃) {
         if (this.r && this.i.K() != this.s || this.q) {
            return true;
         }
      } else if (this.r && this.i.K() >= this.s + 600L) {
         return true;
      }

      return this.q;
   }

   public Random a(long var1) {
      return new Random(this.i.J() + this.a * this.a * 4987142 + this.a * 5947611 + this.b * this.b * 4392871L + this.b * 389711 ^ ☃);
   }

   public boolean f() {
      return false;
   }

   public void a(amv var1, amv var2, int var3, int var4) {
      boolean ☃ = ☃.a(☃, ☃ - 1);
      boolean ☃x = ☃.a(☃ + 1, ☃);
      boolean ☃xx = ☃.a(☃, ☃ + 1);
      boolean ☃xxx = ☃.a(☃ - 1, ☃);
      boolean ☃xxxx = ☃.a(☃ - 1, ☃ - 1);
      boolean ☃xxxxx = ☃.a(☃ + 1, ☃ + 1);
      boolean ☃xxxxxx = ☃.a(☃ - 1, ☃ + 1);
      boolean ☃xxxxxxx = ☃.a(☃ + 1, ☃ - 1);
      if (☃x && ☃xx && ☃xxxxx) {
         if (!this.n) {
            ☃.a(☃, ☃, ☃);
         } else {
            ☃.a(☃, this, ☃, ☃);
         }
      }

      if (☃xxx && ☃xx && ☃xxxxxx) {
         amy ☃xxxxxxxx = ☃.d(☃ - 1, ☃);
         if (!☃xxxxxxxx.n) {
            ☃.a(☃, ☃ - 1, ☃);
         } else {
            ☃.a(☃, ☃xxxxxxxx, ☃ - 1, ☃);
         }
      }

      if (☃ && ☃x && ☃xxxxxxx) {
         amy ☃xxxxxxxx = ☃.d(☃, ☃ - 1);
         if (!☃xxxxxxxx.n) {
            ☃.a(☃, ☃, ☃ - 1);
         } else {
            ☃.a(☃, ☃xxxxxxxx, ☃, ☃ - 1);
         }
      }

      if (☃xxxx && ☃ && ☃xxx) {
         amy ☃xxxxxxxx = ☃.d(☃ - 1, ☃ - 1);
         if (!☃xxxxxxxx.n) {
            ☃.a(☃, ☃ - 1, ☃ - 1);
         } else {
            ☃.a(☃, ☃xxxxxxxx, ☃ - 1, ☃ - 1);
         }
      }
   }

   public cj h(cj var1) {
      int ☃ = ☃.n() & 15;
      int ☃x = ☃.p() & 15;
      int ☃xx = ☃ | ☃x << 4;
      cj ☃xxx = new cj(☃.n(), this.f[☃xx], ☃.p());
      if (☃xxx.o() == -999) {
         int ☃xxxx = this.g() + 15;
         ☃xxx = new cj(☃.n(), ☃xxxx, ☃.p());
         int ☃xxxxx = -1;

         while (☃xxx.o() > 0 && ☃xxxxx == -1) {
            afh ☃xxxxxx = this.a(☃xxx);
            arm ☃xxxxxxx = ☃xxxxxx.t();
            if (!☃xxxxxxx.c() && !☃xxxxxxx.d()) {
               ☃xxx = ☃xxx.b();
            } else {
               ☃xxxxx = ☃xxx.o() + 1;
            }
         }

         this.f[☃xx] = ☃xxxxx;
      }

      return new cj(☃.n(), this.f[☃xx], ☃.p());
   }

   public void b(boolean var1) {
      if (this.k && !this.i.t.o() && !☃) {
         this.h(this.i.D);
      }

      this.p = true;
      if (!this.o && this.n) {
         this.n();
      }

      while (!this.w.isEmpty()) {
         cj ☃ = this.w.poll();
         if (this.a(☃, amy.a.c) == null && this.a(☃).z()) {
            akw ☃x = this.i(☃);
            this.i.a(☃, ☃x);
            this.i.b(☃, ☃);
         }
      }
   }

   public boolean i() {
      return this.p && this.n && this.o;
   }

   public adg j() {
      return new adg(this.a, this.b);
   }

   public boolean c(int var1, int var2) {
      if (☃ < 0) {
         ☃ = 0;
      }

      if (☃ >= 256) {
         ☃ = 255;
      }

      for (int ☃ = ☃; ☃ <= ☃; ☃ += 16) {
         amz ☃x = this.d[☃ >> 4];
         if (☃x != null && !☃x.a()) {
            return false;
         }
      }

      return true;
   }

   public void a(amz[] var1) {
      if (this.d.length != ☃.length) {
         c.warn("Could not set level chunk sections, array length is " + ☃.length + " instead of " + this.d.length);
      } else {
         for (int ☃ = 0; ☃ < this.d.length; ☃++) {
            this.d[☃] = ☃[☃];
         }
      }
   }

   public void a(byte[] var1, int var2, boolean var3) {
      int ☃ = 0;
      boolean ☃x = !this.i.t.o();

      for (int ☃xx = 0; ☃xx < this.d.length; ☃xx++) {
         if ((☃ & 1 << ☃xx) != 0) {
            if (this.d[☃xx] == null) {
               this.d[☃xx] = new amz(☃xx << 4, ☃x);
            }

            char[] ☃xxx = this.d[☃xx].g();

            for (int ☃xxxx = 0; ☃xxxx < ☃xxx.length; ☃xxxx++) {
               ☃xxx[☃xxxx] = (char)((☃[☃ + 1] & 255) << 8 | ☃[☃] & 255);
               ☃ += 2;
            }
         } else if (☃ && this.d[☃xx] != null) {
            this.d[☃xx] = null;
         }
      }

      for (int ☃xxx = 0; ☃xxx < this.d.length; ☃xxx++) {
         if ((☃ & 1 << ☃xxx) != 0 && this.d[☃xxx] != null) {
            amw ☃xxxx = this.d[☃xxx].h();
            System.arraycopy(☃, ☃, ☃xxxx.a(), 0, ☃xxxx.a().length);
            ☃ += ☃xxxx.a().length;
         }
      }

      if (☃x) {
         for (int ☃xxxx = 0; ☃xxxx < this.d.length; ☃xxxx++) {
            if ((☃ & 1 << ☃xxxx) != 0 && this.d[☃xxxx] != null) {
               amw ☃xxxxx = this.d[☃xxxx].i();
               System.arraycopy(☃, ☃, ☃xxxxx.a(), 0, ☃xxxxx.a().length);
               ☃ += ☃xxxxx.a().length;
            }
         }
      }

      if (☃) {
         System.arraycopy(☃, ☃, this.e, 0, this.e.length);
         ☃ += this.e.length;
      }

      for (int ☃xxxxx = 0; ☃xxxxx < this.d.length; ☃xxxxx++) {
         if (this.d[☃xxxxx] != null && (☃ & 1 << ☃xxxxx) != 0) {
            this.d[☃xxxxx].e();
         }
      }

      this.o = true;
      this.n = true;
      this.a();

      for (akw ☃xxxxxx : this.l.values()) {
         ☃xxxxxx.E();
      }
   }

   public ady a(cj var1, aec var2) {
      int ☃ = ☃.n() & 15;
      int ☃x = ☃.p() & 15;
      int ☃xx = this.e[☃x << 4 | ☃] & 255;
      if (☃xx == 255) {
         ady ☃xxx = ☃.a(☃, ady.q);
         ☃xx = ☃xxx.az;
         this.e[☃x << 4 | ☃] = (byte)(☃xx & 0xFF);
      }

      ady ☃xxx = ady.e(☃xx);
      return ☃xxx == null ? ady.q : ☃xxx;
   }

   public byte[] k() {
      return this.e;
   }

   public void a(byte[] var1) {
      if (this.e.length != ☃.length) {
         c.warn("Could not set level chunk biomes, array length is " + ☃.length + " instead of " + this.e.length);
      } else {
         for (int ☃ = 0; ☃ < this.e.length; ☃++) {
            this.e[☃] = ☃[☃];
         }
      }
   }

   public void l() {
      this.v = 0;
   }

   public void m() {
      cj ☃ = new cj(this.a << 4, 0, this.b << 4);

      for (int ☃x = 0; ☃x < 8; ☃x++) {
         if (this.v >= 4096) {
            return;
         }

         int ☃xx = this.v % 16;
         int ☃xxx = this.v / 16 % 16;
         int ☃xxxx = this.v / 256;
         this.v++;

         for (int ☃xxxxx = 0; ☃xxxxx < 16; ☃xxxxx++) {
            cj ☃xxxxxx = ☃.a(☃xxx, (☃xx << 4) + ☃xxxxx, ☃xxxx);
            boolean ☃xxxxxxx = ☃xxxxx == 0 || ☃xxxxx == 15 || ☃xxx == 0 || ☃xxx == 15 || ☃xxxx == 0 || ☃xxxx == 15;
            if (this.d[☃xx] == null && ☃xxxxxxx || this.d[☃xx] != null && this.d[☃xx].b(☃xxx, ☃xxxxx, ☃xxxx).t() == arm.a) {
               for (cq ☃xxxxxxxx : cq.values()) {
                  cj ☃xxxxxxxxx = ☃xxxxxx.a(☃xxxxxxxx);
                  if (this.i.p(☃xxxxxxxxx).c().r() > 0) {
                     this.i.x(☃xxxxxxxxx);
                  }
               }

               this.i.x(☃xxxxxx);
            }
         }
      }
   }

   public void n() {
      this.n = true;
      this.o = true;
      cj ☃ = new cj(this.a << 4, 0, this.b << 4);
      if (!this.i.t.o()) {
         if (this.i.a(☃.a(-1, 0, -1), ☃.a(16, this.i.F(), 16))) {
            label44:
            for (int ☃x = 0; ☃x < 16; ☃x++) {
               for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
                  if (!this.e(☃x, ☃xx)) {
                     this.o = false;
                     break label44;
                  }
               }
            }

            if (this.o) {
               for (cq ☃x : cq.c.a) {
                  int ☃xxx = ☃x.c() == cq.b.a ? 16 : 1;
                  this.i.f(☃.a(☃x, ☃xxx)).a(☃x.d());
               }

               this.y();
            }
         } else {
            this.o = false;
         }
      }
   }

   private void y() {
      for (int ☃ = 0; ☃ < this.g.length; ☃++) {
         this.g[☃] = true;
      }

      this.h(false);
   }

   private void a(cq var1) {
      if (this.n) {
         if (☃ == cq.f) {
            for (int ☃ = 0; ☃ < 16; ☃++) {
               this.e(15, ☃);
            }
         } else if (☃ == cq.e) {
            for (int ☃ = 0; ☃ < 16; ☃++) {
               this.e(0, ☃);
            }
         } else if (☃ == cq.d) {
            for (int ☃ = 0; ☃ < 16; ☃++) {
               this.e(☃, 15);
            }
         } else if (☃ == cq.c) {
            for (int ☃ = 0; ☃ < 16; ☃++) {
               this.e(☃, 0);
            }
         }
      }
   }

   private boolean e(int var1, int var2) {
      int ☃ = this.g();
      boolean ☃x = false;
      boolean ☃xx = false;
      cj.a ☃xxx = new cj.a((this.a << 4) + ☃, 0, (this.b << 4) + ☃);

      for (int ☃xxxx = ☃ + 16 - 1; ☃xxxx > this.i.F() || ☃xxxx > 0 && !☃xx; ☃xxxx--) {
         ☃xxx.c(☃xxx.n(), ☃xxxx, ☃xxx.p());
         int ☃xxxxx = this.b(☃xxx);
         if (☃xxxxx == 255 && ☃xxx.o() < this.i.F()) {
            ☃xx = true;
         }

         if (!☃x && ☃xxxxx > 0) {
            ☃x = true;
         } else if (☃x && ☃xxxxx == 0 && !this.i.x(☃xxx)) {
            return false;
         }
      }

      for (int ☃xxxx = ☃xxx.o(); ☃xxxx > 0; ☃xxxx--) {
         ☃xxx.c(☃xxx.n(), ☃xxxx, ☃xxx.p());
         if (this.a(☃xxx).r() > 0) {
            this.i.x(☃xxx);
         }
      }

      return true;
   }

   public boolean o() {
      return this.h;
   }

   public void c(boolean var1) {
      this.h = ☃;
   }

   public adm p() {
      return this.i;
   }

   public int[] q() {
      return this.j;
   }

   public void a(int[] var1) {
      if (this.j.length != ☃.length) {
         c.warn("Could not set level chunk heightmap, array length is " + ☃.length + " instead of " + this.j.length);
      } else {
         for (int ☃ = 0; ☃ < this.j.length; ☃++) {
            this.j[☃] = ☃[☃];
         }
      }
   }

   public Map<cj, akw> r() {
      return this.l;
   }

   public ne<pk>[] s() {
      return this.m;
   }

   public boolean t() {
      return this.n;
   }

   public void d(boolean var1) {
      this.n = ☃;
   }

   public boolean u() {
      return this.o;
   }

   public void e(boolean var1) {
      this.o = ☃;
   }

   public void f(boolean var1) {
      this.q = ☃;
   }

   public void g(boolean var1) {
      this.r = ☃;
   }

   public void b(long var1) {
      this.s = ☃;
   }

   public int v() {
      return this.t;
   }

   public long w() {
      return this.u;
   }

   public void c(long var1) {
      this.u = ☃;
   }

   public static enum a {
      a,
      b,
      c;
   }
}
