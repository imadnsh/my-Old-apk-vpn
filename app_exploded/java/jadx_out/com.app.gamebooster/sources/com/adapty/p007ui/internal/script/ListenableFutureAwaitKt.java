package com.adapty.p007ui.internal.script;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.util.concurrent.ListenableFuture;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import p000.AbstractC10369bv2;
import p000.AbstractC13426uh0;
import p000.C7770nu;
import p000.EnumC1281TG;
import p000.InterfaceC7640lu;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/google/common/util/concurrent/ListenableFuture;", "await", "(Lcom/google/common/util/concurrent/ListenableFuture;LyF;)Ljava/lang/Object;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ListenableFutureAwaitKt {
    public static final <T> Object await(final ListenableFuture listenableFuture, InterfaceC8489yF interfaceC8489yF) {
        final C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        listenableFuture.addListener(new Runnable() { // from class: com.adapty.ui.internal.script.ListenableFutureAwaitKt$await$2$1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    InterfaceC7640lu.this.resumeWith(listenableFuture.get());
                } catch (ExecutionException e) {
                    e = e;
                    InterfaceC7640lu interfaceC7640lu = InterfaceC7640lu.this;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    interfaceC7640lu.resumeWith(AbstractC13426uh0.m34972o(e));
                } catch (Exception e2) {
                    InterfaceC7640lu.this.resumeWith(AbstractC13426uh0.m34972o(e2));
                }
            }
        }, new Executor() { // from class: com.adapty.ui.internal.script.ListenableFutureAwaitKt$await$2$2
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        });
        c7770nu.m32865v(new ListenableFutureAwaitKt$await$2$3(listenableFuture));
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }
}
