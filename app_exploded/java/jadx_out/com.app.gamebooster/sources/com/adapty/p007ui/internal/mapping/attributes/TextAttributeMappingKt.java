package com.adapty.p007ui.internal.mapping.attributes;

import com.adapty.p007ui.internal.p008ui.attributes.TextAlign;
import com.unity3d.ads.BuildConfig;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¨\u0006\u0004"}, m32050d2 = {"toTextAlign", "Lcom/adapty/ui/internal/ui/attributes/TextAlign;", "", BuildConfig.FLAVOR, "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class TextAttributeMappingKt {
    public static final TextAlign toTextAlign(Object obj, TextAlign textAlign) {
        AbstractC10379bz0.m10865q(textAlign, BuildConfig.FLAVOR);
        return AbstractC10379bz0.m10859k(obj, "leading") ? TextAlign.START : AbstractC10379bz0.m10859k(obj, "left") ? TextAlign.LEFT : AbstractC10379bz0.m10859k(obj, "trailing") ? TextAlign.END : AbstractC10379bz0.m10859k(obj, "right") ? TextAlign.RIGHT : AbstractC10379bz0.m10859k(obj, "center") ? TextAlign.CENTER : AbstractC10379bz0.m10859k(obj, "justified") ? TextAlign.JUSTIFY : textAlign;
    }

    public static /* synthetic */ TextAlign toTextAlign$default(Object obj, TextAlign textAlign, int i, Object obj2) {
        if ((i & 1) != 0) {
            textAlign = TextAlign.START;
        }
        return toTextAlign(obj, textAlign);
    }
}
