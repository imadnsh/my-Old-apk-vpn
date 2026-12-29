package io.sentry.android.core;

import io.sentry.InterfaceC6886a0;
import io.sentry.cache.AbstractC7130a;
import io.sentry.protocol.C7305u;
import java.util.Map;

/* renamed from: io.sentry.android.core.v0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7027v0 implements InterfaceC6886a0 {

    /* renamed from: a */
    public final SentryAndroidOptions f48246a;

    /* renamed from: b */
    public final long f48247b;

    public C7027v0(SentryAndroidOptions sentryAndroidOptions, long j) {
        this.f48246a = sentryAndroidOptions;
        this.f48247b = j;
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: a */
    public final void mo30674a(Map map) {
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: b */
    public final void mo30675b(String str) {
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: c */
    public final void mo30676c(Double d) {
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: d */
    public final void mo30677d(String str) {
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: e */
    public final void mo30678e(String str) {
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: f */
    public final void mo30679f(C7305u c7305u) {
    }

    @Override // io.sentry.InterfaceC6886a0
    /* renamed from: g */
    public final void mo30680g(String str) {
        AbstractC7130a.m30967d(this.f48246a, Long.toString(this.f48247b), ".options-cache", "app-last-update-time.json");
    }
}
