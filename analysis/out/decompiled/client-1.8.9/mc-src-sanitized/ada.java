import java.io.IOException;
import java.util.ArrayList;

public class ada extends ArrayList<acz> {
   public ada() {
   }

   public ada(dn var1) {
      this.a(snowman);
   }

   public acz a(zx var1, zx var2, int var3) {
      if (snowman > 0 && snowman < this.size()) {
         acz snowman = this.get(snowman);
         return !this.a(snowman, snowman.a()) || (snowman != null || snowman.c()) && (!snowman.c() || !this.a(snowman, snowman.b())) || snowman.b < snowman.a().b || snowman.c() && snowman.b < snowman.b().b ? null : snowman;
      } else {
         for (int snowman = 0; snowman < this.size(); snowman++) {
            acz snowmanx = this.get(snowman);
            if (this.a(snowman, snowmanx.a()) && snowman.b >= snowmanx.a().b && (!snowmanx.c() && snowman == null || snowmanx.c() && this.a(snowman, snowmanx.b()) && snowman.b >= snowmanx.b().b)) {
               return snowmanx;
            }
         }

         return null;
      }
   }

   private boolean a(zx var1, zx var2) {
      return zx.c(snowman, snowman) && (!snowman.n() || snowman.n() && dy.a(snowman.o(), snowman.o(), false));
   }

   public void a(em var1) {
      snowman.writeByte((byte)(this.size() & 0xFF));

      for (int snowman = 0; snowman < this.size(); snowman++) {
         acz snowmanx = this.get(snowman);
         snowman.a(snowmanx.a());
         snowman.a(snowmanx.d());
         zx snowmanxx = snowmanx.b();
         snowman.writeBoolean(snowmanxx != null);
         if (snowmanxx != null) {
            snowman.a(snowmanxx);
         }

         snowman.writeBoolean(snowmanx.h());
         snowman.writeInt(snowmanx.e());
         snowman.writeInt(snowmanx.f());
      }
   }

   public static ada b(em var0) throws IOException {
      ada snowman = new ada();
      int snowmanx = snowman.readByte() & 255;

      for (int snowmanxx = 0; snowmanxx < snowmanx; snowmanxx++) {
         zx snowmanxxx = snowman.i();
         zx snowmanxxxx = snowman.i();
         zx snowmanxxxxx = null;
         if (snowman.readBoolean()) {
            snowmanxxxxx = snowman.i();
         }

         boolean snowmanxxxxxx = snowman.readBoolean();
         int snowmanxxxxxxx = snowman.readInt();
         int snowmanxxxxxxxx = snowman.readInt();
         acz snowmanxxxxxxxxx = new acz(snowmanxxx, snowmanxxxxx, snowmanxxxx, snowmanxxxxxxx, snowmanxxxxxxxx);
         if (snowmanxxxxxx) {
            snowmanxxxxxxxxx.i();
         }

         snowman.add(snowmanxxxxxxxxx);
      }

      return snowman;
   }

   public void a(dn var1) {
      du snowman = snowman.c("Recipes", 10);

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         dn snowmanxx = snowman.b(snowmanx);
         this.add(new acz(snowmanxx));
      }
   }

   public dn a() {
      dn snowman = new dn();
      du snowmanx = new du();

      for (int snowmanxx = 0; snowmanxx < this.size(); snowmanxx++) {
         acz snowmanxxx = this.get(snowmanxx);
         snowmanx.a(snowmanxxx.k());
      }

      snowman.a("Recipes", snowmanx);
      return snowman;
   }
}
