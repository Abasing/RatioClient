import com.google.common.base.Charsets;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import java.math.BigInteger;
import java.security.PrivateKey;
import java.util.Arrays;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.SecretKey;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lo implements jk, km {
   private static final AtomicInteger b = new AtomicInteger(0);
   private static final Logger c = LogManager.getLogger();
   private static final Random d = new Random();
   private final byte[] e = new byte[4];
   private final MinecraftServer f;
   public final ek a;
   private lo.a g = lo.a.a;
   private int h;
   private GameProfile i;
   private String j = "";
   private SecretKey k;
   private lf l;

   public lo(MinecraftServer var1, ek var2) {
      this.f = snowman;
      this.a = snowman;
      d.nextBytes(this.e);
   }

   @Override
   public void c() {
      if (this.g == lo.a.d) {
         this.b();
      } else if (this.g == lo.a.e) {
         lf snowman = this.f.ap().a(this.i.getId());
         if (snowman == null) {
            this.g = lo.a.d;
            this.f.ap().a(this.a, this.l);
            this.l = null;
         }
      }

      if (this.h++ == 600) {
         this.a("Took too long to log in");
      }
   }

   public void a(String var1) {
      try {
         c.info("Disconnecting " + this.d() + ": " + snowman);
         fa snowman = new fa(snowman);
         this.a.a(new jj(snowman));
         this.a.a(snowman);
      } catch (Exception var3) {
         c.error("Error whilst disconnecting player", var3);
      }
   }

   public void b() {
      if (!this.i.isComplete()) {
         this.i = this.a(this.i);
      }

      String snowman = this.f.ap().a(this.a.b(), this.i);
      if (snowman != null) {
         this.a(snowman);
      } else {
         this.g = lo.a.f;
         if (this.f.aK() >= 0 && !this.a.c()) {
            this.a.a(new ji(this.f.aK()), new ChannelFutureListener() {
               public void a(ChannelFuture var1) throws Exception {
                  lo.this.a.a(lo.this.f.aK());
               }
            });
         }

         this.a.a(new jg(this.i));
         lf snowmanx = this.f.ap().a(this.i.getId());
         if (snowmanx != null) {
            this.g = lo.a.e;
            this.l = this.f.ap().g(this.i);
         } else {
            this.f.ap().a(this.a, this.f.ap().g(this.i));
         }
      }
   }

   @Override
   public void a(eu var1) {
      c.info(this.d() + " lost connection: " + snowman.c());
   }

   public String d() {
      return this.i != null ? this.i.toString() + " (" + this.a.b().toString() + ")" : String.valueOf(this.a.b());
   }

   @Override
   public void a(jl var1) {
      Validate.validState(this.g == lo.a.a, "Unexpected hello packet", new Object[0]);
      this.i = snowman.a();
      if (this.f.af() && !this.a.c()) {
         this.g = lo.a.b;
         this.a.a(new jh(this.j, this.f.Q().getPublic(), this.e));
      } else {
         this.g = lo.a.d;
      }
   }

   @Override
   public void a(jm var1) {
      Validate.validState(this.g == lo.a.b, "Unexpected key packet", new Object[0]);
      PrivateKey snowman = this.f.Q().getPrivate();
      if (!Arrays.equals(this.e, snowman.b(snowman))) {
         throw new IllegalStateException("Invalid nonce!");
      } else {
         this.k = snowman.a(snowman);
         this.g = lo.a.c;
         this.a.a(this.k);
         (new Thread("User Authenticator #" + b.incrementAndGet()) {
            @Override
            public void run() {
               GameProfile snowmanx = lo.this.i;

               try {
                  String snowmanx = new BigInteger(ng.a(lo.this.j, lo.this.f.Q().getPublic(), lo.this.k)).toString(16);
                  lo.this.i = lo.this.f.aD().hasJoinedServer(new GameProfile(null, snowmanx.getName()), snowmanx);
                  if (lo.this.i != null) {
                     lo.c.info("UUID of player " + lo.this.i.getName() + " is " + lo.this.i.getId());
                     lo.this.g = lo.a.d;
                  } else if (lo.this.f.T()) {
                     lo.c.warn("Failed to verify username but will let them in anyway!");
                     lo.this.i = lo.this.a(snowmanx);
                     lo.this.g = lo.a.d;
                  } else {
                     lo.this.a("Failed to verify username!");
                     lo.c.error("Username '" + lo.this.i.getName() + "' tried to join with an invalid session");
                  }
               } catch (AuthenticationUnavailableException var3) {
                  if (lo.this.f.T()) {
                     lo.c.warn("Authentication servers are down but will let them in anyway!");
                     lo.this.i = lo.this.a(snowmanx);
                     lo.this.g = lo.a.d;
                  } else {
                     lo.this.a("Authentication servers are down. Please try again later, sorry!");
                     lo.c.error("Couldn't verify username because servers are unavailable");
                  }
               }
            }
         }).start();
      }
   }

   protected GameProfile a(GameProfile var1) {
      UUID snowman = UUID.nameUUIDFromBytes(("OfflinePlayer:" + snowman.getName()).getBytes(Charsets.UTF_8));
      return new GameProfile(snowman, snowman.getName());
   }

   static enum a {
      a,
      b,
      c,
      d,
      e,
      f;
   }
}
