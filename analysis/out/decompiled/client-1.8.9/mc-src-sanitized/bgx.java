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
      this.a = snowman;
      this.c = snowman;
      this.d = snowman;
   }

   @Override
   protected bov a(alz var1) {
      Map<amo, Comparable> snowman = Maps.newLinkedHashMap(snowman.b());
      String snowmanx;
      if (this.a == null) {
         snowmanx = afh.c.c(snowman.c()).toString();
      } else {
         snowmanx = ((amo<Comparable>)this.a).a(snowman.remove(this.a));
      }

      if (this.c != null) {
         snowmanx = snowmanx + this.c;
      }

      for (amo<?> snowmanxx : this.d) {
         snowman.remove(snowmanxx);
      }

      return new bov(snowmanx, this.a(snowman));
   }

   public static class a {
      private amo<?> a;
      private String b;
      private final List<amo<?>> c = Lists.newArrayList();

      public bgx.a a(amo<?> var1) {
         this.a = snowman;
         return this;
      }

      public bgx.a a(String var1) {
         this.b = snowman;
         return this;
      }

      public bgx.a a(amo<?>... var1) {
         Collections.addAll(this.c, snowman);
         return this;
      }

      public bgx a() {
         return new bgx(this.a, this.b, this.c);
      }
   }
}
