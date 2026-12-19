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
      this.i = snowman;
      this.a = snowman;
      this.b = snowman;
      this.j = new int[256];

      for (int snowman = 0; snowman < this.m.length; snowman++) {
         this.m[snowman] = new ne<>(pk.class);
      }

      Arrays.fill(this.f, -999);
      Arrays.fill(this.e, (byte)-1);
   }

   public amy(adm var1, ans var2, int var3, int var4) {
      this(snowman, snowman, snowman);
      int snowman = 256;
      boolean snowmanx = !snowman.t.o();

      for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
         for (int snowmanxxx = 0; snowmanxxx < 16; snowmanxxx++) {
            for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
               int snowmanxxxxx = snowmanxx * snowman * 16 | snowmanxxx * snowman | snowmanxxxx;
               alz snowmanxxxxxx = snowman.a(snowmanxxxxx);
               if (snowmanxxxxxx.c().t() != arm.a) {
                  int snowmanxxxxxxx = snowmanxxxx >> 4;
                  if (this.d[snowmanxxxxxxx] == null) {
                     this.d[snowmanxxxxxxx] = new amz(snowmanxxxxxxx << 4, snowmanx);
                  }

                  this.d[snowmanxxxxxxx].a(snowmanxx, snowmanxxxx & 15, snowmanxxx, snowmanxxxxxx);
               }
            }
         }
      }
   }

   public boolean a(int var1, int var2) {
      return snowman == this.a && snowman == this.b;
   }

   public int f(cj var1) {
      return this.b(snowman.n() & 15, snowman.p() & 15);
   }

   public int b(int var1, int var2) {
      return this.j[snowman << 4 | snowman];
   }

   public int g() {
      for (int snowman = this.d.length - 1; snowman >= 0; snowman--) {
         if (this.d[snowman] != null) {
            return this.d[snowman].d();
         }
      }

      return 0;
   }

   public amz[] h() {
      return this.d;
   }

   protected void a() {
      int snowman = this.g();
      this.t = Integer.MAX_VALUE;

      for (int snowmanx = 0; snowmanx < 16; snowmanx++) {
         for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
            this.f[snowmanx + (snowmanxx << 4)] = -999;

            for (int snowmanxxx = snowman + 16; snowmanxxx > 0; snowmanxxx--) {
               afh snowmanxxxx = this.f(snowmanx, snowmanxxx - 1, snowmanxx);
               if (snowmanxxxx.p() != 0) {
                  this.j[snowmanxx << 4 | snowmanx] = snowmanxxx;
                  if (snowmanxxx < this.t) {
                     this.t = snowmanxxx;
                  }
                  break;
               }
            }
         }
      }

      this.q = true;
   }

   public void b() {
      int snowman = this.g();
      this.t = Integer.MAX_VALUE;

      for (int snowmanx = 0; snowmanx < 16; snowmanx++) {
         for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
            this.f[snowmanx + (snowmanxx << 4)] = -999;

            for (int snowmanxxx = snowman + 16; snowmanxxx > 0; snowmanxxx--) {
               if (this.e(snowmanx, snowmanxxx - 1, snowmanxx) != 0) {
                  this.j[snowmanxx << 4 | snowmanx] = snowmanxxx;
                  if (snowmanxxx < this.t) {
                     this.t = snowmanxxx;
                  }
                  break;
               }
            }

            if (!this.i.t.o()) {
               int snowmanxxxx = 15;
               int snowmanxxxxx = snowman + 16 - 1;

               while (true) {
                  int snowmanxxxxxx = this.e(snowmanx, snowmanxxxxx, snowmanxx);
                  if (snowmanxxxxxx == 0 && snowmanxxxx != 15) {
                     snowmanxxxxxx = 1;
                  }

                  snowmanxxxx -= snowmanxxxxxx;
                  if (snowmanxxxx > 0) {
                     amz snowmanxxxxxxx = this.d[snowmanxxxxx >> 4];
                     if (snowmanxxxxxxx != null) {
                        snowmanxxxxxxx.a(snowmanx, snowmanxxxxx & 15, snowmanxx, snowmanxxxx);
                        this.i.n(new cj((this.a << 4) + snowmanx, snowmanxxxxx, (this.b << 4) + snowmanxx));
                     }
                  }

                  if (--snowmanxxxxx <= 0 || snowmanxxxx <= 0) {
                     break;
                  }
               }
            }
         }
      }

      this.q = true;
   }

   private void d(int var1, int var2) {
      this.g[snowman + snowman * 16] = true;
      this.k = true;
   }

   private void h(boolean var1) {
      this.i.B.a("recheckGaps");
      if (this.i.a(new cj(this.a * 16 + 8, 0, this.b * 16 + 8), 16)) {
         for (int snowman = 0; snowman < 16; snowman++) {
            for (int snowmanx = 0; snowmanx < 16; snowmanx++) {
               if (this.g[snowman + snowmanx * 16]) {
                  this.g[snowman + snowmanx * 16] = false;
                  int snowmanxx = this.b(snowman, snowmanx);
                  int snowmanxxx = this.a * 16 + snowman;
                  int snowmanxxxx = this.b * 16 + snowmanx;
                  int snowmanxxxxx = Integer.MAX_VALUE;

                  for (cq snowmanxxxxxx : cq.c.a) {
                     snowmanxxxxx = Math.min(snowmanxxxxx, this.i.b(snowmanxxx + snowmanxxxxxx.g(), snowmanxxxx + snowmanxxxxxx.i()));
                  }

                  this.c(snowmanxxx, snowmanxxxx, snowmanxxxxx);

                  for (cq snowmanxxxxxx : cq.c.a) {
                     this.c(snowmanxxx + snowmanxxxxxx.g(), snowmanxxxx + snowmanxxxxxx.i(), snowmanxx);
                  }

                  if (snowman) {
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
      int snowman = this.i.m(new cj(snowman, 0, snowman)).o();
      if (snowman > snowman) {
         this.a(snowman, snowman, snowman, snowman + 1);
      } else if (snowman < snowman) {
         this.a(snowman, snowman, snowman, snowman + 1);
      }
   }

   private void a(int var1, int var2, int var3, int var4) {
      if (snowman > snowman && this.i.a(new cj(snowman, 0, snowman), 16)) {
         for (int snowman = snowman; snowman < snowman; snowman++) {
            this.i.c(ads.a, new cj(snowman, snowman, snowman));
         }

         this.q = true;
      }
   }

   private void d(int var1, int var2, int var3) {
      int snowman = this.j[snowman << 4 | snowman] & 0xFF;
      int snowmanx = snowman;
      if (snowman > snowman) {
         snowmanx = snowman;
      }

      while (snowmanx > 0 && this.e(snowman, snowmanx - 1, snowman) == 0) {
         snowmanx--;
      }

      if (snowmanx != snowman) {
         this.i.a(snowman + this.a * 16, snowman + this.b * 16, snowmanx, snowman);
         this.j[snowman << 4 | snowman] = snowmanx;
         int snowmanxx = this.a * 16 + snowman;
         int snowmanxxx = this.b * 16 + snowman;
         if (!this.i.t.o()) {
            if (snowmanx < snowman) {
               for (int snowmanxxxx = snowmanx; snowmanxxxx < snowman; snowmanxxxx++) {
                  amz snowmanxxxxx = this.d[snowmanxxxx >> 4];
                  if (snowmanxxxxx != null) {
                     snowmanxxxxx.a(snowman, snowmanxxxx & 15, snowman, 15);
                     this.i.n(new cj((this.a << 4) + snowman, snowmanxxxx, (this.b << 4) + snowman));
                  }
               }
            } else {
               for (int snowmanxxxxx = snowman; snowmanxxxxx < snowmanx; snowmanxxxxx++) {
                  amz snowmanxxxxxx = this.d[snowmanxxxxx >> 4];
                  if (snowmanxxxxxx != null) {
                     snowmanxxxxxx.a(snowman, snowmanxxxxx & 15, snowman, 0);
                     this.i.n(new cj((this.a << 4) + snowman, snowmanxxxxx, (this.b << 4) + snowman));
                  }
               }
            }

            int snowmanxxxxxx = 15;

            while (snowmanx > 0 && snowmanxxxxxx > 0) {
               int snowmanxxxxxxx = this.e(snowman, --snowmanx, snowman);
               if (snowmanxxxxxxx == 0) {
                  snowmanxxxxxxx = 1;
               }

               snowmanxxxxxx -= snowmanxxxxxxx;
               if (snowmanxxxxxx < 0) {
                  snowmanxxxxxx = 0;
               }

               amz snowmanxxxxxxxx = this.d[snowmanx >> 4];
               if (snowmanxxxxxxxx != null) {
                  snowmanxxxxxxxx.a(snowman, snowmanx & 15, snowman, snowmanxxxxxx);
               }
            }
         }

         int snowmanxxxxxx = this.j[snowman << 4 | snowman];
         int snowmanxxxxxxxx = snowman;
         int snowmanxxxxxxxxx = snowmanxxxxxx;
         if (snowmanxxxxxx < snowman) {
            snowmanxxxxxxxx = snowmanxxxxxx;
            snowmanxxxxxxxxx = snowman;
         }

         if (snowmanxxxxxx < this.t) {
            this.t = snowmanxxxxxx;
         }

         if (!this.i.t.o()) {
            for (cq snowmanxxxxxxxxxx : cq.c.a) {
               this.a(snowmanxx + snowmanxxxxxxxxxx.g(), snowmanxxx + snowmanxxxxxxxxxx.i(), snowmanxxxxxxxx, snowmanxxxxxxxxx);
            }

            this.a(snowmanxx, snowmanxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx);
         }

         this.q = true;
      }
   }

   public int b(cj var1) {
      return this.a(snowman).p();
   }

   private int e(int var1, int var2, int var3) {
      return this.f(snowman, snowman, snowman).p();
   }

   private afh f(int var1, int var2, int var3) {
      afh snowman = afi.a;
      if (snowman >= 0 && snowman >> 4 < this.d.length) {
         amz snowmanx = this.d[snowman >> 4];
         if (snowmanx != null) {
            try {
               snowman = snowmanx.b(snowman, snowman & 15, snowman);
            } catch (Throwable var8) {
               b snowmanxx = b.a(var8, "Getting block");
               throw new e(snowmanxx);
            }
         }
      }

      return snowman;
   }

   public afh a(final int var1, final int var2, final int var3) {
      try {
         return this.f(snowman & 15, snowman, snowman & 15);
      } catch (e var6) {
         c snowman = var6.a().a("Block being got");
         snowman.a("Location", new Callable<String>() {
            public String a() throws Exception {
               return c.a(new cj(amy.this.a * 16 + snowman, snowman, amy.this.b * 16 + snowman));
            }
         });
         throw var6;
      }
   }

   public afh a(final cj var1) {
      try {
         return this.f(snowman.n() & 15, snowman.o(), snowman.p() & 15);
      } catch (e var4) {
         c snowman = var4.a().a("Block being got");
         snowman.a("Location", new Callable<String>() {
            public String a() throws Exception {
               return c.a(snowman);
            }
         });
         throw var4;
      }
   }

   public alz g(final cj var1) {
      if (this.i.G() == adr.g) {
         alz snowman = null;
         if (snowman.o() == 60) {
            snowman = afi.cv.Q();
         }

         if (snowman.o() == 70) {
            snowman = anu.b(snowman.n(), snowman.p());
         }

         return snowman == null ? afi.a.Q() : snowman;
      } else {
         try {
            if (snowman.o() >= 0 && snowman.o() >> 4 < this.d.length) {
               amz snowmanx = this.d[snowman.o() >> 4];
               if (snowmanx != null) {
                  int snowmanxx = snowman.n() & 15;
                  int snowmanxxx = snowman.o() & 15;
                  int snowmanxxxx = snowman.p() & 15;
                  return snowmanx.a(snowmanxx, snowmanxxx, snowmanxxxx);
               }
            }

            return afi.a.Q();
         } catch (Throwable var6) {
            b snowmanx = b.a(var6, "Getting block state");
            c snowmanxx = snowmanx.a("Block being got");
            snowmanxx.a("Location", new Callable<String>() {
               public String a() throws Exception {
                  return c.a(snowman);
               }
            });
            throw new e(snowmanx);
         }
      }
   }

   private int g(int var1, int var2, int var3) {
      if (snowman >> 4 >= this.d.length) {
         return 0;
      } else {
         amz snowman = this.d[snowman >> 4];
         return snowman != null ? snowman.c(snowman, snowman & 15, snowman) : 0;
      }
   }

   public int c(cj var1) {
      return this.g(snowman.n() & 15, snowman.o(), snowman.p() & 15);
   }

   public alz a(cj var1, alz var2) {
      int snowman = snowman.n() & 15;
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p() & 15;
      int snowmanxxx = snowmanxx << 4 | snowman;
      if (snowmanx >= this.f[snowmanxxx] - 1) {
         this.f[snowmanxxx] = -999;
      }

      int snowmanxxxx = this.j[snowmanxxx];
      alz snowmanxxxxx = this.g(snowman);
      if (snowmanxxxxx == snowman) {
         return null;
      } else {
         afh snowmanxxxxxx = snowman.c();
         afh snowmanxxxxxxx = snowmanxxxxx.c();
         amz snowmanxxxxxxxx = this.d[snowmanx >> 4];
         boolean snowmanxxxxxxxxx = false;
         if (snowmanxxxxxxxx == null) {
            if (snowmanxxxxxx == afi.a) {
               return null;
            }

            snowmanxxxxxxxx = this.d[snowmanx >> 4] = new amz(snowmanx >> 4 << 4, !this.i.t.o());
            snowmanxxxxxxxxx = snowmanx >= snowmanxxxx;
         }

         snowmanxxxxxxxx.a(snowman, snowmanx & 15, snowmanxx, snowman);
         if (snowmanxxxxxxx != snowmanxxxxxx) {
            if (!this.i.D) {
               snowmanxxxxxxx.b(this.i, snowman, snowmanxxxxx);
            } else if (snowmanxxxxxxx instanceof agq) {
               this.i.t(snowman);
            }
         }

         if (snowmanxxxxxxxx.b(snowman, snowmanx & 15, snowmanxx) != snowmanxxxxxx) {
            return null;
         } else {
            if (snowmanxxxxxxxxx) {
               this.b();
            } else {
               int snowmanxxxxxxxxxx = snowmanxxxxxx.p();
               int snowmanxxxxxxxxxxx = snowmanxxxxxxx.p();
               if (snowmanxxxxxxxxxx > 0) {
                  if (snowmanx >= snowmanxxxx) {
                     this.d(snowman, snowmanx + 1, snowmanxx);
                  }
               } else if (snowmanx == snowmanxxxx - 1) {
                  this.d(snowman, snowmanx, snowmanxx);
               }

               if (snowmanxxxxxxxxxx != snowmanxxxxxxxxxxx && (snowmanxxxxxxxxxx < snowmanxxxxxxxxxxx || this.a(ads.a, snowman) > 0 || this.a(ads.b, snowman) > 0)) {
                  this.d(snowman, snowmanxx);
               }
            }

            if (snowmanxxxxxxx instanceof agq) {
               akw snowmanxxxxxxxxxxxx = this.a(snowman, amy.a.c);
               if (snowmanxxxxxxxxxxxx != null) {
                  snowmanxxxxxxxxxxxx.E();
               }
            }

            if (!this.i.D && snowmanxxxxxxx != snowmanxxxxxx) {
               snowmanxxxxxx.c(this.i, snowman, snowman);
            }

            if (snowmanxxxxxx instanceof agq) {
               akw snowmanxxxxxxxxxxxx = this.a(snowman, amy.a.c);
               if (snowmanxxxxxxxxxxxx == null) {
                  snowmanxxxxxxxxxxxx = ((agq)snowmanxxxxxx).a(this.i, snowmanxxxxxx.c(snowman));
                  this.i.a(snowman, snowmanxxxxxxxxxxxx);
               }

               if (snowmanxxxxxxxxxxxx != null) {
                  snowmanxxxxxxxxxxxx.E();
               }
            }

            this.q = true;
            return snowmanxxxxx;
         }
      }
   }

   public int a(ads var1, cj var2) {
      int snowman = snowman.n() & 15;
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p() & 15;
      amz snowmanxxx = this.d[snowmanx >> 4];
      if (snowmanxxx == null) {
         return this.d(snowman) ? snowman.c : 0;
      } else if (snowman == ads.a) {
         return this.i.t.o() ? 0 : snowmanxxx.d(snowman, snowmanx & 15, snowmanxx);
      } else {
         return snowman == ads.b ? snowmanxxx.e(snowman, snowmanx & 15, snowmanxx) : snowman.c;
      }
   }

   public void a(ads var1, cj var2, int var3) {
      int snowman = snowman.n() & 15;
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p() & 15;
      amz snowmanxxx = this.d[snowmanx >> 4];
      if (snowmanxxx == null) {
         snowmanxxx = this.d[snowmanx >> 4] = new amz(snowmanx >> 4 << 4, !this.i.t.o());
         this.b();
      }

      this.q = true;
      if (snowman == ads.a) {
         if (!this.i.t.o()) {
            snowmanxxx.a(snowman, snowmanx & 15, snowmanxx, snowman);
         }
      } else if (snowman == ads.b) {
         snowmanxxx.b(snowman, snowmanx & 15, snowmanxx, snowman);
      }
   }

   public int a(cj var1, int var2) {
      int snowman = snowman.n() & 15;
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p() & 15;
      amz snowmanxxx = this.d[snowmanx >> 4];
      if (snowmanxxx == null) {
         return !this.i.t.o() && snowman < ads.a.c ? ads.a.c - snowman : 0;
      } else {
         int snowmanxxxx = this.i.t.o() ? 0 : snowmanxxx.d(snowman, snowmanx & 15, snowmanxx);
         snowmanxxxx -= snowman;
         int snowmanxxxxx = snowmanxxx.e(snowman, snowmanx & 15, snowmanxx);
         if (snowmanxxxxx > snowmanxxxx) {
            snowmanxxxx = snowmanxxxxx;
         }

         return snowmanxxxx;
      }
   }

   public void a(pk var1) {
      this.r = true;
      int snowman = ns.c(snowman.s / 16.0);
      int snowmanx = ns.c(snowman.u / 16.0);
      if (snowman != this.a || snowmanx != this.b) {
         c.warn("Wrong location! (" + snowman + ", " + snowmanx + ") should be (" + this.a + ", " + this.b + "), " + snowman, new Object[]{snowman});
         snowman.J();
      }

      int snowmanxx = ns.c(snowman.t / 16.0);
      if (snowmanxx < 0) {
         snowmanxx = 0;
      }

      if (snowmanxx >= this.m.length) {
         snowmanxx = this.m.length - 1;
      }

      snowman.ad = true;
      snowman.ae = this.a;
      snowman.af = snowmanxx;
      snowman.ag = this.b;
      this.m[snowmanxx].add(snowman);
   }

   public void b(pk var1) {
      this.a(snowman, snowman.af);
   }

   public void a(pk var1, int var2) {
      if (snowman < 0) {
         snowman = 0;
      }

      if (snowman >= this.m.length) {
         snowman = this.m.length - 1;
      }

      this.m[snowman].remove(snowman);
   }

   public boolean d(cj var1) {
      int snowman = snowman.n() & 15;
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p() & 15;
      return snowmanx >= this.j[snowmanxx << 4 | snowman];
   }

   private akw i(cj var1) {
      afh snowman = this.a(snowman);
      return !snowman.z() ? null : ((agq)snowman).a(this.i, this.c(snowman));
   }

   public akw a(cj var1, amy.a var2) {
      akw snowman = this.l.get(snowman);
      if (snowman == null) {
         if (snowman == amy.a.a) {
            snowman = this.i(snowman);
            this.i.a(snowman, snowman);
         } else if (snowman == amy.a.b) {
            this.w.add(snowman);
         }
      } else if (snowman.x()) {
         this.l.remove(snowman);
         return null;
      }

      return snowman;
   }

   public void a(akw var1) {
      this.a(snowman.v(), snowman);
      if (this.h) {
         this.i.a(snowman);
      }
   }

   public void a(cj var1, akw var2) {
      snowman.a(this.i);
      snowman.a(snowman);
      if (this.a(snowman) instanceof agq) {
         if (this.l.containsKey(snowman)) {
            this.l.get(snowman).y();
         }

         snowman.D();
         this.l.put(snowman, snowman);
      }
   }

   public void e(cj var1) {
      if (this.h) {
         akw snowman = this.l.remove(snowman);
         if (snowman != null) {
            snowman.y();
         }
      }
   }

   public void c() {
      this.h = true;
      this.i.a(this.l.values());

      for (int snowman = 0; snowman < this.m.length; snowman++) {
         for (pk snowmanx : this.m[snowman]) {
            snowmanx.ah();
         }

         this.i.b(this.m[snowman]);
      }
   }

   public void d() {
      this.h = false;

      for (akw snowman : this.l.values()) {
         this.i.b(snowman);
      }

      for (int snowman = 0; snowman < this.m.length; snowman++) {
         this.i.c(this.m[snowman]);
      }
   }

   public void e() {
      this.q = true;
   }

   public void a(pk var1, aug var2, List<pk> var3, Predicate<? super pk> var4) {
      int snowman = ns.c((snowman.b - 2.0) / 16.0);
      int snowmanx = ns.c((snowman.e + 2.0) / 16.0);
      snowman = ns.a(snowman, 0, this.m.length - 1);
      snowmanx = ns.a(snowmanx, 0, this.m.length - 1);

      for (int snowmanxx = snowman; snowmanxx <= snowmanx; snowmanxx++) {
         if (!this.m[snowmanxx].isEmpty()) {
            for (pk snowmanxxx : this.m[snowmanxx]) {
               if (snowmanxxx.aR().b(snowman) && snowmanxxx != snowman) {
                  if (snowman == null || snowman.apply(snowmanxxx)) {
                     snowman.add(snowmanxxx);
                  }

                  pk[] snowmanxxxx = snowmanxxx.aB();
                  if (snowmanxxxx != null) {
                     for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxxx.length; snowmanxxxxx++) {
                        snowmanxxx = snowmanxxxx[snowmanxxxxx];
                        if (snowmanxxx != snowman && snowmanxxx.aR().b(snowman) && (snowman == null || snowman.apply(snowmanxxx))) {
                           snowman.add(snowmanxxx);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public <T extends pk> void a(Class<? extends T> var1, aug var2, List<T> var3, Predicate<? super T> var4) {
      int snowman = ns.c((snowman.b - 2.0) / 16.0);
      int snowmanx = ns.c((snowman.e + 2.0) / 16.0);
      snowman = ns.a(snowman, 0, this.m.length - 1);
      snowmanx = ns.a(snowmanx, 0, this.m.length - 1);

      for (int snowmanxx = snowman; snowmanxx <= snowmanx; snowmanxx++) {
         for (T snowmanxxx : this.m[snowmanxx].c(snowman)) {
            if (snowmanxxx.aR().b(snowman) && (snowman == null || snowman.apply(snowmanxxx))) {
               snowman.add(snowmanxxx);
            }
         }
      }
   }

   public boolean a(boolean var1) {
      if (snowman) {
         if (this.r && this.i.K() != this.s || this.q) {
            return true;
         }
      } else if (this.r && this.i.K() >= this.s + 600L) {
         return true;
      }

      return this.q;
   }

   public Random a(long var1) {
      return new Random(this.i.J() + this.a * this.a * 4987142 + this.a * 5947611 + this.b * this.b * 4392871L + this.b * 389711 ^ snowman);
   }

   public boolean f() {
      return false;
   }

   public void a(amv var1, amv var2, int var3, int var4) {
      boolean snowman = snowman.a(snowman, snowman - 1);
      boolean snowmanx = snowman.a(snowman + 1, snowman);
      boolean snowmanxx = snowman.a(snowman, snowman + 1);
      boolean snowmanxxx = snowman.a(snowman - 1, snowman);
      boolean snowmanxxxx = snowman.a(snowman - 1, snowman - 1);
      boolean snowmanxxxxx = snowman.a(snowman + 1, snowman + 1);
      boolean snowmanxxxxxx = snowman.a(snowman - 1, snowman + 1);
      boolean snowmanxxxxxxx = snowman.a(snowman + 1, snowman - 1);
      if (snowmanx && snowmanxx && snowmanxxxxx) {
         if (!this.n) {
            snowman.a(snowman, snowman, snowman);
         } else {
            snowman.a(snowman, this, snowman, snowman);
         }
      }

      if (snowmanxxx && snowmanxx && snowmanxxxxxx) {
         amy snowmanxxxxxxxx = snowman.d(snowman - 1, snowman);
         if (!snowmanxxxxxxxx.n) {
            snowman.a(snowman, snowman - 1, snowman);
         } else {
            snowman.a(snowman, snowmanxxxxxxxx, snowman - 1, snowman);
         }
      }

      if (snowman && snowmanx && snowmanxxxxxxx) {
         amy snowmanxxxxxxxx = snowman.d(snowman, snowman - 1);
         if (!snowmanxxxxxxxx.n) {
            snowman.a(snowman, snowman, snowman - 1);
         } else {
            snowman.a(snowman, snowmanxxxxxxxx, snowman, snowman - 1);
         }
      }

      if (snowmanxxxx && snowman && snowmanxxx) {
         amy snowmanxxxxxxxx = snowman.d(snowman - 1, snowman - 1);
         if (!snowmanxxxxxxxx.n) {
            snowman.a(snowman, snowman - 1, snowman - 1);
         } else {
            snowman.a(snowman, snowmanxxxxxxxx, snowman - 1, snowman - 1);
         }
      }
   }

   public cj h(cj var1) {
      int snowman = snowman.n() & 15;
      int snowmanx = snowman.p() & 15;
      int snowmanxx = snowman | snowmanx << 4;
      cj snowmanxxx = new cj(snowman.n(), this.f[snowmanxx], snowman.p());
      if (snowmanxxx.o() == -999) {
         int snowmanxxxx = this.g() + 15;
         snowmanxxx = new cj(snowman.n(), snowmanxxxx, snowman.p());
         int snowmanxxxxx = -1;

         while (snowmanxxx.o() > 0 && snowmanxxxxx == -1) {
            afh snowmanxxxxxx = this.a(snowmanxxx);
            arm snowmanxxxxxxx = snowmanxxxxxx.t();
            if (!snowmanxxxxxxx.c() && !snowmanxxxxxxx.d()) {
               snowmanxxx = snowmanxxx.b();
            } else {
               snowmanxxxxx = snowmanxxx.o() + 1;
            }
         }

         this.f[snowmanxx] = snowmanxxxxx;
      }

      return new cj(snowman.n(), this.f[snowmanxx], snowman.p());
   }

   public void b(boolean var1) {
      if (this.k && !this.i.t.o() && !snowman) {
         this.h(this.i.D);
      }

      this.p = true;
      if (!this.o && this.n) {
         this.n();
      }

      while (!this.w.isEmpty()) {
         cj snowman = this.w.poll();
         if (this.a(snowman, amy.a.c) == null && this.a(snowman).z()) {
            akw snowmanx = this.i(snowman);
            this.i.a(snowman, snowmanx);
            this.i.b(snowman, snowman);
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
      if (snowman < 0) {
         snowman = 0;
      }

      if (snowman >= 256) {
         snowman = 255;
      }

      for (int snowman = snowman; snowman <= snowman; snowman += 16) {
         amz snowmanx = this.d[snowman >> 4];
         if (snowmanx != null && !snowmanx.a()) {
            return false;
         }
      }

      return true;
   }

   public void a(amz[] var1) {
      if (this.d.length != snowman.length) {
         c.warn("Could not set level chunk sections, array length is " + snowman.length + " instead of " + this.d.length);
      } else {
         for (int snowman = 0; snowman < this.d.length; snowman++) {
            this.d[snowman] = snowman[snowman];
         }
      }
   }

   public void a(byte[] var1, int var2, boolean var3) {
      int snowman = 0;
      boolean snowmanx = !this.i.t.o();

      for (int snowmanxx = 0; snowmanxx < this.d.length; snowmanxx++) {
         if ((snowman & 1 << snowmanxx) != 0) {
            if (this.d[snowmanxx] == null) {
               this.d[snowmanxx] = new amz(snowmanxx << 4, snowmanx);
            }

            char[] snowmanxxx = this.d[snowmanxx].g();

            for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx.length; snowmanxxxx++) {
               snowmanxxx[snowmanxxxx] = (char)((snowman[snowman + 1] & 255) << 8 | snowman[snowman] & 255);
               snowman += 2;
            }
         } else if (snowman && this.d[snowmanxx] != null) {
            this.d[snowmanxx] = null;
         }
      }

      for (int snowmanxxx = 0; snowmanxxx < this.d.length; snowmanxxx++) {
         if ((snowman & 1 << snowmanxxx) != 0 && this.d[snowmanxxx] != null) {
            amw snowmanxxxx = this.d[snowmanxxx].h();
            System.arraycopy(snowman, snowman, snowmanxxxx.a(), 0, snowmanxxxx.a().length);
            snowman += snowmanxxxx.a().length;
         }
      }

      if (snowmanx) {
         for (int snowmanxxxx = 0; snowmanxxxx < this.d.length; snowmanxxxx++) {
            if ((snowman & 1 << snowmanxxxx) != 0 && this.d[snowmanxxxx] != null) {
               amw snowmanxxxxx = this.d[snowmanxxxx].i();
               System.arraycopy(snowman, snowman, snowmanxxxxx.a(), 0, snowmanxxxxx.a().length);
               snowman += snowmanxxxxx.a().length;
            }
         }
      }

      if (snowman) {
         System.arraycopy(snowman, snowman, this.e, 0, this.e.length);
         snowman += this.e.length;
      }

      for (int snowmanxxxxx = 0; snowmanxxxxx < this.d.length; snowmanxxxxx++) {
         if (this.d[snowmanxxxxx] != null && (snowman & 1 << snowmanxxxxx) != 0) {
            this.d[snowmanxxxxx].e();
         }
      }

      this.o = true;
      this.n = true;
      this.a();

      for (akw snowmanxxxxxx : this.l.values()) {
         snowmanxxxxxx.E();
      }
   }

   public ady a(cj var1, aec var2) {
      int snowman = snowman.n() & 15;
      int snowmanx = snowman.p() & 15;
      int snowmanxx = this.e[snowmanx << 4 | snowman] & 255;
      if (snowmanxx == 255) {
         ady snowmanxxx = snowman.a(snowman, ady.q);
         snowmanxx = snowmanxxx.az;
         this.e[snowmanx << 4 | snowman] = (byte)(snowmanxx & 0xFF);
      }

      ady snowmanxxx = ady.e(snowmanxx);
      return snowmanxxx == null ? ady.q : snowmanxxx;
   }

   public byte[] k() {
      return this.e;
   }

   public void a(byte[] var1) {
      if (this.e.length != snowman.length) {
         c.warn("Could not set level chunk biomes, array length is " + snowman.length + " instead of " + this.e.length);
      } else {
         for (int snowman = 0; snowman < this.e.length; snowman++) {
            this.e[snowman] = snowman[snowman];
         }
      }
   }

   public void l() {
      this.v = 0;
   }

   public void m() {
      cj snowman = new cj(this.a << 4, 0, this.b << 4);

      for (int snowmanx = 0; snowmanx < 8; snowmanx++) {
         if (this.v >= 4096) {
            return;
         }

         int snowmanxx = this.v % 16;
         int snowmanxxx = this.v / 16 % 16;
         int snowmanxxxx = this.v / 256;
         this.v++;

         for (int snowmanxxxxx = 0; snowmanxxxxx < 16; snowmanxxxxx++) {
            cj snowmanxxxxxx = snowman.a(snowmanxxx, (snowmanxx << 4) + snowmanxxxxx, snowmanxxxx);
            boolean snowmanxxxxxxx = snowmanxxxxx == 0 || snowmanxxxxx == 15 || snowmanxxx == 0 || snowmanxxx == 15 || snowmanxxxx == 0 || snowmanxxxx == 15;
            if (this.d[snowmanxx] == null && snowmanxxxxxxx || this.d[snowmanxx] != null && this.d[snowmanxx].b(snowmanxxx, snowmanxxxxx, snowmanxxxx).t() == arm.a) {
               for (cq snowmanxxxxxxxx : cq.values()) {
                  cj snowmanxxxxxxxxx = snowmanxxxxxx.a(snowmanxxxxxxxx);
                  if (this.i.p(snowmanxxxxxxxxx).c().r() > 0) {
                     this.i.x(snowmanxxxxxxxxx);
                  }
               }

               this.i.x(snowmanxxxxxx);
            }
         }
      }
   }

   public void n() {
      this.n = true;
      this.o = true;
      cj snowman = new cj(this.a << 4, 0, this.b << 4);
      if (!this.i.t.o()) {
         if (this.i.a(snowman.a(-1, 0, -1), snowman.a(16, this.i.F(), 16))) {
            label44:
            for (int snowmanx = 0; snowmanx < 16; snowmanx++) {
               for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
                  if (!this.e(snowmanx, snowmanxx)) {
                     this.o = false;
                     break label44;
                  }
               }
            }

            if (this.o) {
               for (cq snowmanx : cq.c.a) {
                  int snowmanxxx = snowmanx.c() == cq.b.a ? 16 : 1;
                  this.i.f(snowman.a(snowmanx, snowmanxxx)).a(snowmanx.d());
               }

               this.y();
            }
         } else {
            this.o = false;
         }
      }
   }

   private void y() {
      for (int snowman = 0; snowman < this.g.length; snowman++) {
         this.g[snowman] = true;
      }

      this.h(false);
   }

   private void a(cq var1) {
      if (this.n) {
         if (snowman == cq.f) {
            for (int snowman = 0; snowman < 16; snowman++) {
               this.e(15, snowman);
            }
         } else if (snowman == cq.e) {
            for (int snowman = 0; snowman < 16; snowman++) {
               this.e(0, snowman);
            }
         } else if (snowman == cq.d) {
            for (int snowman = 0; snowman < 16; snowman++) {
               this.e(snowman, 15);
            }
         } else if (snowman == cq.c) {
            for (int snowman = 0; snowman < 16; snowman++) {
               this.e(snowman, 0);
            }
         }
      }
   }

   private boolean e(int var1, int var2) {
      int snowman = this.g();
      boolean snowmanx = false;
      boolean snowmanxx = false;
      cj.a snowmanxxx = new cj.a((this.a << 4) + snowman, 0, (this.b << 4) + snowman);

      for (int snowmanxxxx = snowman + 16 - 1; snowmanxxxx > this.i.F() || snowmanxxxx > 0 && !snowmanxx; snowmanxxxx--) {
         snowmanxxx.c(snowmanxxx.n(), snowmanxxxx, snowmanxxx.p());
         int snowmanxxxxx = this.b(snowmanxxx);
         if (snowmanxxxxx == 255 && snowmanxxx.o() < this.i.F()) {
            snowmanxx = true;
         }

         if (!snowmanx && snowmanxxxxx > 0) {
            snowmanx = true;
         } else if (snowmanx && snowmanxxxxx == 0 && !this.i.x(snowmanxxx)) {
            return false;
         }
      }

      for (int snowmanxxxx = snowmanxxx.o(); snowmanxxxx > 0; snowmanxxxx--) {
         snowmanxxx.c(snowmanxxx.n(), snowmanxxxx, snowmanxxx.p());
         if (this.a(snowmanxxx).r() > 0) {
            this.i.x(snowmanxxx);
         }
      }

      return true;
   }

   public boolean o() {
      return this.h;
   }

   public void c(boolean var1) {
      this.h = snowman;
   }

   public adm p() {
      return this.i;
   }

   public int[] q() {
      return this.j;
   }

   public void a(int[] var1) {
      if (this.j.length != snowman.length) {
         c.warn("Could not set level chunk heightmap, array length is " + snowman.length + " instead of " + this.j.length);
      } else {
         for (int snowman = 0; snowman < this.j.length; snowman++) {
            this.j[snowman] = snowman[snowman];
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
      this.n = snowman;
   }

   public boolean u() {
      return this.o;
   }

   public void e(boolean var1) {
      this.o = snowman;
   }

   public void f(boolean var1) {
      this.q = snowman;
   }

   public void g(boolean var1) {
      this.r = snowman;
   }

   public void b(long var1) {
      this.s = snowman;
   }

   public int v() {
      return this.t;
   }

   public long w() {
      return this.u;
   }

   public void c(long var1) {
      this.u = snowman;
   }

   public static enum a {
      a,
      b,
      c;
   }
}
