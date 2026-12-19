import com.google.common.collect.Maps;
import java.util.Map;

public class bhc {
   private Map<Class<? extends akw>, bhd<? extends akw>> m = Maps.newHashMap();
   public static bhc a = new bhc();
   private avn n;
   public static double b;
   public static double c;
   public static double d;
   public bmj e;
   public adm f;
   public pk g;
   public float h;
   public float i;
   public double j;
   public double k;
   public double l;

   private bhc() {
      this.m.put(aln.class, new bhj());
      this.m.put(all.class, new bhh());
      this.m.put(alu.class, new bhi());
      this.m.put(aky.class, new bhe());
      this.m.put(alf.class, new bhg());
      this.m.put(ale.class, new bhf());
      this.m.put(alp.class, new bhl());
      this.m.put(akv.class, new bhb());
      this.m.put(alo.class, new bhk());
      this.m.put(aku.class, new bha());

      for (bhd<?> snowman : this.m.values()) {
         snowman.a(this);
      }
   }

   public <T extends akw> bhd<T> a(Class<? extends akw> var1) {
      bhd<? extends akw> snowman = this.m.get(snowman);
      if (snowman == null && snowman != akw.class) {
         snowman = this.a((Class<? extends akw>)snowman.getSuperclass());
         this.m.put(snowman, snowman);
      }

      return (bhd<T>)snowman;
   }

   public <T extends akw> bhd<T> b(akw var1) {
      return snowman == null ? null : this.a((Class<? extends akw>)snowman.getClass());
   }

   public void a(adm var1, bmj var2, avn var3, pk var4, float var5) {
      if (this.f != snowman) {
         this.a(snowman);
      }

      this.e = snowman;
      this.g = snowman;
      this.n = snowman;
      this.h = snowman.A + (snowman.y - snowman.A) * snowman;
      this.i = snowman.B + (snowman.z - snowman.B) * snowman;
      this.j = snowman.P + (snowman.s - snowman.P) * snowman;
      this.k = snowman.Q + (snowman.t - snowman.Q) * snowman;
      this.l = snowman.R + (snowman.u - snowman.R) * snowman;
   }

   public void a(akw var1, float var2, int var3) {
      if (snowman.a(this.j, this.k, this.l) < snowman.s()) {
         int snowman = this.f.b(snowman.v(), 0);
         int snowmanx = snowman % 65536;
         int snowmanxx = snowman / 65536;
         bqs.a(bqs.r, snowmanx / 1.0F, snowmanxx / 1.0F);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         cj snowmanxxx = snowman.v();
         this.a(snowman, snowmanxxx.n() - b, snowmanxxx.o() - c, snowmanxxx.p() - d, snowman, snowman);
      }
   }

   public void a(akw var1, double var2, double var4, double var6, float var8) {
      this.a(snowman, snowman, snowman, snowman, snowman, -1);
   }

   public void a(akw var1, double var2, double var4, double var6, float var8, int var9) {
      bhd<akw> snowman = this.b(snowman);
      if (snowman != null) {
         try {
            snowman.a(snowman, snowman, snowman, snowman, snowman, snowman);
         } catch (Throwable var14) {
            b snowmanx = b.a(var14, "Rendering Block Entity");
            c snowmanxx = snowmanx.a("Block Entity Details");
            snowman.a(snowmanxx);
            throw new e(snowmanx);
         }
      }
   }

   public void a(adm var1) {
      this.f = snowman;
   }

   public avn a() {
      return this.n;
   }
}
