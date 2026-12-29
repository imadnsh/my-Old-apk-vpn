package com.facebook.react.devsupport;

import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import java.io.Serializable;

/* renamed from: com.facebook.react.devsupport.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC2930b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f26769a = 1;

    /* renamed from: b */
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate f26770b;

    /* renamed from: c */
    public final /* synthetic */ Serializable f26771c;

    public /* synthetic */ RunnableC2930b(String str, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.f26770b = webSocketDelegate;
        this.f26771c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f26769a) {
            case 0:
                String message = ((Throwable) this.f26771c).getMessage();
                if (message == null) {
                    message = "<Unknown error>";
                }
                CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate = this.f26770b;
                webSocketDelegate.didFailWithError(null, message);
                webSocketDelegate.close();
                break;
            default:
                this.f26770b.didReceiveMessage((String) this.f26771c);
                break;
        }
    }

    public /* synthetic */ RunnableC2930b(Throwable th, CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate) {
        this.f26771c = th;
        this.f26770b = webSocketDelegate;
    }
}
