package com.adapty.p007ui.internal.p008ui.element;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC10674do1;
import p000.AbstractC10837eo1;
import p000.AbstractC13471uw0;
import p000.AbstractC8158tE;
import p000.C10987fk0;
import p000.C13157t00;
import p000.C7945qE;
import p000.EI0;
import p000.EnumC10270bJ0;
import p000.InterfaceC11440iX0;
import p000.InterfaceC12420oX0;
import p000.InterfaceC12584pX0;
import p000.InterfaceC7869p7;
import p000.InterfaceC9040He0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m32050d2 = {"LpX0;", "LiX0;", "measurable", "LqE;", "constraints", "LoX0;", "invoke-3p2s80s", "(LpX0;LiX0;J)LoX0;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VideoElementKt$videoAspectLayout$1 extends EI0 implements InterfaceC9040He0 {
    final /* synthetic */ InterfaceC7869p7 $alignment;
    final /* synthetic */ boolean $cover;
    final /* synthetic */ EnumC10270bJ0 $layoutDirection;
    final /* synthetic */ float $ratio;

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"Ldo1;", "LTi2;", "invoke", "(Ldo1;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.internal.ui.element.VideoElementKt$videoAspectLayout$1$1 */
    public static final class C23121 extends EI0 implements Function1 {
        final /* synthetic */ InterfaceC7869p7 $alignment;
        final /* synthetic */ EnumC10270bJ0 $layoutDirection;
        final /* synthetic */ int $outHeight;
        final /* synthetic */ int $outWidth;
        final /* synthetic */ AbstractC10837eo1 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23121(AbstractC10837eo1 abstractC10837eo1, InterfaceC7869p7 interfaceC7869p7, int i, int i2, EnumC10270bJ0 enumC10270bJ0) {
            super(1);
            this.$placeable = abstractC10837eo1;
            this.$alignment = interfaceC7869p7;
            this.$outWidth = i;
            this.$outHeight = i2;
            this.$layoutDirection = enumC10270bJ0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AbstractC10674do1) obj);
            return Ti2.f14964a;
        }

        public final void invoke(AbstractC10674do1 abstractC10674do1) {
            AbstractC10379bz0.m10865q(abstractC10674do1, "$this$layout");
            AbstractC10674do1.m28912o(abstractC10674do1, this.$placeable, this.$alignment.mo312a((r0.f44409a << 32) | (r0.f44410b & 4294967295L), (this.$outHeight & 4294967295L) | (this.$outWidth << 32), this.$layoutDirection));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoElementKt$videoAspectLayout$1(float f, boolean z, InterfaceC7869p7 interfaceC7869p7, EnumC10270bJ0 enumC10270bJ0) {
        super(3);
        this.$ratio = f;
        this.$cover = z;
        this.$alignment = interfaceC7869p7;
        this.$layoutDirection = enumC10270bJ0;
    }

    @Override // p000.InterfaceC9040He0
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m36599invoke3p2s80s((InterfaceC12584pX0) obj, (InterfaceC11440iX0) obj2, ((C7945qE) obj3).f55405a);
    }

    /* renamed from: invoke-3p2s80s, reason: not valid java name */
    public final InterfaceC12420oX0 m36599invoke3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        int i;
        int i2;
        int m29576l0;
        AbstractC10379bz0.m10865q(interfaceC12584pX0, "$this$layout");
        AbstractC10379bz0.m10865q(interfaceC11440iX0, "measurable");
        boolean m33509d = C7945qE.m33509d(j);
        boolean m33508c = C7945qE.m33508c(j);
        int m33513h = C7945qE.m33513h(j);
        int m33512g = C7945qE.m33512g(j);
        if (m33509d && m33508c) {
            float f = this.$ratio;
            float f2 = m33513h / f;
            float f3 = m33512g;
            if (this.$cover == (f2 >= f3)) {
                m29576l0 = C10987fk0.m29576l0(f2);
                i2 = m29576l0;
                i = m33513h;
            } else {
                i = C10987fk0.m29576l0(f3 * f);
                i2 = m33512g;
            }
        } else if (m33509d) {
            m29576l0 = C10987fk0.m29576l0(m33513h / this.$ratio);
            i2 = m29576l0;
            i = m33513h;
        } else if (m33508c) {
            i = C10987fk0.m29576l0(m33512g * this.$ratio);
            i2 = m33512g;
        } else {
            i = 0;
            i2 = 0;
        }
        int m29587r = C10987fk0.m29587r(i, 0, 32766);
        int m29587r2 = C10987fk0.m29587r(i2, 0, 32766);
        if (!((m29587r2 >= 0) & (m29587r >= 0))) {
            AbstractC13471uw0.m35010a("width and height must be >= 0");
        }
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(AbstractC8158tE.m34618h(m29587r, m29587r, m29587r2, m29587r2));
        if (!m33509d) {
            m33513h = mo936P.f44409a;
        }
        int i3 = m33513h;
        if (!m33508c) {
            m33512g = mo936P.f44410b;
        }
        int i4 = m33512g;
        return interfaceC12584pX0.mo3059R(i3, i4, C13157t00.f57499a, new C23121(mo936P, this.$alignment, i3, i4, this.$layoutDirection));
    }
}
