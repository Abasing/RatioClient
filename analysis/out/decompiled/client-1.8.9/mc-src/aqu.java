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
      this.c = ☃;
      this.d = ☃;
   }

   public aqe a() {
      return this.b;
   }

   public LinkedList<aqt> b() {
      return this.a;
   }

   public void a(adm var1, Random var2, aqe var3) {
      Iterator<aqt> ☃ = this.a.iterator();

      while (☃.hasNext()) {
         aqt ☃x = ☃.next();
         if (☃x.c().a(☃) && !☃x.a(☃, ☃, ☃)) {
            ☃.remove();
         }
      }
   }

   protected void c() {
      this.b = aqe.a();

      for (aqt ☃ : this.a) {
         this.b.b(☃.c());
      }
   }

   public dn a(int var1, int var2) {
      dn ☃ = new dn();
      ☃.a("id", aqr.a(this));
      ☃.a("ChunkX", ☃);
      ☃.a("ChunkZ", ☃);
      ☃.a("BB", this.b.g());
      du ☃x = new du();

      for (aqt ☃xx : this.a) {
         ☃x.a(☃xx.b());
      }

      ☃.a("Children", ☃x);
      this.a(☃);
      return ☃;
   }

   public void a(dn var1) {
   }

   public void a(adm var1, dn var2) {
      this.c = ☃.f("ChunkX");
      this.d = ☃.f("ChunkZ");
      if (☃.c("BB")) {
         this.b = new aqe(☃.l("BB"));
      }

      du ☃ = ☃.c("Children", 10);

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         this.a.add(aqr.b(☃.b(☃x), ☃));
      }

      this.b(☃);
   }

   public void b(dn var1) {
   }

   protected void a(adm var1, Random var2, int var3) {
      int ☃ = ☃.F() - ☃;
      int ☃x = this.b.d() + 1;
      if (☃x < ☃) {
         ☃x += ☃.nextInt(☃ - ☃x);
      }

      int ☃xx = ☃x - this.b.e;
      this.b.a(0, ☃xx, 0);

      for (aqt ☃xxx : this.a) {
         ☃xxx.a(0, ☃xx, 0);
      }
   }

   protected void a(adm var1, Random var2, int var3, int var4) {
      int ☃ = ☃ - ☃ + 1 - this.b.d();
      int ☃x = 1;
      if (☃ > 1) {
         ☃x = ☃ + ☃.nextInt(☃);
      } else {
         ☃x = ☃;
      }

      int ☃xx = ☃x - this.b.b;
      this.b.a(0, ☃xx, 0);

      for (aqt ☃xxx : this.a) {
         ☃xxx.a(0, ☃xx, 0);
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
