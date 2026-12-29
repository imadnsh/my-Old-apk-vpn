package com.adapty.p007ui.internal.p008ui;

import com.unity3d.services.UnityAdsConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC10674do1;
import p000.AbstractC10837eo1;
import p000.C13157t00;
import p000.C7945qE;
import p000.EI0;
import p000.InterfaceC11440iX0;
import p000.InterfaceC12420oX0;
import p000.InterfaceC12584pX0;
import p000.InterfaceC9040He0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m32050d2 = {"LpX0;", "LiX0;", "measurable", "LqE;", "constraints", "LoX0;", "invoke-3p2s80s", "(LpX0;LiX0;J)LoX0;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ModifierKt$fillBoundedHeightOrIntrinsic$1 extends EI0 implements InterfaceC9040He0 {
    public static final ModifierKt$fillBoundedHeightOrIntrinsic$1 INSTANCE = new ModifierKt$fillBoundedHeightOrIntrinsic$1();

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"Ldo1;", "LTi2;", "invoke", "(Ldo1;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.internal.ui.ModifierKt$fillBoundedHeightOrIntrinsic$1$1 */
    public static final class C22571 extends EI0 implements Function1 {
        final /* synthetic */ AbstractC10837eo1 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22571(AbstractC10837eo1 abstractC10837eo1) {
            super(1);
            this.$placeable = abstractC10837eo1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AbstractC10674do1) obj);
            return Ti2.f14964a;
        }

        public final void invoke(AbstractC10674do1 abstractC10674do1) {
            AbstractC10379bz0.m10865q(abstractC10674do1, "$this$layout");
            abstractC10674do1.m28918k(this.$placeable, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }

    public ModifierKt$fillBoundedHeightOrIntrinsic$1() {
        super(3);
    }

    @Override // p000.InterfaceC9040He0
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m36508invoke3p2s80s((InterfaceC12584pX0) obj, (InterfaceC11440iX0) obj2, ((C7945qE) obj3).f55405a);
    }

    /* renamed from: invoke-3p2s80s, reason: not valid java name */
    public final InterfaceC12420oX0 m36508invoke3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        Integer num;
        AbstractC10379bz0.m10865q(interfaceC12584pX0, "$this$layout");
        AbstractC10379bz0.m10865q(interfaceC11440iX0, "measurable");
        if (C7945qE.m33508c(j)) {
            num = Integer.valueOf(C7945qE.m33512g(j));
        } else {
            try {
                num = Integer.valueOf(interfaceC11440iX0.mo932E(C7945qE.m33513h(j)));
            } catch (IllegalStateException unused) {
                num = null;
            }
        }
        AbstractC10837eo1 mo936P = num != null ? interfaceC11440iX0.mo936P(C7945qE.m33506a(j, 0, 0, num.intValue(), num.intValue(), 3)) : interfaceC11440iX0.mo936P(j);
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C22571(mo936P));
    }
}
