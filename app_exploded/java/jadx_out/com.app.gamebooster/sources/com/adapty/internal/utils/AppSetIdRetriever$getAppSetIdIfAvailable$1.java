package com.adapty.internal.utils;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.utils.AppSetIdRetriever$getAppSetIdIfAvailable$1", m28806f = "AppSetIdRetriever.kt", m28807l = {30, 34, 37, Sdk.SDKMetric.SDKMetricType.AD_CLICK_EVENT_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AppSetIdRetriever$getAppSetIdIfAvailable$1 extends P32 implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AppSetIdRetriever this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppSetIdRetriever$getAppSetIdIfAvailable$1(AppSetIdRetriever appSetIdRetriever, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = appSetIdRetriever;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AppSetIdRetriever$getAppSetIdIfAvailable$1 appSetIdRetriever$getAppSetIdIfAvailable$1 = new AppSetIdRetriever$getAppSetIdIfAvailable$1(this.this$0, interfaceC8489yF);
        appSetIdRetriever$getAppSetIdIfAvailable$1.L$0 = obj;
        return appSetIdRetriever$getAppSetIdIfAvailable$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((AppSetIdRetriever$getAppSetIdIfAvailable$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x005a, code lost:
    
        if (((p000.C10612dQ1) r8).m28819a(r7) == r0) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bf A[RETURN] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            Ti2 r6 = p000.Ti2.f14964a
            if (r1 == 0) goto L30
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L24
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            p000.AbstractC13426uh0.m34954S(r8)
            return r6
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L20:
            p000.AbstractC13426uh0.m34954S(r8)
            return r6
        L24:
            java.lang.Object r1 = r7.L$0
            A90 r1 = (p000.A90) r1
            p000.AbstractC13426uh0.m34954S(r8)
            goto L5d
        L2c:
            p000.AbstractC13426uh0.m34954S(r8)
            return r6
        L30:
            p000.AbstractC13426uh0.m34954S(r8)
            java.lang.Object r8 = r7.L$0
            r1 = r8
            A90 r1 = (p000.A90) r1
            com.adapty.internal.utils.AppSetIdRetriever r8 = r7.this$0
            java.lang.String r8 = com.adapty.internal.utils.AppSetIdRetriever.access$getCachedAppSetId$p(r8)
            if (r8 == 0) goto L4a
            r7.label = r5
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto Lc0
            goto Lbf
        L4a:
            com.adapty.internal.utils.AppSetIdRetriever r8 = r7.this$0
            aQ1 r8 = com.adapty.internal.utils.AppSetIdRetriever.access$getSemaphore$p(r8)
            r7.L$0 = r1
            r7.label = r4
            dQ1 r8 = (p000.C10612dQ1) r8
            java.lang.Object r8 = r8.m28819a(r7)
            if (r8 != r0) goto L5d
            goto Lbf
        L5d:
            com.adapty.internal.utils.AppSetIdRetriever r8 = r7.this$0
            java.lang.String r8 = com.adapty.internal.utils.AppSetIdRetriever.access$getCachedAppSetId$p(r8)
            r4 = 0
            if (r8 == 0) goto L7c
            com.adapty.internal.utils.AppSetIdRetriever r2 = r7.this$0
            aQ1 r2 = com.adapty.internal.utils.AppSetIdRetriever.access$getSemaphore$p(r2)
            dQ1 r2 = (p000.C10612dQ1) r2
            r2.m28821c()
            r7.L$0 = r4
            r7.label = r3
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto Lc0
            goto Lbf
        L7c:
            com.adapty.internal.utils.AppSetIdRetriever r8 = r7.this$0
            android.content.Context r8 = com.adapty.internal.utils.AppSetIdRetriever.access$getAppContext$p(r8)     // Catch: java.lang.Throwable -> L95
            com.google.android.gms.appset.AppSetIdClient r8 = com.google.android.gms.appset.AppSet.getClient(r8)     // Catch: java.lang.Throwable -> L95
            com.google.android.gms.tasks.Task r8 = r8.getAppSetIdInfo()     // Catch: java.lang.Throwable -> L95
            java.lang.Object r8 = com.google.android.gms.tasks.Tasks.await(r8)     // Catch: java.lang.Throwable -> L95
            com.google.android.gms.appset.AppSetIdInfo r8 = (com.google.android.gms.appset.AppSetIdInfo) r8     // Catch: java.lang.Throwable -> L95
            java.lang.String r8 = r8.getId()     // Catch: java.lang.Throwable -> L95
            goto L9a
        L95:
            r8 = move-exception
            iI1 r8 = p000.AbstractC13426uh0.m34972o(r8)
        L9a:
            boolean r3 = r8 instanceof p000.C11411iI1
            if (r3 == 0) goto L9f
            r8 = r4
        L9f:
            java.lang.String r8 = (java.lang.String) r8
            com.adapty.internal.utils.AppSetIdRetriever r3 = r7.this$0
            com.adapty.internal.utils.AppSetIdRetriever.access$setCachedAppSetId$p(r3, r8)
            com.adapty.internal.utils.AppSetIdRetriever r3 = r7.this$0
            aQ1 r3 = com.adapty.internal.utils.AppSetIdRetriever.access$getSemaphore$p(r3)
            dQ1 r3 = (p000.C10612dQ1) r3
            r3.m28821c()
            if (r8 != 0) goto Lb5
            java.lang.String r8 = ""
        Lb5:
            r7.L$0 = r4
            r7.label = r2
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto Lc0
        Lbf:
            return r0
        Lc0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.AppSetIdRetriever$getAppSetIdIfAvailable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
