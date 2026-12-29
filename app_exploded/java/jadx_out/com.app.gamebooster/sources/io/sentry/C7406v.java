package io.sentry;

/* renamed from: io.sentry.v */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7406v implements InterfaceC7199i0 {

    /* renamed from: a */
    public static final ThreadLocal f49440a = new ThreadLocal();

    @Override // io.sentry.InterfaceC7199i0
    /* renamed from: a */
    public final InterfaceC7243m0 mo31098a(InterfaceC7182h0 interfaceC7182h0) {
        InterfaceC7182h0 interfaceC7182h02 = get();
        f49440a.set(interfaceC7182h0);
        return new C7381u(interfaceC7182h02);
    }

    @Override // io.sentry.InterfaceC7199i0
    public final void close() {
        f49440a.remove();
    }

    @Override // io.sentry.InterfaceC7199i0
    public final InterfaceC7182h0 get() {
        return (InterfaceC7182h0) f49440a.get();
    }
}
