package com.adapty.p007ui.internal.p008ui.element;

import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C6548fC;
import p000.EI0;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC9040He0;
import p000.Ti2;
import p000.V82;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LkK1;", "LTi2;", "invoke", "(LkK1;LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* renamed from: com.adapty.ui.internal.ui.element.ComposableSingletons$DateTimePickerElementKt$lambda-2$1, reason: invalid class name */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ComposableSingletons$DateTimePickerElementKt$lambda2$1 extends EI0 implements InterfaceC9040He0 {
    public static final ComposableSingletons$DateTimePickerElementKt$lambda2$1 INSTANCE = new ComposableSingletons$DateTimePickerElementKt$lambda2$1();

    public ComposableSingletons$DateTimePickerElementKt$lambda2$1() {
        super(3);
    }

    @Override // p000.InterfaceC9040He0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((InterfaceC11741kK1) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC11741kK1 interfaceC11741kK1, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11741kK1, "$this$TextButton");
        if ((i & 81) == 16) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        V82.m7584b("Cancel", null, 0L, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, null, interfaceC1537XB, 6, 0, 131070);
    }
}
