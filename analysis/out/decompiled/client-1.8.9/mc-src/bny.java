import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

public class bny {
   private final db<String, bny.a<? extends bnw>> a = new dd<>();
   private final GsonBuilder b = new GsonBuilder();
   private Gson c;

   public bny() {
      this.b.registerTypeHierarchyAdapter(eu.class, new eu.a());
      this.b.registerTypeHierarchyAdapter(ez.class, new ez.a());
      this.b.registerTypeAdapterFactory(new nr());
   }

   public <T extends bnw> void a(bnx<T> var1, Class<T> var2) {
      this.a.a(☃.a(), new bny.a<>(☃, ☃));
      this.b.registerTypeAdapter(☃, ☃);
      this.c = null;
   }

   public <T extends bnw> T a(String var1, JsonObject var2) {
      if (☃ == null) {
         throw new IllegalArgumentException("Metadata section name cannot be null");
      } else if (!☃.has(☃)) {
         return null;
      } else if (!☃.get(☃).isJsonObject()) {
         throw new IllegalArgumentException("Invalid metadata for '" + ☃ + "' - expected object, found " + ☃.get(☃));
      } else {
         bny.a<?> ☃ = this.a.a(☃);
         if (☃ == null) {
            throw new IllegalArgumentException("Don't know how to handle metadata section '" + ☃ + "'");
         } else {
            return (T)this.a().fromJson(☃.getAsJsonObject(☃), ☃.b);
         }
      }
   }

   private Gson a() {
      if (this.c == null) {
         this.c = this.b.create();
      }

      return this.c;
   }

   class a<T extends bnw> {
      final bnx<T> a;
      final Class<T> b;

      private a(bnx<T> var2, Class<T> var3) {
         this.a = ☃;
         this.b = ☃;
      }
   }
}
