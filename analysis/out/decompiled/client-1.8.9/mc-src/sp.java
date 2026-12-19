import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class sp<T extends pr> extends st {
   protected final Class<T> a;
   private final int g;
   protected final sp.a b;
   protected Predicate<? super T> c;
   protected pr d;

   public sp(py var1, Class<T> var2, boolean var3) {
      this(☃, ☃, ☃, false);
   }

   public sp(py var1, Class<T> var2, boolean var3, boolean var4) {
      this(☃, ☃, 10, ☃, ☃, null);
   }

   public sp(py var1, Class<T> var2, int var3, boolean var4, boolean var5, final Predicate<? super T> var6) {
      super(☃, ☃, ☃);
      this.a = ☃;
      this.g = ☃;
      this.b = new sp.a(☃);
      this.a(1);
      this.c = new Predicate<T>() {
         public boolean a(T var1) {
            if (☃ != null && !☃.apply(☃)) {
               return false;
            } else {
               if (☃ instanceof wn) {
                  double ☃ = sp.this.f();
                  if (☃.av()) {
                     ☃ *= 0.8F;
                  }

                  if (☃.ax()) {
                     float ☃x = ((wn)☃).bY();
                     if (☃x < 0.1F) {
                        ☃x = 0.1F;
                     }

                     ☃ *= 0.7F * ☃x;
                  }

                  if (☃.g(sp.this.e) > ☃) {
                     return false;
                  }
               }

               return sp.this.a(☃, false);
            }
         }
      };
   }

   @Override
   public boolean a() {
      if (this.g > 0 && this.e.bc().nextInt(this.g) != 0) {
         return false;
      } else {
         double ☃ = this.f();
         List<T> ☃x = this.e.o.a(this.a, this.e.aR().b(☃, 4.0, ☃), Predicates.and(this.c, po.d));
         Collections.sort(☃x, this.b);
         if (☃x.isEmpty()) {
            return false;
         } else {
            this.d = ☃x.get(0);
            return true;
         }
      }
   }

   @Override
   public void c() {
      this.e.d(this.d);
      super.c();
   }

   public static class a implements Comparator<pk> {
      private final pk a;

      public a(pk var1) {
         this.a = ☃;
      }

      public int a(pk var1, pk var2) {
         double ☃ = this.a.h(☃);
         double ☃x = this.a.h(☃);
         if (☃ < ☃x) {
            return -1;
         } else {
            return ☃ > ☃x ? 1 : 0;
         }
      }
   }
}
