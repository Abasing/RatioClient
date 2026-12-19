import java.io.IOException;
import java.util.ArrayList;

public class ada extends ArrayList<acz> {
   public ada() {
   }

   public ada(dn var1) {
      this.a(☃);
   }

   public acz a(zx var1, zx var2, int var3) {
      if (☃ > 0 && ☃ < this.size()) {
         acz ☃ = this.get(☃);
         return !this.a(☃, ☃.a()) || (☃ != null || ☃.c()) && (!☃.c() || !this.a(☃, ☃.b())) || ☃.b < ☃.a().b || ☃.c() && ☃.b < ☃.b().b ? null : ☃;
      } else {
         for (int ☃ = 0; ☃ < this.size(); ☃++) {
            acz ☃x = this.get(☃);
            if (this.a(☃, ☃x.a()) && ☃.b >= ☃x.a().b && (!☃x.c() && ☃ == null || ☃x.c() && this.a(☃, ☃x.b()) && ☃.b >= ☃x.b().b)) {
               return ☃x;
            }
         }

         return null;
      }
   }

   private boolean a(zx var1, zx var2) {
      return zx.c(☃, ☃) && (!☃.n() || ☃.n() && dy.a(☃.o(), ☃.o(), false));
   }

   public void a(em var1) {
      ☃.writeByte((byte)(this.size() & 0xFF));

      for (int ☃ = 0; ☃ < this.size(); ☃++) {
         acz ☃x = this.get(☃);
         ☃.a(☃x.a());
         ☃.a(☃x.d());
         zx ☃xx = ☃x.b();
         ☃.writeBoolean(☃xx != null);
         if (☃xx != null) {
            ☃.a(☃xx);
         }

         ☃.writeBoolean(☃x.h());
         ☃.writeInt(☃x.e());
         ☃.writeInt(☃x.f());
      }
   }

   public static ada b(em var0) throws IOException {
      ada ☃ = new ada();
      int ☃x = ☃.readByte() & 255;

      for (int ☃xx = 0; ☃xx < ☃x; ☃xx++) {
         zx ☃xxx = ☃.i();
         zx ☃xxxx = ☃.i();
         zx ☃xxxxx = null;
         if (☃.readBoolean()) {
            ☃xxxxx = ☃.i();
         }

         boolean ☃xxxxxx = ☃.readBoolean();
         int ☃xxxxxxx = ☃.readInt();
         int ☃xxxxxxxx = ☃.readInt();
         acz ☃xxxxxxxxx = new acz(☃xxx, ☃xxxxx, ☃xxxx, ☃xxxxxxx, ☃xxxxxxxx);
         if (☃xxxxxx) {
            ☃xxxxxxxxx.i();
         }

         ☃.add(☃xxxxxxxxx);
      }

      return ☃;
   }

   public void a(dn var1) {
      du ☃ = ☃.c("Recipes", 10);

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         dn ☃xx = ☃.b(☃x);
         this.add(new acz(☃xx));
      }
   }

   public dn a() {
      dn ☃ = new dn();
      du ☃x = new du();

      for (int ☃xx = 0; ☃xx < this.size(); ☃xx++) {
         acz ☃xxx = this.get(☃xx);
         ☃x.a(☃xxx.k());
      }

      ☃.a("Recipes", ☃x);
      return ☃;
   }
}
