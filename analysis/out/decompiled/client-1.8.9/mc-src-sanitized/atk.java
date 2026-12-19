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
      super(snowman);
   }

   @Override
   public String a() {
      return "Anvil";
   }

   @Override
   public List<ats> b() throws atq {
      if (this.a != null && this.a.exists() && this.a.isDirectory()) {
         List<ats> snowman = Lists.newArrayList();
         File[] snowmanx = this.a.listFiles();

         for (File snowmanxx : snowmanx) {
            if (snowmanxx.isDirectory()) {
               String snowmanxxx = snowmanxx.getName();
               ato snowmanxxxx = this.c(snowmanxxx);
               if (snowmanxxxx != null && (snowmanxxxx.l() == 19132 || snowmanxxxx.l() == 19133)) {
                  boolean snowmanxxxxx = snowmanxxxx.l() != this.c();
                  String snowmanxxxxxx = snowmanxxxx.k();
                  if (StringUtils.isEmpty(snowmanxxxxxx)) {
                     snowmanxxxxxx = snowmanxxx;
                  }

                  long snowmanxxxxxxx = 0L;
                  snowman.add(new ats(snowmanxxx, snowmanxxxxxx, snowmanxxxx.m(), snowmanxxxxxxx, snowmanxxxx.r(), snowmanxxxxx, snowmanxxxx.t(), snowmanxxxx.v()));
               }
            }
         }

         return snowman;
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
      return new atj(this.a, snowman, snowman);
   }

   @Override
   public boolean a(String var1) {
      ato snowman = this.c(snowman);
      return snowman != null && snowman.l() == 19132;
   }

   @Override
   public boolean b(String var1) {
      ato snowman = this.c(snowman);
      return snowman != null && snowman.l() != this.c();
   }

   @Override
   public boolean a(String var1, nu var2) {
      snowman.a(0);
      List<File> snowman = Lists.newArrayList();
      List<File> snowmanx = Lists.newArrayList();
      List<File> snowmanxx = Lists.newArrayList();
      File snowmanxxx = new File(this.a, snowman);
      File snowmanxxxx = new File(snowmanxxx, "DIM-1");
      File snowmanxxxxx = new File(snowmanxxx, "DIM1");
      b.info("Scanning folders...");
      this.a(snowmanxxx, snowman);
      if (snowmanxxxx.exists()) {
         this.a(snowmanxxxx, snowmanx);
      }

      if (snowmanxxxxx.exists()) {
         this.a(snowmanxxxxx, snowmanxx);
      }

      int snowmanxxxxxx = snowman.size() + snowmanx.size() + snowmanxx.size();
      b.info("Total conversion count is " + snowmanxxxxxx);
      ato snowmanxxxxxxx = this.c(snowman);
      aec snowmanxxxxxxxx = null;
      if (snowmanxxxxxxx.u() == adr.c) {
         snowmanxxxxxxxx = new aef(ady.q, 0.5F);
      } else {
         snowmanxxxxxxxx = new aec(snowmanxxxxxxx.b(), snowmanxxxxxxx.u(), snowmanxxxxxxx.B());
      }

      this.a(new File(snowmanxxx, "region"), snowman, snowmanxxxxxxxx, 0, snowmanxxxxxx, snowman);
      this.a(new File(snowmanxxxx, "region"), snowmanx, new aef(ady.x, 0.0F), snowman.size(), snowmanxxxxxx, snowman);
      this.a(new File(snowmanxxxxx, "region"), snowmanxx, new aef(ady.y, 0.0F), snowman.size() + snowmanx.size(), snowmanxxxxxx, snowman);
      snowmanxxxxxxx.e(19133);
      if (snowmanxxxxxxx.u() == adr.h) {
         snowmanxxxxxxx.a(adr.b);
      }

      this.g(snowman);
      atp snowmanxxxxxxxxx = this.a(snowman, false);
      snowmanxxxxxxxxx.a(snowmanxxxxxxx);
      return true;
   }

   private void g(String var1) {
      File snowman = new File(this.a, snowman);
      if (!snowman.exists()) {
         b.warn("Unable to create level.dat_mcr backup");
      } else {
         File snowmanx = new File(snowman, "level.dat");
         if (!snowmanx.exists()) {
            b.warn("Unable to create level.dat_mcr backup");
         } else {
            File snowmanxx = new File(snowman, "level.dat_mcr");
            if (!snowmanx.renameTo(snowmanxx)) {
               b.warn("Unable to create level.dat_mcr backup");
            }
         }
      }
   }

   private void a(File var1, Iterable<File> var2, aec var3, int var4, int var5, nu var6) {
      for (File snowman : snowman) {
         this.a(snowman, snowman, snowman, snowman, snowman, snowman);
         snowman++;
         int snowmanx = (int)Math.round(100.0 * snowman / snowman);
         snowman.a(snowmanx);
      }
   }

   private void a(File var1, File var2, aec var3, int var4, int var5, nu var6) {
      try {
         String snowman = snowman.getName();
         anh snowmanx = new anh(snowman);
         anh snowmanxx = new anh(new File(snowman, snowman.substring(0, snowman.length() - ".mcr".length()) + ".mca"));

         for (int snowmanxxx = 0; snowmanxxx < 32; snowmanxxx++) {
            for (int snowmanxxxx = 0; snowmanxxxx < 32; snowmanxxxx++) {
               if (snowmanx.c(snowmanxxx, snowmanxxxx) && !snowmanxx.c(snowmanxxx, snowmanxxxx)) {
                  DataInputStream snowmanxxxxx = snowmanx.a(snowmanxxx, snowmanxxxx);
                  if (snowmanxxxxx == null) {
                     b.warn("Failed to fetch input stream");
                  } else {
                     dn snowmanxxxxxx = dx.a(snowmanxxxxx);
                     snowmanxxxxx.close();
                     dn snowmanxxxxxxx = snowmanxxxxxx.m("Level");
                     ang.a snowmanxxxxxxxx = ang.a(snowmanxxxxxxx);
                     dn snowmanxxxxxxxxx = new dn();
                     dn snowmanxxxxxxxxxx = new dn();
                     snowmanxxxxxxxxx.a("Level", snowmanxxxxxxxxxx);
                     ang.a(snowmanxxxxxxxx, snowmanxxxxxxxxxx, snowman);
                     DataOutputStream snowmanxxxxxxxxxxx = snowmanxx.b(snowmanxxx, snowmanxxxx);
                     dx.a(snowmanxxxxxxxxx, (DataOutput)snowmanxxxxxxxxxxx);
                     snowmanxxxxxxxxxxx.close();
                  }
               }
            }

            int snowmanxxxxx = (int)Math.round(100.0 * (snowman * 1024) / (snowman * 1024));
            int snowmanxxxxxx = (int)Math.round(100.0 * ((snowmanxxx + 1) * 32 + snowman * 1024) / (snowman * 1024));
            if (snowmanxxxxxx > snowmanxxxxx) {
               snowman.a(snowmanxxxxxx);
            }
         }

         snowmanx.c();
         snowmanxx.c();
      } catch (IOException var19) {
         var19.printStackTrace();
      }
   }

   private void a(File var1, Collection<File> var2) {
      File snowman = new File(snowman, "region");
      File[] snowmanx = snowman.listFiles(new FilenameFilter() {
         @Override
         public boolean accept(File var1, String var2x) {
            return var2x.endsWith(".mcr");
         }
      });
      if (snowmanx != null) {
         Collections.addAll(snowman, snowmanx);
      }
   }
}
