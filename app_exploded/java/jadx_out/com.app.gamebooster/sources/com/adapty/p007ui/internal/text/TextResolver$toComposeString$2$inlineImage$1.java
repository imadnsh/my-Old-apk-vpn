package com.adapty.p007ui.internal.text;

import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.foundation.layout.FillElement;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0262Dz;
import p000.AbstractC10379bz0;
import p000.C1739aF;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.InterfaceC1537XB;
import p000.InterfaceC9040He0;
import p000.InterfaceC9928Xq0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TextResolver$toComposeString$2$inlineImage$1 extends EI0 implements InterfaceC9040He0 {
    final /* synthetic */ AbstractC0262Dz $colorFilter;
    final /* synthetic */ InterfaceC9928Xq0 $imageBitmap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextResolver$toComposeString$2$inlineImage$1(InterfaceC9928Xq0 interfaceC9928Xq0, AbstractC0262Dz abstractC0262Dz) {
        super(3);
        this.$imageBitmap = interfaceC9928Xq0;
        this.$colorFilter = abstractC0262Dz;
    }

    @Override // p000.InterfaceC9040He0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((String) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(String str, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(str, "it");
        if ((i & 81) == 16) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        FillElement fillElement = AbstractC1783b.f20567c;
        C90.m1083e(this.$imageBitmap, fillElement, null, C1739aF.f19907b, this.$colorFilter, interfaceC1537XB, 25016, 168);
    }
}
