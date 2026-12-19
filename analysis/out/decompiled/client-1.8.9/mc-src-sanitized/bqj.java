import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tv.twitch.AuthToken;
import tv.twitch.Core;
import tv.twitch.ErrorCode;
import tv.twitch.MessageLevel;
import tv.twitch.StandardCoreAPI;
import tv.twitch.broadcast.ArchivingState;
import tv.twitch.broadcast.AudioDeviceType;
import tv.twitch.broadcast.AudioParams;
import tv.twitch.broadcast.ChannelInfo;
import tv.twitch.broadcast.DesktopStreamAPI;
import tv.twitch.broadcast.EncodingCpuUsage;
import tv.twitch.broadcast.FrameBuffer;
import tv.twitch.broadcast.GameInfo;
import tv.twitch.broadcast.GameInfoList;
import tv.twitch.broadcast.IStatCallbacks;
import tv.twitch.broadcast.IStreamCallbacks;
import tv.twitch.broadcast.IngestList;
import tv.twitch.broadcast.IngestServer;
import tv.twitch.broadcast.PixelFormat;
import tv.twitch.broadcast.StartFlags;
import tv.twitch.broadcast.StatType;
import tv.twitch.broadcast.Stream;
import tv.twitch.broadcast.StreamInfo;
import tv.twitch.broadcast.StreamInfoForSetting;
import tv.twitch.broadcast.UserInfo;
import tv.twitch.broadcast.VideoParams;

