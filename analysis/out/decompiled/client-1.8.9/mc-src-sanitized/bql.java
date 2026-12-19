import com.google.common.collect.Lists;
import java.util.List;
import tv.twitch.AuthToken;
import tv.twitch.ErrorCode;
import tv.twitch.broadcast.ArchivingState;
import tv.twitch.broadcast.AudioParams;
import tv.twitch.broadcast.ChannelInfo;
import tv.twitch.broadcast.EncodingCpuUsage;
import tv.twitch.broadcast.FrameBuffer;
import tv.twitch.broadcast.GameInfoList;
import tv.twitch.broadcast.IStatCallbacks;
import tv.twitch.broadcast.IStreamCallbacks;
import tv.twitch.broadcast.IngestList;
import tv.twitch.broadcast.IngestServer;
import tv.twitch.broadcast.PixelFormat;
import tv.twitch.broadcast.RTMPState;
import tv.twitch.broadcast.StartFlags;
import tv.twitch.broadcast.StatType;
import tv.twitch.broadcast.Stream;
import tv.twitch.broadcast.StreamInfo;
import tv.twitch.broadcast.UserInfo;
import tv.twitch.broadcast.VideoParams;

public class bql {
   protected bql.a a = null;
   protected Stream b = null;
   protected IngestList c = null;
   protected bql.b d = bql.b.a;
   protected long e = 8000L;
   protected long f = 2000L;
   protected long g = 0L;
   protected RTMPState h = RTMPState.Invalid;
   protected VideoParams i = null;
   protected AudioParams j = null;
   protected long k = 0L;
   protected List<FrameBuffer> l = null;
   protected boolean m = false;
   protected IStreamCallbacks n = null;
   protected IStatCallbacks o = null;
   protected IngestServer p = null;
   protected boolean q = false;
   protected boolean r = false;
   protected int s = -1;
   protected int t = 0;
   protected long u = 0L;
   protected float v = 0.0F;
   protected float w = 0.0F;
   protected boolean x = false;
   protected boolean y = false;
   protected boolean z = false;
   protected IStreamCallbacks A = new IStreamCallbacks() {
      public void requestAuthTokenCallback(ErrorCode var1, AuthToken var2) {
      }

      public void loginCallback(ErrorCode var1, ChannelInfo var2) {
      }

      public void getIngestServersCallback(ErrorCode var1, IngestList var2) {
      }

      public void getUserInfoCallback(ErrorCode var1, UserInfo var2) {
      }

      public void getStreamInfoCallback(ErrorCode var1, StreamInfo var2) {
      }

      public void getArchivingStateCallback(ErrorCode var1, ArchivingState var2) {
      }

      public void runCommercialCallback(ErrorCode var1) {
      }

      public void setStreamInfoCallback(ErrorCode var1) {
      }

      public void getGameNameListCallback(ErrorCode var1, GameInfoList var2) {
      }

      public void bufferUnlockCallback(long var1) {
      }

      public void startCallback(ErrorCode var1) {
         bql.this.y = false;
         if (ErrorCode.succeeded(snowman)) {
            bql.this.x = true;
            bql.this.k = System.currentTimeMillis();
            bql.this.a(bql.b.c);
         } else {
            bql.this.m = false;
            bql.this.a(bql.b.e);
         }
      }

      public void stopCallback(ErrorCode var1) {
         if (ErrorCode.failed(snowman)) {
            System.out.println("IngestTester.stopCallback failed to stop - " + bql.this.p.serverName + ": " + snowman.toString());
         }

         bql.this.z = false;
         bql.this.x = false;
         bql.this.a(bql.b.e);
         bql.this.p = null;
         if (bql.this.q) {
            bql.this.a(bql.b.g);
         }
      }

      public void sendActionMetaDataCallback(ErrorCode var1) {
      }

      public void sendStartSpanMetaDataCallback(ErrorCode var1) {
      }

      public void sendEndSpanMetaDataCallback(ErrorCode var1) {
      }
   };
   protected IStatCallbacks B = new IStatCallbacks() {
      public void statCallback(StatType var1, long var2) {
         switch (snowman) {
            case TTV_ST_RTMPSTATE:
               bql.this.h = RTMPState.lookupValue((int)snowman);
               break;
            case TTV_ST_RTMPDATASENT:
               bql.this.g = snowman;
         }
      }
   };

   public void a(bql.a var1) {
      this.a = snowman;
   }

   public IngestServer c() {
      return this.p;
   }

   public int d() {
      return this.s;
   }

   public boolean f() {
      return this.d == bql.b.f || this.d == bql.b.h || this.d == bql.b.i;
   }

   public float i() {
      return this.w;
   }

   public bql(Stream var1, IngestList var2) {
      this.b = snowman;
      this.c = snowman;
   }

