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
      this(snowman, snowman, snowman, false);
   }

   public sp(py var1, Class<T> var2, boolean var3, boolean var4) {
      this(snowman, snowman, 10, snowman, snowman, null);
   }

   public sp(py var1, Class<T> var2, int var3, boolean var4, boolean var5, final Predicate<? super T> var6) {
      super(snowman, snowman, snowman);
      this.a = snowman;
      this.g = snowman;
      this.b = new sp.a(snowman);
      this.a(1);
      this.c = new Predicate<T>() {
         public boolean a(T var1) {
            if (snowman != null && !snowman.apply(snowman)) {
               return false;
            } else {
               if (snowman instanceof wn) {
                  double snowman = sp.this.f();
                  if (snowman.av()) {
                     snowman *= 0.8F;
                  }

                  if (snowman.ax()) {
                     float snowmanx = ((wn)snowman).bY();
                     if (snowmanx < 0.1F) {
                        snowmanx = 0.1F;
                     }

                     snowman *= 0.7F * snowmanx;
                  }

                  if (snowman.g(sp.this.e) > snowman) {
                     return false;
                  }
               }

               return sp.this.a(snowman, false);
            }
         }
      };
   }

   @Override
   public boolean a() {
      if (this.g > 0 && this.e.bc().nextInt(this.g) != 0) {
         return false;
      } else {
         double snowman = this.f();
         List<T> snowmanx = this.e.o.a(this.a, this.e.aR().b(snowman, 4.0, snowman), Predicates.and(this.c, po.d));
         Collections.sort(snowmanx, this.b);
         if (snowmanx.isEmpty()) {
            return false;
         } else {
            this.d = snowmanx.get(0);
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
         this.a = snowman;
      }

      public int a(pk var1, pk var2) {
         double snowman = this.a.h(snowman);
         double snowmanx = this.a.h(snowman);
         if (snowman < snowmanx) {
            return -1;
         } else {
            return snowman > snowmanx ? 1 : 0;
         }
      }
   }
}
