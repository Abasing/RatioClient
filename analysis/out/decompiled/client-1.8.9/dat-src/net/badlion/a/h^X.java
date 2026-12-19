package net.badlion.a;

import java.util.ArrayList;
import java.util.List;

public class hX extends yM {
   private static final String Aw = db.jl.a("welcome-fps", "blc/textures/gui/firsttime/fps_boost.png", true, true, true);
   private static final String uG = db.jl.a("welcome-cosmetics", "blc/textures/gui/firsttime/cosmetics.png", true, true, true);
   private static final String Ax = db.jl.a("welcome-more-features", "blc/textures/gui/firsttime/more_features.png", true, true, true);
   public static final String Ay = db.jl.a("welcome-transparent-theme", "blc/textures/gui/firsttime/transparent_themee.png", true, true, true);
   public static final String Az = db.jl.a("welcome-transparent-dark-theme", "blc/textures/gui/firsttime/transparent_dark_themee.png", true, true, true);
   private static final String AA = db.jl.a("welcome-sidebar-square-dark", "blc/textures/gui/firsttime/tr_dark_square.png", true, true, true);
   private static final String AB = db.jl.a("welcome-sidebar-dark", "blc/textures/gui/firsttime/tr_dark_list.png", true, true, true);
   private static final String AC = db.jl.a("welcome-center-dark", "blc/textures/gui/firsttime/tr_dark_center.png", true, true, true);
   private static final String AD = db.jl.a("welcome-sidebar-square-transparent", "blc/textures/gui/firsttime/tr_square.png", true, true, true);
   private static final String AE = db.jl.a("welcome-sidebar-transparent", "blc/textures/gui/firsttime/tr_list.png", true, true, true);
   private static final String AF = db.jl.a("welcome-center-transparent", "blc/textures/gui/firsttime/tr_center.png", true, true, true);
   private final zu<?> AG;
   private IR AH = db.getInstance().fI().zX().HX();
   private nd AI = db.getInstance().fu().hl();
   private YB AJ = null;
   private hX.a AK;

   public hX() {
      this(hX.a.WELCOME);
   }

