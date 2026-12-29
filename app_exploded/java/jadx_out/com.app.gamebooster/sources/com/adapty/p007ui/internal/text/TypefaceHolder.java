package com.adapty.p007ui.internal.text;

import android.content.Context;
import android.graphics.Typeface;
import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC0000A;
import p000.AbstractC10379bz0;
import p000.AbstractC10490ch2;
import p000.AbstractC12776qh2;
import p000.AbstractC8207tz;
import p000.AbstractC8432xM;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0002J\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TypefaceHolder;", "", "()V", "typefaceCache", "", "", "Landroid/graphics/Typeface;", "getFontFromResOrNull", "context", "Landroid/content/Context;", "resourceIds", "", "getOrPut", "font", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TypefaceHolder {
    public static final TypefaceHolder INSTANCE = new TypefaceHolder();
    private static final Map<String, Typeface> typefaceCache = new LinkedHashMap();

    private TypefaceHolder() {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.graphics.Typeface getFontFromResOrNull(android.content.Context r13, java.lang.Iterable<java.lang.String> r14) {
        /*
            r12 = this;
            java.util.Iterator r14 = r14.iterator()
        L4:
            boolean r0 = r14.hasNext()
            r1 = 0
            if (r0 == 0) goto L51
            java.lang.Object r0 = r14.next()
            java.lang.String r0 = (java.lang.String) r0
            android.content.res.Resources r2 = r13.getResources()
            java.lang.String r3 = "font"
            java.lang.String r4 = r13.getPackageName()
            int r6 = r2.getIdentifier(r0, r3, r4)
            if (r6 == 0) goto L4
            java.lang.ThreadLocal r0 = p000.AbstractC10432cI1.f22371a     // Catch: java.lang.Throwable -> L3d
            boolean r0 = r13.isRestricted()     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L2c
            r5 = r13
            r13 = r1
            goto L44
        L2c:
            android.util.TypedValue r7 = new android.util.TypedValue     // Catch: java.lang.Throwable -> L3d
            r7.<init>()     // Catch: java.lang.Throwable -> L3d
            r10 = 0
            r11 = 0
            r8 = 0
            r9 = 0
            r5 = r13
            android.graphics.Typeface r13 = p000.AbstractC10432cI1.m11020a(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L3b
            goto L44
        L3b:
            r0 = move-exception
            goto L3f
        L3d:
            r0 = move-exception
            r5 = r13
        L3f:
            r13 = r0
            iI1 r13 = p000.AbstractC13426uh0.m34972o(r13)
        L44:
            boolean r0 = r13 instanceof p000.C11411iI1
            if (r0 == 0) goto L49
            goto L4a
        L49:
            r1 = r13
        L4a:
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L4f
            return r1
        L4f:
            r13 = r5
            goto L4
        L51:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.text.TypefaceHolder.getFontFromResOrNull(android.content.Context, java.lang.Iterable):android.graphics.Typeface");
    }

    public final Typeface getOrPut(Context context, AdaptyUI.FlowConfiguration.Asset.Font font) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(font, "font");
        String str = AbstractC8207tz.m34802X0(font.getResources$adapty_ui_release(), null, null, null, null, 63) + "-" + font.getFamilyName() + "-" + font.getWeight() + "-" + font.getIsItalic();
        Map<String, Typeface> map = typefaceCache;
        Typeface typeface = map.get(str);
        if (typeface == null) {
            Typeface fontFromResOrNull = INSTANCE.getFontFromResOrNull(context, font.getResources$adapty_ui_release());
            if (fontFromResOrNull == null) {
                String familyName = font.getFamilyName();
                Locale locale = Locale.ENGLISH;
                fontFromResOrNull = Typeface.create(AbstractC8432xM.m35723i(locale, "ENGLISH", familyName, locale, "toLowerCase(...)"), 0);
            }
            int weight = font.getWeight();
            boolean isItalic = font.getIsItalic();
            AbstractC0000A abstractC0000A = AbstractC10490ch2.f22711a;
            AbstractC12776qh2.m33652o(weight, 1, 1000, "weight");
            if (fontFromResOrNull == null) {
                fontFromResOrNull = Typeface.DEFAULT;
            }
            typeface = AbstractC10490ch2.f22711a.mo3A0(context, fontFromResOrNull, weight, isItalic);
            AbstractC10379bz0.m10864p(typeface, "create(\n                …nt.isItalic\n            )");
            map.put(str, typeface);
        }
        return typeface;
    }
}
