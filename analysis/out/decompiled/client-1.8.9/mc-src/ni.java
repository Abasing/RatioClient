import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import org.apache.commons.lang3.StringUtils;

public class ni {
   public static boolean a(JsonObject var0, String var1) {
      return !f(☃, ☃) ? false : ☃.getAsJsonPrimitive(☃).isString();
   }

   public static boolean a(JsonElement var0) {
      return !☃.isJsonPrimitive() ? false : ☃.getAsJsonPrimitive().isString();
   }

   public static boolean c(JsonObject var0, String var1) {
      return !f(☃, ☃) ? false : ☃.getAsJsonPrimitive(☃).isBoolean();
   }

   public static boolean d(JsonObject var0, String var1) {
      return !g(☃, ☃) ? false : ☃.get(☃).isJsonArray();
   }

   public static boolean f(JsonObject var0, String var1) {
      return !g(☃, ☃) ? false : ☃.get(☃).isJsonPrimitive();
   }

   public static boolean g(JsonObject var0, String var1) {
      return ☃ == null ? false : ☃.get(☃) != null;
   }

   public static String a(JsonElement var0, String var1) {
      if (☃.isJsonPrimitive()) {
         return ☃.getAsString();
      } else {
         throw new JsonSyntaxException("Expected " + ☃ + " to be a string, was " + d(☃));
      }
   }

   public static String h(JsonObject var0, String var1) {
      if (☃.has(☃)) {
         return a(☃.get(☃), ☃);
      } else {
         throw new JsonSyntaxException("Missing " + ☃ + ", expected to find a string");
      }
   }

   public static String a(JsonObject var0, String var1, String var2) {
      return ☃.has(☃) ? a(☃.get(☃), ☃) : ☃;
   }

   public static boolean b(JsonElement var0, String var1) {
      if (☃.isJsonPrimitive()) {
         return ☃.getAsBoolean();
      } else {
         throw new JsonSyntaxException("Expected " + ☃ + " to be a Boolean, was " + d(☃));
      }
   }

   public static boolean i(JsonObject var0, String var1) {
      if (☃.has(☃)) {
         return b(☃.get(☃), ☃);
      } else {
         throw new JsonSyntaxException("Missing " + ☃ + ", expected to find a Boolean");
      }
   }

   public static boolean a(JsonObject var0, String var1, boolean var2) {
      return ☃.has(☃) ? b(☃.get(☃), ☃) : ☃;
   }

   public static float d(JsonElement var0, String var1) {
      if (☃.isJsonPrimitive() && ☃.getAsJsonPrimitive().isNumber()) {
         return ☃.getAsFloat();
      } else {
         throw new JsonSyntaxException("Expected " + ☃ + " to be a Float, was " + d(☃));
      }
   }

   public static float k(JsonObject var0, String var1) {
      if (☃.has(☃)) {
         return d(☃.get(☃), ☃);
      } else {
         throw new JsonSyntaxException("Missing " + ☃ + ", expected to find a Float");
      }
   }

   public static float a(JsonObject var0, String var1, float var2) {
      return ☃.has(☃) ? d(☃.get(☃), ☃) : ☃;
   }

   public static int f(JsonElement var0, String var1) {
      if (☃.isJsonPrimitive() && ☃.getAsJsonPrimitive().isNumber()) {
         return ☃.getAsInt();
      } else {
         throw new JsonSyntaxException("Expected " + ☃ + " to be a Int, was " + d(☃));
      }
   }

   public static int m(JsonObject var0, String var1) {
      if (☃.has(☃)) {
         return f(☃.get(☃), ☃);
      } else {
         throw new JsonSyntaxException("Missing " + ☃ + ", expected to find a Int");
      }
   }

   public static int a(JsonObject var0, String var1, int var2) {
      return ☃.has(☃) ? f(☃.get(☃), ☃) : ☃;
   }

   public static JsonObject l(JsonElement var0, String var1) {
      if (☃.isJsonObject()) {
         return ☃.getAsJsonObject();
      } else {
         throw new JsonSyntaxException("Expected " + ☃ + " to be a JsonObject, was " + d(☃));
      }
   }

   public static JsonObject s(JsonObject var0, String var1) {
      if (☃.has(☃)) {
         return l(☃.get(☃), ☃);
      } else {
         throw new JsonSyntaxException("Missing " + ☃ + ", expected to find a JsonObject");
      }
   }

   public static JsonObject a(JsonObject var0, String var1, JsonObject var2) {
      return ☃.has(☃) ? l(☃.get(☃), ☃) : ☃;
   }

   public static JsonArray m(JsonElement var0, String var1) {
      if (☃.isJsonArray()) {
         return ☃.getAsJsonArray();
      } else {
         throw new JsonSyntaxException("Expected " + ☃ + " to be a JsonArray, was " + d(☃));
      }
   }

   public static JsonArray t(JsonObject var0, String var1) {
      if (☃.has(☃)) {
         return m(☃.get(☃), ☃);
      } else {
         throw new JsonSyntaxException("Missing " + ☃ + ", expected to find a JsonArray");
      }
   }

   public static JsonArray a(JsonObject var0, String var1, JsonArray var2) {
      return ☃.has(☃) ? m(☃.get(☃), ☃) : ☃;
   }

   public static String d(JsonElement var0) {
      String ☃ = StringUtils.abbreviateMiddle(String.valueOf(☃), "...", 10);
      if (☃ == null) {
         return "null (missing)";
      } else if (☃.isJsonNull()) {
         return "null (json)";
      } else if (☃.isJsonArray()) {
         return "an array (" + ☃ + ")";
      } else if (☃.isJsonObject()) {
         return "an object (" + ☃ + ")";
      } else {
         if (☃.isJsonPrimitive()) {
            JsonPrimitive ☃x = ☃.getAsJsonPrimitive();
            if (☃x.isNumber()) {
               return "a number (" + ☃ + ")";
            }

            if (☃x.isBoolean()) {
               return "a boolean (" + ☃ + ")";
            }
         }

         return ☃;
      }
   }
}
