/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.cef.callback.CefCallback
 *  org.cef.handler.CefResourceHandler
 *  org.cef.misc.IntRef
 *  org.cef.misc.StringRef
 *  org.cef.network.CefRequest
 *  org.cef.network.CefResponse
 */
package net.badlion.clientcommon.cef;

import net.badlion.a.aBP;
import net.badlion.clientcommon.cef.l;
import org.cef.callback.CefCallback;
import org.cef.handler.CefResourceHandler;
import org.cef.misc.IntRef;
import org.cef.misc.StringRef;
import org.cef.network.CefRequest;
import org.cef.network.CefResponse;

public class j
implements CefResourceHandler {
    byte[] data;
    int nf = 0;
    l ng;

    public j(byte[] byArray, l l2) {
        this.data = byArray;
        this.ng = l2;
    }

    @aBP
    public boolean processRequest(CefRequest cefRequest, CefCallback cefCallback) {
        cefCallback.Continue();
        return true;
    }

    @aBP
    public void getResponseHeaders(CefResponse cefResponse, IntRef intRef, StringRef stringRef) {
        cefResponse.setMimeType(this.ng.getMimeType());
        cefResponse.setStatus(200);
        intRef.set(this.data.length);
    }

    @aBP
    public boolean readResponse(byte[] byArray, int n2, IntRef intRef, CefCallback cefCallback) {
        int n3 = Math.min(this.data.length - this.nf, n2);
        if (n3 == 0) {
            intRef.set(0);
            return false;
        }
        intRef.set(n3);
        System.arraycopy(this.data, this.nf, byArray, 0, n3);
        this.nf += n3;
        return true;
    }

    @aBP
    public void cancel() {
    }
}

