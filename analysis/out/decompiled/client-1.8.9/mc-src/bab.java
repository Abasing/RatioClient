import com.google.common.collect.Lists;
import java.util.List;
import java.util.Set;
import tv.twitch.chat.ChatUserInfo;
import tv.twitch.chat.ChatUserMode;
import tv.twitch.chat.ChatUserSubscription;

public class bab extends axu {
   private static final a a = a.c;
   private static final a f = a.m;
   private static final a g = a.f;
   private final ChatUserInfo h;
   private final eu i;
   private final List<eu> r = Lists.newArrayList();
   private final bqm s;
   private int t;

   public bab(bqm var1, ChatUserInfo var2) {
      this.s = ☃;
      this.h = ☃;
      this.i = new fa(☃.displayName);
      this.r.addAll(a(☃.modes, ☃.subscriptions, ☃));
   }

   public static List<eu> a(Set<ChatUserMode> var0, Set<ChatUserSubscription> var1, bqm var2) {
      String ☃ = ☃ == null ? null : ☃.z();
      boolean ☃x = ☃ != null && ☃.y();
      List<eu> ☃xx = Lists.newArrayList();

      for (ChatUserMode ☃xxx : ☃) {
         eu ☃xxxx = a(☃xxx, ☃, ☃x);
         if (☃xxxx != null) {
            eu ☃xxxxx = new fa("- ");
            ☃xxxxx.a(☃xxxx);
            ☃xx.add(☃xxxxx);
         }
      }

      for (ChatUserSubscription ☃xxxx : ☃) {
         eu ☃xxxxx = a(☃xxxx, ☃, ☃x);
         if (☃xxxxx != null) {
            eu ☃xxxxxx = new fa("- ");
            ☃xxxxxx.a(☃xxxxx);
            ☃xx.add(☃xxxxxx);
         }
      }

      return ☃xx;
   }

   public static eu a(ChatUserSubscription var0, String var1, boolean var2) {
      eu ☃ = null;
      if (☃ == ChatUserSubscription.TTV_CHAT_USERSUB_SUBSCRIBER) {
         if (☃ == null) {
            ☃ = new fb("stream.user.subscription.subscriber");
         } else if (☃) {
            ☃ = new fb("stream.user.subscription.subscriber.self");
         } else {
            ☃ = new fb("stream.user.subscription.subscriber.other", ☃);
         }

         ☃.b().a(a);
      } else if (☃ == ChatUserSubscription.TTV_CHAT_USERSUB_TURBO) {
         ☃ = new fb("stream.user.subscription.turbo");
         ☃.b().a(g);
      }

      return ☃;
   }

   public static eu a(ChatUserMode var0, String var1, boolean var2) {
      eu ☃ = null;
      if (☃ == ChatUserMode.TTV_CHAT_USERMODE_ADMINSTRATOR) {
         ☃ = new fb("stream.user.mode.administrator");
         ☃.b().a(g);
      } else if (☃ == ChatUserMode.TTV_CHAT_USERMODE_BANNED) {
         if (☃ == null) {
            ☃ = new fb("stream.user.mode.banned");
         } else if (☃) {
            ☃ = new fb("stream.user.mode.banned.self");
         } else {
            ☃ = new fb("stream.user.mode.banned.other", ☃);
         }

         ☃.b().a(f);
      } else if (☃ == ChatUserMode.TTV_CHAT_USERMODE_BROADCASTER) {
         if (☃ == null) {
            ☃ = new fb("stream.user.mode.broadcaster");
         } else if (☃) {
            ☃ = new fb("stream.user.mode.broadcaster.self");
         } else {
            ☃ = new fb("stream.user.mode.broadcaster.other");
         }

         ☃.b().a(a);
      } else if (☃ == ChatUserMode.TTV_CHAT_USERMODE_MODERATOR) {
         if (☃ == null) {
            ☃ = new fb("stream.user.mode.moderator");
         } else if (☃) {
            ☃ = new fb("stream.user.mode.moderator.self");
         } else {
            ☃ = new fb("stream.user.mode.moderator.other", ☃);
         }

         ☃.b().a(a);
      } else if (☃ == ChatUserMode.TTV_CHAT_USERMODE_STAFF) {
         ☃ = new fb("stream.user.mode.staff");
         ☃.b().a(g);
      }

      return ☃;
   }

   @Override
   public void b() {
      int ☃ = this.l / 3;
      int ☃x = ☃ - 130;
      this.n.add(new avs(1, ☃ * 0 + ☃x / 2, this.m - 70, 130, 20, bnq.a("stream.userinfo.timeout")));
      this.n.add(new avs(0, ☃ * 1 + ☃x / 2, this.m - 70, 130, 20, bnq.a("stream.userinfo.ban")));
      this.n.add(new avs(2, ☃ * 2 + ☃x / 2, this.m - 70, 130, 20, bnq.a("stream.userinfo.mod")));
      this.n.add(new avs(5, ☃ * 0 + ☃x / 2, this.m - 45, 130, 20, bnq.a("gui.cancel")));
      this.n.add(new avs(3, ☃ * 1 + ☃x / 2, this.m - 45, 130, 20, bnq.a("stream.userinfo.unban")));
      this.n.add(new avs(4, ☃ * 2 + ☃x / 2, this.m - 45, 130, 20, bnq.a("stream.userinfo.unmod")));
      int ☃xx = 0;

      for (eu ☃xxx : this.r) {
         ☃xx = Math.max(☃xx, this.q.a(☃xxx.d()));
      }

      this.t = this.l / 2 - ☃xx / 2;
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         if (☃.k == 0) {
            this.s.f("/ban " + this.h.displayName);
         } else if (☃.k == 3) {
            this.s.f("/unban " + this.h.displayName);
         } else if (☃.k == 2) {
            this.s.f("/mod " + this.h.displayName);
         } else if (☃.k == 4) {
            this.s.f("/unmod " + this.h.displayName);
         } else if (☃.k == 1) {
            this.s.f("/timeout " + this.h.displayName);
         }

         this.j.a(null);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.i.c(), this.l / 2, 70, 16777215);
      int ☃ = 80;

      for (eu ☃x : this.r) {
         this.c(this.q, ☃x.d(), this.t, ☃, 16777215);
         ☃ += this.q.a;
      }

      super.a(☃, ☃, ☃);
   }
}
