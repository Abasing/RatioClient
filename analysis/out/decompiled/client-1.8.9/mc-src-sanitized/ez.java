import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public class ez {
   private ez a;
   private a b;
   private Boolean c;
   private Boolean d;
   private Boolean e;
   private Boolean f;
   private Boolean g;
   private et h;
   private ew i;
   private String j;
   private static final ez k = new ez() {
      @Override
      public a a() {
         return null;
      }

      @Override
      public boolean b() {
         return false;
      }

      @Override
      public boolean c() {
         return false;
      }

      @Override
      public boolean d() {
         return false;
      }

      @Override
      public boolean e() {
         return false;
      }

      @Override
      public boolean f() {
         return false;
      }

      @Override
      public et h() {
         return null;
      }

      @Override
      public ew i() {
         return null;
      }

      @Override
      public String j() {
         return null;
      }

      @Override
      public ez a(a var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public ez a(Boolean var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public ez b(Boolean var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public ez c(Boolean var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public ez d(Boolean var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public ez e(Boolean var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public ez a(et var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public ez a(ew var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public ez a(ez var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public String toString() {
         return "Style.ROOT";
      }

      @Override
      public ez m() {
         return this;
      }

      @Override
      public ez n() {
         return this;
      }

      @Override
      public String k() {
         return "";
      }
   };

   public a a() {
      return this.b == null ? this.o().a() : this.b;
   }

   public boolean b() {
      return this.c == null ? this.o().b() : this.c;
   }

   public boolean c() {
      return this.d == null ? this.o().c() : this.d;
   }

   public boolean d() {
      return this.f == null ? this.o().d() : this.f;
   }

   public boolean e() {
      return this.e == null ? this.o().e() : this.e;
   }

   public boolean f() {
      return this.g == null ? this.o().f() : this.g;
   }

   public boolean g() {
      return this.c == null && this.d == null && this.f == null && this.e == null && this.g == null && this.b == null && this.h == null && this.i == null;
   }

   public et h() {
      return this.h == null ? this.o().h() : this.h;
   }

   public ew i() {
      return this.i == null ? this.o().i() : this.i;
   }

   public String j() {
      return this.j == null ? this.o().j() : this.j;
   }

   public ez a(a var1) {
      this.b = snowman;
      return this;
   }

   public ez a(Boolean var1) {
      this.c = snowman;
      return this;
   }

   public ez b(Boolean var1) {
      this.d = snowman;
      return this;
   }

   public ez c(Boolean var1) {
      this.f = snowman;
      return this;
   }

   public ez d(Boolean var1) {
      this.e = snowman;
      return this;
   }

   public ez e(Boolean var1) {
      this.g = snowman;
      return this;
   }

   public ez a(et var1) {
      this.h = snowman;
      return this;
   }

   public ez a(ew var1) {
      this.i = snowman;
      return this;
   }

   public ez a(String var1) {
      this.j = snowman;
      return this;
   }

   public ez a(ez var1) {
      this.a = snowman;
      return this;
   }

   public String k() {
      if (this.g()) {
         return this.a != null ? this.a.k() : "";
      } else {
         StringBuilder snowman = new StringBuilder();
         if (this.a() != null) {
            snowman.append(this.a());
         }

         if (this.b()) {
            snowman.append(a.r);
         }

         if (this.c()) {
            snowman.append(a.u);
         }

         if (this.e()) {
            snowman.append(a.t);
         }

         if (this.f()) {
            snowman.append(a.q);
         }

         if (this.d()) {
            snowman.append(a.s);
         }

         return snowman.toString();
      }
   }

   private ez o() {
      return this.a == null ? k : this.a;
   }

   @Override
   public String toString() {
      return "Style{hasParent="
         + (this.a != null)
         + ", color="
         + this.b
         + ", bold="
         + this.c
         + ", italic="
         + this.d
         + ", underlined="
         + this.e
         + ", obfuscated="
         + this.g
         + ", clickEvent="
         + this.h()
         + ", hoverEvent="
         + this.i()
         + ", insertion="
         + this.j()
         + '}';
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (!(snowman instanceof ez)) {
         return false;
      } else {
         ez snowman = (ez)snowman;
         return this.b() == snowman.b()
            && this.a() == snowman.a()
            && this.c() == snowman.c()
            && this.f() == snowman.f()
            && this.d() == snowman.d()
            && this.e() == snowman.e()
            && (this.h() != null ? this.h().equals(snowman.h()) : snowman.h() == null)
            && (this.i() != null ? this.i().equals(snowman.i()) : snowman.i() == null)
            && (this.j() != null ? this.j().equals(snowman.j()) : snowman.j() == null);
      }
   }

   @Override
   public int hashCode() {
      int snowman = this.b.hashCode();
      snowman = 31 * snowman + this.c.hashCode();
      snowman = 31 * snowman + this.d.hashCode();
      snowman = 31 * snowman + this.e.hashCode();
      snowman = 31 * snowman + this.f.hashCode();
      snowman = 31 * snowman + this.g.hashCode();
      snowman = 31 * snowman + this.h.hashCode();
      snowman = 31 * snowman + this.i.hashCode();
      return 31 * snowman + this.j.hashCode();
   }

   public ez m() {
      ez snowman = new ez();
      snowman.c = this.c;
      snowman.d = this.d;
      snowman.f = this.f;
      snowman.e = this.e;
      snowman.g = this.g;
      snowman.b = this.b;
      snowman.h = this.h;
      snowman.i = this.i;
      snowman.a = this.a;
      snowman.j = this.j;
      return snowman;
   }

   public ez n() {
      ez snowman = new ez();
      snowman.a(this.b());
      snowman.b(this.c());
      snowman.c(this.d());
      snowman.d(this.e());
      snowman.e(this.f());
      snowman.a(this.a());
      snowman.a(this.h());
      snowman.a(this.i());
      snowman.a(this.j());
      return snowman;
   }

   public static class a implements JsonDeserializer<ez>, JsonSerializer<ez> {
      public ez a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         if (snowman.isJsonObject()) {
            ez snowman = new ez();
            JsonObject snowmanx = snowman.getAsJsonObject();
            if (snowmanx == null) {
               return null;
            } else {
               if (snowmanx.has("bold")) {
                  snowman.c = snowmanx.get("bold").getAsBoolean();
               }

               if (snowmanx.has("italic")) {
                  snowman.d = snowmanx.get("italic").getAsBoolean();
               }

               if (snowmanx.has("underlined")) {
                  snowman.e = snowmanx.get("underlined").getAsBoolean();
               }

               if (snowmanx.has("strikethrough")) {
                  snowman.f = snowmanx.get("strikethrough").getAsBoolean();
               }

               if (snowmanx.has("obfuscated")) {
                  snowman.g = snowmanx.get("obfuscated").getAsBoolean();
               }

               if (snowmanx.has("color")) {
                  snowman.b = (a)snowman.deserialize(snowmanx.get("color"), a.class);
               }

               if (snowmanx.has("insertion")) {
                  snowman.j = snowmanx.get("insertion").getAsString();
               }

               if (snowmanx.has("clickEvent")) {
                  JsonObject snowmanxx = snowmanx.getAsJsonObject("clickEvent");
                  if (snowmanxx != null) {
                     JsonPrimitive snowmanxxx = snowmanxx.getAsJsonPrimitive("action");
                     et.a snowmanxxxx = snowmanxxx == null ? null : et.a.a(snowmanxxx.getAsString());
                     JsonPrimitive snowmanxxxxx = snowmanxx.getAsJsonPrimitive("value");
                     String snowmanxxxxxx = snowmanxxxxx == null ? null : snowmanxxxxx.getAsString();
                     if (snowmanxxxx != null && snowmanxxxxxx != null && snowmanxxxx.a()) {
                        snowman.h = new et(snowmanxxxx, snowmanxxxxxx);
                     }
                  }
               }

               if (snowmanx.has("hoverEvent")) {
                  JsonObject snowmanxx = snowmanx.getAsJsonObject("hoverEvent");
                  if (snowmanxx != null) {
                     JsonPrimitive snowmanxxx = snowmanxx.getAsJsonPrimitive("action");
                     ew.a snowmanxxxx = snowmanxxx == null ? null : ew.a.a(snowmanxxx.getAsString());
                     eu snowmanxxxxx = (eu)snowman.deserialize(snowmanxx.get("value"), eu.class);
                     if (snowmanxxxx != null && snowmanxxxxx != null && snowmanxxxx.a()) {
                        snowman.i = new ew(snowmanxxxx, snowmanxxxxx);
                     }
                  }
               }

               return snowman;
            }
         } else {
            return null;
         }
      }

      public JsonElement a(ez var1, Type var2, JsonSerializationContext var3) {
         if (snowman.g()) {
            return null;
         } else {
            JsonObject snowman = new JsonObject();
            if (snowman.c != null) {
               snowman.addProperty("bold", snowman.c);
            }

            if (snowman.d != null) {
               snowman.addProperty("italic", snowman.d);
            }

            if (snowman.e != null) {
               snowman.addProperty("underlined", snowman.e);
            }

            if (snowman.f != null) {
               snowman.addProperty("strikethrough", snowman.f);
            }

            if (snowman.g != null) {
               snowman.addProperty("obfuscated", snowman.g);
            }

            if (snowman.b != null) {
               snowman.add("color", snowman.serialize(snowman.b));
            }

            if (snowman.j != null) {
               snowman.add("insertion", snowman.serialize(snowman.j));
            }

            if (snowman.h != null) {
               JsonObject snowmanx = new JsonObject();
               snowmanx.addProperty("action", snowman.h.a().b());
               snowmanx.addProperty("value", snowman.h.b());
               snowman.add("clickEvent", snowmanx);
            }

            if (snowman.i != null) {
               JsonObject snowmanx = new JsonObject();
               snowmanx.addProperty("action", snowman.i.a().b());
               snowmanx.add("value", snowman.serialize(snowman.i.b()));
               snowman.add("hoverEvent", snowmanx);
            }

            return snowman;
         }
      }
   }
}
