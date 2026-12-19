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
      this.a = snowman;

      for (lf snowman : snowman) {
         this.b.add(new gz.b(snowman.cd(), snowman.h, snowman.c.b(), snowman.E()));
      }
   }

   public gz(gz.a var1, Iterable<lf> var2) {
      this.a = snowman;

      for (lf snowman : snowman) {
         this.b.add(new gz.b(snowman.cd(), snowman.h, snowman.c.b(), snowman.E()));
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.a(gz.a.class);
      int snowman = snowman.e();

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         GameProfile snowmanxx = null;
         int snowmanxxx = 0;
         adp.a snowmanxxxx = null;
         eu snowmanxxxxx = null;
         switch (this.a) {
            case a:
               snowmanxx = new GameProfile(snowman.g(), snowman.c(16));
               int snowmanxxxxxx = snowman.e();
               int snowmanxxxxxxx = 0;

               for (; snowmanxxxxxxx < snowmanxxxxxx; snowmanxxxxxxx++) {
                  String snowmanxxxxxxxx = snowman.c(32767);
                  String snowmanxxxxxxxxx = snowman.c(32767);
                  if (snowman.readBoolean()) {
                     snowmanxx.getProperties().put(snowmanxxxxxxxx, new Property(snowmanxxxxxxxx, snowmanxxxxxxxxx, snowman.c(32767)));
                  } else {
                     snowmanxx.getProperties().put(snowmanxxxxxxxx, new Property(snowmanxxxxxxxx, snowmanxxxxxxxxx));
                  }
               }

               snowmanxxxx = adp.a.a(snowman.e());
               snowmanxxx = snowman.e();
               if (snowman.readBoolean()) {
                  snowmanxxxxx = snowman.d();
               }
               break;
            case b:
               snowmanxx = new GameProfile(snowman.g(), null);
               snowmanxxxx = adp.a.a(snowman.e());
               break;
            case c:
               snowmanxx = new GameProfile(snowman.g(), null);
               snowmanxxx = snowman.e();
               break;
            case d:
               snowmanxx = new GameProfile(snowman.g(), null);
               if (snowman.readBoolean()) {
                  snowmanxxxxx = snowman.d();
               }
               break;
            case e:
               snowmanxx = new GameProfile(snowman.g(), null);
         }

         this.b.add(new gz.b(snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx));
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.b(this.b.size());

      for (gz.b snowman : this.b) {
         switch (this.a) {
            case a:
               snowman.a(snowman.a().getId());
               snowman.a(snowman.a().getName());
               snowman.b(snowman.a().getProperties().size());

               for (Property snowmanx : snowman.a().getProperties().values()) {
                  snowman.a(snowmanx.getName());
                  snowman.a(snowmanx.getValue());
                  if (snowmanx.hasSignature()) {
                     snowman.writeBoolean(true);
                     snowman.a(snowmanx.getSignature());
                  } else {
                     snowman.writeBoolean(false);
                  }
               }

               snowman.b(snowman.c().a());
               snowman.b(snowman.b());
               if (snowman.d() == null) {
                  snowman.writeBoolean(false);
               } else {
                  snowman.writeBoolean(true);
                  snowman.a(snowman.d());
               }
               break;
            case b:
               snowman.a(snowman.a().getId());
               snowman.b(snowman.c().a());
               break;
            case c:
               snowman.a(snowman.a().getId());
               snowman.b(snowman.b());
               break;
            case d:
               snowman.a(snowman.a().getId());
               if (snowman.d() == null) {
                  snowman.writeBoolean(false);
               } else {
                  snowman.writeBoolean(true);
                  snowman.a(snowman.d());
               }
               break;
            case e:
               snowman.a(snowman.a().getId());
         }
      }
   }

   public void a(fj var1) {
      snowman.a(this);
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
         this.d = snowman;
         this.b = snowman;
         this.c = snowman;
         this.e = snowman;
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
