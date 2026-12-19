import com.google.common.collect.Lists;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bcz implements amv {
   private static final Logger a = LogManager.getLogger();
   private amy b;
   private nq<amy> c = new nq<>();
   private List<amy> d = Lists.newArrayList();
   private adm e;

   public bcz(adm var1) {
      this.b = new amx(snowman, 0, 0);
      this.e = snowman;
   }

   @Override
   public boolean a(int var1, int var2) {
      return true;
   }

   public void b(int var1, int var2) {
      amy snowman = this.d(snowman, snowman);
      if (!snowman.f()) {
         snowman.d();
      }

      this.c.d(adg.a(snowman, snowman));
      this.d.remove(snowman);
   }

   public amy c(int var1, int var2) {
      amy snowman = new amy(this.e, snowman, snowman);
      this.c.a(adg.a(snowman, snowman), snowman);
      this.d.add(snowman);
      snowman.c(true);
      return snowman;
   }

   @Override
   public amy d(int var1, int var2) {
      amy snowman = this.c.a(adg.a(snowman, snowman));
      return snowman == null ? this.b : snowman;
   }

   @Override
   public boolean a(boolean var1, nu var2) {
      return true;
   }

   @Override
   public void c() {
   }

   @Override
   public boolean d() {
      long snowman = System.currentTimeMillis();

      for (amy snowmanx : this.d) {
         snowmanx.b(System.currentTimeMillis() - snowman > 5L);
      }

      if (System.currentTimeMillis() - snowman > 100L) {
         a.info("Warning: Clientside chunk ticking took {} ms", new Object[]{System.currentTimeMillis() - snowman});
      }

      return false;
   }

   @Override
   public boolean e() {
      return false;
   }

   @Override
   public void a(amv var1, int var2, int var3) {
   }

   @Override
   public boolean a(amv var1, amy var2, int var3, int var4) {
      return false;
   }

   @Override
   public String f() {
      return "MultiplayerChunkCache: " + this.c.a() + ", " + this.d.size();
   }

   @Override
   public List<ady.c> a(pt var1, cj var2) {
      return null;
   }

   @Override
   public cj a(adm var1, String var2, cj var3) {
      return null;
   }

   @Override
   public int g() {
      return this.d.size();
   }

   @Override
   public void a(amy var1, int var2, int var3) {
   }

   @Override
   public amy a(cj var1) {
      return this.d(snowman.n() >> 4, snowman.p() >> 4);
   }
}
