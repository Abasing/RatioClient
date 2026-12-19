import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class bgx extends bgu {
   private final amo<?> a;
   private final String c;
   private final List<amo<?>> d;

   private bgx(amo<?> var1, String var2, List<amo<?>> var3) {
      this.a = ☃;
      this.c = ☃;
      this.d = ☃;
   }

   @Override
   protected bov a(alz var1) {
      Map<amo, Comparable> ☃ = Maps.newLinkedHashMap(☃.b());
      String ☃x;
      if (this.a == null) {
         ☃x = afh.c.c(☃.c()).toString();
      } else {
         ☃x = ((amo<Comparable>)this.a).a(☃.remove(this.a));
      }

      if (this.c != null) {
         ☃x = ☃x + this.c;
      }

      for (amo<?> ☃xx : this.d) {
         ☃.remove(☃xx);
      }

      return new bov(☃x, this.a(☃));
   }

   public static class a {
      private amo<?> a;
      private String b;
      private final List<amo<?>> c = Lists.newArrayList();

      public bgx.a a(amo<?> var1) {
         this.a = ☃;
         return this;
      }

      public bgx.a a(String var1) {
         this.b = ☃;
         return this;
      }

      public bgx.a a(amo<?>... var1) {
         Collections.addAll(this.c, ☃);
         return this;
      }

      public bgx a() {
         return new bgx(this.a, this.b, this.c);
      }
   }
}
