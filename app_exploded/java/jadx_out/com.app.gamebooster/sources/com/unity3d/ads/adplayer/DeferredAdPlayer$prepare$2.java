package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.DeferredAdPlayer;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C8145t5;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$2", m28806f = "DeferredAdPlayer.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DeferredAdPlayer$prepare$2 extends P32 implements Function2 {
    final /* synthetic */ DeferredAdPlayer.Stage $previous;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeferredAdPlayer this$0;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$2$1", m28806f = "DeferredAdPlayer.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.TEMP_PLACEMENT_BID_LOAD_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$2$1 */
    public static final class C57131 extends P32 implements Function2 {
        final /* synthetic */ DeferredAdPlayer.Stage $previous;
        int label;
        final /* synthetic */ DeferredAdPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57131(DeferredAdPlayer deferredAdPlayer, DeferredAdPlayer.Stage stage, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = deferredAdPlayer;
            this.$previous = stage;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C57131(this.this$0, this.$previous, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C57131) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            Object load;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                DeferredAdPlayer deferredAdPlayer = this.this$0;
                C8145t5 ad = ((DeferredAdPlayer.Stage.Selected) this.$previous).getAd();
                this.label = 1;
                load = deferredAdPlayer.load(ad, this);
                if (load == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeferredAdPlayer$prepare$2(DeferredAdPlayer deferredAdPlayer, DeferredAdPlayer.Stage stage, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = deferredAdPlayer;
        this.$previous = stage;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        DeferredAdPlayer$prepare$2 deferredAdPlayer$prepare$2 = new DeferredAdPlayer$prepare$2(this.this$0, this.$previous, interfaceC8489yF);
        deferredAdPlayer$prepare$2.L$0 = obj;
        return deferredAdPlayer$prepare$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((DeferredAdPlayer$prepare$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x002f, code lost:
    
        r5 = r4.this$0.loading;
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
            int r0 = r4.label
            if (r0 != 0) goto L3d
            p000.AbstractC13426uh0.m34954S(r5)
            java.lang.Object r5 = r4.L$0
            SG r5 = (p000.InterfaceC1218SG) r5
            com.unity3d.ads.adplayer.DeferredAdPlayer r0 = r4.this$0
            com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$2$1 r1 = new com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$2$1
            com.unity3d.ads.adplayer.DeferredAdPlayer$Stage r2 = r4.$previous
            r3 = 0
            r1.<init>(r0, r2, r3)
            r2 = 3
            zZ1 r5 = p000.AbstractC13263th0.m34687G(r5, r3, r3, r1, r2)
            com.unity3d.ads.adplayer.DeferredAdPlayer.access$setLoading$p(r0, r5)
            com.unity3d.ads.adplayer.DeferredAdPlayer r5 = r4.this$0
            W31 r5 = com.unity3d.ads.adplayer.DeferredAdPlayer.access$getStage$p(r5)
            g02 r5 = (p000.C11037g02) r5
            java.lang.Object r5 = r5.getValue()
            boolean r5 = r5 instanceof com.unity3d.ads.adplayer.DeferredAdPlayer.Stage.Destroyed
            if (r5 == 0) goto L3a
            com.unity3d.ads.adplayer.DeferredAdPlayer r5 = r4.this$0
            ZA0 r5 = com.unity3d.ads.adplayer.DeferredAdPlayer.access$getLoading$p(r5)
            if (r5 == 0) goto L3a
            r5.mo8854c(r3)
        L3a:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        L3d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DeferredAdPlayer$prepare$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
