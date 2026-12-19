package mc;
import net.badlion.a.C;
import net.badlion.a.Jc;
import net.badlion.a.Jd;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.db;
import net.badlion.a.hL;
import net.badlion.clientcommon.hooks.h;
import net.badlion.clientcommon.util.bf;
import org.lwjgl.input.Keyboard;

public class axp extends axu {
   private boolean confirmDisconnect;
   private int a;
   private int f;
   private avs pauseReplayButton = null;
   private bf searchContainer = null;

   @Override
   public void b() {
      this.a = 0;
      this.n.clear();
      byte var1 = -16;
      boolean var2 = true;
      this.n.add(new avs(4, this.l / 2 - 100, this.m / 4 + 24 + var1, bnq.a("menu.returnToGame", new Object[0])));
      this.n.add(new avs(5, this.l / 2 - 100, this.m / 4 + 48 + var1, 98, 20, LC.b("Emotes")));
      this.n
         .add(new C("MC_cosmeticEscBtn", db.getInstance().eY().bsP() ? new Jc() : null, 6, this.l / 2 + 2, this.m / 4 + 48 + var1, 98, 20, LC.b("Cosmetics")));
      this.n.add(new avs(8, this.l / 2 - 100, this.m / 4 + 72 + var1, LC.b("Mods")));
      this.n.add(new avs(9, this.l / 2 - 100, this.m / 4 + 96 + var1, 98, 20, LC.b("Server List")));
      this.n.add(new C("MC_premiumEscMenuBtn", new Jc().a(Jd.NEW_USER), 10, this.l / 2 + 2, this.m / 4 + 96 + var1, 98, 20, LC.b("Premium")));
      this.n.add(new avs(0, this.l / 2 - 100, this.m / 4 + 120 + var1, 98, 20, LC.b("MC Options")));
      this.n.add(new avs(7, this.l / 2 + 2, this.m / 4 + 120 + var1, 98, 20, LC.b("BLC Options")));
      this.pauseReplayButton = new avs(
         15,
         this.l / 2 - 100,
         this.m / 4 + 144 + var1,
         98,
         20,
         db.getInstance().getActiveModProfile().getReplay().isPaused() ? LC.b("Resume Recording") : LC.b("Pause Recording")
      );
      if (db.getInstance().getActiveModProfile() != null && db.getInstance().getActiveModProfile().getReplay().isEnabled()) {
         if (!db.getInstance().fC().isRecording() && !db.getInstance().getActiveModProfile().getReplay().isPaused()) {
            this.n.add(new avs(14, this.l / 2 - 100, this.m / 4 + 144 + var1, LC.b("Start Recording")));
         } else {
            this.n.add(new avs(14, this.l / 2 + 2, this.m / 4 + 144 + var1, 98, 20, LC.b("Stop Recording")));
            this.n.add(this.pauseReplayButton);
         }

         var1 = (byte)(var1 + 24);
      }

      avs var3 = new avs(1, this.l / 2 - 100, this.m / 4 + 144 + var1, bnq.a("menu.returnToMenu", new Object[0]));
      this.n.add(var3);
      if (!this.j.E()) {
         var3.j = bnq.a("menu.disconnect", new Object[0]);
      }

      this.n.add(new avs(11, 5, this.m - 25, 98, 20, LC.b("Reload Resources")));
      this.searchContainer = new bf(this.l - 98 - 5, this.m - 25, 98, 20);
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      if (!bf.hP || !this.searchContainer.ar(var1, var2, var3)) {
         super.a(var1, var2, var3);
      }
   }

   @Override
   protected void a(char var1, int var2) {
      Keyboard.enableRepeatEvents(true);
      if (bf.hP && this.searchContainer.isFocused()) {
         this.searchContainer.f(var1, var2);
      } else {
         super.a(var1, var2);
      }
   }

   @Override
   public void b(ave var1, int var2, int var3) {
      super.b(var1, var2, var3);
      db.getInstance().fI().m(hL.class);
   }

   @Override
   protected void a(avs var1) {
      switch (var1.k) {
         case 0:
            db.jg.cQ();
            break;
         case 1:
            if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSmartDisconnect().booleanValue() && !this.confirmDisconnect) {
               var1.j = LC.b(WY.RED + "Confirm Disconnect");
               this.confirmDisconnect = true;
            } else {
               db.jg.cS();
            }
         case 2:
         case 3:
         default:
            break;
         case 4:
            this.j.a((axu)null);
            this.j.n();
            break;
         case 5:
            db.jg.abv();
            break;
         case 6:
            db.jg.aby();
            break;
         case 7:
            db.jg.abx();
            break;
         case 8:
            db.jg.abA();
            break;
         case 9:
            db.jg.abw();
            break;
         case 10:
            db.jg.abz();
            break;
         case 11:
            db.jg.cT();
            break;
         case 12:
            db.jg.cO();
            break;
         case 13:
            db.jg.cN();
            break;
         case 14:
            if (!db.getInstance().fC().isRecording() && !db.getInstance().getActiveModProfile().getReplay().isPaused()) {
               db.getInstance().fC().startRecording();
               var1.j = LC.b("Stop Recording");
               var1.f = 98;
               var1.h = this.l / 2 + 2;
               this.n.add(this.pauseReplayButton);
               this.pauseReplayButton.j = db.getInstance().getActiveModProfile().getReplay().isPaused() ? LC.b("Resume Recording") : LC.b("Pause Recording");
            } else {
               if (db.getInstance().getActiveModProfile().getReplay().isPaused()) {
                  db.getInstance().getActiveModProfile().getReplay().azY();
               }

               db.getInstance().fC().stopRecording();
               var1.j = LC.b("Start Recording");
               var1.f = 200;
               var1.h = this.l / 2 - 100;
               this.n.remove(this.pauseReplayButton);
            }
            break;
         case 15:
            db.getInstance().getActiveModProfile().getReplay().azY();
            if (db.getInstance().getActiveModProfile().getReplay().isPaused()) {
               var1.j = LC.b("Resume Recording");
            } else {
               var1.j = LC.b("Pause Recording");
            }
      }
   }

   @Override
   public void e() {
      super.e();
      this.f++;
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (!net.badlion.clientcommon.hooks.h.KT()) {
         this.c();
      }

      super.a(var1, var2, var3);
      if (bf.hP) {
         this.searchContainer.render(var1, var2);
      }
   }
}
