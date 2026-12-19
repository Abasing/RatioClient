/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ff
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.SimpleChannelInboundHandler
 */
package net.badlion.a;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import net.badlion.a.aN;
import net.badlion.a.afR;
import net.badlion.a.db;

public class aM
extends SimpleChannelInboundHandler<ff> {
    private String fc;

    public aM(String string) {
        this.fc = string;
    }

    protected void b(ChannelHandlerContext channelHandlerContext, ff ff2) {
        afR afR2 = db.getInstance().fC();
        if (afR2.isRecording()) {
            if (this.fc.equals("client")) {
                afR2.e(new aN(ff2));
            } else if (this.fc.equals("server")) {
                afR2.a(new aN(ff2));
            }
        }
        channelHandlerContext.fireChannelRead((Object)ff2);
    }

    protected /* synthetic */ void channelRead0(ChannelHandlerContext channelHandlerContext, Object object) {
        this.b(channelHandlerContext, (ff)object);
    }
}

