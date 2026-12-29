package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.attributes.DpOffset;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC7902pd;
import p000.C7687md;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "it", "Lpd;", "invoke", "(Lcom/adapty/ui/internal/ui/attributes/DpOffset;)Lpd;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NavigatorAnimationsKt$OffsetVectorConverter$1 extends EI0 implements Function1 {
    public static final NavigatorAnimationsKt$OffsetVectorConverter$1 INSTANCE = new NavigatorAnimationsKt$OffsetVectorConverter$1();

    public NavigatorAnimationsKt$OffsetVectorConverter$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final AbstractC7902pd invoke(DpOffset dpOffset) {
        AbstractC10379bz0.m10865q(dpOffset, "it");
        return new C7687md(dpOffset.getY(), dpOffset.getX());
    }
}
