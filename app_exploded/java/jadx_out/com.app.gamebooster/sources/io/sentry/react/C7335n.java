package io.sentry.react;

import io.sentry.InterfaceC7419x0;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.android.core.AnrIntegration;
import io.sentry.android.core.NdkIntegration;
import java.util.function.Predicate;

/* renamed from: io.sentry.react.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C7335n implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        InterfaceC7419x0 interfaceC7419x0 = (InterfaceC7419x0) obj;
        return (interfaceC7419x0 instanceof UncaughtExceptionHandlerIntegration) || (interfaceC7419x0 instanceof AnrIntegration) || (interfaceC7419x0 instanceof NdkIntegration);
    }
}
