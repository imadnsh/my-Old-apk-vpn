package com.adapty.p007ui.internal.text;

import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.script.StateHandlerKt;
import com.adapty.p007ui.internal.text.TagValueSource;
import com.adapty.p007ui.internal.utils.Binding;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.C6548fC;
import p000.InterfaceC1537XB;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagValueSource;", "", "resolve", "(Lcom/adapty/ui/internal/text/TagValueSource;LXB;I)Ljava/lang/Object;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class TagValueSourceKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object resolve(TagValueSource tagValueSource, InterfaceC1537XB interfaceC1537XB, int i) {
        Object obj;
        AbstractC10379bz0.m10865q(tagValueSource, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1315693080);
        if (tagValueSource instanceof TagValueSource.Literal) {
            obj = ((TagValueSource.Literal) tagValueSource).getValue();
        } else {
            if (!(tagValueSource instanceof TagValueSource.Binding)) {
                throw new NoWhenBranchMatchedException();
            }
            obj = StateHandlerKt.get(CompositionLocalUtilsKt.resolveState(c6548fC, 0), (Binding) tagValueSource, c6548fC, 0);
        }
        c6548fC.m29367p(false);
        return obj;
    }
}
