/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.exceptions.AuthenticationException
 *  com.mojang.authlib.exceptions.AuthenticationUnavailableException
 *  com.mojang.authlib.exceptions.InvalidCredentialsException
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  el
 *  ep
 *  ff
 *  io.netty.util.concurrent.Future
 *  io.netty.util.concurrent.GenericFutureListener
 *  jf
 *  jh
 *  ji
 *  jj
 *  jm
 *  ng
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.gson.JsonObject;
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
import net.badlion.a.ci;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bcx
implements jf {
    private static final Logger a = LogManager.getLogger();
    private final ave b;
    private final axu c;
    private final ek d;
    private GameProfile e;
    private static int retries = 0;

    public bcx(ek ek2, ave ave2, axu axu2) {
        this.d = ek2;
        this.b = ave2;
        this.c = axu2;
    }

    public void a(jh jh2) {
        final SecretKey secretKey = ng.a();
        String string = jh2.a();
        PublicKey publicKey = jh2.b();
        String string2 = new BigInteger(ng.a((String)string, (PublicKey)publicKey, (SecretKey)secretKey)).toString(16);
        if (this.b.D() != null && this.b.D().d()) {
            try {
                this.b().joinServer(this.b.L().e(), this.b.L().d(), string2);
            }
            catch (AuthenticationException authenticationException) {
                a.warn("Couldn't connect to auth servers but will continue to join LAN");
            }
        } else {
            int n2 = 0;
            while (++n2 <= 2) {
                try {
                    this.b().joinServer(this.b.L().e(), this.b.L().d(), string2);
                    break;
                }
                catch (AuthenticationUnavailableException authenticationUnavailableException) {
                    this.d.a((eu)((Object)new fb("disconnect.loginFailedInfo", new Object[]{new fb("disconnect.loginFailedInfo.serversUnavailable", new Object[0])})));
                    return;
                }
                catch (InvalidCredentialsException invalidCredentialsException) {
                    if (n2 != 2) {
                        Object object;
                        if (this.b.m instanceof awz) {
                            object = (awz)this.b.m;
                            ((awz)object).setMessage("Refreshing Session");
                        }
                        LogManager.getLogger().info("Login Failed, Invalid session, reloading session...");
                        object = Wrapper.getInstance().refreshProfile(ave.A().v.getAbsolutePath(), this.b.L().b());
                        try {
                            JsonObject jsonObject = (JsonObject)db.iR.fromJson((String)object, JsonObject.class);
                            object = jsonObject.get("accessToken").getAsString();
                            String string3 = jsonObject.get("displayName").getAsString();
                            String string4 = this.b.L().c();
                            this.b.L().setUsername(string3);
                            if (!string3.equals(string4)) {
                                this.d.a((eu)((Object)new fa("~~MAGIC~~RETRY~~")));
                                return;
                            }
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        this.b.L().setToken((String)object);
                        continue;
                    }
                    db.getInstance().fo().bzU();
                    return;
                }
                catch (AuthenticationException authenticationException) {
                    this.d.a((eu)((Object)new fb("disconnect.loginFailedInfo", authenticationException.getMessage())));
                    return;
                }
            }
        }
        this.d.a((ff)new jm(secretKey, publicKey, jh2.c()), (GenericFutureListener<? extends Future<? super Void>>)new GenericFutureListener<Future<? super Void>>(){

            public void operationComplete(Future<? super Void> future) {
                bcx.this.d.a(secretKey);
            }
        }, new GenericFutureListener[0]);
    }

    private MinecraftSessionService b() {
        return this.b.aa();
    }

    public void a(jg jg2) {
        if (this.b.m != null && this.b.m instanceof awz) {
            awz awz2 = (awz)this.b.m;
            if (awz2.h) {
                awz2.cancel();
                return;
            }
        }
        retries = 0;
        this.e = jg2.a();
        if (jg2.getPayload() != null && !jg2.getPayload().isEmpty()) {
            Wrapper.getInstance().verifyLogin(jg2.getPayload());
        }
        this.d.a(el.b);
        this.d.a((ep)new bcy(this.b, this.c, this.d, this.e));
        ci.b(this.d);
    }

    public void a(eu eu2) {
        if (eu2 instanceof fa && "~~MAGIC~~RETRY~~".equals(((fa)((Object)eu2)).g()) && awz.lastServer != null) {
            this.b.a(new awz(this.c, this.b, awz.lastServer));
            return;
        }
        this.b.a(new axh(this.c, "connect.failed", eu2));
    }

    public void a(jj jj2) {
        if (jj2.a().c().toLowerCase().contains("authenticate") && retries == 0) {
            ++retries;
            LogManager.getLogger().info("Login Failed, Invalid session, reloading session...");
            String string = Wrapper.getInstance().refreshProfile(ave.A().v.getAbsolutePath(), this.b.L().b());
            try {
                JsonObject jsonObject = (JsonObject)db.iR.fromJson(string, JsonObject.class);
                string = jsonObject.get("accessToken").getAsString();
                String string2 = jsonObject.get("displayName").getAsString();
                this.b.L().setUsername(string2);
            }
            catch (Exception exception) {
                // empty catch block
            }
            this.b.L().setToken(string);
            this.d.a((eu)((Object)new fa("~~MAGIC~~RETRY~~")));
            return;
        }
        this.d.a(jj2.a());
    }

    public void a(ji ji2) {
        if (!this.d.c()) {
            this.d.a(ji2.a());
        }
    }
}

