import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;

public abstract class aqu {
   protected LinkedList<aqt> a = new LinkedList<>();
   protected aqe b;
   private int c;
   private int d;

   public aqu() {
   }

   public aqu(int var1, int var2) {
      this.c = snowman;
      this.d = snowman;
   }

   public aqe a() {
      return this.b;
   }

   public LinkedList<aqt> b() {
      return this.a;
   }

   public void a(adm var1, Random var2, aqe var3) {
      Iterator<aqt> snowman = this.a.iterator();

      while (snowman.hasNext()) {
         aqt snowmanx = snowman.next();
         if (snowmanx.c().a(snowman) && !snowmanx.a(snowman, snowman, snowman)) {
            snowman.remove();
         }
      }
   }

   protected void c() {
      this.b = aqe.a();

      for (aqt snowman : this.a) {
         this.b.b(snowman.c());
      }
   }

   public dn a(int var1, int var2) {
      dn snowman = new dn();
      snowman.a("id", aqr.a(this));
      snowman.a("ChunkX", snowman);
      snowman.a("ChunkZ", snowman);
      snowman.a("BB", this.b.g());
      du snowmanx = new du();

      for (aqt snowmanxx : this.a) {
         snowmanx.a(snowmanxx.b());
      }

      snowman.a("Children", snowmanx);
      this.a(snowman);
      return snowman;
   }

   public void a(dn var1) {
   }

   public void a(adm var1, dn var2) {
      this.c = snowman.f("ChunkX");
      this.d = snowman.f("ChunkZ");
      if (snowman.c("BB")) {
         this.b = new aqe(snowman.l("BB"));
      }

      du snowman = snowman.c("Children", 10);

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         this.a.add(aqr.b(snowman.b(snowmanx), snowman));
      }

      this.b(snowman);
   }

   public void b(dn var1) {
   }

   protected void a(adm var1, Random var2, int var3) {
      int snowman = snowman.F() - snowman;
      int snowmanx = this.b.d() + 1;
      if (snowmanx < snowman) {
         snowmanx += snowman.nextInt(snowman - snowmanx);
      }

      int snowmanxx = snowmanx - this.b.e;
      this.b.a(0, snowmanxx, 0);

      for (aqt snowmanxxx : this.a) {
         snowmanxxx.a(0, snowmanxx, 0);
      }
   }

   protected void a(adm var1, Random var2, int var3, int var4) {
      int snowman = snowman - snowman + 1 - this.b.d();
      int snowmanx = 1;
      if (snowman > 1) {
         snowmanx = snowman + snowman.nextInt(snowman);
      } else {
         snowmanx = snowman;
      }

      int snowmanxx = snowmanx - this.b.b;
      this.b.a(0, snowmanxx, 0);

      for (aqt snowmanxxx : this.a) {
         snowmanxxx.a(0, snowmanxx, 0);
      }
   }

   public boolean d() {
      return true;
   }

   public boolean a(adg var1) {
      return true;
   }

   public void b(adg var1) {
   }

   public int e() {
      return this.c;
   }

   public int f() {
      return this.d;
   }
}
