import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import org.apache.commons.lang3.StringUtils;

public class ni {
   public static boolean a(JsonObject var0, String var1) {
      return !f(snowman, snowman) ? false : snowman.getAsJsonPrimitive(snowman).isString();
   }

   public static boolean a(JsonElement var0) {
      return !snowman.isJsonPrimitive() ? false : snowman.getAsJsonPrimitive().isString();
   }

   public static boolean c(JsonObject var0, String var1) {
      return !f(snowman, snowman) ? false : snowman.getAsJsonPrimitive(snowman).isBoolean();
   }

   public static boolean d(JsonObject var0, String var1) {
      return !g(snowman, snowman) ? false : snowman.get(snowman).isJsonArray();
   }

   public static boolean f(JsonObject var0, String var1) {
      return !g(snowman, snowman) ? false : snowman.get(snowman).isJsonPrimitive();
   }

   public static boolean g(JsonObject var0, String var1) {
      return snowman == null ? false : snowman.get(snowman) != null;
   }

   public static String a(JsonElement var0, String var1) {
      if (snowman.isJsonPrimitive()) {
         return snowman.getAsString();
      } else {
         throw new JsonSyntaxException("Expected " + snowman + " to be a string, was " + d(snowman));
      }
   }

   public static String h(JsonObject var0, String var1) {
      if (snowman.has(snowman)) {
         return a(snowman.get(snowman), snowman);
      } else {
         throw new JsonSyntaxException("Missing " + snowman + ", expected to find a string");
      }
   }

   public static String a(JsonObject var0, String var1, String var2) {
      return snowman.has(snowman) ? a(snowman.get(snowman), snowman) : snowman;
   }

   public static boolean b(JsonElement var0, String var1) {
      if (snowman.isJsonPrimitive()) {
         return snowman.getAsBoolean();
      } else {
         throw new JsonSyntaxException("Expected " + snowman + " to be a Boolean, was " + d(snowman));
      }
   }

   public static boolean i(JsonObject var0, String var1) {
      if (snowman.has(snowman)) {
         return b(snowman.get(snowman), snowman);
      } else {
         throw new JsonSyntaxException("Missing " + snowman + ", expected to find a Boolean");
      }
   }

   public static boolean a(JsonObject var0, String var1, boolean var2) {
      return snowman.has(snowman) ? b(snowman.get(snowman), snowman) : snowman;
   }

   public static float d(JsonElement var0, String var1) {
      if (snowman.isJsonPrimitive() && snowman.getAsJsonPrimitive().isNumber()) {
         return snowman.getAsFloat();
      } else {
         throw new JsonSyntaxException("Expected " + snowman + " to be a Float, was " + d(snowman));
      }
   }

   public static float k(JsonObject var0, String var1) {
      if (snowman.has(snowman)) {
         return d(snowman.get(snowman), snowman);
      } else {
         throw new JsonSyntaxException("Missing " + snowman + ", expected to find a Float");
      }
   }

   public static float a(JsonObject var0, String var1, float var2) {
      return snowman.has(snowman) ? d(snowman.get(snowman), snowman) : snowman;
   }

   public static int f(JsonElement var0, String var1) {
      if (snowman.isJsonPrimitive() && snowman.getAsJsonPrimitive().isNumber()) {
         return snowman.getAsInt();
      } else {
         throw new JsonSyntaxException("Expected " + snowman + " to be a Int, was " + d(snowman));
      }
   }

   public static int m(JsonObject var0, String var1) {
      if (snowman.has(snowman)) {
         return f(snowman.get(snowman), snowman);
      } else {
         throw new JsonSyntaxException("Missing " + snowman + ", expected to find a Int");
      }
   }

   public static int a(JsonObject var0, String var1, int var2) {
      return snowman.has(snowman) ? f(snowman.get(snowman), snowman) : snowman;
   }

   public static JsonObject l(JsonElement var0, String var1) {
      if (snowman.isJsonObject()) {
         return snowman.getAsJsonObject();
      } else {
         throw new JsonSyntaxException("Expected " + snowman + " to be a JsonObject, was " + d(snowman));
      }
   }

   public static JsonObject s(JsonObject var0, String var1) {
      if (snowman.has(snowman)) {
         return l(snowman.get(snowman), snowman);
      } else {
         throw new JsonSyntaxException("Missing " + snowman + ", expected to find a JsonObject");
      }
   }

   public static JsonObject a(JsonObject var0, String var1, JsonObject var2) {
      return snowman.has(snowman) ? l(snowman.get(snowman), snowman) : snowman;
   }

   public static JsonArray m(JsonElement var0, String var1) {
      if (snowman.isJsonArray()) {
         return snowman.getAsJsonArray();
      } else {
         throw new JsonSyntaxException("Expected " + snowman + " to be a JsonArray, was " + d(snowman));
      }
   }

   public static JsonArray t(JsonObject var0, String var1) {
      if (snowman.has(snowman)) {
         return m(snowman.get(snowman), snowman);
      } else {
         throw new JsonSyntaxException("Missing " + snowman + ", expected to find a JsonArray");
      }
   }

   public static JsonArray a(JsonObject var0, String var1, JsonArray var2) {
      return snowman.has(snowman) ? m(snowman.get(snowman), snowman) : snowman;
   }

   public static String d(JsonElement var0) {
      String snowman = StringUtils.abbreviateMiddle(String.valueOf(snowman), "...", 10);
      if (snowman == null) {
         return "null (missing)";
      } else if (snowman.isJsonNull()) {
         return "null (json)";
      } else if (snowman.isJsonArray()) {
         return "an array (" + snowman + ")";
      } else if (snowman.isJsonObject()) {
         return "an object (" + snowman + ")";
      } else {
         if (snowman.isJsonPrimitive()) {
            JsonPrimitive snowmanx = snowman.getAsJsonPrimitive();
            if (snowmanx.isNumber()) {
               return "a number (" + snowman + ")";
            }

            if (snowmanx.isBoolean()) {
               return "a boolean (" + snowman + ")";
            }
         }

         return snowman;
      }
   }
}
