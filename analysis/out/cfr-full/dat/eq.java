/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.ByteBufProcessor
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.ByteToMessageDecoder
 *  io.netty.handler.codec.CorruptedFrameException
 */
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufProcessor;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import java.util.List;
import net.badlion.a.azU;

public class eq
extends ByteToMessageDecoder {
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        azU azU2 = new azU();
        int n2 = byteBuf.forEachByte((ByteBufProcessor)azU2);
        if (n2 == -1) {
            return;
        }
        if (azU2.cpy == 0) {
            int n3 = azU2.cpw;
            byte by2 = azU2.cpx;
            if (n3 < 0) {
                byteBuf.clear();
                return;
            }
            if (n3 == 0) {
                byteBuf.readerIndex(n2 + 1);
            } else {
                int n4 = by2 + n3;
                if (byteBuf.isReadable(n4)) {
                    list.add(byteBuf.slice(n2 + 1, n3).retain());
                    byteBuf.skipBytes(n4);
                }
            }
        } else if (azU2.cpy == 2) {
            byteBuf.clear();
            throw new CorruptedFrameException("length wider than 21-bit");
        }
    }
}

