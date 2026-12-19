import com.google.common.collect.Lists;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tv.twitch.AuthToken;
import tv.twitch.Core;
import tv.twitch.ErrorCode;
import tv.twitch.StandardCoreAPI;
import tv.twitch.chat.Chat;
import tv.twitch.chat.ChatBadgeData;
import tv.twitch.chat.ChatChannelInfo;
import tv.twitch.chat.ChatEmoticonData;
import tv.twitch.chat.ChatEvent;
import tv.twitch.chat.ChatRawMessage;
import tv.twitch.chat.ChatTokenizationOption;
import tv.twitch.chat.ChatTokenizedMessage;
import tv.twitch.chat.ChatUserInfo;
import tv.twitch.chat.IChatAPIListener;
import tv.twitch.chat.IChatChannelListener;
import tv.twitch.chat.StandardChatAPI;

public class bqk {
   private static final Logger q = LogManager.getLogger();
   protected bqk.e a = null;
   protected String b = "";
   protected String c = "";
   protected String d = "";
   protected Core e = null;
   protected Chat f = null;
   protected bqk.c g = bqk.c.a;
   protected AuthToken h = new AuthToken();
   protected HashMap<String, bqk.b> i = new HashMap<>();
   protected int j = 128;
   protected bqk.d k = bqk.d.a;
   protected bqk.d l = bqk.d.a;
   protected ChatEmoticonData m = null;
   protected int n = 500;
   protected int o = 2000;
   protected IChatAPIListener p = new IChatAPIListener() {
      public void chatInitializationCallback(ErrorCode var1) {
         if (ErrorCode.succeeded(snowman)) {
            bqk.this.f.setMessageFlushInterval(bqk.this.n);
            bqk.this.f.setUserChangeEventInterval(bqk.this.o);
            bqk.this.r();
            bqk.this.a(bqk.c.c);
         } else {
            bqk.this.a(bqk.c.a);
         }

         try {
            if (bqk.this.a != null) {
               bqk.this.a.d(snowman);
            }
         } catch (Exception var3) {
            bqk.this.n(var3.toString());
         }
      }

      public void chatShutdownCallback(ErrorCode var1) {
         if (ErrorCode.succeeded(snowman)) {
            ErrorCode snowman = bqk.this.e.shutdown();
            if (ErrorCode.failed(snowman)) {
               String snowmanx = ErrorCode.getString(snowman);
               bqk.this.n(String.format("Error shutting down the Twitch sdk: %s", snowmanx));
            }

            bqk.this.a(bqk.c.a);
         } else {
            bqk.this.a(bqk.c.c);
            bqk.this.n(String.format("Error shutting down Twith chat: %s", snowman));
         }

         try {
            if (bqk.this.a != null) {
               bqk.this.a.e(snowman);
            }
         } catch (Exception var4) {
            bqk.this.n(var4.toString());
         }
      }

      public void chatEmoticonDataDownloadCallback(ErrorCode var1) {
         if (ErrorCode.succeeded(snowman)) {
            bqk.this.s();
         }
      }
   };

   public void a(bqk.e var1) {
      this.a = snowman;
   }

   public void a(AuthToken var1) {
      this.h = snowman;
   }

   public void a(String var1) {
      this.c = snowman;
   }

   public void c(String var1) {
      this.b = snowman;
   }

   public bqk.c h() {
      return this.g;
   }

   public boolean d(String var1) {
      if (!this.i.containsKey(snowman)) {
         return false;
      } else {
         bqk.b snowman = this.i.get(snowman);
         return snowman.a() == bqk.a.c;
      }
   }

   public bqk.a e(String var1) {
      if (!this.i.containsKey(snowman)) {
         return bqk.a.e;
      } else {
         bqk.b snowman = this.i.get(snowman);
         return snowman.a();
      }
   }

   public bqk() {
      this.e = Core.getInstance();
      if (this.e == null) {
         this.e = new Core(new StandardCoreAPI());
      }

      this.f = new Chat(new StandardChatAPI());
   }

