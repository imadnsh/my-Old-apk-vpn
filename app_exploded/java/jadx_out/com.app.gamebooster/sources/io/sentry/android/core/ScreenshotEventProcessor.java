package io.sentry.android.core;

import android.app.Activity;
import android.view.View;
import io.sentry.C6826L;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6802F;
import io.sentry.android.replay.viewhierarchy.AbstractC7112g;
import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7276F;
import io.sentry.util.AbstractC7386b;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.C0362FW;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ScreenshotEventProcessor implements InterfaceC6802F {

    /* renamed from: a */
    public final SentryAndroidOptions f47793a;

    /* renamed from: b */
    public final C6926T f47794b;

    /* renamed from: d */
    public final boolean f47796d;

    /* renamed from: e */
    public final AtomicBoolean f47797e = new AtomicBoolean(false);

    /* renamed from: c */
    public final C0362FW f47795c = new C0362FW(2000, 3);

    public ScreenshotEventProcessor(SentryAndroidOptions sentryAndroidOptions, C6926T c6926t, boolean z) {
        this.f47793a = sentryAndroidOptions;
        this.f47794b = c6926t;
        this.f47796d = z;
        if (sentryAndroidOptions.isAttachScreenshot()) {
            AbstractC7386b.m31260a("Screenshot");
        }
    }

    /* renamed from: a */
    public final AbstractC7112g m30770a(Activity activity) {
        SentryAndroidOptions sentryAndroidOptions = this.f47793a;
        try {
            View rootView = (activity.getWindow() == null || activity.getWindow().peekDecorView() == null || activity.getWindow().peekDecorView().getRootView() == null) ? null : activity.getWindow().peekDecorView().getRootView();
            if (rootView == null) {
                return null;
            }
            AbstractC7112g m31051u = AbstractC7152a.m31051u(rootView, null, sentryAndroidOptions.getScreenshot());
            AbstractC7152a.m31029Q(rootView, m31051u, sentryAndroidOptions.getScreenshot(), sentryAndroidOptions.getLogger(), null);
            return m31051u;
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to build view hierarchy", th);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0145, code lost:
    
        if (r10 == null) goto L89;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0141  */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // io.sentry.InterfaceC6802F
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.C7230k2 mo30450g(io.sentry.C7230k2 r15, io.sentry.C6826L r16) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.ScreenshotEventProcessor.mo30450g(io.sentry.k2, io.sentry.L):io.sentry.k2");
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: h */
    public final C7276F mo30451h(C7276F c7276f, C6826L c6826l) {
        return c7276f;
    }
}
