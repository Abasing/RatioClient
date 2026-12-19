import com.google.common.base.Strings;
import com.google.common.collect.Maps;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.properties.Property;
import java.io.IOException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import org.lwjgl.opengl.GL11;
import tv.twitch.AuthToken;
import tv.twitch.ErrorCode;
import tv.twitch.broadcast.EncodingCpuUsage;
import tv.twitch.broadcast.FrameBuffer;
import tv.twitch.broadcast.GameInfo;
import tv.twitch.broadcast.IngestList;
import tv.twitch.broadcast.IngestServer;
import tv.twitch.broadcast.StreamInfo;
import tv.twitch.broadcast.VideoParams;
import tv.twitch.chat.ChatRawMessage;
import tv.twitch.chat.ChatTokenizedMessage;
import tv.twitch.chat.ChatUserInfo;
import tv.twitch.chat.ChatUserMode;
import tv.twitch.chat.ChatUserSubscription;

public class bqn implements bqj.b, bqk.e, bql.a, bqm {
   private static final Logger b = LogManager.getLogger();
   public static final Marker a = MarkerManager.getMarker("STREAM");
   private final bqj c;
   private final bqk d;
   private String e;
   private final ave f;
   private final eu g = new fa("Twitch");
   private final Map<String, ChatUserInfo> h = Maps.newHashMap();
   private bfw i;
   private boolean j;
   private int k = 30;
   private long l = 0L;
   private boolean m = false;
   private boolean n;
   private boolean o;
   private boolean p;
   private bqm.a q = bqm.a.a;
   private static boolean r;

   public bqn(ave var1, final Property var2) {
      this.f = snowman;
      this.c = new bqj();
      this.d = new bqk();
      this.c.a(this);
      this.d.a(this);
      this.c.a("nmt37qblda36pvonovdkbopzfzw3wlq");
      this.d.a("nmt37qblda36pvonovdkbopzfzw3wlq");
      this.g.b().a(a.f);
      if (snowman != null && !Strings.isNullOrEmpty(snowman.getValue()) && bqs.l) {
         Thread snowman = new Thread("Twitch authenticator") {
            @Override
            public void run() {
               try {
                  URL snowmanx = new URL("https://api.twitch.tv/kraken?oauth_token=" + URLEncoder.encode(snowman.getValue(), "UTF-8"));
                  String snowmanx = nj.a(snowmanx);
                  JsonObject snowmanxx = ni.l(new JsonParser().parse(snowmanx), "Response");
                  JsonObject snowmanxxx = ni.s(snowmanxx, "token");
                  if (ni.i(snowmanxxx, "valid")) {
                     String snowmanxxxx = ni.h(snowmanxxx, "user_name");
                     bqn.b.debug(bqn.a, "Authenticated with twitch; username is {}", new Object[]{snowmanxxxx});
                     AuthToken snowmanxxxxx = new AuthToken();
                     snowmanxxxxx.data = snowman.getValue();
                     bqn.this.c.a(snowmanxxxx, snowmanxxxxx);
                     bqn.this.d.c(snowmanxxxx);
                     bqn.this.d.a(snowmanxxxxx);
                     Runtime.getRuntime().addShutdownHook(new Thread("Twitch shutdown hook") {
                        @Override
                        public void run() {
                           bqn.this.f();
                        }
                     });
                     bqn.this.c.C();
                     bqn.this.d.n();
                  } else {
                     bqn.this.q = bqm.a.b;
                     bqn.b.error(bqn.a, "Given twitch access token is invalid");
                  }
               } catch (IOException var7) {
                  bqn.this.q = bqm.a.a;
                  bqn.b.error(bqn.a, "Could not authenticate with twitch", var7);
               }
            }
         };
         snowman.setDaemon(true);
         snowman.start();
      }
   }

   @Override
   public void f() {
      b.debug(a, "Shutdown streaming");
      this.c.E();
      this.d.p();
   }

