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
         if (ErrorCode.succeeded(☃)) {
            bqj.this.u = ☃;
            bqj.this.a(bqj.a.d);
         } else {
            bqj.this.u.data = "";
            bqj.this.a(bqj.a.b);
            String ☃ = ErrorCode.getString(☃);
            bqj.this.d(String.format("RequestAuthTokenDoneCallback got failure: %s", ☃));
         }

         try {
            if (bqj.this.c != null) {
               bqj.this.c.a(☃, ☃);
            }
         } catch (Exception var4) {
            bqj.this.d(var4.toString());
         }
      }

      public void loginCallback(ErrorCode var1, ChannelInfo var2) {
         if (ErrorCode.succeeded(☃)) {
            bqj.this.v = ☃;
            bqj.this.a(bqj.a.f);
            bqj.this.m = true;
         } else {
            bqj.this.a(bqj.a.b);
            bqj.this.m = false;
            String ☃ = ErrorCode.getString(☃);
            bqj.this.d(String.format("LoginCallback got failure: %s", ☃));
         }

         try {
            if (bqj.this.c != null) {
               bqj.this.c.a(☃);
            }
         } catch (Exception var4) {
            bqj.this.d(var4.toString());
         }
      }

      public void getIngestServersCallback(ErrorCode var1, IngestList var2) {
         if (ErrorCode.succeeded(☃)) {
            bqj.this.s = ☃;
            bqj.this.t = bqj.this.s.getDefaultServer();
            bqj.this.a(bqj.a.h);

            try {
               if (bqj.this.c != null) {
                  bqj.this.c.a(☃);
               }
            } catch (Exception var4) {
               bqj.this.d(var4.toString());
            }
         } else {
            String ☃ = ErrorCode.getString(☃);
            bqj.this.d(String.format("IngestListCallback got failure: %s", ☃));
            bqj.this.a(bqj.a.e);
         }
      }

      public void getUserInfoCallback(ErrorCode var1, UserInfo var2) {
         bqj.this.w = ☃;
         if (ErrorCode.failed(☃)) {
            String ☃ = ErrorCode.getString(☃);
            bqj.this.d(String.format("UserInfoDoneCallback got failure: %s", ☃));
         }
      }

      public void getStreamInfoCallback(ErrorCode var1, StreamInfo var2) {
         if (ErrorCode.succeeded(☃)) {
            bqj.this.x = ☃;

            try {
               if (bqj.this.c != null) {
                  bqj.this.c.a(☃);
               }
            } catch (Exception var4) {
               bqj.this.d(var4.toString());
            }
         } else {
            String ☃ = ErrorCode.getString(☃);
            bqj.this.e(String.format("StreamInfoDoneCallback got failure: %s", ☃));
         }
      }

      public void getArchivingStateCallback(ErrorCode var1, ArchivingState var2) {
         bqj.this.y = ☃;
         if (ErrorCode.failed(☃)) {
         }
      }

      public void runCommercialCallback(ErrorCode var1) {
         if (ErrorCode.failed(☃)) {
            String ☃ = ErrorCode.getString(☃);
            bqj.this.e(String.format("RunCommercialCallback got failure: %s", ☃));
         }
      }

      public void setStreamInfoCallback(ErrorCode var1) {
         if (ErrorCode.failed(☃)) {
            String ☃ = ErrorCode.getString(☃);
            bqj.this.e(String.format("SetStreamInfoCallback got failure: %s", ☃));
         }
      }

      public void getGameNameListCallback(ErrorCode var1, GameInfoList var2) {
         if (ErrorCode.failed(☃)) {
            String ☃ = ErrorCode.getString(☃);
            bqj.this.d(String.format("GameNameListCallback got failure: %s", ☃));
         }

         try {
            if (bqj.this.c != null) {
               bqj.this.c.a(☃, ☃ == null ? new GameInfo[0] : ☃.list);
            }
         } catch (Exception var4) {
            bqj.this.d(var4.toString());
         }
      }

      public void bufferUnlockCallback(long var1) {
         FrameBuffer ☃ = FrameBuffer.lookupBuffer(☃);
         bqj.this.k.add(☃);
      }

      public void startCallback(ErrorCode var1) {
         if (ErrorCode.succeeded(☃)) {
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
                  bqj.this.c.c(☃);
               }
            } catch (Exception var3) {
               bqj.this.d(var3.toString());
            }

            String ☃ = ErrorCode.getString(☃);
            bqj.this.d(String.format("startCallback got failure: %s", ☃));
         }
      }

      public void stopCallback(ErrorCode var1) {
         if (ErrorCode.succeeded(☃)) {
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
            String ☃ = ErrorCode.getString(☃);
            bqj.this.d(String.format("stopCallback got failure: %s", ☃));
         }
      }

      public void sendActionMetaDataCallback(ErrorCode var1) {
         if (ErrorCode.failed(☃)) {
            String ☃ = ErrorCode.getString(☃);
            bqj.this.d(String.format("sendActionMetaDataCallback got failure: %s", ☃));
         }
      }

      public void sendStartSpanMetaDataCallback(ErrorCode var1) {
         if (ErrorCode.failed(☃)) {
            String ☃ = ErrorCode.getString(☃);
            bqj.this.d(String.format("sendStartSpanMetaDataCallback got failure: %s", ☃));
         }
      }

      public void sendEndSpanMetaDataCallback(ErrorCode var1) {
         if (ErrorCode.failed(☃)) {
            String ☃ = ErrorCode.getString(☃);
            bqj.this.d(String.format("sendEndSpanMetaDataCallback got failure: %s", ☃));
         }
      }
   };
   protected IStatCallbacks C = new IStatCallbacks() {
      public void statCallback(StatType var1, long var2) {
      }
   };

   public void a(bqj.b var1) {
      this.c = ☃;
   }

   public boolean b() {
      return this.l;
   }

   public void a(String var1) {
      this.d = ☃;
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
      this.t = ☃;
   }

   public IngestList t() {
      return this.s;
   }

   public void a(float var1) {
      this.i.setVolume(AudioDeviceType.TTV_RECORDER_DEVICE, ☃);
   }

   public void b(float var1) {
      this.i.setVolume(AudioDeviceType.TTV_PLAYBACK_DEVICE, ☃);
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
         ErrorCode ☃ = this.h.initialize(this.d, System.getProperty("java.library.path"));
         if (!this.a(☃)) {
            this.i.setStreamCallbacks(null);
            this.G = ☃;
            return false;
         } else {
            ☃ = this.h.setTraceLevel(MessageLevel.TTV_ML_ERROR);
            if (!this.a(☃)) {
               this.i.setStreamCallbacks(null);
               this.h.shutdown();
               this.G = ☃;
               return false;
            } else if (ErrorCode.succeeded(☃)) {
               this.l = true;
               this.a(bqj.a.b);
               return true;
            } else {
               this.G = ☃;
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
         ErrorCode ☃ = this.h.shutdown();
         this.a(☃);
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
         if (☃ == null || ☃.isEmpty()) {
            this.d("Username must be valid");
            return false;
         } else if (☃ != null && ☃.data != null && !☃.data.isEmpty()) {
            this.p = ☃;
            this.u = ☃;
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
         if (☃ == null || ☃.equals("")) {
            ☃ = this.p;
         }

         if (☃ == null) {
            ☃ = "";
         }

         if (☃ == null) {
            ☃ = "";
         }

         StreamInfoForSetting ☃ = new StreamInfoForSetting();
         ☃.streamTitle = ☃;
         ☃.gameName = ☃;
         ErrorCode ☃x = this.i.setStreamInfo(this.u, ☃, ☃);
         this.a(☃x);
         return ErrorCode.succeeded(☃x);
      }
   }

   public boolean G() {
      if (!this.m()) {
         return false;
      } else {
         ErrorCode ☃ = this.i.runCommercial(this.u);
         this.a(☃);
         return ErrorCode.succeeded(☃);
      }
   }

   public VideoParams a(int var1, int var2, float var3, float var4) {
      int[] ☃ = this.i.getMaxResolution(☃, ☃, ☃, ☃);
      VideoParams ☃x = new VideoParams();
      ☃x.maxKbps = ☃;
      ☃x.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_HIGH;
      ☃x.pixelFormat = this.B();
      ☃x.targetFps = ☃;
      ☃x.outputWidth = ☃[0];
      ☃x.outputHeight = ☃[1];
      ☃x.disableAdaptiveBitrate = false;
      ☃x.verticalFlip = false;
      return ☃x;
   }

   public boolean a(VideoParams var1) {
      if (☃ != null && this.n()) {
         this.q = ☃.clone();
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
            ErrorCode ☃ = this.i.start(☃, this.r, this.t, StartFlags.None, true);
            if (ErrorCode.failed(☃)) {
               this.P();
               String ☃x = ErrorCode.getString(☃);
               this.d(String.format("Error while starting to broadcast: %s", ☃x));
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
         ErrorCode ☃ = this.i.stop(true);
         if (ErrorCode.failed(☃)) {
            String ☃x = ErrorCode.getString(☃);
            this.d(String.format("Error while stopping the broadcast: %s", ☃x));
            return false;
         } else {
            this.a(bqj.a.l);
            return ErrorCode.succeeded(☃);
         }
      }
   }

   public boolean I() {
      if (!this.m()) {
         return false;
      } else {
         ErrorCode ☃ = this.i.pauseVideo();
         if (ErrorCode.failed(☃)) {
            this.H();
            String ☃x = ErrorCode.getString(☃);
            this.d(String.format("Error pausing stream: %s\n", ☃x));
         } else {
            this.a(bqj.a.m);
         }

         return ErrorCode.succeeded(☃);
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
      ErrorCode ☃ = this.i.sendActionMetaData(this.u, ☃, ☃, ☃, ☃);
      if (ErrorCode.failed(☃)) {
         String ☃x = ErrorCode.getString(☃);
         this.d(String.format("Error while sending meta data: %s\n", ☃x));
         return false;
      } else {
         return true;
      }
   }

   public long b(String var1, long var2, String var4, String var5) {
      long ☃ = this.i.sendStartSpanMetaData(this.u, ☃, ☃, ☃, ☃);
      if (☃ == -1L) {
         this.d(String.format("Error in SendStartSpanMetaData\n"));
      }

      return ☃;
   }

   public boolean a(String var1, long var2, long var4, String var6, String var7) {
      if (☃ == -1L) {
         this.d(String.format("Invalid sequence id: %d\n", ☃));
         return false;
      } else {
         ErrorCode ☃ = this.i.sendEndSpanMetaData(this.u, ☃, ☃, ☃, ☃, ☃);
         if (ErrorCode.failed(☃)) {
            String ☃x = ErrorCode.getString(☃);
            this.d(String.format("Error in SendStopSpanMetaData: %s\n", ☃x));
            return false;
         } else {
            return true;
         }
      }
   }

   protected void a(bqj.a var1) {
      if (☃ != this.o) {
         this.o = ☃;

         try {
            if (this.c != null) {
               this.c.a(☃);
            }
         } catch (Exception var3) {
            this.d(var3.toString());
         }
      }
   }

   public void K() {
      if (this.i != null && this.l) {
         ErrorCode ☃ = this.i.pollTasks();
         this.a(☃);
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
               ☃ = this.i.login(this.u);
               if (ErrorCode.failed(☃)) {
                  String ☃x = ErrorCode.getString(☃);
                  this.d(String.format("Error in TTV_Login: %s\n", ☃x));
               }
               break;
            case f:
               this.a(bqj.a.g);
               ☃ = this.i.getIngestServers(this.u);
               if (ErrorCode.failed(☃)) {
                  this.a(bqj.a.f);
                  String ☃x = ErrorCode.getString(☃);
                  this.d(String.format("Error in TTV_GetIngestServers: %s\n", ☃x));
               }
               break;
            case h:
               this.a(bqj.a.i);
               ☃ = this.i.getUserInfo(this.u);
               if (ErrorCode.failed(☃)) {
                  String ☃x = ErrorCode.getString(☃);
                  this.d(String.format("Error in TTV_GetUserInfo: %s\n", ☃x));
               }

               this.L();
               ☃ = this.i.getArchivingState(this.u);
               if (ErrorCode.failed(☃)) {
                  String ☃x = ErrorCode.getString(☃);
                  this.d(String.format("Error in TTV_GetArchivingState: %s\n", ☃x));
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
      long ☃ = System.nanoTime();
      long ☃x = (☃ - this.z) / 1000000000L;
      if (☃x >= 30L) {
         this.z = ☃;
         ErrorCode ☃xx = this.i.getStreamInfo(this.u, this.p);
         if (ErrorCode.failed(☃xx)) {
            String ☃xxx = ErrorCode.getString(☃xx);
            this.d(String.format("Error in TTV_GetStreamInfo: %s", ☃xxx));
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
      for (int ☃ = 0; ☃ < 3; ☃++) {
         FrameBuffer ☃x = this.i.allocateFrameBuffer(this.q.outputWidth * this.q.outputHeight * 4);
         if (!☃x.getIsValid()) {
            this.d(String.format("Error while allocating frame buffer"));
            return false;
         }

         this.j.add(☃x);
         this.k.add(☃x);
      }

      return true;
   }

   protected void P() {
      for (int ☃ = 0; ☃ < this.j.size(); ☃++) {
         FrameBuffer ☃x = this.j.get(☃);
         ☃x.free();
      }

      this.k.clear();
      this.j.clear();
   }

   public FrameBuffer Q() {
      if (this.k.size() == 0) {
         this.d(String.format("Out of free buffers, this should never happen"));
         return null;
      } else {
         FrameBuffer ☃ = this.k.get(this.k.size() - 1);
         this.k.remove(this.k.size() - 1);
         return ☃;
      }
   }

   public void a(FrameBuffer var1) {
      try {
         this.i.captureFrameBuffer_ReadPixels(☃);
      } catch (Throwable var5) {
         b ☃ = b.a(var5, "Trying to submit a frame to Twitch");
         c ☃x = ☃.a("Broadcast State");
         ☃x.a("Last reported errors", Arrays.toString(E.c()));
         ☃x.a("Buffer", ☃);
         ☃x.a("Free buffer count", this.k.size());
         ☃x.a("Capture buffer count", this.j.size());
         throw new e(☃);
      }
   }

   public ErrorCode b(FrameBuffer var1) {
      if (this.p()) {
         this.J();
      } else if (!this.m()) {
         return ErrorCode.TTV_EC_STREAM_NOT_STARTED;
      }

      ErrorCode ☃ = this.i.submitVideoFrame(☃);
      if (☃ != ErrorCode.TTV_EC_SUCCESS) {
         String ☃x = ErrorCode.getString(☃);
         if (ErrorCode.succeeded(☃)) {
            this.e(String.format("Warning in SubmitTexturePointer: %s\n", ☃x));
         } else {
            this.d(String.format("Error in SubmitTexturePointer: %s\n", ☃x));
            this.H();
         }

         if (this.c != null) {
            this.c.b(☃);
         }
      }

      return ☃;
   }

   protected boolean a(ErrorCode var1) {
      if (ErrorCode.failed(☃)) {
         this.d(ErrorCode.getString(☃));
         return false;
      } else {
         return true;
      }
   }

   protected void d(String var1) {
      this.F = ☃;
      E.a("<Error> " + ☃);
      D.error(bqn.a, "[Broadcast controller] {}", new Object[]{☃});
   }

   protected void e(String var1) {
      E.a("<Warning> " + ☃);
      D.warn(bqn.a, "[Broadcast controller] {}", new Object[]{☃});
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
