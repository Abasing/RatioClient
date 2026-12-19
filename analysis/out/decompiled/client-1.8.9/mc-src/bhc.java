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

      for (bhd<?> ☃ : this.m.values()) {
         ☃.a(this);
      }
   }

   public <T extends akw> bhd<T> a(Class<? extends akw> var1) {
      bhd<? extends akw> ☃ = this.m.get(☃);
      if (☃ == null && ☃ != akw.class) {
         ☃ = this.a((Class<? extends akw>)☃.getSuperclass());
         this.m.put(☃, ☃);
      }

      return (bhd<T>)☃;
   }

   public <T extends akw> bhd<T> b(akw var1) {
      return ☃ == null ? null : this.a((Class<? extends akw>)☃.getClass());
   }

   public void a(adm var1, bmj var2, avn var3, pk var4, float var5) {
      if (this.f != ☃) {
         this.a(☃);
      }

      this.e = ☃;
      this.g = ☃;
      this.n = ☃;
      this.h = ☃.A + (☃.y - ☃.A) * ☃;
      this.i = ☃.B + (☃.z - ☃.B) * ☃;
      this.j = ☃.P + (☃.s - ☃.P) * ☃;
      this.k = ☃.Q + (☃.t - ☃.Q) * ☃;
      this.l = ☃.R + (☃.u - ☃.R) * ☃;
   }

   public void a(akw var1, float var2, int var3) {
      if (☃.a(this.j, this.k, this.l) < ☃.s()) {
         int ☃ = this.f.b(☃.v(), 0);
         int ☃x = ☃ % 65536;
         int ☃xx = ☃ / 65536;
         bqs.a(bqs.r, ☃x / 1.0F, ☃xx / 1.0F);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         cj ☃xxx = ☃.v();
         this.a(☃, ☃xxx.n() - b, ☃xxx.o() - c, ☃xxx.p() - d, ☃, ☃);
      }
   }

   public void a(akw var1, double var2, double var4, double var6, float var8) {
      this.a(☃, ☃, ☃, ☃, ☃, -1);
   }

   public void a(akw var1, double var2, double var4, double var6, float var8, int var9) {
      bhd<akw> ☃ = this.b(☃);
      if (☃ != null) {
         try {
            ☃.a(☃, ☃, ☃, ☃, ☃, ☃);
         } catch (Throwable var14) {
            b ☃x = b.a(var14, "Rendering Block Entity");
            c ☃xx = ☃x.a("Block Entity Details");
            ☃.a(☃xx);
            throw new e(☃x);
         }
      }
   }

   public void a(adm var1) {
      this.f = ☃;
   }

   public avn a() {
      return this.n;
   }
}