   @Override
   public void g() {
      int snowman = this.f.t.S;
      boolean snowmanx = this.e != null && this.d.d(this.e);
      boolean snowmanxx = this.d.h() == bqk.c.c && (this.e == null || this.d.e(this.e) == bqk.a.e);
      if (snowman == 2) {
         if (snowmanx) {
            b.debug(a, "Disconnecting from twitch chat per user options");
            this.d.l(this.e);
         }
      } else if (snowman == 1) {
         if (snowmanxx && this.c.q()) {
            b.debug(a, "Connecting to twitch chat per user options");
            this.F();
         }
      } else if (snowman == 0) {
         if (snowmanx && !this.k()) {
            b.debug(a, "Disconnecting from twitch chat as user is no longer streaming");
            this.d.l(this.e);
         } else if (snowmanxx && this.k()) {
            b.debug(a, "Connecting to twitch chat as user is streaming");
            this.F();
         }
      }

      this.c.K();
      this.d.q();
   }

   protected void F() {
      bqk.c snowman = this.d.h();
      String snowmanx = this.c.l().name;
      this.e = snowmanx;
      if (snowman != bqk.c.c) {
         b.warn("Invalid twitch chat state {}", new Object[]{snowman});
      } else if (this.d.e(this.e) == bqk.a.e) {
         this.d.j(snowmanx);
      } else {
         b.warn("Invalid twitch chat state {}", new Object[]{snowman});
      }
   }

   @Override
   public void h() {
      if (this.c.m() && !this.c.p()) {
         long snowman = System.nanoTime();
         long snowmanx = 1000000000 / this.k;
         long snowmanxx = snowman - this.l;
         boolean snowmanxxx = snowmanxx >= snowmanx;
         if (snowmanxxx) {
            FrameBuffer snowmanxxxx = this.c.Q();
            bfw snowmanxxxxx = this.f.b();
            this.i.a(true);
            bfl.n(5889);
            bfl.E();
            bfl.D();
            bfl.a(0.0, this.i.c, this.i.d, 0.0, 1000.0, 3000.0);
            bfl.n(5888);
            bfl.E();
            bfl.D();
            bfl.b(0.0F, 0.0F, -2000.0F);
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            bfl.b(0, 0, this.i.c, this.i.d);
            bfl.w();
            bfl.c();
            bfl.k();
            float snowmanxxxxxx = this.i.c;
            float snowmanxxxxxxx = this.i.d;
            float snowmanxxxxxxxx = (float)snowmanxxxxx.c / snowmanxxxxx.a;
            float snowmanxxxxxxxxx = (float)snowmanxxxxx.d / snowmanxxxxx.b;
            snowmanxxxxx.c();
            GL11.glTexParameterf(3553, 10241, 9729.0F);
            GL11.glTexParameterf(3553, 10240, 9729.0F);
            bfx snowmanxxxxxxxxxx = bfx.a();
            bfd snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.c();
            snowmanxxxxxxxxxxx.a(7, bms.g);
            snowmanxxxxxxxxxxx.b(0.0, (double)snowmanxxxxxxx, 0.0).a(0.0, (double)snowmanxxxxxxxxx).d();
            snowmanxxxxxxxxxxx.b((double)snowmanxxxxxx, (double)snowmanxxxxxxx, 0.0).a((double)snowmanxxxxxxxx, (double)snowmanxxxxxxxxx).d();
            snowmanxxxxxxxxxxx.b((double)snowmanxxxxxx, 0.0, 0.0).a((double)snowmanxxxxxxxx, 0.0).d();
            snowmanxxxxxxxxxxx.b(0.0, 0.0, 0.0).a(0.0, 0.0).d();
            snowmanxxxxxxxxxx.b();
            snowmanxxxxx.d();
            bfl.F();
            bfl.n(5889);
            bfl.F();
            bfl.n(5888);
            this.c.a(snowmanxxxx);
            this.i.e();
            this.c.b(snowmanxxxx);
            this.l = snowman;
         }
      }
   }

   @Override
   public boolean i() {
      return this.c.q();
   }

   @Override
   public boolean j() {
      return this.c.n();
   }

   @Override
   public boolean k() {
      return this.c.m();
   }

