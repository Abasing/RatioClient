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
      ☃.b().a(this.b());
      this.a.add(☃);
      return this;
   }

   @Override
   public List<eu> a() {
      return this.a;
   }

   @Override
   public eu a(String var1) {
      return this.a(new fa(☃));
   }

   @Override
   public eu a(ez var1) {
      this.b = ☃;

      for (eu ☃ : this.a) {
         ☃.b().a(this.b());
      }

      return this;
   }

   @Override
   public ez b() {
      if (this.b == null) {
         this.b = new ez();

         for (eu ☃ : this.a) {
            ☃.b().a(this.b);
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
      StringBuilder ☃ = new StringBuilder();

      for (eu ☃x : this) {
         ☃.append(☃x.e());
      }

      return ☃.toString();
   }

   @Override
   public final String d() {
      StringBuilder ☃ = new StringBuilder();

      for (eu ☃x : this) {
         ☃.append(☃x.b().k());
         ☃.append(☃x.e());
         ☃.append(a.v);
      }

      return ☃.toString();
   }

   public static Iterator<eu> a(Iterable<eu> var0) {
      Iterator<eu> ☃ = Iterators.concat(Iterators.transform(☃.iterator(), new Function<eu, Iterator<eu>>() {
         public Iterator<eu> a(eu var1) {
            return ☃.iterator();
         }
      }));
      return Iterators.transform(☃, new Function<eu, eu>() {
         public eu a(eu var1) {
            eu ☃x = ☃.f();
            ☃x.a(☃x.b().n());
            return ☃x;
         }
      });
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (!(☃ instanceof es)) {
         return false;
      } else {
         es ☃ = (es)☃;
         return this.a.equals(☃.a) && this.b().equals(☃.b());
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
