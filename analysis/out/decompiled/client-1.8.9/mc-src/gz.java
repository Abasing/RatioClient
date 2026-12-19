import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.io.IOException;
import java.util.List;

public class gz implements ff<fj> {
   private gz.a a;
   private final List<gz.b> b = Lists.newArrayList();

   public gz() {
   }

   public gz(gz.a var1, lf... var2) {
      this.a = ☃;

      for (lf ☃ : ☃) {
         this.b.add(new gz.b(☃.cd(), ☃.h, ☃.c.b(), ☃.E()));
      }
   }

   public gz(gz.a var1, Iterable<lf> var2) {
      this.a = ☃;

      for (lf ☃ : ☃) {
         this.b.add(new gz.b(☃.cd(), ☃.h, ☃.c.b(), ☃.E()));
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.a(gz.a.class);
      int ☃ = ☃.e();

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         GameProfile ☃xx = null;
         int ☃xxx = 0;
         adp.a ☃xxxx = null;
         eu ☃xxxxx = null;
         switch (this.a) {
            case a:
               ☃xx = new GameProfile(☃.g(), ☃.c(16));
               int ☃xxxxxx = ☃.e();
               int ☃xxxxxxx = 0;

               for (; ☃xxxxxxx < ☃xxxxxx; ☃xxxxxxx++) {
                  String ☃xxxxxxxx = ☃.c(32767);
                  String ☃xxxxxxxxx = ☃.c(32767);
                  if (☃.readBoolean()) {
                     ☃xx.getProperties().put(☃xxxxxxxx, new Property(☃xxxxxxxx, ☃xxxxxxxxx, ☃.c(32767)));
                  } else {
                     ☃xx.getProperties().put(☃xxxxxxxx, new Property(☃xxxxxxxx, ☃xxxxxxxxx));
                  }
               }

               ☃xxxx = adp.a.a(☃.e());
               ☃xxx = ☃.e();
               if (☃.readBoolean()) {
                  ☃xxxxx = ☃.d();
               }
               break;
            case b:
               ☃xx = new GameProfile(☃.g(), null);
               ☃xxxx = adp.a.a(☃.e());
               break;
            case c:
               ☃xx = new GameProfile(☃.g(), null);
               ☃xxx = ☃.e();
               break;
            case d:
               ☃xx = new GameProfile(☃.g(), null);
               if (☃.readBoolean()) {
                  ☃xxxxx = ☃.d();
               }
               break;
            case e:
               ☃xx = new GameProfile(☃.g(), null);
         }

         this.b.add(new gz.b(☃xx, ☃xxx, ☃xxxx, ☃xxxxx));
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.a);
      ☃.b(this.b.size());

      for (gz.b ☃ : this.b) {
         switch (this.a) {
            case a:
               ☃.a(☃.a().getId());
               ☃.a(☃.a().getName());
               ☃.b(☃.a().getProperties().size());

               for (Property ☃x : ☃.a().getProperties().values()) {
                  ☃.a(☃x.getName());
                  ☃.a(☃x.getValue());
                  if (☃x.hasSignature()) {
                     ☃.writeBoolean(true);
                     ☃.a(☃x.getSignature());
                  } else {
                     ☃.writeBoolean(false);
                  }
               }

               ☃.b(☃.c().a());
               ☃.b(☃.b());
               if (☃.d() == null) {
                  ☃.writeBoolean(false);
               } else {
                  ☃.writeBoolean(true);
                  ☃.a(☃.d());
               }
               break;
            case b:
               ☃.a(☃.a().getId());
               ☃.b(☃.c().a());
               break;
            case c:
               ☃.a(☃.a().getId());
               ☃.b(☃.b());
               break;
            case d:
               ☃.a(☃.a().getId());
               if (☃.d() == null) {
                  ☃.writeBoolean(false);
               } else {
                  ☃.writeBoolean(true);
                  ☃.a(☃.d());
               }
               break;
            case e:
               ☃.a(☃.a().getId());
         }
      }
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public List<gz.b> a() {
      return this.b;
   }

   public gz.a b() {
      return this.a;
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("action", this.a).add("entries", this.b).toString();
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e;
   }

   public class b {
      private final int b;
      private final adp.a c;
      private final GameProfile d;
      private final eu e;

      public b(GameProfile var2, int var3, adp.a var4, eu var5) {
         this.d = ☃;
         this.b = ☃;
         this.c = ☃;
         this.e = ☃;
      }

      public GameProfile a() {
         return this.d;
      }

      public int b() {
         return this.b;
      }

      public adp.a c() {
         return this.c;
      }

      public eu d() {
         return this.e;
      }

      @Override
      public String toString() {
         return Objects.toStringHelper(this)
            .add("latency", this.b)
            .add("gameMode", this.c)
            .add("profile", this.d)
            .add("displayName", this.e == null ? null : eu.a.a(this.e))
            .toString();
      }
   }
}
