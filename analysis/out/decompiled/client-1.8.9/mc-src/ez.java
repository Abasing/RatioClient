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
      this.b = ☃;
      return this;
   }

   public ez a(Boolean var1) {
      this.c = ☃;
      return this;
   }

   public ez b(Boolean var1) {
      this.d = ☃;
      return this;
   }

   public ez c(Boolean var1) {
      this.f = ☃;
      return this;
   }

   public ez d(Boolean var1) {
      this.e = ☃;
      return this;
   }

   public ez e(Boolean var1) {
      this.g = ☃;
      return this;
   }

   public ez a(et var1) {
      this.h = ☃;
      return this;
   }

   public ez a(ew var1) {
      this.i = ☃;
      return this;
   }

   public ez a(String var1) {
      this.j = ☃;
      return this;
   }

   public ez a(ez var1) {
      this.a = ☃;
      return this;
   }

   public String k() {
      if (this.g()) {
         return this.a != null ? this.a.k() : "";
      } else {
         StringBuilder ☃ = new StringBuilder();
         if (this.a() != null) {
            ☃.append(this.a());
         }

         if (this.b()) {
            ☃.append(a.r);
         }

         if (this.c()) {
            ☃.append(a.u);
         }

         if (this.e()) {
            ☃.append(a.t);
         }

         if (this.f()) {
            ☃.append(a.q);
         }

         if (this.d()) {
            ☃.append(a.s);
         }

         return ☃.toString();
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
      if (this == ☃) {
         return true;
      } else if (!(☃ instanceof ez)) {
         return false;
      } else {
         ez ☃ = (ez)☃;
         return this.b() == ☃.b()
            && this.a() == ☃.a()
            && this.c() == ☃.c()
            && this.f() == ☃.f()
            && this.d() == ☃.d()
            && this.e() == ☃.e()
            && (this.h() != null ? this.h().equals(☃.h()) : ☃.h() == null)
            && (this.i() != null ? this.i().equals(☃.i()) : ☃.i() == null)
            && (this.j() != null ? this.j().equals(☃.j()) : ☃.j() == null);
      }
   }

   @Override
   public int hashCode() {
      int ☃ = this.b.hashCode();
      ☃ = 31 * ☃ + this.c.hashCode();
      ☃ = 31 * ☃ + this.d.hashCode();
      ☃ = 31 * ☃ + this.e.hashCode();
      ☃ = 31 * ☃ + this.f.hashCode();
      ☃ = 31 * ☃ + this.g.hashCode();
      ☃ = 31 * ☃ + this.h.hashCode();
      ☃ = 31 * ☃ + this.i.hashCode();
      return 31 * ☃ + this.j.hashCode();
   }

   public ez m() {
      ez ☃ = new ez();
      ☃.c = this.c;
      ☃.d = this.d;
      ☃.f = this.f;
      ☃.e = this.e;
      ☃.g = this.g;
      ☃.b = this.b;
      ☃.h = this.h;
      ☃.i = this.i;
      ☃.a = this.a;
      ☃.j = this.j;
      return ☃;
   }

   public ez n() {
      ez ☃ = new ez();
      ☃.a(this.b());
      ☃.b(this.c());
      ☃.c(this.d());
      ☃.d(this.e());
      ☃.e(this.f());
      ☃.a(this.a());
      ☃.a(this.h());
      ☃.a(this.i());
      ☃.a(this.j());
      return ☃;
   }

   public static class a implements JsonDeserializer<ez>, JsonSerializer<ez> {
      public ez a(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         if (☃.isJsonObject()) {
            ez ☃ = new ez();
            JsonObject ☃x = ☃.getAsJsonObject();
            if (☃x == null) {
               return null;
            } else {
               if (☃x.has("bold")) {
                  ☃.c = ☃x.get("bold").getAsBoolean();
               }

               if (☃x.has("italic")) {
                  ☃.d = ☃x.get("italic").getAsBoolean();
               }

               if (☃x.has("underlined")) {
                  ☃.e = ☃x.get("underlined").getAsBoolean();
               }

               if (☃x.has("strikethrough")) {
                  ☃.f = ☃x.get("strikethrough").getAsBoolean();
               }

               if (☃x.has("obfuscated")) {
                  ☃.g = ☃x.get("obfuscated").getAsBoolean();
               }

               if (☃x.has("color")) {
                  ☃.b = (a)☃.deserialize(☃x.get("color"), a.class);
               }

               if (☃x.has("insertion")) {
                  ☃.j = ☃x.get("insertion").getAsString();
               }

               if (☃x.has("clickEvent")) {
                  JsonObject ☃xx = ☃x.getAsJsonObject("clickEvent");
                  if (☃xx != null) {
                     JsonPrimitive ☃xxx = ☃xx.getAsJsonPrimitive("action");
                     et.a ☃xxxx = ☃xxx == null ? null : et.a.a(☃xxx.getAsString());
                     JsonPrimitive ☃xxxxx = ☃xx.getAsJsonPrimitive("value");
                     String ☃xxxxxx = ☃xxxxx == null ? null : ☃xxxxx.getAsString();
                     if (☃xxxx != null && ☃xxxxxx != null && ☃xxxx.a()) {
                        ☃.h = new et(☃xxxx, ☃xxxxxx);
                     }
                  }
               }

               if (☃x.has("hoverEvent")) {
                  JsonObject ☃xx = ☃x.getAsJsonObject("hoverEvent");
                  if (☃xx != null) {
                     JsonPrimitive ☃xxx = ☃xx.getAsJsonPrimitive("action");
                     ew.a ☃xxxx = ☃xxx == null ? null : ew.a.a(☃xxx.getAsString());
                     eu ☃xxxxx = (eu)☃.deserialize(☃xx.get("value"), eu.class);
                     if (☃xxxx != null && ☃xxxxx != null && ☃xxxx.a()) {
                        ☃.i = new ew(☃xxxx, ☃xxxxx);
                     }
                  }
               }

               return ☃;
            }
         } else {
            return null;
         }
      }

      public JsonElement a(ez var1, Type var2, JsonSerializationContext var3) {
         if (☃.g()) {
            return null;
         } else {
            JsonObject ☃ = new JsonObject();
            if (☃.c != null) {
               ☃.addProperty("bold", ☃.c);
            }

            if (☃.d != null) {
               ☃.addProperty("italic", ☃.d);
            }

            if (☃.e != null) {
               ☃.addProperty("underlined", ☃.e);
            }

            if (☃.f != null) {
               ☃.addProperty("strikethrough", ☃.f);
            }

            if (☃.g != null) {
               ☃.addProperty("obfuscated", ☃.g);
            }

            if (☃.b != null) {
               ☃.add("color", ☃.serialize(☃.b));
            }

            if (☃.j != null) {
               ☃.add("insertion", ☃.serialize(☃.j));
            }

            if (☃.h != null) {
               JsonObject ☃x = new JsonObject();
               ☃x.addProperty("action", ☃.h.a().b());
               ☃x.addProperty("value", ☃.h.b());
               ☃.add("clickEvent", ☃x);
            }

            if (☃.i != null) {
               JsonObject ☃x = new JsonObject();
               ☃x.addProperty("action", ☃.i.a().b());
               ☃x.add("value", ☃.serialize(☃.i.b()));
               ☃.add("hoverEvent", ☃x);
            }

            return ☃;
         }
      }
   }
}
