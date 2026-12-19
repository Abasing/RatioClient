import com.google.common.base.Function;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

public abstract class es implements eu {
   protected List<eu> a = Lists.newArrayList();
   private ez b;

   @Override
   public eu a(eu var1) {
      snowman.b().a(this.b());
      this.a.add(snowman);
      return this;
   }

   @Override
   public List<eu> a() {
      return this.a;
   }

   @Override
   public eu a(String var1) {
      return this.a(new fa(snowman));
   }

   @Override
   public eu a(ez var1) {
      this.b = snowman;

      for (eu snowman : this.a) {
         snowman.b().a(this.b());
      }

      return this;
   }

   @Override
   public ez b() {
      if (this.b == null) {
         this.b = new ez();

         for (eu snowman : this.a) {
            snowman.b().a(this.b);
         }
      }

      return this.b;
   }

   @Override
   public Iterator<eu> iterator() {
      return Iterators.concat(Iterators.forArray(new es[]{this}), a(this.a));
   }

   @Override
   public final String c() {
      StringBuilder snowman = new StringBuilder();

      for (eu snowmanx : this) {
         snowman.append(snowmanx.e());
      }

      return snowman.toString();
   }

   @Override
   public final String d() {
      StringBuilder snowman = new StringBuilder();

      for (eu snowmanx : this) {
         snowman.append(snowmanx.b().k());
         snowman.append(snowmanx.e());
         snowman.append(a.v);
      }

      return snowman.toString();
   }

   public static Iterator<eu> a(Iterable<eu> var0) {
      Iterator<eu> snowman = Iterators.concat(Iterators.transform(snowman.iterator(), new Function<eu, Iterator<eu>>() {
         public Iterator<eu> a(eu var1) {
            return snowman.iterator();
         }
      }));
      return Iterators.transform(snowman, new Function<eu, eu>() {
         public eu a(eu var1) {
            eu snowmanx = snowman.f();
            snowmanx.a(snowmanx.b().n());
            return snowmanx;
         }
      });
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (!(snowman instanceof es)) {
         return false;
      } else {
         es snowman = (es)snowman;
         return this.a.equals(snowman.a) && this.b().equals(snowman.b());
      }
   }

   @Override
   public int hashCode() {
      return 31 * this.b.hashCode() + this.a.hashCode();
   }

   @Override
   public String toString() {
      return "BaseComponent{style=" + this.b + ", siblings=" + this.a + '}';
   }
}
