package com.adapty.p007ui.internal.p008ui.element;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC11621je0;
import p000.AbstractC13426uh0;
import p000.C13866xM0;
import p000.C6556fK;
import p000.C90;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC10548d02;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1", m28806f = "WheelColumn.kt", m28807l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelColumnKt$WheelColumn$2$1 extends P32 implements Function2 {
    final /* synthetic */ InterfaceC10548d02 $centeredIndex$delegate;
    final /* synthetic */ InterfaceC10548d02 $labelsLastIndexState;
    final /* synthetic */ C13866xM0 $listState;
    final /* synthetic */ InterfaceC10548d02 $onSelectedIndexChangeState;
    final /* synthetic */ InterfaceC10548d02 $safeIndexState;
    int label;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$1 */
    public static final class C23151 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ InterfaceC10548d02 $centeredIndex$delegate;
        final /* synthetic */ C13866xM0 $listState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23151(C13866xM0 c13866xM0, InterfaceC10548d02 interfaceC10548d02) {
            super(0);
            this.$listState = c13866xM0;
            this.$centeredIndex$delegate = interfaceC10548d02;
        }

        @Override // p000.InterfaceC13254te0
        public final Pair<Integer, Boolean> invoke() {
            int WheelColumn_VED5Zb4$lambda$3;
            WheelColumn_VED5Zb4$lambda$3 = WheelColumnKt.WheelColumn_VED5Zb4$lambda$3(this.$centeredIndex$delegate);
            return new Pair<>(Integer.valueOf(WheelColumn_VED5Zb4$lambda$3), Boolean.valueOf(this.$listState.f60308i.mo2271a()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WheelColumnKt$WheelColumn$2$1(C13866xM0 c13866xM0, InterfaceC10548d02 interfaceC10548d02, InterfaceC10548d02 interfaceC10548d022, InterfaceC10548d02 interfaceC10548d023, InterfaceC10548d02 interfaceC10548d024, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$listState = c13866xM0;
        this.$centeredIndex$delegate = interfaceC10548d02;
        this.$labelsLastIndexState = interfaceC10548d022;
        this.$safeIndexState = interfaceC10548d023;
        this.$onSelectedIndexChangeState = interfaceC10548d024;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new WheelColumnKt$WheelColumn$2$1(this.$listState, this.$centeredIndex$delegate, this.$labelsLastIndexState, this.$safeIndexState, this.$onSelectedIndexChangeState, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((WheelColumnKt$WheelColumn$2$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            final C6556fK m31659T = AbstractC11621je0.m31659T(new C23151(this.$listState, this.$centeredIndex$delegate));
            final InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$filter$1

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                /* renamed from: com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$filter$1$2 */
                public static final class C23132<T> implements A90 {
                    final /* synthetic */ A90 $this_unsafeFlow;

                    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$filter$1$2", m28806f = "WheelColumn.kt", m28807l = {223}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends AbstractC0017AF {
                        Object L$0;
                        Object L$1;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                            super(interfaceC8489yF);
                        }

                        @Override // p000.AbstractC7556km
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C23132.this.emit(null, this);
                        }
                    }

                    public C23132(A90 a90) {
                        this.$this_unsafeFlow = a90;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                    @Override // p000.A90
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.adapty.p007ui.internal.p008ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$filter$1.C23132.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.adapty.p007ui.internal.p008ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$filter$1.C23132.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$filter$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            TG r1 = p000.EnumC1281TG.f14601a
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L2f
                            if (r2 != r3) goto L27
                            p000.AbstractC13426uh0.m34954S(r6)
                            goto L4a
                        L27:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L2f:
                            p000.AbstractC13426uh0.m34954S(r6)
                            A90 r6 = r4.$this_unsafeFlow
                            r2 = r5
                            kotlin.Pair r2 = (kotlin.Pair) r2
                            java.lang.Object r2 = r2.f51158b
                            java.lang.Boolean r2 = (java.lang.Boolean) r2
                            boolean r2 = r2.booleanValue()
                            if (r2 != 0) goto L4a
                            r0.label = r3
                            java.lang.Object r5 = r6.emit(r5, r0)
                            if (r5 != r1) goto L4a
                            return r1
                        L4a:
                            Ti2 r5 = p000.Ti2.f14964a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$filter$1.C23132.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new C23132(a90), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            };
            final InterfaceC10548d02 interfaceC10548d02 = this.$labelsLastIndexState;
            InterfaceC13999y90 m1108u = C90.m1108u(new InterfaceC13999y90() { // from class: com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$map$1

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                /* renamed from: com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$map$1$2 */
                public static final class C23142<T> implements A90 {
                    final /* synthetic */ InterfaceC10548d02 $labelsLastIndexState$inlined;
                    final /* synthetic */ A90 $this_unsafeFlow;

                    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$map$1$2", m28806f = "WheelColumn.kt", m28807l = {223}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                            return C23142.this.emit(null, this);
                        }
                    }

                    public C23142(A90 a90, InterfaceC10548d02 interfaceC10548d02) {
                        this.$this_unsafeFlow = a90;
                        this.$labelsLastIndexState$inlined = interfaceC10548d02;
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
                            boolean r0 = r7 instanceof com.adapty.p007ui.internal.p008ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$map$1.C23142.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r7
                            com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.adapty.p007ui.internal.p008ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$map$1.C23142.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$map$1$2$1
                            r0.<init>(r7)
                        L18:
                            java.lang.Object r7 = r0.result
                            TG r1 = p000.EnumC1281TG.f14601a
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L2f
                            if (r2 != r3) goto L27
                            p000.AbstractC13426uh0.m34954S(r7)
                            goto L5d
                        L27:
                            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            r6.<init>(r7)
                            throw r6
                        L2f:
                            p000.AbstractC13426uh0.m34954S(r7)
                            A90 r7 = r5.$this_unsafeFlow
                            kotlin.Pair r6 = (kotlin.Pair) r6
                            java.lang.Object r6 = r6.f51157a
                            java.lang.Number r6 = (java.lang.Number) r6
                            int r6 = r6.intValue()
                            d02 r2 = r5.$labelsLastIndexState$inlined
                            java.lang.Object r2 = r2.getValue()
                            java.lang.Number r2 = (java.lang.Number) r2
                            int r2 = r2.intValue()
                            r4 = 0
                            int r6 = p000.C10987fk0.m29587r(r6, r4, r2)
                            java.lang.Integer r2 = new java.lang.Integer
                            r2.<init>(r6)
                            r0.label = r3
                            java.lang.Object r6 = r7.emit(r2, r0)
                            if (r6 != r1) goto L5d
                            return r1
                        L5d:
                            Ti2 r6 = p000.Ti2.f14964a
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.WheelColumnKt$WheelColumn$2$1$invokeSuspend$$inlined$map$1.C23142.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new C23142(a90, interfaceC10548d02), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            });
            final InterfaceC10548d02 interfaceC10548d022 = this.$safeIndexState;
            final InterfaceC10548d02 interfaceC10548d023 = this.$onSelectedIndexChangeState;
            A90 a90 = new A90() { // from class: com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$2$1.4
                @Override // p000.A90
                public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC8489yF interfaceC8489yF) {
                    return emit(((Number) obj2).intValue(), interfaceC8489yF);
                }

                public final Object emit(int i2, InterfaceC8489yF interfaceC8489yF) {
                    if (i2 != ((Number) InterfaceC10548d02.this.getValue()).intValue()) {
                        ((Function1) interfaceC10548d023.getValue()).invoke(new Integer(i2));
                    }
                    return Ti2.f14964a;
                }
            };
            this.label = 1;
            if (m1108u.collect(a90, this) == enumC1281TG) {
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
