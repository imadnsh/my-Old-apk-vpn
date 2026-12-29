package com.unity3d.ads.adplayer;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1", m28806f = "DisplayRecoverer.kt", m28807l = {168}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/adplayer/DisplayMessage;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/adplayer/DisplayMessage;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DisplayRecoverer$attemptDisplayRecovery$confirmed$1 extends P32 implements Function2 {
    final /* synthetic */ Activity $foregrounded;
    int label;
    final /* synthetic */ DisplayRecoverer this$0;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1", m28806f = "DisplayRecoverer.kt", m28807l = {175, 180}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/adplayer/DisplayMessage;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/adplayer/DisplayMessage;"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1 */
    public static final class C57171 extends P32 implements Function2 {
        final /* synthetic */ Activity $foregrounded;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DisplayRecoverer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57171(DisplayRecoverer displayRecoverer, Activity activity, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = displayRecoverer;
            this.$foregrounded = activity;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C57171 c57171 = new C57171(this.this$0, this.$foregrounded, interfaceC8489yF);
            c57171.L$0 = obj;
            return c57171;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C57171) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
        
            if (r8 == r0) goto L20;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v7, types: [uQ] */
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
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                p000.AbstractC13426uh0.m34954S(r8)
                goto L60
            L11:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L19:
                java.lang.Object r1 = r7.L$0
                uQ r1 = (p000.InterfaceC8235uQ) r1
                p000.AbstractC13426uh0.m34954S(r8)
                goto L43
            L21:
                p000.AbstractC13426uh0.m34954S(r8)
                java.lang.Object r8 = r7.L$0
                SG r8 = (p000.InterfaceC1218SG) r8
                QA r1 = p000.C90.m1075a()
                com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1 r5 = new com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1
                com.unity3d.ads.adplayer.DisplayRecoverer r6 = r7.this$0
                r5.<init>(r1, r6, r4)
                vQ r8 = p000.AbstractC13263th0.m34710c(r8, r5)
                r7.L$0 = r8
                r7.label = r3
                java.lang.Object r1 = r1.m32633s(r7)
                if (r1 != r0) goto L42
                goto L5f
            L42:
                r1 = r8
            L43:
                com.unity3d.ads.adplayer.DisplayRecoverer r8 = r7.this$0
                android.app.Activity r3 = r7.$foregrounded
                java.lang.Object r8 = com.unity3d.ads.adplayer.DisplayRecoverer.m36804access$launchDisplayIoAF18A(r8, r3)
                boolean r8 = r8 instanceof p000.C11411iI1
                if (r8 == 0) goto L55
                nB0 r1 = (p000.C12209nB0) r1
                r1.mo8854c(r4)
                return r4
            L55:
                r7.L$0 = r4
                r7.label = r2
                java.lang.Object r8 = r1.mo5929G(r7)
                if (r8 != r0) goto L60
            L5f:
                return r0
            L60:
                com.unity3d.ads.adplayer.DisplayMessage r8 = (com.unity3d.ads.adplayer.DisplayMessage) r8
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1.C57171.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRecoverer$attemptDisplayRecovery$confirmed$1(DisplayRecoverer displayRecoverer, Activity activity, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = displayRecoverer;
        this.$foregrounded = activity;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new DisplayRecoverer$attemptDisplayRecovery$confirmed$1(this.this$0, this.$foregrounded, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((DisplayRecoverer$attemptDisplayRecovery$confirmed$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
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
        C57171 c57171 = new C57171(this.this$0, this.$foregrounded, null);
        this.label = 1;
        Object m8934m = AbstractC1676ZI.m8934m(c57171, this);
        return m8934m == enumC1281TG ? enumC1281TG : m8934m;
    }
}
