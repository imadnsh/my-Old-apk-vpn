package com.facebook.react.devsupport;

import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import com.ironsource.C5115lf;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import p000.AbstractC10379bz0;

/* renamed from: com.facebook.react.devsupport.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2932d extends WebSocketListener {

    /* renamed from: a */
    public final /* synthetic */ CxxInspectorPackagerConnection.DelegateImpl f26774a;

    /* renamed from: b */
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate f26775b;

    public C2932d(CxxInspectorPackagerConnection.DelegateImpl delegateImpl, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.f26774a = delegateImpl;
        this.f26775b = webSocketDelegate;
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosed(WebSocket webSocket, int i, String str) {
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(str, "reason");
        this.f26774a.scheduleCallback(new RunnableC2931c(this.f26775b, 0), 0L);
    }

    @Override // okhttp3.WebSocketListener
    public final void onFailure(WebSocket webSocket, Throwable th, Response response) {
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(th, "t");
        this.f26774a.scheduleCallback(new RunnableC2930b(th, this.f26775b), 0L);
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, String str) {
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(str, "text");
        this.f26774a.scheduleCallback(new RunnableC2930b(str, this.f26775b), 0L);
    }

    @Override // okhttp3.WebSocketListener
    public final void onOpen(WebSocket webSocket, Response response) {
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
        this.f26774a.scheduleCallback(new RunnableC2931c(this.f26775b, 1), 0L);
    }
}
