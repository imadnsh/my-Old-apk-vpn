package io.sentry.cache;

import io.sentry.InterfaceC6886a0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.C7305u;
import java.util.Map;

/* renamed from: io.sentry.cache.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7134e implements InterfaceC6886a0 {

    /* renamed from: a */
    public final SentryAndroidOptions f48609a;

    public C7134e(SentryAndroidOptions sentryAndroidOptions) {
        this.f48609a = sentryAndroidOptions;
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: a */
    public final void mo30674a(Map map) {
        m30978i(map, "tags.json");
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: b */
    public final void mo30675b(String str) {
        if (str == null) {
            m30977h("dist.json");
        } else {
            m30978i(str, "dist.json");
        }
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: c */
    public final void mo30676c(Double d) {
        if (d == null) {
            m30977h("replay-error-sample-rate.json");
        } else {
            m30978i(d.toString(), "replay-error-sample-rate.json");
        }
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: d */
    public final void mo30677d(String str) {
        if (str == null) {
            m30977h("environment.json");
        } else {
            m30978i(str, "environment.json");
        }
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: e */
    public final void mo30678e(String str) {
        if (str == null) {
            m30977h("proguard-uuid.json");
        } else {
            m30978i(str, "proguard-uuid.json");
        }
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: f */
    public final void mo30679f(C7305u c7305u) {
        if (c7305u == null) {
            m30977h("sdk-version.json");
        } else {
            m30978i(c7305u, "sdk-version.json");
        }
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: g */
    public final void mo30680g(String str) {
        if (str == null) {
            m30977h("release.json");
        } else {
            m30978i(str, "release.json");
        }
    }

    /* renamed from: h */
    public final void m30977h(String str) {
        AbstractC7130a.m30964a(this.f48609a, ".options-cache", str);
    }

    /* renamed from: i */
    public final void m30978i(Object obj, String str) {
        AbstractC7130a.m30967d(this.f48609a, obj, ".options-cache", str);
    }
}
