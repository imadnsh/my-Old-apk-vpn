package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.attributes.Point;
import com.adapty.p007ui.internal.p008ui.attributes.Scale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C7821od;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lod;", "it", "Lcom/adapty/ui/internal/ui/attributes/Scale;", "invoke", "(Lod;)Lcom/adapty/ui/internal/ui/attributes/Scale;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NavigatorAnimationsKt$ScaleVectorConverter$2 extends EI0 implements Function1 {
    public static final NavigatorAnimationsKt$ScaleVectorConverter$2 INSTANCE = new NavigatorAnimationsKt$ScaleVectorConverter$2();

    public NavigatorAnimationsKt$ScaleVectorConverter$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Scale invoke(C7821od c7821od) {
        AbstractC10379bz0.m10865q(c7821od, "it");
        return new Scale(new Point(c7821od.f54104a, c7821od.f54105b), new Point(c7821od.f54106c, c7821od.f54107d));
    }
}
