package com.adapty.internal.data.cloud;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.ReferrerManager$getData$1", m28806f = "ReferrerManager.kt", m28807l = {27, 27}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/android/installreferrer/api/ReferrerDetails;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ReferrerManager$getData$1 extends P32 implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ReferrerManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferrerManager$getData$1(ReferrerManager referrerManager, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = referrerManager;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        ReferrerManager$getData$1 referrerManager$getData$1 = new ReferrerManager$getData$1(this.this$0, interfaceC8489yF);
        referrerManager$getData$1.L$0 = obj;
        return referrerManager$getData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((ReferrerManager$getData$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r1.emit(r7, r6) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        if (r7 == r0) goto L15;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4a
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            java.lang.Object r1 = r6.L$0
            A90 r1 = (p000.A90) r1
            p000.AbstractC13426uh0.m34954S(r7)
            goto L3e
        L20:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.Object r7 = r6.L$0
            r1 = r7
            A90 r1 = (p000.A90) r1
            com.adapty.internal.data.cloud.ReferrerManager r7 = r6.this$0
            com.android.installreferrer.api.InstallReferrerClient r4 = com.adapty.internal.data.cloud.ReferrerManager.access$getReferrerClient$p(r7)
            java.lang.String r5 = "referrerClient"
            p000.AbstractC10379bz0.m10864p(r4, r5)
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = com.adapty.internal.data.cloud.ReferrerManager.access$getDataSync(r7, r4, r6)
            if (r7 != r0) goto L3e
            goto L49
        L3e:
            r3 = 0
            r6.L$0 = r3
            r6.label = r2
            java.lang.Object r7 = r1.emit(r7, r6)
            if (r7 != r0) goto L4a
        L49:
            return r0
        L4a:
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.ReferrerManager$getData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
