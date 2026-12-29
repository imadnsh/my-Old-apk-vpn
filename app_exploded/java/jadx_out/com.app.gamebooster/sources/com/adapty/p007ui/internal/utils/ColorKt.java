package com.adapty.p007ui.internal.utils;

import android.graphics.Color;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.internal.p008ui.attributes.ComposeFill;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC1191Rq;
import p000.C1056Pq;
import p000.C8604zz;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\t\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\f\"\u0018\u0010\u0010\u001a\u00020\n*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0011"}, m32050d2 = {"", "", "parseColorInt", "(Ljava/lang/String;)I", "rgbaColorString", "rgbaToArgbStr", "(Ljava/lang/String;)Ljava/lang/String;", "LPq;", "Lzz;", C5126m4.i.f35949V, "LRq;", "color-4WTKRHQ", "(LPq;J)LRq;", "Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;", "getShader", "(Lcom/adapty/ui/internal/ui/attributes/ComposeFill$Color;)LRq;", "shader", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ColorKt {
    /* renamed from: color-4WTKRHQ, reason: not valid java name */
    public static final AbstractC1191Rq m36604color4WTKRHQ(C1056Pq c1056Pq, long j) {
        AbstractC10379bz0.m10865q(c1056Pq, "$this$color");
        return C1056Pq.m5714c(AbstractC1191Rq.Companion, Uv2.m7484S(new C8604zz(j), new C8604zz(j)));
    }

    public static final AbstractC1191Rq getShader(ComposeFill.Color color) {
        AbstractC10379bz0.m10865q(color, "<this>");
        return m36604color4WTKRHQ(AbstractC1191Rq.Companion, color.getColor());
    }

    public static final int parseColorInt(String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        try {
            if (str.length() == 9) {
                str = rgbaToArgbStr(str);
            }
            return Color.parseColor(str);
        } catch (Exception e) {
            throw LibraryGroupInternalsKt.adaptyError(e, "color value should be a valid #RRGGBB or #RRGGBBAA", AdaptyErrorCode.DECODING_FAILED);
        }
    }

    private static final String rgbaToArgbStr(String str) {
        char[] charArray = str.toCharArray();
        AbstractC10379bz0.m10864p(charArray, "toCharArray(...)");
        char c = charArray[7];
        char c2 = charArray[8];
        for (int i = 8; 2 < i; i--) {
            charArray[i] = charArray[i - 2];
        }
        charArray[1] = c;
        charArray[2] = c2;
        return new String(charArray);
    }
}