   @Override
   public void a(bqh var1, long var2) {
      if (this.k() && this.j) {
         long snowman = this.c.x();
         if (!this.c.a(snowman.c(), snowman + snowman, snowman.a(), snowman.b())) {
            b.warn(a, "Couldn't send stream metadata action at {}: {}", new Object[]{snowman + snowman, snowman});
         } else {
            b.debug(a, "Sent stream metadata action at {}: {}", new Object[]{snowman + snowman, snowman});
         }
      }
   }

   @Override
   public void a(bqh var1, long var2, long var4) {
      if (this.k() && this.j) {
         long snowman = this.c.x();
         String snowmanx = snowman.a();
         String snowmanxx = snowman.b();
         long snowmanxxx = this.c.b(snowman.c(), snowman + snowman, snowmanx, snowmanxx);
         if (snowmanxxx < 0L) {
            b.warn(a, "Could not send stream metadata sequence from {} to {}: {}", new Object[]{snowman + snowman, snowman + snowman, snowman});
         } else if (this.c.a(snowman.c(), snowman + snowman, snowmanxxx, snowmanx, snowmanxx)) {
            b.debug(a, "Sent stream metadata sequence from {} to {}: {}", new Object[]{snowman + snowman, snowman + snowman, snowman});
         } else {
            b.warn(a, "Half-sent stream metadata sequence from {} to {}: {}", new Object[]{snowman + snowman, snowman + snowman, snowman});
         }
      }
   }

   @Override
   public boolean l() {
      return this.c.p();
   }

   @Override
   public void m() {
      if (this.c.G()) {
         b.debug(a, "Requested commercial from Twitch");
      } else {
         b.warn(a, "Could not request commercial from Twitch");
      }
   }

   @Override
   public void n() {
      this.c.I();
      this.o = true;
      this.p();
   }

   @Override
   public void o() {
      this.c.J();
      this.o = false;
      this.p();
   }

   @Override
   public void p() {
      if (this.k()) {
         float snowman = this.f.t.M;
         boolean snowmanx = this.o || snowman <= 0.0F;
         this.c.b(snowmanx ? 0.0F : snowman);
         this.c.a(this.D() ? 0.0F : this.f.t.L);
      }
   }

   @Override
   public void q() {
      avh snowman = this.f.t;
      VideoParams snowmanx = this.c.a(b(snowman.N), a(snowman.O), c(snowman.K), (float)this.f.d / this.f.e);
      switch (snowman.P) {
         case 0:
            snowmanx.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_LOW;
            break;
         case 1:
            snowmanx.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_MEDIUM;
            break;
         case 2:
            snowmanx.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_HIGH;
      }

      if (this.i == null) {
         this.i = new bfw(snowmanx.outputWidth, snowmanx.outputHeight, false);
      } else {
         this.i.a(snowmanx.outputWidth, snowmanx.outputHeight);
      }

      if (snowman.R != null && snowman.R.length() > 0) {
         for (IngestServer snowman : this.s()) {
            if (snowman.serverUrl.equals(snowman.R)) {
               this.c.a(snowman);
               break;
            }
         }
      }

      this.k = snowmanx.targetFps;
      this.j = snowman.Q;
      this.c.a(snowmanx);
      b.info(a, "Streaming at {}/{} at {} kbps to {}", new Object[]{snowmanx.outputWidth, snowmanx.outputHeight, snowmanx.maxKbps, this.c.s().serverUrl});
      this.c.a(null, "Minecraft", null);
   }

   @Override
   public void r() {
      if (this.c.H()) {
         b.info(a, "Stopped streaming to Twitch");
      } else {
         b.warn(a, "Could not stop streaming to Twitch");
      }
   }

   @Override
   public void a(ErrorCode var1, AuthToken var2) {
   }

   @Override
   public void a(ErrorCode var1) {
      if (ErrorCode.succeeded(snowman)) {
         b.debug(a, "Login attempt successful");
         this.n = true;
      } else {
         b.warn(a, "Login attempt unsuccessful: {} (error code {})", new Object[]{ErrorCode.getString(snowman), snowman.getValue()});
         this.n = false;
      }
   }

