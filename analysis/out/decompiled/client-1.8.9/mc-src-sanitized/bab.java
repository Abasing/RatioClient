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
      this.s = snowman;
      this.h = snowman;
      this.i = new fa(snowman.displayName);
      this.r.addAll(a(snowman.modes, snowman.subscriptions, snowman));
   }

   public static List<eu> a(Set<ChatUserMode> var0, Set<ChatUserSubscription> var1, bqm var2) {
      String snowman = snowman == null ? null : snowman.z();
      boolean snowmanx = snowman != null && snowman.y();
      List<eu> snowmanxx = Lists.newArrayList();

      for (ChatUserMode snowmanxxx : snowman) {
         eu snowmanxxxx = a(snowmanxxx, snowman, snowmanx);
         if (snowmanxxxx != null) {
            eu snowmanxxxxx = new fa("- ");
            snowmanxxxxx.a(snowmanxxxx);
            snowmanxx.add(snowmanxxxxx);
         }
      }

      for (ChatUserSubscription snowmanxxxx : snowman) {
         eu snowmanxxxxx = a(snowmanxxxx, snowman, snowmanx);
         if (snowmanxxxxx != null) {
            eu snowmanxxxxxx = new fa("- ");
            snowmanxxxxxx.a(snowmanxxxxx);
            snowmanxx.add(snowmanxxxxxx);
         }
      }

      return snowmanxx;
   }

   public static eu a(ChatUserSubscription var0, String var1, boolean var2) {
      eu snowman = null;
      if (snowman == ChatUserSubscription.TTV_CHAT_USERSUB_SUBSCRIBER) {
         if (snowman == null) {
            snowman = new fb("stream.user.subscription.subscriber");
         } else if (snowman) {
            snowman = new fb("stream.user.subscription.subscriber.self");
         } else {
            snowman = new fb("stream.user.subscription.subscriber.other", snowman);
         }

         snowman.b().a(a);
      } else if (snowman == ChatUserSubscription.TTV_CHAT_USERSUB_TURBO) {
         snowman = new fb("stream.user.subscription.turbo");
         snowman.b().a(g);
      }

      return snowman;
   }

   public static eu a(ChatUserMode var0, String var1, boolean var2) {
      eu snowman = null;
      if (snowman == ChatUserMode.TTV_CHAT_USERMODE_ADMINSTRATOR) {
         snowman = new fb("stream.user.mode.administrator");
         snowman.b().a(g);
      } else if (snowman == ChatUserMode.TTV_CHAT_USERMODE_BANNED) {
         if (snowman == null) {
            snowman = new fb("stream.user.mode.banned");
         } else if (snowman) {
            snowman = new fb("stream.user.mode.banned.self");
         } else {
            snowman = new fb("stream.user.mode.banned.other", snowman);
         }

         snowman.b().a(f);
      } else if (snowman == ChatUserMode.TTV_CHAT_USERMODE_BROADCASTER) {
         if (snowman == null) {
            snowman = new fb("stream.user.mode.broadcaster");
         } else if (snowman) {
            snowman = new fb("stream.user.mode.broadcaster.self");
         } else {
            snowman = new fb("stream.user.mode.broadcaster.other");
         }

         snowman.b().a(a);
      } else if (snowman == ChatUserMode.TTV_CHAT_USERMODE_MODERATOR) {
         if (snowman == null) {
            snowman = new fb("stream.user.mode.moderator");
         } else if (snowman) {
            snowman = new fb("stream.user.mode.moderator.self");
         } else {
            snowman = new fb("stream.user.mode.moderator.other", snowman);
         }

         snowman.b().a(a);
      } else if (snowman == ChatUserMode.TTV_CHAT_USERMODE_STAFF) {
         snowman = new fb("stream.user.mode.staff");
         snowman.b().a(g);
      }

      return snowman;
   }

   @Override
   public void b() {
      int snowman = this.l / 3;
      int snowmanx = snowman - 130;
      this.n.add(new avs(1, snowman * 0 + snowmanx / 2, this.m - 70, 130, 20, bnq.a("stream.userinfo.timeout")));
      this.n.add(new avs(0, snowman * 1 + snowmanx / 2, this.m - 70, 130, 20, bnq.a("stream.userinfo.ban")));
      this.n.add(new avs(2, snowman * 2 + snowmanx / 2, this.m - 70, 130, 20, bnq.a("stream.userinfo.mod")));
      this.n.add(new avs(5, snowman * 0 + snowmanx / 2, this.m - 45, 130, 20, bnq.a("gui.cancel")));
      this.n.add(new avs(3, snowman * 1 + snowmanx / 2, this.m - 45, 130, 20, bnq.a("stream.userinfo.unban")));
      this.n.add(new avs(4, snowman * 2 + snowmanx / 2, this.m - 45, 130, 20, bnq.a("stream.userinfo.unmod")));
      int snowmanxx = 0;

      for (eu snowmanxxx : this.r) {
         snowmanxx = Math.max(snowmanxx, this.q.a(snowmanxxx.d()));
      }

      this.t = this.l / 2 - snowmanxx / 2;
   }

   @Override
   protected void a(avs var1) {
      if (snowman.l) {
         if (snowman.k == 0) {
            this.s.f("/ban " + this.h.displayName);
         } else if (snowman.k == 3) {
            this.s.f("/unban " + this.h.displayName);
         } else if (snowman.k == 2) {
            this.s.f("/mod " + this.h.displayName);
         } else if (snowman.k == 4) {
            this.s.f("/unmod " + this.h.displayName);
         } else if (snowman.k == 1) {
            this.s.f("/timeout " + this.h.displayName);
         }

         this.j.a(null);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.i.c(), this.l / 2, 70, 16777215);
      int snowman = 80;

      for (eu snowmanx : this.r) {
         this.c(this.q, snowmanx.d(), this.t, snowman, 16777215);
         snowman += this.q.a;
      }

      super.a(snowman, snowman, snowman);
   }
}