   public hX(hX.a var1) {
      this.aI(false);
      this.g(yQ.Aj());
      this.AK = var1;
      this.TW = db.getInstance().fI().zX().cD("Dark");
      this.aN(true);
      this.aM(true);
      zu var2 = new zt()
         .bT("tutorial-menu-main-anchor")
         .d(
            new zu[]{
               new Ac().BV(),
               new zt().bT("tutorial-menu-content-wrapper").y(this.AG = ((Ab)new Ab().bT("tutorial-menu-content-container")).l(this.getContent()))
            }
         );
      this.c(new zu[]{var2});
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private List<zu<?>> getContent() {
      ArrayList var1 = new ArrayList();
      switch (this.AK) {
         case WELCOME:
            var1.add(this.pe());
            break;
         case THEME:
            var1.add(this.pf());
            break;
         case LAYOUT:
            var1.add(this.pg());
            break;
         case PROFILES:
            var1.add(this.ph());
            break;
         case FINISH:
            var1.add(this.pi());
      }

      var1.add(this.pc());
      if (this.AK != hX.a.FINISH) {
         var1.add(this.pd());
      }

      if (this.AK == hX.a.FINISH) {
         zf var2 = db.getInstance().fI().Af();
         var2.al(3.0F);
         var2.c(400, 30.0F);
      }

      return var1;
   }

   private zu<?> pc() {
      String var1 = LC.b("Next");
      if (this.AK == hX.a.WELCOME || this.AK == hX.a.FINISH) {
         var1 = LC.b("Get Started!");
      }

      return ((AO)new AO(var1).f(new hY(this))).bT("tutorial-menu-button");
   }

   private zu<?> pd() {
      String var1 = LC.b("Skip this step");
      if (this.AK == hX.a.WELCOME) {
         var1 = LC.b("Skip Tutorial");
      }

      return ((AO)new AO(var1).f(new net.badlion.a.ie(this))).bT("tutorial-menu-button-small");
   }

   private zu<?> pe() {
      return new zt()
         .bT("tutorial-menu-step-container")
         .d(
            new zu[]{
               new Ah(LC.b("Welcome to Badlion Client {0}", "4.4")).bT("tutorial-menu-step-text"),
               new zt()
                  .bT("tutorial-menu-step-content-container")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("tutorial-menu-step-content-column-container")
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("tutorial-menu-step-image-text-container"))
                                    .y(new Ah(LC.b("Over 70 Built In Mods")).bT("tutorial-menu-step-image-text")),
                                 new Ae(Ay).bT("tutorial-menu-step-1-image")
                              }
                           ),
                        new zt()
                           .bT("tutorial-menu-step-content-column-container")
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("tutorial-menu-step-image-text-container")).y(new Ah(LC.b("Cosmetics")).bT("tutorial-menu-step-image-text")),
                                 new Ae(uG).bT("tutorial-menu-step-1-image")
                              }
                           ),
                        new zt()
                           .bT("tutorial-menu-step-content-column-container")
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("tutorial-menu-step-image-text-container"))
                                    .y(new Ah(LC.b("FPS Improvements")).bT("tutorial-menu-step-image-text")),
                                 new Ae(Aw).bT("tutorial-menu-step-1-image")
                              }
                           ),
                        new zt()
                           .bT("tutorial-menu-step-content-column-container")
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("tutorial-menu-step-image-text-container")).y(new Ah(LC.b("And More")).bT("tutorial-menu-step-image-text")),
                                 new Ae(Ax).bT("tutorial-menu-step-1-image")
                              }
                           )
                     }
                  )
            }
         );
   }

   private zu<?> pf() {
      return new zt()
         .bT("tutorial-menu-step-container")
         .d(
            new zu[]{
               new Ah(LC.b("Menu Style")).bT("tutorial-menu-step-text"),
               new Ah(LC.b("Choose your theme!")).bT("tutorial-menu-step-description-text"),
               new zt()
                  .bT("tutorial-menu-step-content-container")
                  .d(
                     new zu[]{
                        new DO(new aCN(-855051), LC.b("Transparent Theme"), Ay).f(new ig(this)).j(new if(this)),
                        new DO(new aCN(-14737633), LC.b("Dark Theme"), Az).f(new ii(this)).j(new ih(this))
                     }
                  )
            }
         );
   }

   private zu<?> pg() {
      String var1 = AA;
      String var2 = AB;
      String var3 = AC;
      if (db.getInstance().fI().zX().HX() instanceof JB) {
         var1 = AD;
         var2 = AE;
         var3 = AF;
      }

      return new zt()
         .bT("tutorial-menu-step-container")
         .d(
            new zu[]{
               new Ah(LC.b("Mod Layouts")).bT("tutorial-menu-step-text"),
               new Ah(LC.b("Choose your menu style!")).bT("tutorial-menu-step-description-text"),
               new zt()
                  .bT("tutorial-menu-step-content-container")
                  .d(
                     new zu[]{
                        new DL<DL<DL<zu>>>(LC.b("Sidebar Square Menu"), var1).j(new ik(this)).f(new ij(this)),
                        new DL<DL<DL<zu>>>(LC.b("Sidebar List Menu"), var2).j(new hZ(this)).f(new il(this)),
                        new DL<DL<DL<zu>>>(LC.b("Center Menu"), var3).j(new ib(this)).f(new ia(this))
                     }
                  )
            }
         );
   }

   private zu<?> ph() {
      zt var1;
      zt var2 = new zt()
         .bT("tutorial-menu-step-container")
         .d(
            new zu[]{
               new Ah(LC.b("Mod Profiles")).bT("tutorial-menu-step-text"),
               new Ah(LC.b("Get started with a pre-configured mod profile!")).bT("tutorial-menu-step-description-text"),
               var1 = new zt().bT("tutorial-menu-step-content-container")
            }
         );

      for (YB var4 : db.getInstance().getModProfileManager().aop()) {
         var1.y(new DM(this, var4));
      }

      var2.y(
         new Ah(LC.b("Note: You can always create and customize your mod profiles directly in game at any point in time."))
            .bT("tutorial-menu-step-description-text")
      );
      return var2;
   }

   private zu<?> pi() {
      return new zt()
         .bT("tutorial-menu-step-container")
         .d(
            new zu[]{
               new Ah(LC.b("Congrats! You are setup!")).bT("tutorial-menu-step-text"),
               new Ah(LC.b("You can now start using our client and enjoy all its features.")).bT("tutorial-menu-step-description-text")
            }
         );
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void Z(boolean var1) {
      switch (this.AK) {
         case WELCOME:
            if (var1 && !db.eX()) {
               this.AK = hX.a.THEME;
            } else {
               qk var3 = new qk(
                  LC.b("Are you sure?"),
                  LC.b("Are you sure you want to skip this tutorial? You will still be able to change all these settings individually through the menus."),
                  LC.b("I am sure"),
                  LC.b("Cancel"),
                  new ic(this)
               );
               db.getInstance().fI().a(var3, true);
            }
            break;
         case THEME:
            if (var1) {
               db.getInstance().fI().zX().cE(this.AH.getName());
               db.getInstance().fu().O(this.AH.getName());
               db.getInstance().fB();
            }

            this.AK = hX.a.LAYOUT;
            break;
         case LAYOUT:
            if (var1) {
               db.getInstance().fu().a(this.AI);
            }

            List var2 = db.getInstance().getModProfileManager().wa();
            if (var2.size() <= 1 && ((YB)var2.get(0)).getName().equals("Vanilla")) {
               this.AK = hX.a.PROFILES;
            } else {
               this.AK = hX.a.FINISH;
            }
            break;
         case PROFILES:
            if (var1 && this.AJ != null) {
               db.getInstance().getModProfileManager().b(this.AJ, null);
            }

            this.AK = hX.a.FINISH;
            break;
         case FINISH:
            db.getInstance().fu().ho();
            db.getInstance().fu().x(false);
            db.getInstance().fu().w(true);
            db.getInstance().fB();
            this.close();
            db.getInstance().fI().k(yQ.Aj());
            return;
      }

      this.pj();
   }

   private void pj() {
      for (zu var2 : this.AG.getChildren()) {
         var2.rE();
      }

      this.AG.getChildren().clear();
      this.AG.l(this.getContent());

      for (zu var4 : this.AG.getChildren()) {
         var4.k(this);
      }

      this.AG.Bl();
   }

   public IR pk() {
      return this.AH;
   }

   public void au(String var1) {
      this.AH = db.getInstance().fI().zX().cD(var1);
   }

   public nd pl() {
      return this.AI;
   }

   public void b(nd var1) {
      this.AI = var1;
   }

   public YB pm() {
      return this.AJ;
   }

   public void a(YB var1) {
      this.AJ = var1;
   }

   public static enum a {
      WELCOME,
      THEME,
      LAYOUT,
      PROFILES,
      FINISH;
   }
}