   @Override
   public void a(ErrorCode var1, GameInfo[] var2) {
   }

   @Override
   public void a(bqj.a var1) {
      b.debug(a, "Broadcast state changed to {}", new Object[]{snowman});
      if (snowman == bqj.a.b) {
         this.c.a(bqj.a.d);
      }
   }

   @Override
   public void a() {
      b.info(a, "Logged out of twitch");
   }

   @Override
   public void a(StreamInfo var1) {
      b.debug(a, "Stream info updated; {} viewers on stream ID {}", new Object[]{snowman.viewers, snowman.streamId});
   }

   @Override
   public void a(IngestList var1) {
   }

   @Override
   public void b(ErrorCode var1) {
      b.warn(a, "Issue submitting frame: {} (Error code {})", new Object[]{ErrorCode.getString(snowman), snowman.getValue()});
      this.f.q.d().a(new fa("Issue streaming frame: " + snowman + " (" + ErrorCode.getString(snowman) + ")"), 2);
   }

   @Override
   public void b() {
      this.p();
      b.info(a, "Broadcast to Twitch has started");
   }

   @Override
   public void c() {
      b.info(a, "Broadcast to Twitch has stopped");
   }

   @Override
   public void c(ErrorCode var1) {
      if (snowman == ErrorCode.TTV_EC_SOUNDFLOWER_NOT_INSTALLED) {
         eu snowman = new fb("stream.unavailable.soundflower.chat.link");
         snowman.b().a(new et(et.a.a, "https://help.mojang.com/customer/portal/articles/1374877-configuring-soundflower-for-streaming-on-apple-computers"));
         snowman.b().d(true);
         eu snowmanx = new fb("stream.unavailable.soundflower.chat", snowman);
         snowmanx.b().a(a.e);
         this.f.q.d().a(snowmanx);
      } else {
         eu snowman = new fb("stream.unavailable.unknown.chat", ErrorCode.getString(snowman));
         snowman.b().a(a.e);
         this.f.q.d().a(snowman);
      }
   }

   @Override
   public void a(bql var1, bql.b var2) {
      b.debug(a, "Ingest test state changed to {}", new Object[]{snowman});
      if (snowman == bql.b.f) {
         this.m = true;
      }
   }

   public static int a(float var0) {
      return ns.d(10.0F + snowman * 50.0F);
   }

   public static int b(float var0) {
      return ns.d(230.0F + snowman * 3270.0F);
   }

   public static float c(float var0) {
      return 0.1F + snowman * 0.1F;
   }

   @Override
   public IngestServer[] s() {
      return this.c.t().getServers();
   }

   @Override
   public void u() {
      bql snowman = this.c.M();
      if (snowman != null) {
         snowman.a(this);
      }
   }

   @Override
   public bql v() {
      return this.c.w();
   }

   @Override
   public boolean w() {
      return this.c.o();
   }

   @Override
   public int x() {
      return this.k() ? this.c.j().viewers : 0;
   }

   @Override
   public void d(ErrorCode var1) {
      if (ErrorCode.failed(snowman)) {
         b.error(a, "Chat failed to initialize");
      }
   }

   @Override
   public void e(ErrorCode var1) {
      if (ErrorCode.failed(snowman)) {
         b.error(a, "Chat failed to shutdown");
      }
   }

   @Override
   public void a(bqk.c var1) {
   }

   @Override
   public void a(String var1, ChatRawMessage[] var2) {
      for (ChatRawMessage snowman : snowman) {
         this.a(snowman.userName, snowman);
         if (this.a(snowman.modes, snowman.subscriptions, this.f.t.T)) {
            eu snowmanx = new fa(snowman.userName);
            eu snowmanxx = new fb("chat.stream." + (snowman.action ? "emote" : "text"), this.g, snowmanx, a.a(snowman.message));
            if (snowman.action) {
               snowmanxx.b().b(true);
            }

            eu snowmanxxx = new fa("");
            snowmanxxx.a(new fb("stream.userinfo.chatTooltip"));

            for (eu snowmanxxxx : bab.a(snowman.modes, snowman.subscriptions, null)) {
               snowmanxxx.a("\n");
               snowmanxxx.a(snowmanxxxx);
            }

            snowmanx.b().a(new ew(ew.a.a, snowmanxxx));
            snowmanx.b().a(new et(et.a.d, snowman.userName));
            this.f.q.d().a(snowmanxx);
         }
      }
   }