public class bqj {
   private static final Logger D = LogManager.getLogger();
   protected final int a = 30;
   protected final int b = 3;
   private static final np<String> E = new np<>(String.class, 50);
   private String F = null;
   protected bqj.b c = null;
   protected String d = "";
   protected String e = "";
   protected String f = "";
   protected boolean g = true;
   protected Core h = null;
   protected Stream i = null;
   protected List<FrameBuffer> j = Lists.newArrayList();
   protected List<FrameBuffer> k = Lists.newArrayList();
   protected boolean l = false;
   protected boolean m = false;
   protected boolean n = false;
   protected bqj.a o = bqj.a.a;
   protected String p = null;
   protected VideoParams q = null;
   protected AudioParams r = null;
   protected IngestList s = new IngestList(new IngestServer[0]);
   protected IngestServer t = null;
   protected AuthToken u = new AuthToken();
   protected ChannelInfo v = new ChannelInfo();
   protected UserInfo w = new UserInfo();
   protected StreamInfo x = new StreamInfo();
   protected ArchivingState y = new ArchivingState();
   protected long z = 0L;
   protected bql A = null;
   private ErrorCode G;
   protected IStreamCallbacks B = new IStreamCallbacks() {
      public void requestAuthTokenCallback(ErrorCode var1, AuthToken var2) {
         if (ErrorCode.succeeded(snowman)) {
            bqj.this.u = snowman;
            bqj.this.a(bqj.a.d);
         } else {
            bqj.this.u.data = "";
            bqj.this.a(bqj.a.b);
            String snowman = ErrorCode.getString(snowman);
            bqj.this.d(String.format("RequestAuthTokenDoneCallback got failure: %s", snowman));
         }

         try {
            if (bqj.this.c != null) {
               bqj.this.c.a(snowman, snowman);
            }
         } catch (Exception var4) {
            bqj.this.d(var4.toString());
         }
      }

      public void loginCallback(ErrorCode var1, ChannelInfo var2) {
         if (ErrorCode.succeeded(snowman)) {
            bqj.this.v = snowman;
            bqj.this.a(bqj.a.f);
            bqj.this.m = true;
         } else {
            bqj.this.a(bqj.a.b);
            bqj.this.m = false;
            String snowman = ErrorCode.getString(snowman);
            bqj.this.d(String.format("LoginCallback got failure: %s", snowman));
         }

         try {
            if (bqj.this.c != null) {
               bqj.this.c.a(snowman);
            }
         } catch (Exception var4) {
            bqj.this.d(var4.toString());
         }
      }

      public void getIngestServersCallback(ErrorCode var1, IngestList var2) {
         if (ErrorCode.succeeded(snowman)) {
            bqj.this.s = snowman;
            bqj.this.t = bqj.this.s.getDefaultServer();
            bqj.this.a(bqj.a.h);

            try {
               if (bqj.this.c != null) {
                  bqj.this.c.a(snowman);
               }
            } catch (Exception var4) {
               bqj.this.d(var4.toString());
            }
         } else {
            String snowman = ErrorCode.getString(snowman);
            bqj.this.d(String.format("IngestListCallback got failure: %s", snowman));
            bqj.this.a(bqj.a.e);
         }
      }

      public void getUserInfoCallback(ErrorCode var1, UserInfo var2) {
         bqj.this.w = snowman;
         if (ErrorCode.failed(snowman)) {
            String snowman = ErrorCode.getString(snowman);
            bqj.this.d(String.format("UserInfoDoneCallback got failure: %s", snowman));
         }
      }

      public void getStreamInfoCallback(ErrorCode var1, StreamInfo var2) {
         if (ErrorCode.succeeded(snowman)) {
            bqj.this.x = snowman;

            try {
               if (bqj.this.c != null) {
                  bqj.this.c.a(snowman);
               }
            } catch (Exception var4) {
               bqj.this.d(var4.toString());
            }
         } else {
            String snowman = ErrorCode.getString(snowman);
            bqj.this.e(String.format("StreamInfoDoneCallback got failure: %s", snowman));
         }
      }

      public void getArchivingStateCallback(ErrorCode var1, ArchivingState var2) {
         bqj.this.y = snowman;
         if (ErrorCode.failed(snowman)) {
         }
      }

      public void runCommercialCallback(ErrorCode var1) {
         if (ErrorCode.failed(snowman)) {
            String snowman = ErrorCode.getString(snowman);
            bqj.this.e(String.format("RunCommercialCallback got failure: %s", snowman));
         }
      }

      public void setStreamInfoCallback(ErrorCode var1) {
         if (ErrorCode.failed(snowman)) {
            String snowman = ErrorCode.getString(snowman);
            bqj.this.e(String.format("SetStreamInfoCallback got failure: %s", snowman));
         }
      }

      public void getGameNameListCallback(ErrorCode var1, GameInfoList var2) {
         if (ErrorCode.failed(snowman)) {
            String snowman = ErrorCode.getString(snowman);
            bqj.this.d(String.format("GameNameListCallback got failure: %s", snowman));
         }

         try {
            if (bqj.this.c != null) {
               bqj.this.c.a(snowman, snowman == null ? new GameInfo[0] : snowman.list);
            }
         } catch (Exception var4) {
            bqj.this.d(var4.toString());
         }
      }

      public void bufferUnlockCallback(long var1) {
         FrameBuffer snowman = FrameBuffer.lookupBuffer(snowman);
         bqj.this.k.add(snowman);
      }

      public void startCallback(ErrorCode var1) {
         if (ErrorCode.succeeded(snowman)) {
            try {
               if (bqj.this.c != null) {
                  bqj.this.c.b();
               }
            } catch (Exception var4) {
               bqj.this.d(var4.toString());
            }

            bqj.this.a(bqj.a.k);
         } else {
            bqj.this.q = null;
            bqj.this.r = null;
            bqj.this.a(bqj.a.i);

            try {
               if (bqj.this.c != null) {
                  bqj.this.c.c(snowman);
               }
            } catch (Exception var3) {
               bqj.this.d(var3.toString());
            }

            String snowman = ErrorCode.getString(snowman);
            bqj.this.d(String.format("startCallback got failure: %s", snowman));
         }
      }

      public void stopCallback(ErrorCode var1) {
         if (ErrorCode.succeeded(snowman)) {
            bqj.this.q = null;
            bqj.this.r = null;
            bqj.this.P();

            try {
               if (bqj.this.c != null) {
                  bqj.this.c.c();
               }
            } catch (Exception var3) {
               bqj.this.d(var3.toString());
            }

            if (bqj.this.m) {
               bqj.this.a(bqj.a.i);
            } else {
               bqj.this.a(bqj.a.b);
            }
         } else {
            bqj.this.a(bqj.a.i);
            String snowman = ErrorCode.getString(snowman);
            bqj.this.d(String.format("stopCallback got failure: %s", snowman));
         }
      }

      public void sendActionMetaDataCallback(ErrorCode var1) {
         if (ErrorCode.failed(snowman)) {
            String snowman = ErrorCode.getString(snowman);
            bqj.this.d(String.format("sendActionMetaDataCallback got failure: %s", snowman));
         }
      }

      public void sendStartSpanMetaDataCallback(ErrorCode var1) {
         if (ErrorCode.failed(snowman)) {
            String snowman = ErrorCode.getString(snowman);
            bqj.this.d(String.format("sendStartSpanMetaDataCallback got failure: %s", snowman));
         }
      }

      public void sendEndSpanMetaDataCallback(ErrorCode var1) {
         if (ErrorCode.failed(snowman)) {
            String snowman = ErrorCode.getString(snowman);
            bqj.this.d(String.format("sendEndSpanMetaDataCallback got failure: %s", snowman));
         }
      }
   };
   protected IStatCallbacks C = new IStatCallbacks() {
      public void statCallback(StatType var1, long var2) {
      }
   };

