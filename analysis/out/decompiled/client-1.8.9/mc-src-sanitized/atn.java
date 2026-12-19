import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class atn implements atr {
   private static final Logger b = LogManager.getLogger();
   protected final File a;

   public atn(File var1) {
      if (!snowman.exists()) {
         snowman.mkdirs();
      }

      this.a = snowman;
   }

   @Override
   public String a() {
      return "Old Format";
   }

   @Override
   public List<ats> b() throws atq {
      List<ats> snowman = Lists.newArrayList();

      for (int snowmanx = 0; snowmanx < 5; snowmanx++) {
         String snowmanxx = "World" + (snowmanx + 1);
         ato snowmanxxx = this.c(snowmanxx);
         if (snowmanxxx != null) {
            snowman.add(new ats(snowmanxx, "", snowmanxxx.m(), snowmanxxx.h(), snowmanxxx.r(), false, snowmanxxx.t(), snowmanxxx.v()));
         }
      }

      return snowman;
   }

   @Override
   public void d() {
   }

   @Override
   public ato c(String var1) {
      File snowman = new File(this.a, snowman);
      if (!snowman.exists()) {
         return null;
      } else {
         File snowmanx = new File(snowman, "level.dat");
         if (snowmanx.exists()) {
            try {
               dn snowmanxx = dx.a(new FileInputStream(snowmanx));
               dn snowmanxxx = snowmanxx.m("Data");
               return new ato(snowmanxxx);
            } catch (Exception var7) {
               b.error("Exception reading " + snowmanx, var7);
            }
         }

         snowmanx = new File(snowman, "level.dat_old");
         if (snowmanx.exists()) {
            try {
               dn snowmanxx = dx.a(new FileInputStream(snowmanx));
               dn snowmanxxx = snowmanxx.m("Data");
               return new ato(snowmanxxx);
            } catch (Exception var6) {
               b.error("Exception reading " + snowmanx, var6);
            }
         }

         return null;
      }
   }

   @Override
   public void a(String var1, String var2) {
      File snowman = new File(this.a, snowman);
      if (snowman.exists()) {
         File snowmanx = new File(snowman, "level.dat");
         if (snowmanx.exists()) {
            try {
               dn snowmanxx = dx.a(new FileInputStream(snowmanx));
               dn snowmanxxx = snowmanxx.m("Data");
               snowmanxxx.a("LevelName", snowman);
               dx.a(snowmanxx, new FileOutputStream(snowmanx));
            } catch (Exception var7) {
               var7.printStackTrace();
            }
         }
      }
   }

   @Override
   public boolean d(String var1) {
      File snowman = new File(this.a, snowman);
      if (snowman.exists()) {
         return false;
      } else {
         try {
            snowman.mkdir();
            snowman.delete();
            return true;
         } catch (Throwable var4) {
            b.warn("Couldn't make new level", var4);
            return false;
         }
      }
   }

   @Override
   public boolean e(String var1) {
      File snowman = new File(this.a, snowman);
      if (!snowman.exists()) {
         return true;
      } else {
         b.info("Deleting level " + snowman);

         for (int snowmanx = 1; snowmanx <= 5; snowmanx++) {
            b.info("Attempt " + snowmanx + "...");
            if (a(snowman.listFiles())) {
               break;
            }

            b.warn("Unsuccessful in deleting contents.");
            if (snowmanx < 5) {
               try {
                  Thread.sleep(500L);
               } catch (InterruptedException var5) {
               }
            }
         }

         return snowman.delete();
      }
   }

   protected static boolean a(File[] var0) {
      for (int snowman = 0; snowman < snowman.length; snowman++) {
         File snowmanx = snowman[snowman];
         b.debug("Deleting " + snowmanx);
         if (snowmanx.isDirectory() && !a(snowmanx.listFiles())) {
            b.warn("Couldn't delete directory " + snowmanx);
            return false;
         }

         if (!snowmanx.delete()) {
            b.warn("Couldn't delete file " + snowmanx);
            return false;
         }
      }

      return true;
   }

   @Override
   public atp a(String var1, boolean var2) {
      return new atm(this.a, snowman, snowman);
   }

   @Override
   public boolean a(String var1) {
      return false;
   }

   @Override
   public boolean b(String var1) {
      return false;
   }

   @Override
   public boolean a(String var1, nu var2) {
      return false;
   }

   @Override
   public boolean f(String var1) {
      File snowman = new File(this.a, snowman);
      return snowman.isDirectory();
   }
}