   @Override
   public void a(String var1, ChatTokenizedMessage[] var2) {
   }

   private void a(String var1, ChatRawMessage var2) {
      ChatUserInfo snowman = this.h.get(snowman);
      if (snowman == null) {
         snowman = new ChatUserInfo();
         snowman.displayName = snowman;
         this.h.put(snowman, snowman);
      }

      snowman.subscriptions = snowman.subscriptions;
      snowman.modes = snowman.modes;
      snowman.nameColorARGB = snowman.nameColorARGB;
   }

   private boolean a(Set<ChatUserMode> var1, Set<ChatUserSubscription> var2, int var3) {
      if (snowman.contains(ChatUserMode.TTV_CHAT_USERMODE_BANNED)) {
         return false;
      } else if (snowman.contains(ChatUserMode.TTV_CHAT_USERMODE_ADMINSTRATOR)) {
         return true;
      } else if (snowman.contains(ChatUserMode.TTV_CHAT_USERMODE_MODERATOR)) {
         return true;
      } else if (snowman.contains(ChatUserMode.TTV_CHAT_USERMODE_STAFF)) {
         return true;
      } else if (snowman == 0) {
         return true;
      } else {
         return snowman == 1 ? snowman.contains(ChatUserSubscription.TTV_CHAT_USERSUB_SUBSCRIBER) : false;
      }
   }

   @Override
   public void a(String var1, ChatUserInfo[] var2, ChatUserInfo[] var3, ChatUserInfo[] var4) {
      for (ChatUserInfo snowman : snowman) {
         this.h.remove(snowman.displayName);
      }

      for (ChatUserInfo snowman : snowman) {
         this.h.put(snowman.displayName, snowman);
      }

      for (ChatUserInfo snowman : snowman) {
         this.h.put(snowman.displayName, snowman);
      }
   }

   @Override
   public void a(String var1) {
      b.debug(a, "Chat connected");
   }

   @Override
   public void b(String var1) {
      b.debug(a, "Chat disconnected");
      this.h.clear();
   }

   @Override
   public void a(String var1, String var2) {
   }

   @Override
   public void d() {
   }

   @Override
   public void e() {
   }

   @Override
   public void c(String var1) {
   }

   @Override
   public void d(String var1) {
   }

   @Override
   public boolean y() {
      return this.e != null && this.e.equals(this.c.l().name);
   }

   @Override
   public String z() {
      return this.e;
   }

   @Override
   public ChatUserInfo e(String var1) {
      return this.h.get(snowman);
   }

   @Override
   public void f(String var1) {
      this.d.a(this.e, snowman);
   }

   @Override
   public boolean A() {
      return r && this.c.b();
   }

   @Override
   public ErrorCode B() {
      return !r ? ErrorCode.TTV_EC_OS_TOO_OLD : this.c.A();
   }

   @Override
   public boolean C() {
      return this.n;
   }

   @Override
   public void a(boolean var1) {
      this.p = snowman;
      this.p();
   }

   @Override
   public boolean D() {
      boolean snowman = this.f.t.U == 1;
      return this.o || this.f.t.L <= 0.0F || snowman != this.p;
   }

   @Override
   public bqm.a E() {
      return this.q;
   }

   static {
      try {
         if (g.a() == g.a.c) {
            System.loadLibrary("avutil-ttv-51");
            System.loadLibrary("swresample-ttv-0");
            System.loadLibrary("libmp3lame-ttv");
            if (System.getProperty("os.arch").contains("64")) {
               System.loadLibrary("libmfxsw64");
            } else {
               System.loadLibrary("libmfxsw32");
            }
         }

         r = true;
      } catch (Throwable var1) {
         r = false;
      }
   }
}
