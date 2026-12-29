package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.store.Message;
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
import p000.AbstractC9917Xk1;
import p000.C6556fK;
import p000.C90;
import p000.C9271Ll1;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1", m28806f = "PagerElement.kt", m28807l = {141}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$renderPagerInternal$1$1 extends P32 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ AbstractC9917Xk1 $pagerState;
    final /* synthetic */ NavigationEntry $screen;
    int label;
    final /* synthetic */ PagerElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$1 */
    public static final class C22921 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ AbstractC9917Xk1 $pagerState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22921(AbstractC9917Xk1 abstractC9917Xk1) {
            super(0);
            this.$pagerState = abstractC9917Xk1;
        }

        @Override // p000.InterfaceC13254te0
        public final Pair<Integer, Boolean> invoke() {
            return new Pair<>(Integer.valueOf(((C9271Ll1) this.$pagerState.f17952d.f49898c).m4510h()), Boolean.valueOf(this.$pagerState.f17959k.mo2271a()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerElement$renderPagerInternal$1$1(AbstractC9917Xk1 abstractC9917Xk1, Function1 function1, PagerElement pagerElement, NavigationEntry navigationEntry, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$pagerState = abstractC9917Xk1;
        this.$dispatch = function1;
        this.this$0 = pagerElement;
        this.$screen = navigationEntry;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new PagerElement$renderPagerInternal$1$1(this.$pagerState, this.$dispatch, this.this$0, this.$screen, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((PagerElement$renderPagerInternal$1$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            final C6556fK m31659T = AbstractC11621je0.m31659T(new C22921(this.$pagerState));
            final InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$filter$1

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                /* renamed from: com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements A90 {
                    final /* synthetic */ A90 $this_unsafeFlow;

                    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$filter$1$2", m28806f = "PagerElement.kt", m28807l = {223}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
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
                    public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.adapty.p007ui.internal.p008ui.element.C2290xaaace1d7.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.adapty.p007ui.internal.p008ui.element.C2290xaaace1d7.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$filter$1$2$1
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
                        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.C2290xaaace1d7.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            };
            InterfaceC13999y90 m1108u = C90.m1108u(new InterfaceC13999y90() { // from class: com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$map$1

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                /* renamed from: com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements A90 {
                    final /* synthetic */ A90 $this_unsafeFlow;

                    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$map$1$2", m28806f = "PagerElement.kt", m28807l = {223}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                    public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.adapty.p007ui.internal.p008ui.element.C2291x9fa91457.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.adapty.p007ui.internal.p008ui.element.C2291x9fa91457.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1$invokeSuspend$$inlined$map$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            TG r1 = p000.EnumC1281TG.f14601a
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L2f
                            if (r2 != r3) goto L27
                            p000.AbstractC13426uh0.m34954S(r6)
                            goto L4c
                        L27:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L2f:
                            p000.AbstractC13426uh0.m34954S(r6)
                            A90 r6 = r4.$this_unsafeFlow
                            kotlin.Pair r5 = (kotlin.Pair) r5
                            java.lang.Object r5 = r5.f51157a
                            java.lang.Number r5 = (java.lang.Number) r5
                            int r5 = r5.intValue()
                            java.lang.Integer r2 = new java.lang.Integer
                            r2.<init>(r5)
                            r0.label = r3
                            java.lang.Object r5 = r6.emit(r2, r0)
                            if (r5 != r1) goto L4c
                            return r1
                        L4c:
                            Ti2 r5 = p000.Ti2.f14964a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.C2291x9fa91457.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            });
            final Function1 function1 = this.$dispatch;
            final PagerElement pagerElement = this.this$0;
            final NavigationEntry navigationEntry = this.$screen;
            A90 a90 = new A90() { // from class: com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$1$1.4
                @Override // p000.A90
                public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC8489yF interfaceC8489yF) {
                    return emit(((Number) obj2).intValue(), interfaceC8489yF);
                }

                public final Object emit(int i2, InterfaceC8489yF interfaceC8489yF) {
                    Function1.this.invoke(new Message.ValueChanged(pagerElement.getPageIndex(), new Integer(i2), navigationEntry));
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
