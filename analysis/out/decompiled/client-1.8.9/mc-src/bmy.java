import com.google.common.base.Charsets;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmy {
   private static final Logger a = LogManager.getLogger();
   private final Map<String, File> b = Maps.newHashMap();

   public bmy(File var1, String var2) {
      if (☃ != null) {
         File ☃ = new File(☃, "objects");
         File ☃x = new File(☃, "indexes/" + ☃ + ".json");
         BufferedReader ☃xx = null;

         try {
            ☃xx = Files.newReader(☃x, Charsets.UTF_8);
            JsonObject ☃xxx = new JsonParser().parse(☃xx).getAsJsonObject();
            JsonObject ☃xxxx = ni.a(☃xxx, "objects", null);
            if (☃xxxx != null) {
               for (Entry<String, JsonElement> ☃xxxxx : ☃xxxx.entrySet()) {
                  JsonObject ☃xxxxxx = (JsonObject)☃xxxxx.getValue();
                  String ☃xxxxxxx = ☃xxxxx.getKey();
                  String[] ☃xxxxxxxx = ☃xxxxxxx.split("/", 2);
                  String ☃xxxxxxxxx = ☃xxxxxxxx.length == 1 ? ☃xxxxxxxx[0] : ☃xxxxxxxx[0] + ":" + ☃xxxxxxxx[1];
                  String ☃xxxxxxxxxx = ni.h(☃xxxxxx, "hash");
                  File ☃xxxxxxxxxxx = new File(☃, ☃xxxxxxxxxx.substring(0, 2) + "/" + ☃xxxxxxxxxx);
                  this.b.put(☃xxxxxxxxx, ☃xxxxxxxxxxx);
               }
            }
         } catch (JsonParseException var20) {
            a.error("Unable to parse resource index file: " + ☃x);
         } catch (FileNotFoundException var21) {
            a.error("Can't find the resource index file: " + ☃x);
         } finally {
            IOUtils.closeQuietly(☃xx);
         }
      }
   }

   public Map<String, File> a() {
      return this.b;
   }
}
