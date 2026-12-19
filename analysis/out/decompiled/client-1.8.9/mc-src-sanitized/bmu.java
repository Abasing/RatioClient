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

      for (int snowman = 0; snowman < snowman.i(); snowman++) {
         this.a(snowman.c(snowman));
      }

      this.d = snowman.g();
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
      if (snowman.f() && this.j()) {
         a.warn("VertexFormat error: Trying to add a position VertexFormatElement when one already exists, ignoring.");
         return this;
      } else {
         this.b.add(snowman);
         this.c.add(this.d);
         switch (snowman.b()) {
            case b:
               this.g = this.d;
               break;
            case c:
               this.e = this.d;
               break;
            case d:
               this.f.add(snowman.d(), this.d);
         }

         this.d = this.d + snowman.e();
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
      return this.f.size() - 1 >= snowman;
   }

   public int b(int var1) {
      return this.f.get(snowman);
   }

   @Override
   public String toString() {
      String snowman = "format: " + this.b.size() + " elements: ";

      for (int snowmanx = 0; snowmanx < this.b.size(); snowmanx++) {
         snowman = snowman + this.b.get(snowmanx).toString();
         if (snowmanx != this.b.size() - 1) {
            snowman = snowman + " ";
         }
      }

      return snowman;
   }

   private boolean j() {
      int snowman = 0;

      for (int snowmanx = this.b.size(); snowman < snowmanx; snowman++) {
         bmv snowmanxx = this.b.get(snowman);
         if (snowmanxx.f()) {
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
      return this.b.get(snowman);
   }

   public int d(int var1) {
      return this.c.get(snowman);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (snowman != null && this.getClass() == snowman.getClass()) {
         bmu snowman = (bmu)snowman;
         if (this.d != snowman.d) {
            return false;
         } else {
            return !this.b.equals(snowman.b) ? false : this.c.equals(snowman.c);
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int snowman = this.b.hashCode();
      snowman = 31 * snowman + this.c.hashCode();
      return 31 * snowman + this.d;
   }
}
