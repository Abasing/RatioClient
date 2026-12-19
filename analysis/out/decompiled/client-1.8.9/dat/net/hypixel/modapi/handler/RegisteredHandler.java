package net.hypixel.modapi.handler;

import net.hypixel.modapi.packet.ClientboundHypixelPacket;

public interface RegisteredHandler<T extends ClientboundHypixelPacket> {
   void onError(ErrorHandler var1);
}
