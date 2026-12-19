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
      this.b = new File(☃, ☃);
      this.b.mkdirs();
      this.c = new File(this.b, "playerdata");
      this.d = new File(this.b, "data");
      this.d.mkdirs();
      this.f = ☃;
      if (☃) {
         this.c.mkdirs();
      }

      this.h();
   }

   private void h() {
      try {
         File ☃ = new File(this.b, "session.lock");
         DataOutputStream ☃x = new DataOutputStream(new FileOutputStream(☃));

         try {
            ☃x.writeLong(this.e);
         } finally {
            ☃x.close();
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
         File ☃ = new File(this.b, "session.lock");
         DataInputStream ☃x = new DataInputStream(new FileInputStream(☃));

         try {
            if (☃x.readLong() != this.e) {
               throw new adn("The save is being accessed from another location, aborting");
            }
         } finally {
            ☃x.close();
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
      File ☃ = new File(this.b, "level.dat");
      if (☃.exists()) {
         try {
            dn ☃x = dx.a(new FileInputStream(☃));
            dn ☃xx = ☃x.m("Data");
            return new ato(☃xx);
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }

      ☃ = new File(this.b, "level.dat_old");
      if (☃.exists()) {
         try {
            dn ☃x = dx.a(new FileInputStream(☃));
            dn ☃xx = ☃x.m("Data");
            return new ato(☃xx);
         } catch (Exception var4) {
            var4.printStackTrace();
         }
      }

      return null;
   }

   @Override
   public void a(ato var1, dn var2) {
      dn ☃ = ☃.a(☃);
      dn ☃x = new dn();
      ☃x.a("Data", ☃);

      try {
         File ☃xx = new File(this.b, "level.dat_new");
         File ☃xxx = new File(this.b, "level.dat_old");
         File ☃xxxx = new File(this.b, "level.dat");
         dx.a(☃x, new FileOutputStream(☃xx));
         if (☃xxx.exists()) {
            ☃xxx.delete();
         }

         ☃xxxx.renameTo(☃xxx);
         if (☃xxxx.exists()) {
            ☃xxxx.delete();
         }

         ☃xx.renameTo(☃xxxx);
         if (☃xx.exists()) {
            ☃xx.delete();
         }
      } catch (Exception var8) {
         var8.printStackTrace();
      }
   }

   @Override
   public void a(ato var1) {
      dn ☃ = ☃.a();
      dn ☃x = new dn();
      ☃x.a("Data", ☃);

      try {
         File ☃xx = new File(this.b, "level.dat_new");
         File ☃xxx = new File(this.b, "level.dat_old");
         File ☃xxxx = new File(this.b, "level.dat");
         dx.a(☃x, new FileOutputStream(☃xx));
         if (☃xxx.exists()) {
            ☃xxx.delete();
         }

         ☃xxxx.renameTo(☃xxx);
         if (☃xxxx.exists()) {
            ☃xxxx.delete();
         }

         ☃xx.renameTo(☃xxxx);
         if (☃xx.exists()) {
            ☃xx.delete();
         }
      } catch (Exception var7) {
         var7.printStackTrace();
      }
   }

   @Override
   public void a(wn var1) {
      try {
         dn ☃ = new dn();
         ☃.e(☃);
         File ☃x = new File(this.c, ☃.aK().toString() + ".dat.tmp");
         File ☃xx = new File(this.c, ☃.aK().toString() + ".dat");
         dx.a(☃, new FileOutputStream(☃x));
         if (☃xx.exists()) {
            ☃xx.delete();
         }

         ☃x.renameTo(☃xx);
      } catch (Exception var5) {
         a.warn("Failed to save player data for " + ☃.e_());
      }
   }

   @Override
   public dn b(wn var1) {
      dn ☃ = null;

      try {
         File ☃x = new File(this.c, ☃.aK().toString() + ".dat");
         if (☃x.exists() && ☃x.isFile()) {
            ☃ = dx.a(new FileInputStream(☃x));
         }
      } catch (Exception var4) {
         a.warn("Failed to load player data for " + ☃.e_());
      }

      if (☃ != null) {
         ☃.f(☃);
      }

      return ☃;
   }

   @Override
   public aty e() {
      return this;
   }

   @Override
   public String[] f() {
      String[] ☃ = this.c.list();
      if (☃ == null) {
         ☃ = new String[0];
      }

      for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
         if (☃[☃x].endsWith(".dat")) {
            ☃[☃x] = ☃[☃x].substring(0, ☃[☃x].length() - 4);
         }
      }

      return ☃;
   }

   @Override
   public void a() {
   }

   @Override
   public File a(String var1) {
      return new File(this.d, ☃ + ".dat");
   }

   @Override
   public String g() {
      return this.f;
   }
}
