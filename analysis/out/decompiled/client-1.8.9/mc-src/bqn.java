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
      this.f = ☃;
      this.c = new bqj();
      this.d = new bqk();
      this.c.a(this);
      this.d.a(this);
      this.c.a("nmt37qblda36pvonovdkbopzfzw3wlq");
      this.d.a("nmt37qblda36pvonovdkbopzfzw3wlq");
      this.g.b().a(a.f);
      if (☃ != null && !Strings.isNullOrEmpty(☃.getValue()) && bqs.l) {
         Thread ☃ = new Thread("Twitch authenticator") {
            @Override
            public void run() {
               try {
                  URL ☃x = new URL("https://api.twitch.tv/kraken?oauth_token=" + URLEncoder.encode(☃.getValue(), "UTF-8"));
                  String ☃x = nj.a(☃x);
                  JsonObject ☃xx = ni.l(new JsonParser().parse(☃x), "Response");
                  JsonObject ☃xxx = ni.s(☃xx, "token");
                  if (ni.i(☃xxx, "valid")) {
                     String ☃xxxx = ni.h(☃xxx, "user_name");
                     bqn.b.debug(bqn.a, "Authenticated with twitch; username is {}", new Object[]{☃xxxx});
                     AuthToken ☃xxxxx = new AuthToken();
                     ☃xxxxx.data = ☃.getValue();
                     bqn.this.c.a(☃xxxx, ☃xxxxx);
                     bqn.this.d.c(☃xxxx);
                     bqn.this.d.a(☃xxxxx);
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
         ☃.setDaemon(true);
         ☃.start();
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
      int ☃ = this.f.t.S;
      boolean ☃x = this.e != null && this.d.d(this.e);
      boolean ☃xx = this.d.h() == bqk.c.c && (this.e == null || this.d.e(this.e) == bqk.a.e);
      if (☃ == 2) {
         if (☃x) {
            b.debug(a, "Disconnecting from twitch chat per user options");
            this.d.l(this.e);
         }
      } else if (☃ == 1) {
         if (☃xx && this.c.q()) {
            b.debug(a, "Connecting to twitch chat per user options");
            this.F();
         }
      } else if (☃ == 0) {
         if (☃x && !this.k()) {
            b.debug(a, "Disconnecting from twitch chat as user is no longer streaming");
            this.d.l(this.e);
         } else if (☃xx && this.k()) {
            b.debug(a, "Connecting to twitch chat as user is streaming");
            this.F();
         }
      }

      this.c.K();
      this.d.q();
   }

   protected void F() {
      bqk.c ☃ = this.d.h();
      String ☃x = this.c.l().name;
      this.e = ☃x;
      if (☃ != bqk.c.c) {
         b.warn("Invalid twitch chat state {}", new Object[]{☃});
      } else if (this.d.e(this.e) == bqk.a.e) {
         this.d.j(☃x);
      } else {
         b.warn("Invalid twitch chat state {}", new Object[]{☃});
      }
   }

   @Override
   public void h() {
      if (this.c.m() && !this.c.p()) {
         long ☃ = System.nanoTime();
         long ☃x = 1000000000 / this.k;
         long ☃xx = ☃ - this.l;
         boolean ☃xxx = ☃xx >= ☃x;
         if (☃xxx) {
            FrameBuffer ☃xxxx = this.c.Q();
            bfw ☃xxxxx = this.f.b();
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
            float ☃xxxxxx = this.i.c;
            float ☃xxxxxxx = this.i.d;
            float ☃xxxxxxxx = (float)☃xxxxx.c / ☃xxxxx.a;
            float ☃xxxxxxxxx = (float)☃xxxxx.d / ☃xxxxx.b;
            ☃xxxxx.c();
            GL11.glTexParameterf(3553, 10241, 9729.0F);
            GL11.glTexParameterf(3553, 10240, 9729.0F);
            bfx ☃xxxxxxxxxx = bfx.a();
            bfd ☃xxxxxxxxxxx = ☃xxxxxxxxxx.c();
            ☃xxxxxxxxxxx.a(7, bms.g);
            ☃xxxxxxxxxxx.b(0.0, (double)☃xxxxxxx, 0.0).a(0.0, (double)☃xxxxxxxxx).d();
            ☃xxxxxxxxxxx.b((double)☃xxxxxx, (double)☃xxxxxxx, 0.0).a((double)☃xxxxxxxx, (double)☃xxxxxxxxx).d();
            ☃xxxxxxxxxxx.b((double)☃xxxxxx, 0.0, 0.0).a((double)☃xxxxxxxx, 0.0).d();
            ☃xxxxxxxxxxx.b(0.0, 0.0, 0.0).a(0.0, 0.0).d();
            ☃xxxxxxxxxx.b();
            ☃xxxxx.d();
            bfl.F();
            bfl.n(5889);
            bfl.F();
            bfl.n(5888);
            this.c.a(☃xxxx);
            this.i.e();
            this.c.b(☃xxxx);
            this.l = ☃;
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
         long ☃ = this.c.x();
         if (!this.c.a(☃.c(), ☃ + ☃, ☃.a(), ☃.b())) {
            b.warn(a, "Couldn't send stream metadata action at {}: {}", new Object[]{☃ + ☃, ☃});
         } else {
            b.debug(a, "Sent stream metadata action at {}: {}", new Object[]{☃ + ☃, ☃});
         }
      }
   }

   @Override
   public void a(bqh var1, long var2, long var4) {
      if (this.k() && this.j) {
         long ☃ = this.c.x();
         String ☃x = ☃.a();
         String ☃xx = ☃.b();
         long ☃xxx = this.c.b(☃.c(), ☃ + ☃, ☃x, ☃xx);
         if (☃xxx < 0L) {
            b.warn(a, "Could not send stream metadata sequence from {} to {}: {}", new Object[]{☃ + ☃, ☃ + ☃, ☃});
         } else if (this.c.a(☃.c(), ☃ + ☃, ☃xxx, ☃x, ☃xx)) {
            b.debug(a, "Sent stream metadata sequence from {} to {}: {}", new Object[]{☃ + ☃, ☃ + ☃, ☃});
         } else {
            b.warn(a, "Half-sent stream metadata sequence from {} to {}: {}", new Object[]{☃ + ☃, ☃ + ☃, ☃});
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
         float ☃ = this.f.t.M;
         boolean ☃x = this.o || ☃ <= 0.0F;
         this.c.b(☃x ? 0.0F : ☃);
         this.c.a(this.D() ? 0.0F : this.f.t.L);
      }
   }

   @Override
   public void q() {
      avh ☃ = this.f.t;
      VideoParams ☃x = this.c.a(b(☃.N), a(☃.O), c(☃.K), (float)this.f.d / this.f.e);
      switch (☃.P) {
         case 0:
            ☃x.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_LOW;
            break;
         case 1:
            ☃x.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_MEDIUM;
            break;
         case 2:
            ☃x.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_HIGH;
      }

      if (this.i == null) {
         this.i = new bfw(☃x.outputWidth, ☃x.outputHeight, false);
      } else {
         this.i.a(☃x.outputWidth, ☃x.outputHeight);
      }

      if (☃.R != null && ☃.R.length() > 0) {
         for (IngestServer ☃ : this.s()) {
            if (☃.serverUrl.equals(☃.R)) {
               this.c.a(☃);
               break;
            }
         }
      }

      this.k = ☃x.targetFps;
      this.j = ☃.Q;
      this.c.a(☃x);
      b.info(a, "Streaming at {}/{} at {} kbps to {}", new Object[]{☃x.outputWidth, ☃x.outputHeight, ☃x.maxKbps, this.c.s().serverUrl});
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
      if (ErrorCode.succeeded(☃)) {
         b.debug(a, "Login attempt successful");
         this.n = true;
      } else {
         b.warn(a, "Login attempt unsuccessful: {} (error code {})", new Object[]{ErrorCode.getString(☃), ☃.getValue()});
         this.n = false;
      }
   }

   @Override
   public void a(ErrorCode var1, GameInfo[] var2) {
   }

   @Override
   public void a(bqj.a var1) {
      b.debug(a, "Broadcast state changed to {}", new Object[]{☃});
      if (☃ == bqj.a.b) {
         this.c.a(bqj.a.d);
      }
   }

   @Override
   public void a() {
      b.info(a, "Logged out of twitch");
   }

   @Override
   public void a(StreamInfo var1) {
      b.debug(a, "Stream info updated; {} viewers on stream ID {}", new Object[]{☃.viewers, ☃.streamId});
   }

   @Override
   public void a(IngestList var1) {
   }

   @Override
   public void b(ErrorCode var1) {
      b.warn(a, "Issue submitting frame: {} (Error code {})", new Object[]{ErrorCode.getString(☃), ☃.getValue()});
      this.f.q.d().a(new fa("Issue streaming frame: " + ☃ + " (" + ErrorCode.getString(☃) + ")"), 2);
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
      if (☃ == ErrorCode.TTV_EC_SOUNDFLOWER_NOT_INSTALLED) {
         eu ☃ = new fb("stream.unavailable.soundflower.chat.link");
         ☃.b().a(new et(et.a.a, "https://help.mojang.com/customer/portal/articles/1374877-configuring-soundflower-for-streaming-on-apple-computers"));
         ☃.b().d(true);
         eu ☃x = new fb("stream.unavailable.soundflower.chat", ☃);
         ☃x.b().a(a.e);
         this.f.q.d().a(☃x);
      } else {
         eu ☃ = new fb("stream.unavailable.unknown.chat", ErrorCode.getString(☃));
         ☃.b().a(a.e);
         this.f.q.d().a(☃);
      }
   }

   @Override
   public void a(bql var1, bql.b var2) {
      b.debug(a, "Ingest test state changed to {}", new Object[]{☃});
      if (☃ == bql.b.f) {
         this.m = true;
      }
   }

   public static int a(float var0) {
      return ns.d(10.0F + ☃ * 50.0F);
   }

   public static int b(float var0) {
      return ns.d(230.0F + ☃ * 3270.0F);
   }

   public static float c(float var0) {
      return 0.1F + ☃ * 0.1F;
   }

   @Override
   public IngestServer[] s() {
      return this.c.t().getServers();
   }

   @Override
   public void u() {
      bql ☃ = this.c.M();
      if (☃ != null) {
         ☃.a(this);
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
      if (ErrorCode.failed(☃)) {
         b.error(a, "Chat failed to initialize");
      }
   }

   @Override
   public void e(ErrorCode var1) {
      if (ErrorCode.failed(☃)) {
         b.error(a, "Chat failed to shutdown");
      }
   }

   @Override
   public void a(bqk.c var1) {
   }

   @Override
   public void a(String var1, ChatRawMessage[] var2) {
      for (ChatRawMessage ☃ : ☃) {
         this.a(☃.userName, ☃);
         if (this.a(☃.modes, ☃.subscriptions, this.f.t.T)) {
            eu ☃x = new fa(☃.userName);
            eu ☃xx = new fb("chat.stream." + (☃.action ? "emote" : "text"), this.g, ☃x, a.a(☃.message));
            if (☃.action) {
               ☃xx.b().b(true);
            }

            eu ☃xxx = new fa("");
            ☃xxx.a(new fb("stream.userinfo.chatTooltip"));

            for (eu ☃xxxx : bab.a(☃.modes, ☃.subscriptions, null)) {
               ☃xxx.a("\n");
               ☃xxx.a(☃xxxx);
            }

            ☃x.b().a(new ew(ew.a.a, ☃xxx));
            ☃x.b().a(new et(et.a.d, ☃.userName));
            this.f.q.d().a(☃xx);
         }
      }
   }

   @Override
   public void a(String var1, ChatTokenizedMessage[] var2) {
   }

   private void a(String var1, ChatRawMessage var2) {
      ChatUserInfo ☃ = this.h.get(☃);
      if (☃ == null) {
         ☃ = new ChatUserInfo();
         ☃.displayName = ☃;
         this.h.put(☃, ☃);
      }

      ☃.subscriptions = ☃.subscriptions;
      ☃.modes = ☃.modes;
      ☃.nameColorARGB = ☃.nameColorARGB;
   }

   private boolean a(Set<ChatUserMode> var1, Set<ChatUserSubscription> var2, int var3) {
      if (☃.contains(ChatUserMode.TTV_CHAT_USERMODE_BANNED)) {
         return false;
      } else if (☃.contains(ChatUserMode.TTV_CHAT_USERMODE_ADMINSTRATOR)) {
         return true;
      } else if (☃.contains(ChatUserMode.TTV_CHAT_USERMODE_MODERATOR)) {
         return true;
      } else if (☃.contains(ChatUserMode.TTV_CHAT_USERMODE_STAFF)) {
         return true;
      } else if (☃ == 0) {
         return true;
      } else {
         return ☃ == 1 ? ☃.contains(ChatUserSubscription.TTV_CHAT_USERSUB_SUBSCRIBER) : false;
      }
   }

   @Override
   public void a(String var1, ChatUserInfo[] var2, ChatUserInfo[] var3, ChatUserInfo[] var4) {
      for (ChatUserInfo ☃ : ☃) {
         this.h.remove(☃.displayName);
      }

      for (ChatUserInfo ☃ : ☃) {
         this.h.put(☃.displayName, ☃);
      }

      for (ChatUserInfo ☃ : ☃) {
         this.h.put(☃.displayName, ☃);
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
      return this.h.get(☃);
   }

   @Override
   public void f(String var1) {
      this.d.a(this.e, ☃);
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
      this.p = ☃;
      this.p();
   }

   @Override
   public boolean D() {
      boolean ☃ = this.f.t.U == 1;
      return this.o || this.f.t.L <= 0.0F || ☃ != this.p;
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