   public boolean n() {
      if (this.g != bqk.c.a) {
         return false;
      } else {
         this.a(bqk.c.b);
         ErrorCode snowman = this.e.initialize(this.c, null);
         if (ErrorCode.failed(snowman)) {
            this.a(bqk.c.a);
            String snowmanx = ErrorCode.getString(snowman);
            this.n(String.format("Error initializing Twitch sdk: %s", snowmanx));
            return false;
         } else {
            this.l = this.k;
            HashSet<ChatTokenizationOption> snowmanx = new HashSet<>();
            switch (this.k) {
               case a:
                  snowmanx.add(ChatTokenizationOption.TTV_CHAT_TOKENIZATION_OPTION_NONE);
                  break;
               case b:
                  snowmanx.add(ChatTokenizationOption.TTV_CHAT_TOKENIZATION_OPTION_EMOTICON_URLS);
                  break;
               case c:
                  snowmanx.add(ChatTokenizationOption.TTV_CHAT_TOKENIZATION_OPTION_EMOTICON_TEXTURES);
            }

            snowman = this.f.initialize(snowmanx, this.p);
            if (ErrorCode.failed(snowman)) {
               this.e.shutdown();
               this.a(bqk.c.a);
               String snowmanx = ErrorCode.getString(snowman);
               this.n(String.format("Error initializing Twitch chat: %s", snowmanx));
               return false;
            } else {
               this.a(bqk.c.c);
               return true;
            }
         }
      }
   }

   public boolean j(String var1) {
      return this.a(snowman, false);
   }

   protected boolean a(String var1, boolean var2) {
      if (this.g != bqk.c.c) {
         return false;
      } else if (this.i.containsKey(snowman)) {
         this.n("Already in channel: " + snowman);
         return false;
      } else if (snowman != null && !snowman.equals("")) {
         bqk.b snowman = new bqk.b(snowman);
         this.i.put(snowman, snowman);
         boolean snowmanx = snowman.a(snowman);
         if (!snowmanx) {
            this.i.remove(snowman);
         }

         return snowmanx;
      } else {
         return false;
      }
   }

   public boolean l(String var1) {
      if (this.g != bqk.c.c) {
         return false;
      } else if (!this.i.containsKey(snowman)) {
         this.n("Not in channel: " + snowman);
         return false;
      } else {
         bqk.b snowman = this.i.get(snowman);
         return snowman.g();
      }
   }

   public boolean o() {
      if (this.g != bqk.c.c) {
         return false;
      } else {
         ErrorCode snowman = this.f.shutdown();
         if (ErrorCode.failed(snowman)) {
            String snowmanx = ErrorCode.getString(snowman);
            this.n(String.format("Error shutting down chat: %s", snowmanx));
            return false;
         } else {
            this.t();
            this.a(bqk.c.d);
            return true;
         }
      }
   }

   public void p() {
      if (this.h() != bqk.c.a) {
         this.o();
         if (this.h() == bqk.c.d) {
            while (this.h() != bqk.c.a) {
               try {
                  Thread.sleep(200L);
                  this.q();
               } catch (InterruptedException var2) {
               }
            }
         }
      }
   }

   public void q() {
      if (this.g != bqk.c.a) {
         ErrorCode snowman = this.f.flushEvents();
         if (ErrorCode.failed(snowman)) {
            String snowmanx = ErrorCode.getString(snowman);
            this.n(String.format("Error flushing chat events: %s", snowmanx));
         }
      }
   }

   public boolean a(String var1, String var2) {
      if (this.g != bqk.c.c) {
         return false;
      } else if (!this.i.containsKey(snowman)) {
         this.n("Not in channel: " + snowman);
         return false;
      } else {
         bqk.b snowman = this.i.get(snowman);
         return snowman.b(snowman);
      }
   }

   protected void a(bqk.c var1) {
      if (snowman != this.g) {
         this.g = snowman;

         try {
            if (this.a != null) {
               this.a.a(snowman);
            }
         } catch (Exception var3) {
            this.n(var3.toString());
         }
      }
   }

   protected void r() {
      if (this.l != bqk.d.a) {
         if (this.m == null) {
            ErrorCode snowman = this.f.downloadEmoticonData();
            if (ErrorCode.failed(snowman)) {
               String snowmanx = ErrorCode.getString(snowman);
               this.n(String.format("Error trying to download emoticon data: %s", snowmanx));
            }
         }
      }
   }

   protected void s() {
      if (this.m == null) {
         this.m = new ChatEmoticonData();
         ErrorCode snowman = this.f.getEmoticonData(this.m);
         if (ErrorCode.succeeded(snowman)) {
            try {
               if (this.a != null) {
                  this.a.d();
               }
            } catch (Exception var3) {
               this.n(var3.toString());
            }
         } else {
            this.n("Error preparing emoticon data: " + ErrorCode.getString(snowman));
         }
      }
   }

