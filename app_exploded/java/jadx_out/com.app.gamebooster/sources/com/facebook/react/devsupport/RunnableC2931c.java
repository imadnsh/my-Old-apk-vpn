package com.facebook.react.devsupport;

import com.facebook.react.devsupport.CxxInspectorPackagerConnection;

/* renamed from: com.facebook.react.devsupport.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC2931c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f26772a;

    /* renamed from: b */
    public final /* synthetic */ CxxInspectorPackagerConnection.WebSocketDelegate f26773b;

    public /* synthetic */ RunnableC2931c(CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate, int i) {
        this.f26772a = i;
        this.f26773b = webSocketDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f26772a) {
            case 0:
                CxxInspectorPackagerConnection.WebSocketDelegate webSocketDelegate = this.f26773b;
                webSocketDelegate.didClose();
                webSocketDelegate.close();
                break;
            default:
                this.f26773b.didOpen();
                break;
        }
    }
}
