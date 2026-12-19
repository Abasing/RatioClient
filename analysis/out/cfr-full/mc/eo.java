/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.MessageToByteEncoder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 */
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class eo
extends MessageToByteEncoder<ff> {
    private static final Logger a = LogManager.getLogger();
    private static final Marker b = MarkerManager.getMarker((String)"PACKET_SENT", (Marker)ek.b);
    private final fg c;

    public eo(fg fg2) {
        this.c = fg2;
    }

    protected void a(ChannelHandlerContext channelHandlerContext, ff ff2, ByteBuf byteBuf) throws Exception {
        Integer n2 = ((el)((Object)channelHandlerContext.channel().attr(ek.c).get())).a(this.c, ff2);
        if (a.isDebugEnabled()) {
            a.debug(b, "OUT: [{}:{}] {}", new Object[]{channelHandlerContext.channel().attr(ek.c).get(), n2, ff2.getClass().getName()});
        }
        if (n2 == null) {
            throw new IOException("Can't serialize unregistered packet");
        }
        em cfr_renamed_0 = new em(byteBuf);
        cfr_renamed_0.b(n2);
        try {
            if (ff2 instanceof fp) {
                // empty if block
            }
            ff2.b(cfr_renamed_0);
        }
        catch (Throwable cfr_renamed_2) {
            a.error((Object)cfr_renamed_2);
        }
    }

    protected /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, Object object, ByteBuf byteBuf) throws Exception {
        this.a(channelHandlerContext, (ff)object, byteBuf);
    }
}

