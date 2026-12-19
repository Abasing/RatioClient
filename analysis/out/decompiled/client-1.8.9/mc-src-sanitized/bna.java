import com.google.common.collect.ImmutableSet;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Set;

public class bna implements bnk {
   public static final Set<String> a = ImmutableSet.of("minecraft", "realms");
   private final Map<String, File> b;

   public bna(Map<String, File> var1) {
      this.b = snowman;
   }

   @Override
   public InputStream a(jy var1) throws IOException {
      InputStream snowman = this.d(snowman);
      if (snowman != null) {
         return snowman;
      } else {
         InputStream snowmanx = this.c(snowman);
         if (snowmanx != null) {
            return snowmanx;
         } else {
            throw new FileNotFoundException(snowman.a());
         }
      }
   }

   public InputStream c(jy var1) throws FileNotFoundException {
      File snowman = this.b.get(snowman.toString());
      return snowman != null && snowman.isFile() ? new FileInputStream(snowman) : null;
   }

   private InputStream d(jy var1) {
      return bna.class.getResourceAsStream("/assets/" + snowman.b() + "/" + snowman.a());
   }

   @Override
   public boolean b(jy var1) {
      return this.d(snowman) != null || this.b.containsKey(snowman.toString());
   }

   @Override
   public Set<String> c() {
      return a;
   }

   @Override
   public <T extends bnw> T a(bny var1, String var2) throws IOException {
      try {
         InputStream snowman = new FileInputStream(this.b.get("pack.mcmeta"));
         return bmx.a(snowman, snowman, snowman);
      } catch (RuntimeException var4) {
         return null;
      } catch (FileNotFoundException var5) {
         return null;
      }
   }

   @Override
   public BufferedImage a() throws IOException {
      return bml.a(bna.class.getResourceAsStream("/" + new jy("pack.png").a()));
   }

   @Override
   public String b() {
      return "Default";
   }
}