   public void a(bqj.b var1) {
      this.c = snowman;
   }

   public boolean b() {
      return this.l;
   }

   public void a(String var1) {
      this.d = snowman;
   }

   public StreamInfo j() {
      return this.x;
   }

   public ChannelInfo l() {
      return this.v;
   }

   public boolean m() {
      return this.o == bqj.a.k || this.o == bqj.a.m;
   }

   public boolean n() {
      return this.o == bqj.a.i;
   }

   public boolean o() {
      return this.o == bqj.a.n;
   }

   public boolean p() {
      return this.o == bqj.a.m;
   }

   public boolean q() {
      return this.m;
   }

   public IngestServer s() {
      return this.t;
   }

   public void a(IngestServer var1) {
      this.t = snowman;
   }

   public IngestList t() {
      return this.s;
   }

   public void a(float var1) {
      this.i.setVolume(AudioDeviceType.TTV_RECORDER_DEVICE, snowman);
   }

   public void b(float var1) {
      this.i.setVolume(AudioDeviceType.TTV_PLAYBACK_DEVICE, snowman);
   }

   public bql w() {
      return this.A;
   }

   public long x() {
      return this.i.getStreamTime();
   }

   protected boolean y() {
      return true;
   }

   public ErrorCode A() {
      return this.G;
   }

   public bqj() {
      this.h = Core.getInstance();
      if (Core.getInstance() == null) {
         this.h = new Core(new StandardCoreAPI());
      }

      this.i = new Stream(new DesktopStreamAPI());
   }

   protected PixelFormat B() {
      return PixelFormat.TTV_PF_RGBA;
   }

   public boolean C() {
      if (this.l) {
         return false;
      } else {
         this.i.setStreamCallbacks(this.B);
         ErrorCode snowman = this.h.initialize(this.d, System.getProperty("java.library.path"));
         if (!this.a(snowman)) {
            this.i.setStreamCallbacks(null);
            this.G = snowman;
            return false;
         } else {
            snowman = this.h.setTraceLevel(MessageLevel.TTV_ML_ERROR);
            if (!this.a(snowman)) {
               this.i.setStreamCallbacks(null);
               this.h.shutdown();
               this.G = snowman;
               return false;
            } else if (ErrorCode.succeeded(snowman)) {
               this.l = true;
               this.a(bqj.a.b);
               return true;
            } else {
               this.G = snowman;
               this.h.shutdown();
               return false;
            }
         }
      }
   }

   public boolean D() {
      if (!this.l) {
         return true;
      } else if (this.o()) {
         return false;
      } else {
         this.n = true;
         this.F();
         this.i.setStreamCallbacks(null);
         this.i.setStatCallbacks(null);
         ErrorCode snowman = this.h.shutdown();
         this.a(snowman);
         this.l = false;
         this.n = false;
         this.a(bqj.a.a);
         return true;
      }
   }

