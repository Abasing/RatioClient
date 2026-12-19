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
      if (snowman != null) {
         File snowman = new File(snowman, "objects");
         File snowmanx = new File(snowman, "indexes/" + snowman + ".json");
         BufferedReader snowmanxx = null;

         try {
            snowmanxx = Files.newReader(snowmanx, Charsets.UTF_8);
            JsonObject snowmanxxx = new JsonParser().parse(snowmanxx).getAsJsonObject();
            JsonObject snowmanxxxx = ni.a(snowmanxxx, "objects", null);
            if (snowmanxxxx != null) {
               for (Entry<String, JsonElement> snowmanxxxxx : snowmanxxxx.entrySet()) {
                  JsonObject snowmanxxxxxx = (JsonObject)snowmanxxxxx.getValue();
                  String snowmanxxxxxxx = snowmanxxxxx.getKey();
                  String[] snowmanxxxxxxxx = snowmanxxxxxxx.split("/", 2);
                  String snowmanxxxxxxxxx = snowmanxxxxxxxx.length == 1 ? snowmanxxxxxxxx[0] : snowmanxxxxxxxx[0] + ":" + snowmanxxxxxxxx[1];
                  String snowmanxxxxxxxxxx = ni.h(snowmanxxxxxx, "hash");
                  File snowmanxxxxxxxxxxx = new File(snowman, snowmanxxxxxxxxxx.substring(0, 2) + "/" + snowmanxxxxxxxxxx);
                  this.b.put(snowmanxxxxxxxxx, snowmanxxxxxxxxxxx);
               }
            }
         } catch (JsonParseException var20) {
            a.error("Unable to parse resource index file: " + snowmanx);
         } catch (FileNotFoundException var21) {
            a.error("Can't find the resource index file: " + snowmanx);
         } finally {
            IOUtils.closeQuietly(snowmanxx);
         }
      }
   }

   public Map<String, File> a() {
      return this.b;
   }
}
