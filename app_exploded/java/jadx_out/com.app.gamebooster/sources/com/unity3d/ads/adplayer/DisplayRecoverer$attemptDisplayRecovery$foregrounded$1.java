package com.unity3d.ads.adplayer;

import com.unity3d.ads.core.data.repository.FocusRepository;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC13426uh0;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC12085mT1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1", m28806f = "DisplayRecoverer.kt", m28807l = {149}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Landroid/app/Activity;", "<anonymous>", "(LSG;)Landroid/app/Activity;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DisplayRecoverer$attemptDisplayRecovery$foregrounded$1 extends P32 implements Function2 {
    int label;
    final /* synthetic */ DisplayRecoverer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRecoverer$attemptDisplayRecovery$foregrounded$1(DisplayRecoverer displayRecoverer, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = displayRecoverer;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new DisplayRecoverer$attemptDisplayRecovery$foregrounded$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((DisplayRecoverer$attemptDisplayRecovery$foregrounded$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        FocusRepository focusRepository;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        focusRepository = this.this$0.focusRepository;
        final InterfaceC12085mT1 focusState = focusRepository.getFocusState();
        InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1

            @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2", m28806f = "DisplayRecoverer.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, p000.InterfaceC8489yF r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.unity3d.ads.adplayer.C5714x31c18678.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r0 = (com.unity3d.ads.adplayer.C5714x31c18678.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r0 = new com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r7)
                        goto L5f
                    L27:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r7)
                        A90 r7 = r5.$this_unsafeFlow
                        com.unity3d.ads.core.data.repository.FocusState r6 = (com.unity3d.ads.core.data.repository.FocusState) r6
                        boolean r2 = r6 instanceof com.unity3d.ads.core.data.repository.FocusState.Focused
                        r4 = 0
                        if (r2 == 0) goto L3e
                        com.unity3d.ads.core.data.repository.FocusState$Focused r6 = (com.unity3d.ads.core.data.repository.FocusState.Focused) r6
                        goto L3f
                    L3e:
                        r6 = r4
                    L3f:
                        if (r6 == 0) goto L54
                        java.lang.ref.WeakReference r6 = r6.getActivity()
                        if (r6 == 0) goto L54
                        java.lang.Object r6 = r6.get()
                        android.app.Activity r6 = (android.app.Activity) r6
                        if (r6 == 0) goto L54
                        boolean r2 = r6 instanceof com.unity3d.ads.adplayer.FullScreenWebViewDisplay
                        if (r2 != 0) goto L54
                        r4 = r6
                    L54:
                        if (r4 == 0) goto L5f
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r4, r0)
                        if (r6 != r1) goto L5f
                        return r1
                    L5f:
                        Ti2 r6 = p000.Ti2.f14964a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.C5714x31c18678.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        this.label = 1;
        Object m1051C = C90.m1051C(interfaceC13999y90, this);
        return m1051C == enumC1281TG ? enumC1281TG : m1051C;
    }
}