   public void E() {
      if (this.o != bqj.a.a) {
         if (this.A != null) {
            this.A.m();
         }

         for (; this.A != null; this.K()) {
            try {
               Thread.sleep(200L);
            } catch (Exception var2) {
               this.d(var2.toString());
            }
         }

         this.D();
      }
   }

   public boolean a(String var1, AuthToken var2) {
      if (this.o()) {
         return false;
      } else {
         this.F();
         if (snowman == null || snowman.isEmpty()) {
            this.d("Username must be valid");
            return false;
         } else if (snowman != null && snowman.data != null && !snowman.data.isEmpty()) {
            this.p = snowman;
            this.u = snowman;
            if (this.b()) {
               this.a(bqj.a.d);
            }

            return true;
         } else {
            this.d("Auth token must be valid");
            return false;
         }
      }
   }

   public boolean F() {
      if (this.o()) {
         return false;
      } else {
         if (this.m()) {
            this.i.stop(false);
         }

         this.p = "";
         this.u = new AuthToken();
         if (!this.m) {
            return false;
         } else {
            this.m = false;
            if (!this.n) {
               try {
                  if (this.c != null) {
                     this.c.a();
                  }
               } catch (Exception var2) {
                  this.d(var2.toString());
               }
            }

            this.a(bqj.a.b);
            return true;
         }
      }
   }

   public boolean a(String var1, String var2, String var3) {
      if (!this.m) {
         return false;
      } else {
         if (snowman == null || snowman.equals("")) {
            snowman = this.p;
         }

         if (snowman == null) {
            snowman = "";
         }

         if (snowman == null) {
            snowman = "";
         }

         StreamInfoForSetting snowman = new StreamInfoForSetting();
         snowman.streamTitle = snowman;
         snowman.gameName = snowman;
         ErrorCode snowmanx = this.i.setStreamInfo(this.u, snowman, snowman);
         this.a(snowmanx);
         return ErrorCode.succeeded(snowmanx);
      }
   }

   public boolean G() {
      if (!this.m()) {
         return false;
      } else {
         ErrorCode snowman = this.i.runCommercial(this.u);
         this.a(snowman);
         return ErrorCode.succeeded(snowman);
      }
   }

   public VideoParams a(int var1, int var2, float var3, float var4) {
      int[] snowman = this.i.getMaxResolution(snowman, snowman, snowman, snowman);
      VideoParams snowmanx = new VideoParams();
      snowmanx.maxKbps = snowman;
      snowmanx.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_HIGH;
      snowmanx.pixelFormat = this.B();
      snowmanx.targetFps = snowman;
      snowmanx.outputWidth = snowman[0];
      snowmanx.outputHeight = snowman[1];
      snowmanx.disableAdaptiveBitrate = false;
      snowmanx.verticalFlip = false;
      return snowmanx;
   }

