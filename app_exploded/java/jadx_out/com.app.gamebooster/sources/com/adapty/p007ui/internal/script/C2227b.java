package com.adapty.p007ui.internal.script;

import android.webkit.ValueCallback;
import com.adapty.p007ui.internal.script.JSEngineWebView$startPollLoop$1;

/* renamed from: com.adapty.ui.internal.script.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C2227b implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ int f22875a;

    public /* synthetic */ C2227b(int i) {
        this.f22875a = i;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        switch (this.f22875a) {
            case 0:
                JSEngineWebView$put$2.invokeSuspend$lambda$0(str);
                break;
            default:
                JSEngineWebView$startPollLoop$1.C22171.AnonymousClass1.C86051.invokeSuspend$lambda$0(str);
                break;
        }
    }
}
