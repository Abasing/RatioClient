import com.google.common.collect.Lists;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class atk extends atn {
   private static final Logger b = LogManager.getLogger();

   public atk(File var1) {
      super(☃);
   }

   @Override
   public String a() {
      return "Anvil";
   }

   @Override
   public List<ats> b() throws atq {
      if (this.a != null && this.a.exists() && this.a.isDirectory()) {
         List<ats> ☃ = Lists.newArrayList();
         File[] ☃x = this.a.listFiles();

         for (File ☃xx : ☃x) {
            if (☃xx.isDirectory()) {
               String ☃xxx = ☃xx.getName();
               ato ☃xxxx = this.c(☃xxx);
               if (☃xxxx != null && (☃xxxx.l() == 19132 || ☃xxxx.l() == 19133)) {
                  boolean ☃xxxxx = ☃xxxx.l() != this.c();
                  String ☃xxxxxx = ☃xxxx.k();
                  if (StringUtils.isEmpty(☃xxxxxx)) {
                     ☃xxxxxx = ☃xxx;
                  }

                  long ☃xxxxxxx = 0L;
                  ☃.add(new ats(☃xxx, ☃xxxxxx, ☃xxxx.m(), ☃xxxxxxx, ☃xxxx.r(), ☃xxxxx, ☃xxxx.t(), ☃xxxx.v()));
               }
            }
         }

         return ☃;
      } else {
         throw new atq("Unable to read or access folder where game worlds are saved!");
      }
   }

   protected int c() {
      return 19133;
   }

   @Override
   public void d() {
      ani.a();
   }

   @Override
   public atp a(String var1, boolean var2) {
      return new atj(this.a, ☃, ☃);
   }

   @Override
   public boolean a(String var1) {
      ato ☃ = this.c(☃);
      return ☃ != null && ☃.l() == 19132;
   }

   @Override
   public boolean b(String var1) {
      ato ☃ = this.c(☃);
      return ☃ != null && ☃.l() != this.c();
   }

   @Override
   public boolean a(String var1, nu var2) {
      ☃.a(0);
      List<File> ☃ = Lists.newArrayList();
      List<File> ☃x = Lists.newArrayList();
      List<File> ☃xx = Lists.newArrayList();
      File ☃xxx = new File(this.a, ☃);
      File ☃xxxx = new File(☃xxx, "DIM-1");
      File ☃xxxxx = new File(☃xxx, "DIM1");
      b.info("Scanning folders...");
      this.a(☃xxx, ☃);
      if (☃xxxx.exists()) {
         this.a(☃xxxx, ☃x);
      }

      if (☃xxxxx.exists()) {
         this.a(☃xxxxx, ☃xx);
      }

      int ☃xxxxxx = ☃.size() + ☃x.size() + ☃xx.size();
      b.info("Total conversion count is " + ☃xxxxxx);
      ato ☃xxxxxxx = this.c(☃);
      aec ☃xxxxxxxx = null;
      if (☃xxxxxxx.u() == adr.c) {
         ☃xxxxxxxx = new aef(ady.q, 0.5F);
      } else {
         ☃xxxxxxxx = new aec(☃xxxxxxx.b(), ☃xxxxxxx.u(), ☃xxxxxxx.B());
      }

      this.a(new File(☃xxx, "region"), ☃, ☃xxxxxxxx, 0, ☃xxxxxx, ☃);
      this.a(new File(☃xxxx, "region"), ☃x, new aef(ady.x, 0.0F), ☃.size(), ☃xxxxxx, ☃);
      this.a(new File(☃xxxxx, "region"), ☃xx, new aef(ady.y, 0.0F), ☃.size() + ☃x.size(), ☃xxxxxx, ☃);
      ☃xxxxxxx.e(19133);
      if (☃xxxxxxx.u() == adr.h) {
         ☃xxxxxxx.a(adr.b);
      }

      this.g(☃);
      atp ☃xxxxxxxxx = this.a(☃, false);
      ☃xxxxxxxxx.a(☃xxxxxxx);
      return true;
   }

   private void g(String var1) {
      File ☃ = new File(this.a, ☃);
      if (!☃.exists()) {
         b.warn("Unable to create level.dat_mcr backup");
      } else {
         File ☃x = new File(☃, "level.dat");
         if (!☃x.exists()) {
            b.warn("Unable to create level.dat_mcr backup");
         } else {
            File ☃xx = new File(☃, "level.dat_mcr");
            if (!☃x.renameTo(☃xx)) {
               b.warn("Unable to create level.dat_mcr backup");
            }
         }
      }
   }

   private void a(File var1, Iterable<File> var2, aec var3, int var4, int var5, nu var6) {
      for (File ☃ : ☃) {
         this.a(☃, ☃, ☃, ☃, ☃, ☃);
         ☃++;
         int ☃x = (int)Math.round(100.0 * ☃ / ☃);
         ☃.a(☃x);
      }
   }

   private void a(File var1, File var2, aec var3, int var4, int var5, nu var6) {
      try {
         String ☃ = ☃.getName();
         anh ☃x = new anh(☃);
         anh ☃xx = new anh(new File(☃, ☃.substring(0, ☃.length() - ".mcr".length()) + ".mca"));

         for (int ☃xxx = 0; ☃xxx < 32; ☃xxx++) {
            for (int ☃xxxx = 0; ☃xxxx < 32; ☃xxxx++) {
               if (☃x.c(☃xxx, ☃xxxx) && !☃xx.c(☃xxx, ☃xxxx)) {
                  DataInputStream ☃xxxxx = ☃x.a(☃xxx, ☃xxxx);
                  if (☃xxxxx == null) {
                     b.warn("Failed to fetch input stream");
                  } else {
                     dn ☃xxxxxx = dx.a(☃xxxxx);
                     ☃xxxxx.close();
                     dn ☃xxxxxxx = ☃xxxxxx.m("Level");
                     ang.a ☃xxxxxxxx = ang.a(☃xxxxxxx);
                     dn ☃xxxxxxxxx = new dn();
                     dn ☃xxxxxxxxxx = new dn();
                     ☃xxxxxxxxx.a("Level", ☃xxxxxxxxxx);
                     ang.a(☃xxxxxxxx, ☃xxxxxxxxxx, ☃);
                     DataOutputStream ☃xxxxxxxxxxx = ☃xx.b(☃xxx, ☃xxxx);
                     dx.a(☃xxxxxxxxx, (DataOutput)☃xxxxxxxxxxx);
                     ☃xxxxxxxxxxx.close();
                  }
               }
            }

            int ☃xxxxx = (int)Math.round(100.0 * (☃ * 1024) / (☃ * 1024));
            int ☃xxxxxx = (int)Math.round(100.0 * ((☃xxx + 1) * 32 + ☃ * 1024) / (☃ * 1024));
            if (☃xxxxxx > ☃xxxxx) {
               ☃.a(☃xxxxxx);
            }
         }

         ☃x.c();
         ☃xx.c();
      } catch (IOException var19) {
         var19.printStackTrace();
      }
   }

   private void a(File var1, Collection<File> var2) {
      File ☃ = new File(☃, "region");
      File[] ☃x = ☃.listFiles(new FilenameFilter() {
         @Override
         public boolean accept(File var1, String var2x) {
            return var2x.endsWith(".mcr");
         }
      });
      if (☃x != null) {
         Collections.addAll(☃, ☃x);
      }
   }
}
