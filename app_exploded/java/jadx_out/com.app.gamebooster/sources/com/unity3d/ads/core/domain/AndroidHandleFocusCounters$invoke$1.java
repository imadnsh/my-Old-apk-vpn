package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.FocusState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidHandleFocusCounters$invoke$1", m28806f = "AndroidHandleFocusCounters.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/FocusState;", "event", "LTi2;", "<anonymous>", "(Lcom/unity3d/ads/core/data/repository/FocusState;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidHandleFocusCounters$invoke$1 extends P32 implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidHandleFocusCounters this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidHandleFocusCounters$invoke$1(AndroidHandleFocusCounters androidHandleFocusCounters, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidHandleFocusCounters;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AndroidHandleFocusCounters$invoke$1 androidHandleFocusCounters$invoke$1 = new AndroidHandleFocusCounters$invoke$1(this.this$0, interfaceC8489yF);
        androidHandleFocusCounters$invoke$1.L$0 = obj;
        return androidHandleFocusCounters$invoke$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FocusState focusState, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidHandleFocusCounters$invoke$1) create(focusState, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x002c, code lost:
    
        if (r0 == null) goto L8;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r0 = r3.label
            if (r0 != 0) goto L62
            p000.AbstractC13426uh0.m34954S(r4)
            java.lang.Object r4 = r3.L$0
            com.unity3d.ads.core.data.repository.FocusState r4 = (com.unity3d.ads.core.data.repository.FocusState) r4
            com.unity3d.ads.core.domain.AndroidHandleFocusCounters r0 = r3.this$0
            com.unity3d.ads.core.domain.AndroidHandleFocusCounters.access$onFocusStateChange(r0, r4)
            java.lang.ref.WeakReference r0 = r4.getActivity()
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 == 0) goto L2e
            java.lang.Class r0 = r0.getClass()
            JF1 r1 = p000.IF1.f6249a
            XD0 r0 = r1.mo3768b(r0)
            java.lang.String r0 = r0.mo8167h()
            if (r0 != 0) goto L30
        L2e:
            java.lang.String r0 = "unknown_activity_name"
        L30:
            com.unity3d.ads.core.domain.AndroidHandleFocusCounters r1 = r3.this$0
            com.unity3d.ads.core.domain.AndroidGetIsAdActivity r1 = com.unity3d.ads.core.domain.AndroidHandleFocusCounters.access$isAdActivity$p(r1)
            boolean r1 = r1.invoke(r0)
            Ti2 r2 = p000.Ti2.f14964a
            if (r1 != 0) goto L3f
            return r2
        L3f:
            com.unity3d.ads.core.domain.AndroidHandleFocusCounters r1 = r3.this$0
            com.unity3d.ads.core.data.repository.SessionRepository r1 = com.unity3d.ads.core.domain.AndroidHandleFocusCounters.access$getSessionRepository$p(r1)
            r1.incrementGlobalAdsFocusChangeCount()
            boolean r1 = r4 instanceof com.unity3d.ads.core.data.repository.FocusState.Focused
            if (r1 == 0) goto L52
            com.unity3d.ads.core.domain.AndroidHandleFocusCounters r4 = r3.this$0
            com.unity3d.ads.core.domain.AndroidHandleFocusCounters.access$onResume(r4, r0)
            return r2
        L52:
            boolean r4 = r4 instanceof com.unity3d.ads.core.data.repository.FocusState.Unfocused
            if (r4 == 0) goto L5c
            com.unity3d.ads.core.domain.AndroidHandleFocusCounters r4 = r3.this$0
            com.unity3d.ads.core.domain.AndroidHandleFocusCounters.access$onPause(r4, r0)
            return r2
        L5c:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L62:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidHandleFocusCounters$invoke$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
