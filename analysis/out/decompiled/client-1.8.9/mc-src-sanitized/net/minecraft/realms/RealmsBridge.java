package net.minecraft.realms;

import java.lang.reflect.Constructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RealmsBridge extends RealmsScreen {
   private static final Logger LOGGER = LogManager.getLogger();
   private axu previousScreen;

   public void switchToRealms(axu var1) {
      this.previousScreen = snowman;

      try {
         Class<?> snowman = Class.forName("com.mojang.realmsclient.RealmsMainScreen");
         Constructor<?> snowmanx = snowman.getDeclaredConstructor(RealmsScreen.class);
         snowmanx.setAccessible(true);
         Object snowmanxx = snowmanx.newInstance(this);
         ave.A().a(((RealmsScreen)snowmanxx).getProxy());
      } catch (Exception var5) {
         LOGGER.error("Realms module missing", var5);
      }
   }

   public awr getNotificationScreen(axu var1) {
      try {
         this.previousScreen = snowman;
         Class<?> snowman = Class.forName("com.mojang.realmsclient.gui.screens.RealmsNotificationsScreen");
         Constructor<?> snowmanx = snowman.getDeclaredConstructor(RealmsScreen.class);
         snowmanx.setAccessible(true);
         Object snowmanxx = snowmanx.newInstance(this);
         return ((RealmsScreen)snowmanxx).getProxy();
      } catch (Exception var5) {
         LOGGER.error("Realms module missing", var5);
         return null;
      }
   }

   @Override
   public void init() {
      ave.A().a(this.previousScreen);
   }
}
