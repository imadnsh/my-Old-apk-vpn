package io.sentry.util;

import io.sentry.InterfaceC7243m0;

/* renamed from: io.sentry.util.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C7397m implements InterfaceC7243m0 {
    @Override // java.lang.AutoCloseable
    public final void close() {
        ThreadLocal threadLocal = AbstractC7398n.f49430a;
        Integer num = (Integer) threadLocal.get();
        if (num == null || num.intValue() <= 1) {
            threadLocal.remove();
        } else {
            threadLocal.set(Integer.valueOf(num.intValue() - 1));
        }
    }
}
