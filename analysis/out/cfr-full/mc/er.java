/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.MessageToByteEncoder
 */
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

public class er
extends MessageToByteEncoder<ByteBuf> {
    protected void a(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        int n2 = byteBuf.readableBytes();
        cfr_renamed_1 = em.a(n2);
        if (cfr_renamed_1 > 3) {
            throw new IllegalArgumentException("unable to fit " + n2 + " into " + 3);
        }
        em cfr_renamed_0 = new em(byteBuf2);
        cfr_renamed_0.ensureWritable(cfr_renamed_1 + n2);
        cfr_renamed_0.b(n2);
        cfr_renamed_0.writeBytes(byteBuf, byteBuf.readerIndex(), n2);
    }

    protected /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, Object object, ByteBuf byteBuf) throws Exception {
        this.a(channelHandlerContext, (ByteBuf)object, byteBuf);
    }
}

