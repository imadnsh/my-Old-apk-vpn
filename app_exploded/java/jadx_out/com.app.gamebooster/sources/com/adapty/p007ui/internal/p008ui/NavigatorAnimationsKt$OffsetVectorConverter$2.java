package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.attributes.DpOffset;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC7902pd;
import p000.C7687md;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lpd;", "it", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "invoke", "(Lpd;)Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NavigatorAnimationsKt$OffsetVectorConverter$2 extends EI0 implements Function1 {
    public static final NavigatorAnimationsKt$OffsetVectorConverter$2 INSTANCE = new NavigatorAnimationsKt$OffsetVectorConverter$2();

    public NavigatorAnimationsKt$OffsetVectorConverter$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final DpOffset invoke(AbstractC7902pd abstractC7902pd) {
        AbstractC10379bz0.m10865q(abstractC7902pd, "it");
        C7687md c7687md = (C7687md) abstractC7902pd;
        return new DpOffset(c7687md.f52609a, c7687md.f52610b);
    }
}
