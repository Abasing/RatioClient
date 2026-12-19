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
      if (!☃.exists()) {
         ☃.mkdirs();
      }

      this.a = ☃;
   }

   @Override
   public String a() {
      return "Old Format";
   }

   @Override
   public List<ats> b() throws atq {
      List<ats> ☃ = Lists.newArrayList();

      for (int ☃x = 0; ☃x < 5; ☃x++) {
         String ☃xx = "World" + (☃x + 1);
         ato ☃xxx = this.c(☃xx);
         if (☃xxx != null) {
            ☃.add(new ats(☃xx, "", ☃xxx.m(), ☃xxx.h(), ☃xxx.r(), false, ☃xxx.t(), ☃xxx.v()));
         }
      }

      return ☃;
   }

   @Override
   public void d() {
   }

   @Override
   public ato c(String var1) {
      File ☃ = new File(this.a, ☃);
      if (!☃.exists()) {
         return null;
      } else {
         File ☃x = new File(☃, "level.dat");
         if (☃x.exists()) {
            try {
               dn ☃xx = dx.a(new FileInputStream(☃x));
               dn ☃xxx = ☃xx.m("Data");
               return new ato(☃xxx);
            } catch (Exception var7) {
               b.error("Exception reading " + ☃x, var7);
            }
         }

         ☃x = new File(☃, "level.dat_old");
         if (☃x.exists()) {
            try {
               dn ☃xx = dx.a(new FileInputStream(☃x));
               dn ☃xxx = ☃xx.m("Data");
               return new ato(☃xxx);
            } catch (Exception var6) {
               b.error("Exception reading " + ☃x, var6);
            }
         }

         return null;
      }
   }

   @Override
   public void a(String var1, String var2) {
      File ☃ = new File(this.a, ☃);
      if (☃.exists()) {
         File ☃x = new File(☃, "level.dat");
         if (☃x.exists()) {
            try {
               dn ☃xx = dx.a(new FileInputStream(☃x));
               dn ☃xxx = ☃xx.m("Data");
               ☃xxx.a("LevelName", ☃);
               dx.a(☃xx, new FileOutputStream(☃x));
            } catch (Exception var7) {
               var7.printStackTrace();
            }
         }
      }
   }

   @Override
   public boolean d(String var1) {
      File ☃ = new File(this.a, ☃);
      if (☃.exists()) {
         return false;
      } else {
         try {
            ☃.mkdir();
            ☃.delete();
            return true;
         } catch (Throwable var4) {
            b.warn("Couldn't make new level", var4);
            return false;
         }
      }
   }

   @Override
   public boolean e(String var1) {
      File ☃ = new File(this.a, ☃);
      if (!☃.exists()) {
         return true;
      } else {
         b.info("Deleting level " + ☃);

         for (int ☃x = 1; ☃x <= 5; ☃x++) {
            b.info("Attempt " + ☃x + "...");
            if (a(☃.listFiles())) {
               break;
            }

            b.warn("Unsuccessful in deleting contents.");
            if (☃x < 5) {
               try {
                  Thread.sleep(500L);
               } catch (InterruptedException var5) {
               }
            }
         }

         return ☃.delete();
      }
   }

   protected static boolean a(File[] var0) {
      for (int ☃ = 0; ☃ < ☃.length; ☃++) {
         File ☃x = ☃[☃];
         b.debug("Deleting " + ☃x);
         if (☃x.isDirectory() && !a(☃x.listFiles())) {
            b.warn("Couldn't delete directory " + ☃x);
            return false;
         }

         if (!☃x.delete()) {
            b.warn("Couldn't delete file " + ☃x);
            return false;
         }
      }

      return true;
   }

   @Override
   public atp a(String var1, boolean var2) {
      return new atm(this.a, ☃, ☃);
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
      File ☃ = new File(this.a, ☃);
      return ☃.isDirectory();
   }
}