   protected void t() {
      if (this.m != null) {
         ErrorCode snowman = this.f.clearEmoticonData();
         if (ErrorCode.succeeded(snowman)) {
            this.m = null;

            try {
               if (this.a != null) {
                  this.a.e();
               }
            } catch (Exception var3) {
               this.n(var3.toString());
            }
         } else {
            this.n("Error clearing emoticon data: " + ErrorCode.getString(snowman));
         }
      }
   }

   protected void n(String var1) {
      q.error(bqn.a, "[Chat controller] {}", new Object[]{snowman});
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e;
   }

   public class b implements IChatChannelListener {
      protected String a = null;
      protected boolean b = false;
      protected bqk.a c = bqk.a.a;
      protected List<ChatUserInfo> d = Lists.newArrayList();
      protected LinkedList<ChatRawMessage> e = new LinkedList<>();
      protected LinkedList<ChatTokenizedMessage> f = new LinkedList<>();
      protected ChatBadgeData g = null;

      public b(String var2) {
         this.a = snowman;
      }

      public bqk.a a() {
         return this.c;
      }

      public boolean a(boolean var1) {
         this.b = snowman;
         ErrorCode snowman = ErrorCode.TTV_EC_SUCCESS;
         if (snowman) {
            snowman = bqk.this.f.connectAnonymous(this.a, this);
         } else {
            snowman = bqk.this.f.connect(this.a, bqk.this.b, bqk.this.h.data, this);
         }

         if (ErrorCode.failed(snowman)) {
            String snowmanx = ErrorCode.getString(snowman);
            bqk.this.n(String.format("Error connecting: %s", snowmanx));
            this.d(this.a);
            return false;
         } else {
            this.a(bqk.a.b);
            this.h();
            return true;
         }
      }

      public boolean g() {
         switch (this.c) {
            case c:
            case b:
               ErrorCode snowman = bqk.this.f.disconnect(this.a);
               if (ErrorCode.failed(snowman)) {
                  String snowmanx = ErrorCode.getString(snowman);
                  bqk.this.n(String.format("Error disconnecting: %s", snowmanx));
                  return false;
               }

               this.a(bqk.a.d);
               return true;
            case a:
            case e:
            case d:
            default:
               return false;
         }
      }

      protected void a(bqk.a var1) {
         if (snowman != this.c) {
            this.c = snowman;
         }
      }

      public void a(String var1) {
         if (bqk.this.l == bqk.d.a) {
            this.e.clear();
            this.f.clear();
         } else {
            if (this.e.size() > 0) {
               ListIterator<ChatRawMessage> snowman = this.e.listIterator();

               while (snowman.hasNext()) {
                  ChatRawMessage snowmanx = snowman.next();
                  if (snowmanx.userName.equals(snowman)) {
                     snowman.remove();
                  }
               }
            }

            if (this.f.size() > 0) {
               ListIterator<ChatTokenizedMessage> snowman = this.f.listIterator();

               while (snowman.hasNext()) {
                  ChatTokenizedMessage snowmanx = snowman.next();
                  if (snowmanx.displayName.equals(snowman)) {
                     snowman.remove();
                  }
               }
            }
         }

         try {
            if (bqk.this.a != null) {
               bqk.this.a.a(this.a, snowman);
            }
         } catch (Exception var4) {
            bqk.this.n(var4.toString());
         }
      }

      public boolean b(String var1) {
         if (this.c != bqk.a.c) {
            return false;
         } else {
            ErrorCode snowman = bqk.this.f.sendMessage(this.a, snowman);
            if (ErrorCode.failed(snowman)) {
               String snowmanx = ErrorCode.getString(snowman);
               bqk.this.n(String.format("Error sending chat message: %s", snowmanx));
               return false;
            } else {
               return true;
            }
         }
      }

      protected void h() {
         if (bqk.this.l != bqk.d.a) {
            if (this.g == null) {
               ErrorCode snowman = bqk.this.f.downloadBadgeData(this.a);
               if (ErrorCode.failed(snowman)) {
                  String snowmanx = ErrorCode.getString(snowman);
                  bqk.this.n(String.format("Error trying to download badge data: %s", snowmanx));
               }
            }
         }
      }

      protected void i() {
         if (this.g == null) {
            this.g = new ChatBadgeData();
            ErrorCode snowman = bqk.this.f.getBadgeData(this.a, this.g);
            if (ErrorCode.succeeded(snowman)) {
               try {
                  if (bqk.this.a != null) {
                     bqk.this.a.c(this.a);
                  }
               } catch (Exception var3) {
                  bqk.this.n(var3.toString());
               }
            } else {
               bqk.this.n("Error preparing badge data: " + ErrorCode.getString(snowman));
            }
         }
      }

