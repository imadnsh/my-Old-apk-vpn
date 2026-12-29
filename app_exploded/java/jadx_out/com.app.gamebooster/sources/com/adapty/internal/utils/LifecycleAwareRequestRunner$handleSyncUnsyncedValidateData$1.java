package com.adapty.internal.utils;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.utils.LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1", m28806f = "LifecycleAwareRequestRunner.kt", m28807l = {128, Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1 extends P32 implements Function2 {
    int label;
    final /* synthetic */ LifecycleAwareRequestRunner this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1$1", m28806f = "LifecycleAwareRequestRunner.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "", "", "it", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.utils.LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1$1 */
    public static final class C21851 extends P32 implements InterfaceC9040He0 {
        int label;

        public C21851(InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            return new C21851(interfaceC8489yF).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1(LifecycleAwareRequestRunner lifecycleAwareRequestRunner, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = lifecycleAwareRequestRunner;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        if (p000.C90.m1105r(r3, r4) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r5 == r0) goto L15;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p000.AbstractC13426uh0.m34954S(r5)
            goto L44
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            p000.AbstractC13426uh0.m34954S(r5)
            goto L2e
        L1c:
            p000.AbstractC13426uh0.m34954S(r5)
            com.adapty.internal.utils.LifecycleAwareRequestRunner r5 = r4.this$0
            com.adapty.internal.domain.PurchasesInteractor r5 = com.adapty.internal.utils.LifecycleAwareRequestRunner.access$getPurchasesInteractor$p(r5)
            r4.label = r3
            java.lang.Object r5 = r5.syncUnsyncedValidateData(r4)
            if (r5 != r0) goto L2e
            goto L43
        L2e:
            y90 r5 = (p000.InterfaceC13999y90) r5
            com.adapty.internal.utils.LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1$1 r1 = new com.adapty.internal.utils.LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1$1
            r3 = 0
            r1.<init>(r3)
            J90 r3 = new J90
            r3.<init>(r5, r1)
            r4.label = r2
            java.lang.Object r5 = p000.C90.m1105r(r3, r4)
            if (r5 != r0) goto L44
        L43:
            return r0
        L44:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
