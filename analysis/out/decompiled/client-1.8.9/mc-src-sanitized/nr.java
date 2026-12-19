import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;

public class nr implements TypeAdapterFactory {
   public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
      Class<T> snowman = snowman.getRawType();
      if (!snowman.isEnum()) {
         return null;
      } else {
         final Map<String, T> snowmanx = Maps.newHashMap();

         for (T snowmanxx : snowman.getEnumConstants()) {
            snowmanx.put(this.a(snowmanxx), snowmanxx);
         }

         return new TypeAdapter<T>() {
            public void write(JsonWriter var1, T var2x) throws IOException {
               if (var2x == null) {
                  snowman.nullValue();
               } else {
                  snowman.value(nr.this.a(var2x));
               }
            }

            public T read(JsonReader var1) throws IOException {
               if (snowman.peek() == JsonToken.NULL) {
                  snowman.nextNull();
                  return null;
               } else {
                  return snowman.get(snowman.nextString());
               }
            }
         };
      }
   }

   private String a(Object var1) {
      return snowman instanceof Enum ? ((Enum)snowman).name().toLowerCase(Locale.US) : snowman.toString().toLowerCase(Locale.US);
   }
}
