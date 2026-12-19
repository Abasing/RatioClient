package net.minecraft.realms;

import java.lang.reflect.Constructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RealmsBridge extends RealmsScreen {
   private static final Logger LOGGER = LogManager.getLogger();
   private axu previousScreen;

   public void switchToRealms(axu var1) {
      this.previousScreen = ☃;

      try {
         Class<?> ☃ = Class.forName("com.mojang.realmsclient.RealmsMainScreen");
         Constructor<?> ☃x = ☃.getDeclaredConstructor(RealmsScreen.class);
         ☃x.setAccessible(true);
         Object ☃xx = ☃x.newInstance(this);
         ave.A().a(((RealmsScreen)☃xx).getProxy());
      } catch (Exception var5) {
         LOGGER.error("Realms module missing", var5);
      }
   }

   public awr getNotificationScreen(axu var1) {
      try {
         this.previousScreen = ☃;
         Class<?> ☃ = Class.forName("com.mojang.realmsclient.gui.screens.RealmsNotificationsScreen");
         Constructor<?> ☃x = ☃.getDeclaredConstructor(RealmsScreen.class);
         ☃x.setAccessible(true);
         Object ☃xx = ☃x.newInstance(this);
         return ((RealmsScreen)☃xx).getProxy();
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
