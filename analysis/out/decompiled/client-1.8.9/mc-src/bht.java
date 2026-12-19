import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.nio.FloatBuffer;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

public class bht {
   private adm d;
   private final bfr e;
   public static int a;
   private cj f;
   public bhq b = bhq.a;
   private final ReentrantLock g = new ReentrantLock();
   private final ReentrantLock h = new ReentrantLock();
   private bhn i = null;
   private final Set<akw> j = Sets.newHashSet();
   private final int k;
   private final FloatBuffer l = avd.h(16);
   private final bmt[] m = new bmt[adf.values().length];
   public aug c;
   private int n = -1;
   private boolean o = true;
   private EnumMap<cq, cj> p = Maps.newEnumMap(cq.class);

   public bht(adm var1, bfr var2, cj var3, int var4) {
      this.d = ☃;
      this.e = ☃;
      this.k = ☃;
      if (!☃.equals(this.j())) {
         this.a(☃);
      }

      if (bqs.f()) {
         for (int ☃ = 0; ☃ < adf.values().length; ☃++) {
            this.m[☃] = new bmt(bms.a);
         }
      }
   }

   public boolean a(int var1) {
      if (this.n == ☃) {
         return false;
      } else {
         this.n = ☃;
         return true;
      }
   }

   public bmt b(int var1) {
      return this.m[☃];
   }

   public void a(cj var1) {
      this.h();
      this.f = ☃;
      this.c = new aug(☃, ☃.a(16, 16, 16));

      for (cq ☃ : cq.values()) {
         this.p.put(☃, ☃.a(☃, 16));
      }

      this.m();
   }

   public void a(float var1, float var2, float var3, bhn var4) {
      bhq ☃ = ☃.c();
      if (☃.c() != null && !☃.b(adf.d)) {
         this.a(☃.d().a(adf.d), this.f);
         ☃.d().a(adf.d).a(☃.c());
         this.a(adf.d, ☃, ☃, ☃, ☃.d().a(adf.d), ☃);
      }
   }

   public void b(float var1, float var2, float var3, bhn var4) {
      bhq ☃ = new bhq();
      int ☃x = 1;
      cj ☃xx = this.f;
      cj ☃xxx = ☃xx.a(15, 15, 15);
      ☃.f().lock();

      adq ☃xxxx;
      try {
         if (☃.a() != bhn.a.b) {
            return;
         }

         ☃xxxx = new bff(this.d, ☃xx.a(-1, -1, -1), ☃xxx.a(1, 1, 1), 1);
         ☃.a(☃);
      } finally {
         ☃.f().unlock();
      }

      bhw var10 = new bhw();
      HashSet var11 = Sets.newHashSet();
      if (!☃xxxx.W()) {
         a++;
         boolean[] ☃xxxxx = new boolean[adf.values().length];
         bgd ☃xxxxxx = ave.A().ae();

         for (cj.a ☃xxxxxxx : cj.b(☃xx, ☃xxx)) {
            alz ☃xxxxxxxx = ☃xxxx.p(☃xxxxxxx);
            afh ☃xxxxxxxxx = ☃xxxxxxxx.c();
            if (☃xxxxxxxxx.c()) {
               var10.a(☃xxxxxxx);
            }

            if (☃xxxxxxxxx.z()) {
               akw ☃xxxxxxxxxx = ☃xxxx.s(new cj(☃xxxxxxx));
               bhd<akw> ☃xxxxxxxxxxx = bhc.a.b(☃xxxxxxxxxx);
               if (☃xxxxxxxxxx != null && ☃xxxxxxxxxxx != null) {
                  ☃.a(☃xxxxxxxxxx);
                  if (☃xxxxxxxxxxx.a()) {
                     var11.add(☃xxxxxxxxxx);
                  }
               }
            }

            adf ☃xxxxxxxxxx = ☃xxxxxxxxx.m();
            int ☃xxxxxxxxxxx = ☃xxxxxxxxxx.ordinal();
            if (☃xxxxxxxxx.b() != -1) {
               bfd ☃xxxxxxxxxxxx = ☃.d().a(☃xxxxxxxxxxx);
               if (!☃.d(☃xxxxxxxxxx)) {
                  ☃.c(☃xxxxxxxxxx);
                  this.a(☃xxxxxxxxxxxx, ☃xx);
               }

               ☃xxxxx[☃xxxxxxxxxxx] |= ☃xxxxxx.a(☃xxxxxxxx, ☃xxxxxxx, ☃xxxx, ☃xxxxxxxxxxxx);
            }
         }

         for (adf ☃xxxxxxx : adf.values()) {
            if (☃xxxxx[☃xxxxxxx.ordinal()]) {
               ☃.a(☃xxxxxxx);
            }

            if (☃.d(☃xxxxxxx)) {
               this.a(☃xxxxxxx, ☃, ☃, ☃, ☃.d().a(☃xxxxxxx), ☃);
            }
         }
      }

      ☃.a(var10.a());
      this.g.lock();

      try {
         Set<akw> ☃xxxxx = Sets.newHashSet(var11);
         Set<akw> ☃xxxxxx = Sets.newHashSet(this.j);
         ☃xxxxx.removeAll(this.j);
         ☃xxxxxx.removeAll(var11);
         this.j.clear();
         this.j.addAll(var11);
         this.e.a(☃xxxxxx, ☃xxxxx);
      } finally {
         this.g.unlock();
      }
   }

