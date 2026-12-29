package com.adapty.p007ui.internal.p008ui;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC10674do1;
import p000.AbstractC10837eo1;
import p000.AbstractC8158tE;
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
public final class ModifierKt$paddingAllowNegative$1 extends EI0 implements InterfaceC9040He0 {
    final /* synthetic */ float $bottom;
    final /* synthetic */ float $end;
    final /* synthetic */ float $start;
    final /* synthetic */ float $top;

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"Ldo1;", "LTi2;", "invoke", "(Ldo1;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.internal.ui.ModifierKt$paddingAllowNegative$1$1 */
    public static final class C22591 extends EI0 implements Function1 {

        /* renamed from: $l */
        final /* synthetic */ int f22883$l;
        final /* synthetic */ AbstractC10837eo1 $placeable;

        /* renamed from: $t */
        final /* synthetic */ int f22884$t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22591(AbstractC10837eo1 abstractC10837eo1, int i, int i2) {
            super(1);
            this.$placeable = abstractC10837eo1;
            this.f22883$l = i;
            this.f22884$t = i2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AbstractC10674do1) obj);
            return Ti2.f14964a;
        }

        public final void invoke(AbstractC10674do1 abstractC10674do1) {
            AbstractC10379bz0.m10865q(abstractC10674do1, "$this$layout");
            AbstractC10674do1.m28913q(abstractC10674do1, this.$placeable, this.f22883$l, this.f22884$t);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModifierKt$paddingAllowNegative$1(float f, float f2, float f3, float f4) {
        super(3);
        this.$start = f;
        this.$top = f2;
        this.$end = f3;
        this.$bottom = f4;
    }

    @Override // p000.InterfaceC9040He0
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m36511invoke3p2s80s((InterfaceC12584pX0) obj, (InterfaceC11440iX0) obj2, ((C7945qE) obj3).f55405a);
    }

    /* renamed from: invoke-3p2s80s, reason: not valid java name */
    public final InterfaceC12420oX0 m36511invoke3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        AbstractC10379bz0.m10865q(interfaceC12584pX0, "$this$layout");
        AbstractC10379bz0.m10865q(interfaceC11440iX0, "measurable");
        int mo1649G = interfaceC12584pX0.mo1649G(this.$start);
        int mo1649G2 = interfaceC12584pX0.mo1649G(this.$top);
        int mo1649G3 = interfaceC12584pX0.mo1649G(this.$end) + mo1649G;
        int mo1649G4 = interfaceC12584pX0.mo1649G(this.$bottom) + mo1649G2;
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(AbstractC8158tE.m34619i(-mo1649G3, -mo1649G4, j));
        return interfaceC12584pX0.mo3059R(AbstractC8158tE.m34617g(mo936P.f44409a + mo1649G3, j), AbstractC8158tE.m34616f(mo936P.f44410b + mo1649G4, j), C13157t00.f57499a, new C22591(mo936P, mo1649G, mo1649G2));
    }
}
