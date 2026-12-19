import com.google.common.collect.Lists;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmu {
   private static final Logger a = LogManager.getLogger();
   private final List<bmv> b = Lists.newArrayList();
   private final List<Integer> c = Lists.newArrayList();
   private int d = 0;
   private int e = -1;
   private List<Integer> f = Lists.newArrayList();
   private int g = -1;

   public bmu(bmu var1) {
      this();

      for (int ☃ = 0; ☃ < ☃.i(); ☃++) {
         this.a(☃.c(☃));
      }

      this.d = ☃.g();
   }

   public bmu() {
   }

   public void a() {
      this.b.clear();
      this.c.clear();
      this.e = -1;
      this.f.clear();
      this.g = -1;
      this.d = 0;
   }

   public bmu a(bmv var1) {
      if (☃.f() && this.j()) {
         a.warn("VertexFormat error: Trying to add a position VertexFormatElement when one already exists, ignoring.");
         return this;
      } else {
         this.b.add(☃);
         this.c.add(this.d);
         switch (☃.b()) {
            case b:
               this.g = this.d;
               break;
            case c:
               this.e = this.d;
               break;
            case d:
               this.f.add(☃.d(), this.d);
         }

         this.d = this.d + ☃.e();
         return this;
      }
   }

   public boolean b() {
      return this.g >= 0;
   }

   public int c() {
      return this.g;
   }

   public boolean d() {
      return this.e >= 0;
   }

   public int e() {
      return this.e;
   }

   public boolean a(int var1) {
      return this.f.size() - 1 >= ☃;
   }

   public int b(int var1) {
      return this.f.get(☃);
   }

   @Override
   public String toString() {
      String ☃ = "format: " + this.b.size() + " elements: ";

      for (int ☃x = 0; ☃x < this.b.size(); ☃x++) {
         ☃ = ☃ + this.b.get(☃x).toString();
         if (☃x != this.b.size() - 1) {
            ☃ = ☃ + " ";
         }
      }

      return ☃;
   }

   private boolean j() {
      int ☃ = 0;

      for (int ☃x = this.b.size(); ☃ < ☃x; ☃++) {
         bmv ☃xx = this.b.get(☃);
         if (☃xx.f()) {
            return true;
         }
      }

      return false;
   }

   public int f() {
      return this.g() / 4;
   }

   public int g() {
      return this.d;
   }

   public List<bmv> h() {
      return this.b;
   }

   public int i() {
      return this.b.size();
   }

   public bmv c(int var1) {
      return this.b.get(☃);
   }

   public int d(int var1) {
      return this.c.get(☃);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (☃ != null && this.getClass() == ☃.getClass()) {
         bmu ☃ = (bmu)☃;
         if (this.d != ☃.d) {
            return false;
         } else {
            return !this.b.equals(☃.b) ? false : this.c.equals(☃.c);
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int ☃ = this.b.hashCode();
      ☃ = 31 * ☃ + this.c.hashCode();
      return 31 * ☃ + this.d;
   }
}