   public void j() {
      if (this.d == bql.b.a) {
         this.s = 0;
         this.q = false;
         this.r = false;
         this.x = false;
         this.y = false;
         this.z = false;
         this.o = this.b.getStatCallbacks();
         this.b.setStatCallbacks(this.B);
         this.n = this.b.getStreamCallbacks();
         this.b.setStreamCallbacks(this.A);
         this.i = new VideoParams();
         this.i.targetFps = 60;
         this.i.maxKbps = 3500;
         this.i.outputWidth = 1280;
         this.i.outputHeight = 720;
         this.i.pixelFormat = PixelFormat.TTV_PF_BGRA;
         this.i.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_HIGH;
         this.i.disableAdaptiveBitrate = true;
         this.i.verticalFlip = false;
         this.b.getDefaultParams(this.i);
         this.j = new AudioParams();
         this.j.audioEnabled = false;
         this.j.enableMicCapture = false;
         this.j.enablePlaybackCapture = false;
         this.j.enablePassthroughAudio = false;
         this.l = Lists.newArrayList();
         int snowman = 3;

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            FrameBuffer snowmanxx = this.b.allocateFrameBuffer(this.i.outputWidth * this.i.outputHeight * 4);
            if (!snowmanxx.getIsValid()) {
               this.p();
               this.a(bql.b.i);
               return;
            }

            this.l.add(snowmanxx);
            this.b.randomizeFrameBuffer(snowmanxx);
         }

         this.a(bql.b.b);
         this.k = System.currentTimeMillis();
      }
   }

   public void k() {
      if (!this.f() && this.d != bql.b.a) {
         if (!this.y && !this.z) {
            switch (this.d) {
               case b:
               case e:
                  if (this.p != null) {
                     if (this.r || !this.m) {
                        this.p.bitrateKbps = 0.0F;
                     }

                     this.b(this.p);
                  } else {
                     this.k = 0L;
                     this.r = false;
                     this.m = true;
                     if (this.d != bql.b.b) {
                        this.s++;
                     }

                     if (this.s < this.c.getServers().length) {
                        this.p = this.c.getServers()[this.s];
                        this.a(this.p);
                     } else {
                        this.a(bql.b.f);
                     }
                  }
                  break;
               case c:
               case d:
                  this.c(this.p);
                  break;
               case g:
                  this.a(bql.b.h);
            }

            this.o();
            if (this.d == bql.b.h || this.d == bql.b.f) {
               this.p();
            }
         }
      }
   }

   public void m() {
      if (!this.f() && !this.q) {
         this.q = true;
         if (this.p != null) {
            this.p.bitrateKbps = 0.0F;
         }
      }
   }

   protected boolean a(IngestServer var1) {
      this.m = true;
      this.g = 0L;
      this.h = RTMPState.Idle;
      this.p = snowman;
      this.y = true;
      this.a(bql.b.c);
      ErrorCode snowman = this.b.start(this.i, this.j, snowman, StartFlags.TTV_Start_BandwidthTest, true);
      if (ErrorCode.failed(snowman)) {
         this.y = false;
         this.m = false;
         this.a(bql.b.e);
         return false;
      } else {
         this.u = this.g;
         snowman.bitrateKbps = 0.0F;
         this.t = 0;
         return true;
      }
   }

   protected void b(IngestServer var1) {
      if (this.y) {
         this.r = true;
      } else if (this.x) {
         this.z = true;
         ErrorCode snowman = this.b.stop(true);
         if (ErrorCode.failed(snowman)) {
            this.A.stopCallback(ErrorCode.TTV_EC_SUCCESS);
            System.out.println("Stop failed: " + snowman.toString());
         }

         this.b.pollStats();
      } else {
         this.A.stopCallback(ErrorCode.TTV_EC_SUCCESS);
      }
   }

   protected long n() {
      return System.currentTimeMillis() - this.k;
   }

   protected void o() {
      float snowman = (float)this.n();
      switch (this.d) {
         case b:
         case c:
         case a:
         case f:
         case h:
         case i:
            this.w = 0.0F;
            break;
         case e:
            this.w = 1.0F;
            break;
         case d:
         case g:
         default:
            this.w = snowman / (float)this.e;
      }

      switch (this.d) {
         case f:
         case h:
         case i:
            this.v = 1.0F;
            break;
         default:
            this.v = (float)this.s / this.c.getServers().length;
            this.v = this.v + this.w / this.c.getServers().length;
      }
   }

   protected boolean c(IngestServer var1) {
      if (this.r || this.q || this.n() >= this.e) {
         this.a(bql.b.e);
         return true;
      } else if (!this.y && !this.z) {
         ErrorCode snowman = this.b.submitVideoFrame(this.l.get(this.t));
         if (ErrorCode.failed(snowman)) {
            this.m = false;
            this.a(bql.b.e);
            return false;
         } else {
            this.t = (this.t + 1) % this.l.size();
            this.b.pollStats();
            if (this.h == RTMPState.SendVideo) {
               this.a(bql.b.d);
               long snowmanx = this.n();
               if (snowmanx > 0L && this.g > this.u) {
                  snowman.bitrateKbps = (float)(this.g * 8L) / (float)this.n();
                  this.u = this.g;
               }
            }

            return true;
         }
      } else {
         return true;
      }
   }

   protected void p() {
      this.p = null;
      if (this.l != null) {
         for (int snowman = 0; snowman < this.l.size(); snowman++) {
            this.l.get(snowman).free();
         }

         this.l = null;
      }

      if (this.b.getStatCallbacks() == this.B) {
         this.b.setStatCallbacks(this.o);
         this.o = null;
      }

      if (this.b.getStreamCallbacks() == this.A) {
         this.b.setStreamCallbacks(this.n);
         this.n = null;
      }
   }

   protected void a(bql.b var1) {
      if (snowman != this.d) {
         this.d = snowman;
         if (this.a != null) {
            this.a.a(this, snowman);
         }
      }
   }

   public interface a {
      void a(bql var1, bql.b var2);
   }

   public static enum b {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i;
   }
}
