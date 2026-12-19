import com.google.common.collect.Sets;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import org.apache.commons.io.filefilter.DirectoryFileFilter;

public class bnd extends bmx {
   public bnd(File var1) {
      super(snowman);
   }

   @Override
   protected InputStream a(String var1) throws IOException {
      return new BufferedInputStream(new FileInputStream(new File(this.a, snowman)));
   }

   @Override
   protected boolean b(String var1) {
      return new File(this.a, snowman).isFile();
   }

   @Override
   public Set<String> c() {
      Set<String> snowman = Sets.newHashSet();
      File snowmanx = new File(this.a, "assets/");
      if (snowmanx.isDirectory()) {
         for (File snowmanxx : snowmanx.listFiles(DirectoryFileFilter.DIRECTORY)) {
            String snowmanxxx = a(snowmanx, snowmanxx);
            if (!snowmanxxx.equals(snowmanxxx.toLowerCase())) {
               this.c(snowmanxxx);
            } else {
               snowman.add(snowmanxxx.substring(0, snowmanxxx.length() - 1));
            }
         }
      }

      return snowman;
   }
}