      protected void j() {
         if (this.g != null) {
            ErrorCode snowman = bqk.this.f.clearBadgeData(this.a);
            if (ErrorCode.succeeded(snowman)) {
               this.g = null;

               try {
                  if (bqk.this.a != null) {
                     bqk.this.a.d(this.a);
                  }
               } catch (Exception var3) {
                  bqk.this.n(var3.toString());
               }
            } else {
               bqk.this.n("Error releasing badge data: " + ErrorCode.getString(snowman));
            }
         }
      }

      protected void c(String var1) {
         try {
            if (bqk.this.a != null) {
               bqk.this.a.a(snowman);
            }
         } catch (Exception var3) {
            bqk.this.n(var3.toString());
         }
      }

      protected void d(String var1) {
         try {
            if (bqk.this.a != null) {
               bqk.this.a.b(snowman);
            }
         } catch (Exception var3) {
            bqk.this.n(var3.toString());
         }
      }

      private void k() {
         if (this.c != bqk.a.e) {
            this.a(bqk.a.e);
            this.d(this.a);
            this.j();
         }
      }

      public void chatStatusCallback(String var1, ErrorCode var2) {
         if (!ErrorCode.succeeded(snowman)) {
            bqk.this.i.remove(snowman);
            this.k();
         }
      }

      public void chatChannelMembershipCallback(String var1, ChatEvent var2, ChatChannelInfo var3) {
         switch (snowman) {
            case TTV_CHAT_JOINED_CHANNEL:
               this.a(bqk.a.c);
               this.c(snowman);
               break;
            case TTV_CHAT_LEFT_CHANNEL:
               this.k();
         }
      }

      public void chatChannelUserChangeCallback(String var1, ChatUserInfo[] var2, ChatUserInfo[] var3, ChatUserInfo[] var4) {
         for (int snowman = 0; snowman < snowman.length; snowman++) {
            int snowmanx = this.d.indexOf(snowman[snowman]);
            if (snowmanx >= 0) {
               this.d.remove(snowmanx);
            }
         }

         for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
            int snowmanxx = this.d.indexOf(snowman[snowmanx]);
            if (snowmanxx >= 0) {
               this.d.remove(snowmanxx);
            }

            this.d.add(snowman[snowmanx]);
         }

         for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
            this.d.add(snowman[snowmanx]);
         }

         try {
            if (bqk.this.a != null) {
               bqk.this.a.a(this.a, snowman, snowman, snowman);
            }
         } catch (Exception var7) {
            bqk.this.n(var7.toString());
         }
      }

      public void chatChannelRawMessageCallback(String var1, ChatRawMessage[] var2) {
         for (int snowman = 0; snowman < snowman.length; snowman++) {
            this.e.addLast(snowman[snowman]);
         }

         try {
            if (bqk.this.a != null) {
               bqk.this.a.a(this.a, snowman);
            }
         } catch (Exception var4) {
            bqk.this.n(var4.toString());
         }

         while (this.e.size() > bqk.this.j) {
            this.e.removeFirst();
         }
      }

      public void chatChannelTokenizedMessageCallback(String var1, ChatTokenizedMessage[] var2) {
         for (int snowman = 0; snowman < snowman.length; snowman++) {
            this.f.addLast(snowman[snowman]);
         }

         try {
            if (bqk.this.a != null) {
               bqk.this.a.a(this.a, snowman);
            }
         } catch (Exception var4) {
            bqk.this.n(var4.toString());
         }

         while (this.f.size() > bqk.this.j) {
            this.f.removeFirst();
         }
      }

      public void chatClearCallback(String var1, String var2) {
         this.a(snowman);
      }

      public void chatBadgeDataDownloadCallback(String var1, ErrorCode var2) {
         if (ErrorCode.succeeded(snowman)) {
            this.i();
         }
      }
   }

   public static enum c {
      a,
      b,
      c,
      d;
   }

   public static enum d {
      a,
      b,
      c;
   }

   public interface e {
      void d(ErrorCode var1);

      void e(ErrorCode var1);

      void d();

      void e();

      void a(bqk.c var1);

      void a(String var1, ChatTokenizedMessage[] var2);

      void a(String var1, ChatRawMessage[] var2);

      void a(String var1, ChatUserInfo[] var2, ChatUserInfo[] var3, ChatUserInfo[] var4);

      void a(String var1);

      void b(String var1);

      void a(String var1, String var2);

      void c(String var1);

      void d(String var1);
   }
}
