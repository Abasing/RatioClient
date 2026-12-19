import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class atm implements atp, aty {
   private static final Logger a = LogManager.getLogger();
   private final File b;
   private final File c;
   private final File d;
   private final long e = MinecraftServer.az();
   private final String f;

   public atm(File var1, String var2, boolean var3) {
      this.b = new File(snowman, snowman);
      this.b.mkdirs();
      this.c = new File(this.b, "playerdata");
      this.d = new File(this.b, "data");
      this.d.mkdirs();
      this.f = snowman;
      if (snowman) {
         this.c.mkdirs();
      }

      this.h();
   }

   private void h() {
      try {
         File snowman = new File(this.b, "session.lock");
         DataOutputStream snowmanx = new DataOutputStream(new FileOutputStream(snowman));

         try {
            snowmanx.writeLong(this.e);
         } finally {
            snowmanx.close();
         }
      } catch (IOException var7) {
         var7.printStackTrace();
         throw new RuntimeException("Failed to check session lock, aborting");
      }
   }

   @Override
   public File b() {
      return this.b;
   }

   @Override
   public void c() throws adn {
      try {
         File snowman = new File(this.b, "session.lock");
         DataInputStream snowmanx = new DataInputStream(new FileInputStream(snowman));

         try {
            if (snowmanx.readLong() != this.e) {
               throw new adn("The save is being accessed from another location, aborting");
            }
         } finally {
            snowmanx.close();
         }
      } catch (IOException var7) {
         throw new adn("Failed to check session lock, aborting");
      }
   }

   @Override
   public and a(anm var1) {
      throw new RuntimeException("Old Chunk Storage is no longer supported.");
   }

   @Override
   public ato d() {
      File snowman = new File(this.b, "level.dat");
      if (snowman.exists()) {
         try {
            dn snowmanx = dx.a(new FileInputStream(snowman));
            dn snowmanxx = snowmanx.m("Data");
            return new ato(snowmanxx);
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }

      snowman = new File(this.b, "level.dat_old");
      if (snowman.exists()) {
         try {
            dn snowmanx = dx.a(new FileInputStream(snowman));
            dn snowmanxx = snowmanx.m("Data");
            return new ato(snowmanxx);
         } catch (Exception var4) {
            var4.printStackTrace();
         }
      }

      return null;
   }

   @Override
   public void a(ato var1, dn var2) {
      dn snowman = snowman.a(snowman);
      dn snowmanx = new dn();
      snowmanx.a("Data", snowman);

      try {
         File snowmanxx = new File(this.b, "level.dat_new");
         File snowmanxxx = new File(this.b, "level.dat_old");
         File snowmanxxxx = new File(this.b, "level.dat");
         dx.a(snowmanx, new FileOutputStream(snowmanxx));
         if (snowmanxxx.exists()) {
            snowmanxxx.delete();
         }

         snowmanxxxx.renameTo(snowmanxxx);
         if (snowmanxxxx.exists()) {
            snowmanxxxx.delete();
         }

         snowmanxx.renameTo(snowmanxxxx);
         if (snowmanxx.exists()) {
            snowmanxx.delete();
         }
      } catch (Exception var8) {
         var8.printStackTrace();
      }
   }

   @Override
   public void a(ato var1) {
      dn snowman = snowman.a();
      dn snowmanx = new dn();
      snowmanx.a("Data", snowman);

      try {
         File snowmanxx = new File(this.b, "level.dat_new");
         File snowmanxxx = new File(this.b, "level.dat_old");
         File snowmanxxxx = new File(this.b, "level.dat");
         dx.a(snowmanx, new FileOutputStream(snowmanxx));
         if (snowmanxxx.exists()) {
            snowmanxxx.delete();
         }

         snowmanxxxx.renameTo(snowmanxxx);
         if (snowmanxxxx.exists()) {
            snowmanxxxx.delete();
         }

         snowmanxx.renameTo(snowmanxxxx);
         if (snowmanxx.exists()) {
            snowmanxx.delete();
         }
      } catch (Exception var7) {
         var7.printStackTrace();
      }
   }

   @Override
   public void a(wn var1) {
      try {
         dn snowman = new dn();
         snowman.e(snowman);
         File snowmanx = new File(this.c, snowman.aK().toString() + ".dat.tmp");
         File snowmanxx = new File(this.c, snowman.aK().toString() + ".dat");
         dx.a(snowman, new FileOutputStream(snowmanx));
         if (snowmanxx.exists()) {
            snowmanxx.delete();
         }

         snowmanx.renameTo(snowmanxx);
      } catch (Exception var5) {
         a.warn("Failed to save player data for " + snowman.e_());
      }
   }

   @Override
   public dn b(wn var1) {
      dn snowman = null;

      try {
         File snowmanx = new File(this.c, snowman.aK().toString() + ".dat");
         if (snowmanx.exists() && snowmanx.isFile()) {
            snowman = dx.a(new FileInputStream(snowmanx));
         }
      } catch (Exception var4) {
         a.warn("Failed to load player data for " + snowman.e_());
      }

      if (snowman != null) {
         snowman.f(snowman);
      }

      return snowman;
   }

   @Override
   public aty e() {
      return this;
   }

   @Override
   public String[] f() {
      String[] snowman = this.c.list();
      if (snowman == null) {
         snowman = new String[0];
      }

      for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
         if (snowman[snowmanx].endsWith(".dat")) {
            snowman[snowmanx] = snowman[snowmanx].substring(0, snowman[snowmanx].length() - 4);
         }
      }

      return snowman;
   }

   @Override
   public void a() {
   }

   @Override
   public File a(String var1) {
      return new File(this.d, snowman + ".dat");
   }

   @Override
   public String g() {
      return this.f;
   }
}
