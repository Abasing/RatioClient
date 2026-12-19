import com.google.common.base.Charsets;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class bmx implements bnk {
   private static final Logger b = LogManager.getLogger();
   protected final File a;

   public bmx(File var1) {
      this.a = ☃;
   }

   private static String c(jy var0) {
      return String.format("%s/%s/%s", "assets", ☃.b(), ☃.a());
   }

   protected static String a(File var0, File var1) {
      return ☃.toURI().relativize(☃.toURI()).getPath();
   }

   @Override
   public InputStream a(jy var1) throws IOException {
      return this.a(c(☃));
   }

   @Override
   public boolean b(jy var1) {
      return this.b(c(☃));
   }

   protected abstract InputStream a(String var1) throws IOException;

   protected abstract boolean b(String var1);

   protected void c(String var1) {
      b.warn("ResourcePack: ignored non-lowercase namespace: %s in %s", new Object[]{☃, this.a});
   }

   @Override
   public <T extends bnw> T a(bny var1, String var2) throws IOException {
      return a(☃, this.a("pack.mcmeta"), ☃);
   }

   static <T extends bnw> T a(bny var0, InputStream var1, String var2) {
      JsonObject ☃ = null;
      BufferedReader ☃x = null;

      try {
         ☃x = new BufferedReader(new InputStreamReader(☃, Charsets.UTF_8));
         ☃ = new JsonParser().parse(☃x).getAsJsonObject();
      } catch (RuntimeException var9) {
         throw new JsonParseException(var9);
      } finally {
         IOUtils.closeQuietly(☃x);
      }

      return ☃.a(☃, ☃);
   }

   @Override
   public BufferedImage a() throws IOException {
      return bml.a(this.a("pack.png"));
   }

   @Override
   public String b() {
      return this.a.getName();
   }
}
