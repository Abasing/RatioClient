import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.exceptions.InvalidCredentialsException;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.math.BigInteger;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bcx implements jf {
   private static final Logger a = LogManager.getLogger();
   private final ave b;
   private final axu c;
   private final ek d;
   private GameProfile e;

   public bcx(ek var1, ave var2, axu var3) {
      this.d = snowman;
      this.b = snowman;
      this.c = snowman;
   }

   @Override
   public void a(jh var1) {
      final SecretKey snowman = ng.a();
      String snowmanx = snowman.a();
      PublicKey snowmanxx = snowman.b();
      String snowmanxxx = new BigInteger(ng.a(snowmanx, snowmanxx, snowman)).toString(16);
      if (this.b.D() != null && this.b.D().d()) {
         try {
            this.b().joinServer(this.b.L().e(), this.b.L().d(), snowmanxxx);
         } catch (AuthenticationException var10) {
            a.warn("Couldn't connect to auth servers but will continue to join LAN");
         }
      } else {
         try {
            this.b().joinServer(this.b.L().e(), this.b.L().d(), snowmanxxx);
         } catch (AuthenticationUnavailableException var7) {
            this.d.a(new fb("disconnect.loginFailedInfo", new fb("disconnect.loginFailedInfo.serversUnavailable")));
            return;
         } catch (InvalidCredentialsException var8) {
            this.d.a(new fb("disconnect.loginFailedInfo", new fb("disconnect.loginFailedInfo.invalidSession")));
            return;
         } catch (AuthenticationException var9) {
            this.d.a(new fb("disconnect.loginFailedInfo", var9.getMessage()));
            return;
         }
      }

      this.d.a(new jm(snowman, snowmanxx, snowman.c()), new GenericFutureListener<Future<? super Void>>() {
         public void operationComplete(Future<? super Void> var1) throws Exception {
            bcx.this.d.a(snowman);
         }
      });
   }

   private MinecraftSessionService b() {
      return this.b.aa();
   }

   @Override
   public void a(jg var1) {
      this.e = snowman.a();
      this.d.a(el.b);
      this.d.a(new bcy(this.b, this.c, this.d, this.e));
   }

   @Override
   public void a(eu var1) {
      this.b.a(new axh(this.c, "connect.failed", snowman));
   }

   @Override
   public void a(jj var1) {
      this.d.a(snowman.a());
   }

   @Override
   public void a(ji var1) {
      if (!this.d.c()) {
         this.d.a(snowman.a());
      }
   }
}
