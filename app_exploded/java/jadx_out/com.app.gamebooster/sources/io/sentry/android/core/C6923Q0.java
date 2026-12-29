package io.sentry.android.core;

import android.content.BroadcastReceiver;
import io.sentry.InterfaceC7182h0;
import p000.C0362FW;

/* renamed from: io.sentry.android.core.Q0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6923Q0 extends BroadcastReceiver {

    /* renamed from: a */
    public final InterfaceC7182h0 f47781a;

    /* renamed from: b */
    public final SentryAndroidOptions f47782b;

    /* renamed from: c */
    public final C0362FW f47783c = new C0362FW(60000, 0);

    /* renamed from: d */
    public final char[] f47784d = new char[64];

    /* renamed from: e */
    public final /* synthetic */ SystemEventsBreadcrumbsIntegration f47785e;

    public C6923Q0(SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration, InterfaceC7182h0 interfaceC7182h0, SentryAndroidOptions sentryAndroidOptions) {
        this.f47785e = systemEventsBreadcrumbsIntegration;
        this.f47781a = interfaceC7182h0;
        this.f47782b = sentryAndroidOptions;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x008f, code lost:
    
        r2 = r11;
     */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceive(android.content.Context r11, android.content.Intent r12) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C6923Q0.onReceive(android.content.Context, android.content.Intent):void");
    }
}
