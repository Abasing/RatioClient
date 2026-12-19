import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.List;

public class qs<T extends pk> extends rd {
   private final Predicate<pk> c = new Predicate<pk>() {
      public boolean a(pk var1) {
         return snowman.ai() && qs.this.a.t().a(snowman);
      }
   };
   protected py a;
   private double d;
   private double e;
   protected T b;
   private float f;
   private asx g;
   private sw h;
   private Class<T> i;
   private Predicate<? super T> j;

   public qs(py var1, Class<T> var2, float var3, double var4, double var6) {
      this(snowman, snowman, Predicates.alwaysTrue(), snowman, snowman, snowman);
   }

   public qs(py var1, Class<T> var2, Predicate<? super T> var3, float var4, double var5, double var7) {
      this.a = snowman;
      this.i = snowman;
      this.j = snowman;
      this.f = snowman;
      this.d = snowman;
      this.e = snowman;
      this.h = snowman.s();
      this.a(1);
   }

   @Override
   public boolean a() {
      List<T> snowman = this.a.o.a(this.i, this.a.aR().b(this.f, 3.0, this.f), Predicates.and(new Predicate[]{po.d, this.c, this.j}));
      if (snowman.isEmpty()) {
         return false;
      } else {
         this.b = snowman.get(0);
         aui snowmanx = tc.b(this.a, 16, 7, new aui(this.b.s, this.b.t, this.b.u));
         if (snowmanx == null) {
            return false;
         } else if (this.b.e(snowmanx.a, snowmanx.b, snowmanx.c) < this.b.h(this.a)) {
            return false;
         } else {
            this.g = this.h.a(snowmanx.a, snowmanx.b, snowmanx.c);
            return this.g == null ? false : this.g.b(snowmanx);
         }
      }
   }

   @Override
   public boolean b() {
      return !this.h.m();
   }

   @Override
   public void c() {
      this.h.a(this.g, this.d);
   }

   @Override
   public void d() {
      this.b = null;
   }

   @Override
   public void e() {
      if (this.a.h(this.b) < 49.0) {
         this.a.s().a(this.e);
      } else {
         this.a.s().a(this.d);
      }
   }
}
