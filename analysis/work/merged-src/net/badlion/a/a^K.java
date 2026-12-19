package net.badlion.a;

import com.google.common.base.Supplier;
import net.badlion.client.mods.misc.AntiXray;
import net.badlion.client.mods.misc.BlockOverlay;
import net.badlion.client.mods.misc.EnchantGlint;
import net.badlion.client.mods.misc.Perspective;
import net.badlion.client.mods.render.ClearWater;
import net.badlion.client.mods.render.Hitboxes;
import net.badlion.client.mods.render.ItemPhysic;
import net.badlion.client.mods.render.Particles;

public final class aK implements YI {
   @Override
   public net.badlion.clientcommon.mods.render.b dh() {
      return new Hitboxes();
   }

   @Override
   public aak di() {
      return new EnchantGlint();
   }

   @Override
   public aah dj() {
      return new BlockOverlay();
   }

   @Override
   public net.badlion.clientcommon.mods.render.a dk() {
      return new ClearWater();
   }

   @Override
   public aar dl() {
      return new Perspective();
   }

   @Override
   public net.badlion.clientcommon.mods.render.d dm() {
      return new Particles();
   }

   @Override
   public net.badlion.clientcommon.mods.render.c dn() {
      return new ItemPhysic();
   }

   @Override
   public aag do() {
      return new AntiXray();
   }

   @Override
   public Supplier<atV> dp() {
      return new aL(this);
   }
}
