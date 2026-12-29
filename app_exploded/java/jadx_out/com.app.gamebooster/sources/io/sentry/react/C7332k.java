package io.sentry.react;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.C6926T;
import io.sentry.android.core.RunnableC7022t;
import java.util.HashMap;
import p000.AbstractC11455id0;
import p000.LV1;

/* renamed from: io.sentry.react.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7332k extends AbstractC11455id0 {

    /* renamed from: a */
    public final C6926T f49253a;

    /* renamed from: b */
    public final Runnable f49254b;

    /* renamed from: c */
    public final ILogger f49255c;

    /* renamed from: d */
    public final HashMap f49256d = new HashMap();

    public C7332k(C6926T c6926t, RunnableC7022t runnableC7022t, ILogger iLogger) {
        this.f49253a = c6926t;
        this.f49254b = runnableC7022t;
        this.f49255c = iLogger;
    }

    @Override // p000.AbstractC11455id0
    public final void onFragmentViewCreated(AbstractC1831x abstractC1831x, AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, View view, Bundle bundle) {
        boolean equals = "aN1".equals(abstractComponentCallbacksC1822o.getClass().getCanonicalName());
        ILogger iLogger = this.f49255c;
        if (!equals) {
            iLogger.mo30505i(EnumC7361t2.DEBUG, "Fragment is not a ScreenStackFragment, won't listen for the first draw.", new Object[0]);
            return;
        }
        if (!(view instanceof ViewGroup)) {
            iLogger.mo30505i(EnumC7361t2.WARNING, "Fragment view is not a ViewGroup, won't listen for the first draw.", new Object[0]);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() == 0) {
            iLogger.mo30505i(EnumC7361t2.WARNING, "Fragment view has no children, won't listen for the first draw.", new Object[0]);
            return;
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null || !(childAt.getContext() instanceof ReactContext)) {
            iLogger.mo30505i(EnumC7361t2.WARNING, "Fragment view has no ReactContext, won't listen for the first draw.", new Object[0]);
            return;
        }
        int id = childAt.getId();
        if (id == -1) {
            iLogger.mo30505i(EnumC7361t2.WARNING, "Screen has no id, won't listen for the first draw.", new Object[0]);
            return;
        }
        EventDispatcher m4412z = LV1.m4412z(LV1.m4347C(childAt), id);
        if (m4412z == null) {
            iLogger.mo30505i(EnumC7361t2.WARNING, "Screen has no event dispatcher, won't listen for the first draw.", new Object[0]);
            return;
        }
        C7331j c7331j = new C7331j(this, m4412z, abstractComponentCallbacksC1822o, (ViewGroup) view);
        m4412z.mo86n(c7331j);
        this.f49256d.put(abstractComponentCallbacksC1822o, c7331j);
    }

    @Override // p000.AbstractC11455id0
    public final void onFragmentViewDestroyed(AbstractC1831x abstractC1831x, AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        super.onFragmentViewDestroyed(abstractC1831x, abstractComponentCallbacksC1822o);
        HashMap hashMap = this.f49256d;
        C7331j c7331j = (C7331j) hashMap.get(abstractComponentCallbacksC1822o);
        if (c7331j != null) {
            c7331j.f49249a.mo83c(c7331j);
            hashMap.remove(abstractComponentCallbacksC1822o);
        }
    }
}