   public boolean a(VideoParams var1) {
      if (snowman != null && this.n()) {
         this.q = snowman.clone();
         this.r = new AudioParams();
         this.r.audioEnabled = this.g && this.y();
         this.r.enableMicCapture = this.r.audioEnabled;
         this.r.enablePlaybackCapture = this.r.audioEnabled;
         this.r.enablePassthroughAudio = false;
         if (!this.O()) {
            this.q = null;
            this.r = null;
            return false;
         } else {
            ErrorCode snowman = this.i.start(snowman, this.r, this.t, StartFlags.None, true);
            if (ErrorCode.failed(snowman)) {
               this.P();
               String snowmanx = ErrorCode.getString(snowman);
               this.d(String.format("Error while starting to broadcast: %s", snowmanx));
               this.q = null;
               this.r = null;
               return false;
            } else {
               this.a(bqj.a.j);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   public boolean H() {
      if (!this.m()) {
         return false;
      } else {
         ErrorCode snowman = this.i.stop(true);
         if (ErrorCode.failed(snowman)) {
            String snowmanx = ErrorCode.getString(snowman);
            this.d(String.format("Error while stopping the broadcast: %s", snowmanx));
            return false;
         } else {
            this.a(bqj.a.l);
            return ErrorCode.succeeded(snowman);
         }
      }
   }

   public boolean I() {
      if (!this.m()) {
         return false;
      } else {
         ErrorCode snowman = this.i.pauseVideo();
         if (ErrorCode.failed(snowman)) {
            this.H();
            String snowmanx = ErrorCode.getString(snowman);
            this.d(String.format("Error pausing stream: %s\n", snowmanx));
         } else {
            this.a(bqj.a.m);
         }

         return ErrorCode.succeeded(snowman);
      }
   }

   public boolean J() {
      if (!this.p()) {
         return false;
      } else {
         this.a(bqj.a.k);
         return true;
      }
   }

   public boolean a(String var1, long var2, String var4, String var5) {
      ErrorCode snowman = this.i.sendActionMetaData(this.u, snowman, snowman, snowman, snowman);
      if (ErrorCode.failed(snowman)) {
         String snowmanx = ErrorCode.getString(snowman);
         this.d(String.format("Error while sending meta data: %s\n", snowmanx));
         return false;
      } else {
         return true;
      }
   }

   public long b(String var1, long var2, String var4, String var5) {
      long snowman = this.i.sendStartSpanMetaData(this.u, snowman, snowman, snowman, snowman);
      if (snowman == -1L) {
         this.d(String.format("Error in SendStartSpanMetaData\n"));
      }

      return snowman;
   }

   public boolean a(String var1, long var2, long var4, String var6, String var7) {
      if (snowman == -1L) {
         this.d(String.format("Invalid sequence id: %d\n", snowman));
         return false;
      } else {
         ErrorCode snowman = this.i.sendEndSpanMetaData(this.u, snowman, snowman, snowman, snowman, snowman);
         if (ErrorCode.failed(snowman)) {
            String snowmanx = ErrorCode.getString(snowman);
            this.d(String.format("Error in SendStopSpanMetaData: %s\n", snowmanx));
            return false;
         } else {
            return true;
         }
      }
   }

   protected void a(bqj.a var1) {
      if (snowman != this.o) {
         this.o = snowman;

         try {
            if (this.c != null) {
               this.c.a(snowman);
            }
         } catch (Exception var3) {
            this.d(var3.toString());
         }
      }
   }

   public void K() {
      if (this.i != null && this.l) {
         ErrorCode snowman = this.i.pollTasks();
         this.a(snowman);
         if (this.o()) {
            this.A.k();
            if (this.A.f()) {
               this.A = null;
               this.a(bqj.a.i);
            }
         }

         switch (this.o) {
            case d:
               this.a(bqj.a.e);
               snowman = this.i.login(this.u);
               if (ErrorCode.failed(snowman)) {
                  String snowmanx = ErrorCode.getString(snowman);
                  this.d(String.format("Error in TTV_Login: %s\n", snowmanx));
               }
               break;
            case f:
               this.a(bqj.a.g);
               snowman = this.i.getIngestServers(this.u);
               if (ErrorCode.failed(snowman)) {
                  this.a(bqj.a.f);
                  String snowmanx = ErrorCode.getString(snowman);
                  this.d(String.format("Error in TTV_GetIngestServers: %s\n", snowmanx));
               }
               break;
            case h:
               this.a(bqj.a.i);
               snowman = this.i.getUserInfo(this.u);
               if (ErrorCode.failed(snowman)) {
                  String snowmanx = ErrorCode.getString(snowman);
                  this.d(String.format("Error in TTV_GetUserInfo: %s\n", snowmanx));
               }

               this.L();
               snowman = this.i.getArchivingState(this.u);
               if (ErrorCode.failed(snowman)) {
                  String snowmanx = ErrorCode.getString(snowman);
                  this.d(String.format("Error in TTV_GetArchivingState: %s\n", snowmanx));
               }
            case j:
            case l:
            case g:
            case c:
            case b:
            case a:
            case n:
            default:
               break;
            case m:
            case k:
               this.L();
         }
      }
   }

   protected void L() {
      long snowman = System.nanoTime();
      long snowmanx = (snowman - this.z) / 1000000000L;
      if (snowmanx >= 30L) {
         this.z = snowman;
         ErrorCode snowmanxx = this.i.getStreamInfo(this.u, this.p);
         if (ErrorCode.failed(snowmanxx)) {
            String snowmanxxx = ErrorCode.getString(snowmanxx);
            this.d(String.format("Error in TTV_GetStreamInfo: %s", snowmanxxx));
         }
      }
   }

   public bql M() {
      if (!this.n() || this.s == null) {
         return null;
      } else if (this.o()) {
         return null;
      } else {
         this.A = new bql(this.i, this.s);
         this.A.j();
         this.a(bqj.a.n);
         return this.A;
      }
   }

   protected boolean O() {
      for (int snowman = 0; snowman < 3; snowman++) {
         FrameBuffer snowmanx = this.i.allocateFrameBuffer(this.q.outputWidth * this.q.outputHeight * 4);
         if (!snowmanx.getIsValid()) {
            this.d(String.format("Error while allocating frame buffer"));
            return false;
         }

         this.j.add(snowmanx);
         this.k.add(snowmanx);
      }

      return true;
   }

   protected void P() {
      for (int snowman = 0; snowman < this.j.size(); snowman++) {
         FrameBuffer snowmanx = this.j.get(snowman);
         snowmanx.free();
      }

      this.k.clear();
      this.j.clear();
   }

   public FrameBuffer Q() {
      if (this.k.size() == 0) {
         this.d(String.format("Out of free buffers, this should never happen"));
         return null;
      } else {
         FrameBuffer snowman = this.k.get(this.k.size() - 1);
         this.k.remove(this.k.size() - 1);
         return snowman;
      }
   }

   public void a(FrameBuffer var1) {
      try {
         this.i.captureFrameBuffer_ReadPixels(snowman);
      } catch (Throwable var5) {
         b snowman = b.a(var5, "Trying to submit a frame to Twitch");
         c snowmanx = snowman.a("Broadcast State");
         snowmanx.a("Last reported errors", Arrays.toString(E.c()));
         snowmanx.a("Buffer", snowman);
         snowmanx.a("Free buffer count", this.k.size());
         snowmanx.a("Capture buffer count", this.j.size());
         throw new e(snowman);
      }
   }

   public ErrorCode b(FrameBuffer var1) {
      if (this.p()) {
         this.J();
      } else if (!this.m()) {
         return ErrorCode.TTV_EC_STREAM_NOT_STARTED;
      }

      ErrorCode snowman = this.i.submitVideoFrame(snowman);
      if (snowman != ErrorCode.TTV_EC_SUCCESS) {
         String snowmanx = ErrorCode.getString(snowman);
         if (ErrorCode.succeeded(snowman)) {
            this.e(String.format("Warning in SubmitTexturePointer: %s\n", snowmanx));
         } else {
            this.d(String.format("Error in SubmitTexturePointer: %s\n", snowmanx));
            this.H();
         }

         if (this.c != null) {
            this.c.b(snowman);
         }
      }

      return snowman;
   }

   protected boolean a(ErrorCode var1) {
      if (ErrorCode.failed(snowman)) {
         this.d(ErrorCode.getString(snowman));
         return false;
      } else {
         return true;
      }
   }

   protected void d(String var1) {
      this.F = snowman;
      E.a("<Error> " + snowman);
      D.error(bqn.a, "[Broadcast controller] {}", new Object[]{snowman});
   }

   protected void e(String var1) {
      E.a("<Warning> " + snowman);
      D.warn(bqn.a, "[Broadcast controller] {}", new Object[]{snowman});
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j,
      k,
      l,
      m,
      n;
   }

   public interface b {
      void a(ErrorCode var1, AuthToken var2);

      void a(ErrorCode var1);

      void a(ErrorCode var1, GameInfo[] var2);

      void a(bqj.a var1);

      void a();

      void a(StreamInfo var1);

      void a(IngestList var1);

      void b(ErrorCode var1);

      void b();

      void c();

      void c(ErrorCode var1);
   }
}
