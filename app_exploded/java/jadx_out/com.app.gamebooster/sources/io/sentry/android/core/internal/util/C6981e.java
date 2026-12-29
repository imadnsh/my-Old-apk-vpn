package io.sentry.android.core.internal.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.ironsource.C5126m4;
import io.sentry.util.thread.InterfaceC7403a;

/* renamed from: io.sentry.android.core.internal.util.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6981e implements InterfaceC7403a {

    /* renamed from: a */
    public static final C6981e f48074a;

    /* renamed from: b */
    public static volatile long f48075b;

    static {
        C6981e c6981e = new C6981e();
        new Handler(Looper.getMainLooper()).post(new RunnableC6980d(0));
        f48074a = c6981e;
        f48075b = Process.myTid();
    }

    @Override // io.sentry.util.thread.InterfaceC7403a
    /* renamed from: a */
    public final boolean mo30837a() {
        Thread currentThread = Thread.currentThread();
        int i = Build.VERSION.SDK_INT;
        long threadId = i >= 36 ? currentThread.threadId() : currentThread.getId();
        Thread thread = Looper.getMainLooper().getThread();
        return (i >= 36 ? thread.threadId() : thread.getId()) == threadId;
    }

    @Override // io.sentry.util.thread.InterfaceC7403a
    /* renamed from: b */
    public final String mo30838b() {
        return mo30837a() ? C5126m4.i.f35958c0 : Thread.currentThread().getName();
    }

    @Override // io.sentry.util.thread.InterfaceC7403a
    /* renamed from: c */
    public final long mo30839c() {
        return Process.myTid();
    }
}
