package io.sentry.util.thread;

/* renamed from: io.sentry.util.thread.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7405c implements InterfaceC7403a {

    /* renamed from: a */
    public static final long f49438a = Thread.currentThread().getId();

    /* renamed from: b */
    public static final C7405c f49439b = new C7405c();

    @Override // io.sentry.util.thread.InterfaceC7403a
    /* renamed from: a */
    public final boolean mo30837a() {
        return f49438a == Thread.currentThread().getId();
    }

    @Override // io.sentry.util.thread.InterfaceC7403a
    /* renamed from: b */
    public final String mo30838b() {
        return Thread.currentThread().getName();
    }

    @Override // io.sentry.util.thread.InterfaceC7403a
    /* renamed from: c */
    public final long mo30839c() {
        return Thread.currentThread().getId();
    }
}
