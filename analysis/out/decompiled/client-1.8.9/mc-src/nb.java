import com.google.common.collect.Maps;
import java.util.Map;

public class nb {
   protected final Map<mw, my> a = Maps.newConcurrentMap();

   public boolean a(mq var1) {
      return this.a((mw)☃) > 0;
   }

   public boolean b(mq var1) {
      return ☃.c == null || this.a(☃.c);
   }

   public int c(mq var1) {
      if (this.a(☃)) {
         return 0;
      } else {
         int ☃ = 0;

         for (mq ☃x = ☃.c; ☃x != null && !this.a(☃x); ☃++) {
            ☃x = ☃x.c;
         }

         return ☃;
      }
   }

   public void b(wn var1, mw var2, int var3) {
      if (!☃.d() || this.b((mq)☃)) {
         this.a(☃, ☃, this.a(☃) + ☃);
      }
   }

   public void a(wn var1, mw var2, int var3) {
      my ☃ = this.a.get(☃);
      if (☃ == null) {
         ☃ = new my();
         this.a.put(☃, ☃);
      }

      ☃.a(☃);
   }

   public int a(mw var1) {
      my ☃ = this.a.get(☃);
      return ☃ == null ? 0 : ☃.a();
   }

   public <T extends mz> T b(mw var1) {
      my ☃ = this.a.get(☃);
      return ☃ != null ? ☃.b() : null;
   }

   public <T extends mz> T a(mw var1, T var2) {
      my ☃ = this.a.get(☃);
      if (☃ == null) {
         ☃ = new my();
         this.a.put(☃, ☃);
      }

      ☃.a(☃);
      return ☃;
   }
}
