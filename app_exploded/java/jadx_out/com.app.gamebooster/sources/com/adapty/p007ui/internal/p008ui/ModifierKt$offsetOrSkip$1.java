package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.attributes.DpOffset;
import com.adapty.p007ui.internal.p008ui.element.OffsetProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C14125yx0;
import p000.EI0;
import p000.InterfaceC2015cR;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LcR;", "Lyx0;", "invoke-Bjo55l4", "(LcR;)J", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ModifierKt$offsetOrSkip$1 extends EI0 implements Function1 {
    final /* synthetic */ OffsetProvider $offsetProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModifierKt$offsetOrSkip$1(OffsetProvider offsetProvider) {
        super(1);
        this.$offsetProvider = offsetProvider;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        return new C14125yx0(m36510invokeBjo55l4((InterfaceC2015cR) obj));
    }

    /* renamed from: invoke-Bjo55l4, reason: not valid java name */
    public final long m36510invokeBjo55l4(InterfaceC2015cR interfaceC2015cR) {
        AbstractC10379bz0.m10865q(interfaceC2015cR, "$this$offset");
        return (interfaceC2015cR.mo1649G(((DpOffset) this.$offsetProvider.getOffset().getValue()).getX()) << 32) | (interfaceC2015cR.mo1649G(((DpOffset) this.$offsetProvider.getOffset().getValue()).getY()) & 4294967295L);
    }
}
