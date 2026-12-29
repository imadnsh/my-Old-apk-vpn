package io.sentry.react;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.facebook.react.uimanager.events.EventDispatcher;
import io.sentry.android.core.C6926T;
import io.sentry.android.core.internal.util.ViewTreeObserverOnDrawListenerC6984h;
import p000.AbstractC10552d20;
import p000.InterfaceC11041g20;

/* renamed from: io.sentry.react.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7331j implements InterfaceC11041g20 {

    /* renamed from: a */
    public final EventDispatcher f49249a;

    /* renamed from: b */
    public final /* synthetic */ AbstractComponentCallbacksC1822o f49250b;

    /* renamed from: c */
    public final /* synthetic */ View f49251c;

    /* renamed from: d */
    public final /* synthetic */ C7332k f49252d;

    public C7331j(C7332k c7332k, EventDispatcher eventDispatcher, AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, ViewGroup viewGroup) {
        this.f49252d = c7332k;
        this.f49250b = abstractComponentCallbacksC1822o;
        this.f49251c = viewGroup;
        this.f49249a = eventDispatcher;
    }

    @Override // p000.InterfaceC11041g20
    public final void onEventDispatch(AbstractC10552d20 abstractC10552d20) {
        if ("r52".equals(abstractC10552d20.getClass().getCanonicalName())) {
            this.f49249a.mo83c(this);
            C7332k c7332k = this.f49252d;
            c7332k.f49256d.remove(this.f49250b);
            Runnable runnable = c7332k.f49254b;
            C6926T c6926t = c7332k.f49253a;
            View view = this.f49251c;
            ViewTreeObserverOnDrawListenerC6984h viewTreeObserverOnDrawListenerC6984h = new ViewTreeObserverOnDrawListenerC6984h(view, runnable);
            c6926t.getClass();
            view.getViewTreeObserver().addOnDrawListener(viewTreeObserverOnDrawListenerC6984h);
        }
    }
}
