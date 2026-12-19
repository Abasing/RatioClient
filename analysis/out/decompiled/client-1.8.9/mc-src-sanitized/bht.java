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
      this.d = snowman;
      this.e = snowman;
      this.k = snowman;
      if (!snowman.equals(this.j())) {
         this.a(snowman);
      }

      if (bqs.f()) {
         for (int snowman = 0; snowman < adf.values().length; snowman++) {
            this.m[snowman] = new bmt(bms.a);
         }
      }
   }

   public boolean a(int var1) {
      if (this.n == snowman) {
         return false;
      } else {
         this.n = snowman;
         return true;
      }
   }

   public bmt b(int var1) {
      return this.m[snowman];
   }

   public void a(cj var1) {
      this.h();
      this.f = snowman;
      this.c = new aug(snowman, snowman.a(16, 16, 16));

      for (cq snowman : cq.values()) {
         this.p.put(snowman, snowman.a(snowman, 16));
      }

      this.m();
   }

   public void a(float var1, float var2, float var3, bhn var4) {
      bhq snowman = snowman.c();
      if (snowman.c() != null && !snowman.b(adf.d)) {
         this.a(snowman.d().a(adf.d), this.f);
         snowman.d().a(adf.d).a(snowman.c());
         this.a(adf.d, snowman, snowman, snowman, snowman.d().a(adf.d), snowman);
      }
   }

   public void b(float var1, float var2, float var3, bhn var4) {
      bhq snowman = new bhq();
      int snowmanx = 1;
      cj snowmanxx = this.f;
      cj snowmanxxx = snowmanxx.a(15, 15, 15);
      snowman.f().lock();

      adq snowmanxxxx;
      try {
         if (snowman.a() != bhn.a.b) {
            return;
         }

         snowmanxxxx = new bff(this.d, snowmanxx.a(-1, -1, -1), snowmanxxx.a(1, 1, 1), 1);
         snowman.a(snowman);
      } finally {
         snowman.f().unlock();
      }

      bhw var10 = new bhw();
      HashSet var11 = Sets.newHashSet();
      if (!snowmanxxxx.W()) {
         a++;
         boolean[] snowmanxxxxx = new boolean[adf.values().length];
         bgd snowmanxxxxxx = ave.A().ae();

         for (cj.a snowmanxxxxxxx : cj.b(snowmanxx, snowmanxxx)) {
            alz snowmanxxxxxxxx = snowmanxxxx.p(snowmanxxxxxxx);
            afh snowmanxxxxxxxxx = snowmanxxxxxxxx.c();
            if (snowmanxxxxxxxxx.c()) {
               var10.a(snowmanxxxxxxx);
            }

            if (snowmanxxxxxxxxx.z()) {
               akw snowmanxxxxxxxxxx = snowmanxxxx.s(new cj(snowmanxxxxxxx));
               bhd<akw> snowmanxxxxxxxxxxx = bhc.a.b(snowmanxxxxxxxxxx);
               if (snowmanxxxxxxxxxx != null && snowmanxxxxxxxxxxx != null) {
                  snowman.a(snowmanxxxxxxxxxx);
                  if (snowmanxxxxxxxxxxx.a()) {
                     var11.add(snowmanxxxxxxxxxx);
                  }
               }
            }

            adf snowmanxxxxxxxxxx = snowmanxxxxxxxxx.m();
            int snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.ordinal();
            if (snowmanxxxxxxxxx.b() != -1) {
               bfd snowmanxxxxxxxxxxxx = snowman.d().a(snowmanxxxxxxxxxxx);
               if (!snowman.d(snowmanxxxxxxxxxx)) {
                  snowman.c(snowmanxxxxxxxxxx);
                  this.a(snowmanxxxxxxxxxxxx, snowmanxx);
               }

               snowmanxxxxx[snowmanxxxxxxxxxxx] |= snowmanxxxxxx.a(snowmanxxxxxxxx, snowmanxxxxxxx, snowmanxxxx, snowmanxxxxxxxxxxxx);
            }
         }

         for (adf snowmanxxxxxxx : adf.values()) {
            if (snowmanxxxxx[snowmanxxxxxxx.ordinal()]) {
               snowman.a(snowmanxxxxxxx);
            }

            if (snowman.d(snowmanxxxxxxx)) {
               this.a(snowmanxxxxxxx, snowman, snowman, snowman, snowman.d().a(snowmanxxxxxxx), snowman);
            }
         }
      }

      snowman.a(var10.a());
      this.g.lock();

      try {
         Set<akw> snowmanxxxxx = Sets.newHashSet(var11);
         Set<akw> snowmanxxxxxx = Sets.newHashSet(this.j);
         snowmanxxxxx.removeAll(this.j);
         snowmanxxxxxx.removeAll(var11);
         this.j.clear();
         this.j.addAll(var11);
         this.e.a(snowmanxxxxxx, snowmanxxxxx);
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
      snowman.a(7, bms.a);
      snowman.c((double)(-snowman.n()), (double)(-snowman.o()), (double)(-snowman.p()));
   }

   private void a(adf var1, float var2, float var3, float var4, bfd var5, bhq var6) {
      if (snowman == adf.d && !snowman.b(snowman)) {
         snowman.a(snowman, snowman, snowman);
         snowman.a(snowman.a());
      }

      snowman.e();
   }

   private void m() {
      bfl.E();
      bfl.D();
      float snowman = 1.000001F;
      bfl.b(-8.0F, -8.0F, -8.0F);
      bfl.a(snowman, snowman, snowman);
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
         this.b = snowman;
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

      for (int snowman = 0; snowman < adf.values().length; snowman++) {
         if (this.m[snowman] != null) {
            this.m[snowman].c();
         }
      }
   }

   public cj j() {
      return this.f;
   }

   public void a(boolean var1) {
      this.o = snowman;
   }

   public boolean l() {
      return this.o;
   }

   public cj a(cq var1) {
      return this.p.get(snowman);
   }
}
