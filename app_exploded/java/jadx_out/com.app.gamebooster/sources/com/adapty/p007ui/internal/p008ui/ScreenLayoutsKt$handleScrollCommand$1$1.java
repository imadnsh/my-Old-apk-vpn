package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.ScrollCommand;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EI0;
import p000.EnumC1281TG;
import p000.HN1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.ScreenLayoutsKt$handleScrollCommand$1$1", m28806f = "ScreenLayouts.kt", m28807l = {495, 496, 498}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$handleScrollCommand$1$1 extends P32 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ String $kind;
    final /* synthetic */ boolean $reverseScrolling;
    final /* synthetic */ NavigationEntry $screenInstance;
    final /* synthetic */ ScrollCommand $scrollCommand;
    final /* synthetic */ HN1 $scrollState;
    int label;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.ScreenLayoutsKt$handleScrollCommand$1$1$1 */
    public static final class C22641 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ HN1 $scrollState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22641(HN1 hn1) {
            super(0);
            this.$scrollState = hn1;
        }

        @Override // p000.InterfaceC13254te0
        public final Integer invoke() {
            return Integer.valueOf(this.$scrollState.f5683e.m4510h());
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.ScreenLayoutsKt$handleScrollCommand$1$1$2", m28806f = "ScreenLayouts.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.ScreenLayoutsKt$handleScrollCommand$1$1$2 */
    public static final class C22652 extends P32 implements Function2 {
        /* synthetic */ int I$0;
        int label;

        public C22652(InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C22652 c22652 = new C22652(interfaceC8489yF);
            c22652.I$0 = ((Number) obj).intValue();
            return c22652;
        }

        public final Object invoke(int i, InterfaceC8489yF interfaceC8489yF) {
            return ((C22652) create(Integer.valueOf(i), interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            int i = this.I$0;
            return Boolean.valueOf(i != Integer.MAX_VALUE && i > 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), (InterfaceC8489yF) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$handleScrollCommand$1$1(ScrollCommand scrollCommand, NavigationEntry navigationEntry, String str, boolean z, HN1 hn1, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$scrollCommand = scrollCommand;
        this.$screenInstance = navigationEntry;
        this.$kind = str;
        this.$reverseScrolling = z;
        this.$scrollState = hn1;
        this.$dispatch = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new ScreenLayoutsKt$handleScrollCommand$1$1(this.$scrollCommand, this.$screenInstance, this.$kind, this.$reverseScrolling, this.$scrollState, this.$dispatch, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((ScreenLayoutsKt$handleScrollCommand$1$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0094, code lost:
    
        if (p000.HN1.m3080f(r8, r1, r7) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        if (p000.C90.m1052D(r8, r1, r7) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009f, code lost:
    
        if (p000.HN1.m3080f(r8, 0, r7) == r0) goto L39;
     */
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
            r2 = 3
            r3 = 2
            r4 = 1
            Ti2 r5 = p000.Ti2.f14964a
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1f
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            goto L1a
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            p000.AbstractC13426uh0.m34954S(r8)
            goto La2
        L1f:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L86
        L23:
            p000.AbstractC13426uh0.m34954S(r8)
            com.adapty.ui.internal.store.ScrollCommand r8 = r7.$scrollCommand
            if (r8 != 0) goto L2c
            goto La9
        L2c:
            java.lang.String r1 = r8.getInstanceId()
            com.adapty.ui.internal.ui.NavigationEntry r6 = r7.$screenInstance
            java.lang.String r6 = r6.getScreenInstanceId()
            boolean r1 = p000.AbstractC10379bz0.m10859k(r1, r6)
            if (r1 != 0) goto L3e
            goto La9
        L3e:
            java.lang.String r1 = r8.getKind()
            java.lang.String r6 = r7.$kind
            boolean r1 = p000.AbstractC10379bz0.m10859k(r1, r6)
            if (r1 != 0) goto L4b
            goto La9
        L4b:
            java.lang.String r8 = r8.getValue()
            java.lang.String r1 = "start"
            boolean r1 = p000.AbstractC10379bz0.m10859k(r8, r1)
            r6 = 0
            if (r1 == 0) goto L5b
            boolean r8 = r7.$reverseScrolling
            goto L6a
        L5b:
            java.lang.String r1 = "end"
            boolean r8 = p000.AbstractC10379bz0.m10859k(r8, r1)
            if (r8 == 0) goto La9
            boolean r8 = r7.$reverseScrolling
            if (r8 != 0) goto L69
            r8 = r4
            goto L6a
        L69:
            r8 = r6
        L6a:
            if (r8 == 0) goto L97
            com.adapty.ui.internal.ui.ScreenLayoutsKt$handleScrollCommand$1$1$1 r8 = new com.adapty.ui.internal.ui.ScreenLayoutsKt$handleScrollCommand$1$1$1
            HN1 r1 = r7.$scrollState
            r8.<init>(r1)
            fK r8 = p000.AbstractC11621je0.m31659T(r8)
            com.adapty.ui.internal.ui.ScreenLayoutsKt$handleScrollCommand$1$1$2 r1 = new com.adapty.ui.internal.ui.ScreenLayoutsKt$handleScrollCommand$1$1$2
            r2 = 0
            r1.<init>(r2)
            r7.label = r4
            java.lang.Object r8 = p000.C90.m1052D(r8, r1, r7)
            if (r8 != r0) goto L86
            goto La1
        L86:
            HN1 r8 = r7.$scrollState
            Ll1 r1 = r8.f5683e
            int r1 = r1.m4510h()
            r7.label = r3
            java.lang.Object r8 = p000.HN1.m3080f(r8, r1, r7)
            if (r8 != r0) goto La2
            goto La1
        L97:
            HN1 r8 = r7.$scrollState
            r7.label = r2
            java.lang.Object r8 = p000.HN1.m3080f(r8, r6, r7)
            if (r8 != r0) goto La2
        La1:
            return r0
        La2:
            kotlin.jvm.functions.Function1 r8 = r7.$dispatch
            com.adapty.ui.internal.store.Message$ScrollCommandConsumed r0 = com.adapty.ui.internal.store.Message.ScrollCommandConsumed.INSTANCE
            r8.invoke(r0)
        La9:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.ScreenLayoutsKt$handleScrollCommand$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
