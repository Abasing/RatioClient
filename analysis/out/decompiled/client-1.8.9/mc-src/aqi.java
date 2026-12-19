import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class aqi extends aqq {
   private List<ady.c> d = Lists.newArrayList();

   public aqi() {
      this.d.add(new ady.c(vl.class, 10, 2, 3));
      this.d.add(new ady.c(vw.class, 5, 4, 4));
      this.d.add(new ady.c(wa.class, 10, 4, 4));
      this.d.add(new ady.c(vu.class, 3, 4, 4));
   }

   @Override
   public String a() {
      return "Fortress";
   }

   public List<ady.c> b() {
      return this.d;
   }

   @Override
   protected boolean a(int var1, int var2) {
      int ☃ = ☃ >> 4;
      int ☃x = ☃ >> 4;
      this.b.setSeed(☃ ^ ☃x << 4 ^ this.c.J());
      this.b.nextInt();
      if (this.b.nextInt(3) != 0) {
         return false;
      } else {
         return ☃ != (☃ << 4) + 4 + this.b.nextInt(8) ? false : ☃ == (☃x << 4) + 4 + this.b.nextInt(8);
      }
   }

   @Override
   protected aqu b(int var1, int var2) {
      return new aqi.a(this.c, this.b, ☃, ☃);
   }

   public static class a extends aqu {
      public a() {
      }

      public a(adm var1, Random var2, int var3, int var4) {
         super(☃, ☃);
         aqj.q ☃ = new aqj.q(☃, (☃ << 4) + 2, (☃ << 4) + 2);
         this.a.add(☃);
         ☃.a(☃, this.a, ☃);
         List<aqt> ☃x = ☃.e;

         while (!☃x.isEmpty()) {
            int ☃xx = ☃.nextInt(☃x.size());
            aqt ☃xxx = ☃x.remove(☃xx);
            ☃xxx.a(☃, this.a, ☃);
         }

         this.c();
         this.a(☃, ☃, 48, 70);
      }
   }
}
