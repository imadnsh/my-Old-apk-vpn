package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC11621je0;
import p000.AbstractC13426uh0;
import p000.C6556fK;
import p000.EI0;
import p000.EnumC1281TG;
import p000.HN1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.ScreenLayoutsKt$observeScrollValue$2", m28806f = "ScreenLayouts.kt", m28807l = {516}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$observeScrollValue$2 extends P32 implements Function2 {
    final /* synthetic */ TwoWayBinding $binding;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ boolean $reverseScrolling;
    final /* synthetic */ NavigationEntry $screen;
    final /* synthetic */ HN1 $scrollState;
    int label;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.ScreenLayoutsKt$observeScrollValue$2$1 */
    public static final class C22661 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ boolean $reverseScrolling;
        final /* synthetic */ HN1 $scrollState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22661(HN1 hn1, boolean z) {
            super(0);
            this.$scrollState = hn1;
            this.$reverseScrolling = z;
        }

        @Override // p000.InterfaceC13254te0
        public final Float invoke() {
            float normalizedScrollValue;
            normalizedScrollValue = ScreenLayoutsKt.normalizedScrollValue(this.$scrollState, this.$reverseScrolling);
            return Float.valueOf(normalizedScrollValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$observeScrollValue$2(HN1 hn1, boolean z, Function1 function1, TwoWayBinding twoWayBinding, NavigationEntry navigationEntry, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$scrollState = hn1;
        this.$reverseScrolling = z;
        this.$dispatch = function1;
        this.$binding = twoWayBinding;
        this.$screen = navigationEntry;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new ScreenLayoutsKt$observeScrollValue$2(this.$scrollState, this.$reverseScrolling, this.$dispatch, this.$binding, this.$screen, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((ScreenLayoutsKt$observeScrollValue$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C6556fK m31659T = AbstractC11621je0.m31659T(new C22661(this.$scrollState, this.$reverseScrolling));
            final Function1 function1 = this.$dispatch;
            final TwoWayBinding twoWayBinding = this.$binding;
            final NavigationEntry navigationEntry = this.$screen;
            A90 a90 = new A90() { // from class: com.adapty.ui.internal.ui.ScreenLayoutsKt$observeScrollValue$2.2
                @Override // p000.A90
                public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC8489yF interfaceC8489yF) {
                    return emit(((Number) obj2).floatValue(), interfaceC8489yF);
                }

                public final Object emit(float f, InterfaceC8489yF interfaceC8489yF) {
                    Function1.this.invoke(new Message.ValueChanged(twoWayBinding, new Float(f), navigationEntry));
                    return Ti2.f14964a;
                }
            };
            this.label = 1;
            if (m31659T.collect(a90, this) == enumC1281TG) {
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
