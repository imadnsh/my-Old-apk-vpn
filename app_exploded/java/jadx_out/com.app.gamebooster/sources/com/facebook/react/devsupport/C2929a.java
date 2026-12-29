package com.facebook.react.devsupport;

import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import okhttp3.WebSocket;
import p000.AbstractC10379bz0;

/* renamed from: com.facebook.react.devsupport.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2929a implements CxxInspectorPackagerConnection.IWebSocket {

    /* renamed from: a */
    public final /* synthetic */ WebSocket f26768a;

    public C2929a(WebSocket webSocket) {
        this.f26768a = webSocket;
    }

    @Override // com.facebook.react.devsupport.CxxInspectorPackagerConnection.IWebSocket, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f26768a.close(1000, "End of session");
    }

    @Override // com.facebook.react.devsupport.CxxInspectorPackagerConnection.IWebSocket
    public final void send(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f26768a.send(str);
    }
}
