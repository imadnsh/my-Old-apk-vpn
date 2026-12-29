package p000;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: t52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13174t52 extends AbstractComponentCallbacksC1822o {

    /* renamed from: a */
    public final C12522p52 f57538a;

    public C13174t52(C12522p52 c12522p52) {
        AbstractC10379bz0.m10865q(c12522p52, "tabsScreen");
        this.f57538a = c12522p52;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC10379bz0.m10865q(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        C12522p52 c12522p52 = this.f57538a;
        c12522p52.getClass();
        InterfaceC12685q52 interfaceC12685q52 = (InterfaceC12685q52) c12522p52.f54575b.get();
        if (interfaceC12685q52 != null) {
            ((ViewOnLayoutChangeListenerC11541j52) interfaceC12685q52).onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        AbstractC10379bz0.m10865q(layoutInflater, "inflater");
        return this.f57538a;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onPause() {
        C13011s52 eventEmitter$react_native_screens_release = this.f57538a.getEventEmitter$react_native_screens_release();
        int i = eventEmitter$react_native_screens_release.f57987a;
        AbstractC13100sh0.m34363k(i, "onWillDisappear");
        ((EventDispatcher) eventEmitter$react_native_screens_release.f57989c).mo85g(new C12848r52(LV1.m4349E((ReactContext) eventEmitter$react_native_screens_release.f57988b), i, 3));
        super.onPause();
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onResume() {
        C13011s52 eventEmitter$react_native_screens_release = this.f57538a.getEventEmitter$react_native_screens_release();
        int i = eventEmitter$react_native_screens_release.f57987a;
        AbstractC13100sh0.m34363k(i, "onDidAppear");
        ((EventDispatcher) eventEmitter$react_native_screens_release.f57989c).mo85g(new C12848r52(LV1.m4349E((ReactContext) eventEmitter$react_native_screens_release.f57988b), i, 0));
        super.onResume();
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onStart() {
        C13011s52 eventEmitter$react_native_screens_release = this.f57538a.getEventEmitter$react_native_screens_release();
        int i = eventEmitter$react_native_screens_release.f57987a;
        AbstractC13100sh0.m34363k(i, "onWillAppear");
        ((EventDispatcher) eventEmitter$react_native_screens_release.f57989c).mo85g(new C12848r52(LV1.m4349E((ReactContext) eventEmitter$react_native_screens_release.f57988b), i, 2));
        super.onStart();
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onStop() {
        C13011s52 eventEmitter$react_native_screens_release = this.f57538a.getEventEmitter$react_native_screens_release();
        int i = eventEmitter$react_native_screens_release.f57987a;
        AbstractC13100sh0.m34363k(i, "onDidDisappear");
        ((EventDispatcher) eventEmitter$react_native_screens_release.f57989c).mo85g(new C12848r52(LV1.m4349E((ReactContext) eventEmitter$react_native_screens_release.f57988b), i, 1));
        super.onStop();
    }
}
