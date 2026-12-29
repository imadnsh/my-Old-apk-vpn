package io.sentry.react.replay;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import p000.C9349Mx1;
import p000.InterfaceC10675do2;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = "RNSentryReplayMask")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class RNSentryReplayMaskManager extends ViewGroupManager<C7338a> implements InterfaceC10675do2 {
    private final C9349Mx1 delegate = new C9349Mx1(this);

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSentryReplayMask";
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C7338a createViewInstance(S92 s92) {
        return new C7338a(s92);
    }
}
