import com.google.common.collect.Maps;
import java.util.Map;

public class nb {
   protected final Map<mw, my> a = Maps.newConcurrentMap();

   public boolean a(mq var1) {
      return this.a((mw)snowman) > 0;
   }

   public boolean b(mq var1) {
      return snowman.c == null || this.a(snowman.c);
   }

   public int c(mq var1) {
      if (this.a(snowman)) {
         return 0;
      } else {
         int snowman = 0;

         for (mq snowmanx = snowman.c; snowmanx != null && !this.a(snowmanx); snowman++) {
            snowmanx = snowmanx.c;
         }

         return snowman;
      }
   }

   public void b(wn var1, mw var2, int var3) {
      if (!snowman.d() || this.b((mq)snowman)) {
         this.a(snowman, snowman, this.a(snowman) + snowman);
      }
   }

   public void a(wn var1, mw var2, int var3) {
      my snowman = this.a.get(snowman);
      if (snowman == null) {
         snowman = new my();
         this.a.put(snowman, snowman);
      }

      snowman.a(snowman);
   }

   public int a(mw var1) {
      my snowman = this.a.get(snowman);
      return snowman == null ? 0 : snowman.a();
   }

   public <T extends mz> T b(mw var1) {
      my snowman = this.a.get(snowman);
      return snowman != null ? snowman.b() : null;
   }

   public <T extends mz> T a(mw var1, T var2) {
      my snowman = this.a.get(snowman);
      if (snowman == null) {
         snowman = new my();
         this.a.put(snowman, snowman);
      }

      snowman.a(snowman);
      return snowman;
   }
}
