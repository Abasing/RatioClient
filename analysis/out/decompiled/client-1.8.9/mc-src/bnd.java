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
      super(☃);
   }

   @Override
   protected InputStream a(String var1) throws IOException {
      return new BufferedInputStream(new FileInputStream(new File(this.a, ☃)));
   }

   @Override
   protected boolean b(String var1) {
      return new File(this.a, ☃).isFile();
   }

   @Override
   public Set<String> c() {
      Set<String> ☃ = Sets.newHashSet();
      File ☃x = new File(this.a, "assets/");
      if (☃x.isDirectory()) {
         for (File ☃xx : ☃x.listFiles(DirectoryFileFilter.DIRECTORY)) {
            String ☃xxx = a(☃x, ☃xx);
            if (!☃xxx.equals(☃xxx.toLowerCase())) {
               this.c(☃xxx);
            } else {
               ☃.add(☃xxx.substring(0, ☃xxx.length() - 1));
            }
         }
      }

      return ☃;
   }
}