   protected void b() {
      this.g.lock();

      try {
         if (this.i != null && this.i.a() != bhn.a.d) {
            this.i.e();
            this.i = null;
         }
      } finally {
         this.g.unlock();
      }
   }

   public ReentrantLock c() {
      return this.g;
   }

   public bhn d() {
      this.g.lock();

      bhn var1;
      try {
         this.b();
         this.i = new bhn(this, bhn.b.a);
         var1 = this.i;
      } finally {
         this.g.unlock();
      }

      return var1;
   }

   public bhn e() {
      this.g.lock();

      Object var1;
      try {
         if (this.i == null || this.i.a() != bhn.a.a) {
            if (this.i != null && this.i.a() != bhn.a.d) {
               this.i.e();
               this.i = null;
            }

            this.i = new bhn(this, bhn.b.b);
            this.i.a(this.b);
            return this.i;
         }

         var1 = null;
      } finally {
         this.g.unlock();
      }

      return (bhn)var1;
   }

   private void a(bfd var1, cj var2) {
      ☃.a(7, bms.a);
      ☃.c((double)(-☃.n()), (double)(-☃.o()), (double)(-☃.p()));
   }

   private void a(adf var1, float var2, float var3, float var4, bfd var5, bhq var6) {
      if (☃ == adf.d && !☃.b(☃)) {
         ☃.a(☃, ☃, ☃);
         ☃.a(☃.a());
      }

      ☃.e();
   }

   private void m() {
      bfl.E();
      bfl.D();
      float ☃ = 1.000001F;
      bfl.b(-8.0F, -8.0F, -8.0F);
      bfl.a(☃, ☃, ☃);
      bfl.b(8.0F, 8.0F, 8.0F);
      bfl.a(2982, this.l);
      bfl.F();
   }

   public void f() {
      bfl.a(this.l);
   }

   public bhq g() {
      return this.b;
   }

   public void a(bhq var1) {
      this.h.lock();

      try {
         this.b = ☃;
      } finally {
         this.h.unlock();
      }
   }

   public void h() {
      this.b();
      this.b = bhq.a;
   }

   public void a() {
      this.h();
      this.d = null;

      for (int ☃ = 0; ☃ < adf.values().length; ☃++) {
         if (this.m[☃] != null) {
            this.m[☃].c();
         }
      }
   }

   public cj j() {
      return this.f;
   }

   public void a(boolean var1) {
      this.o = ☃;
   }

   public boolean l() {
      return this.o;
   }

   public cj a(cq var1) {
      return this.p.get(☃);
   }
}
