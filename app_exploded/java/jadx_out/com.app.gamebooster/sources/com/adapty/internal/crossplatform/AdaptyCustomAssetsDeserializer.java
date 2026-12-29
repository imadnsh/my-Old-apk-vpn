package com.adapty.internal.crossplatform;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.MB0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyCustomAssetsDeserializer;", "LMB0;", "Lcom/adapty/ui/AdaptyCustomAssets;", "<init>", "()V", "LPB0;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "LLB0;", "context", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/ui/AdaptyCustomAssets;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AdaptyCustomAssetsDeserializer implements MB0 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025 A[SYNTHETIC] */
    @Override // p000.MB0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.adapty.p007ui.AdaptyCustomAssets deserialize(p000.PB0 r6, java.lang.reflect.Type r7, p000.LB0 r8) {
        /*
            r5 = this;
            java.lang.String r0 = "json"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            java.lang.String r0 = "typeOfT"
            p000.AbstractC10379bz0.m10865q(r7, r0)
            java.lang.String r7 = "context"
            p000.AbstractC10379bz0.m10865q(r8, r7)
            boolean r7 = r6 instanceof p000.C14167zB0
            r0 = 0
            if (r7 == 0) goto L17
            zB0 r6 = (p000.C14167zB0) r6
            goto L18
        L17:
            r6 = r0
        L18:
            if (r6 == 0) goto L81
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r6 = r6.f61712a
            java.util.Iterator r6 = r6.iterator()
        L25:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L6d
            java.lang.Object r1 = r6.next()
            PB0 r1 = (p000.PB0) r1
            boolean r2 = r1 instanceof p000.C11071gC0
            if (r2 != 0) goto L37
        L35:
            r3 = r0
            goto L67
        L37:
            r2 = r1
            gC0 r2 = (p000.C11071gC0) r2     // Catch: java.lang.Throwable -> L45
            java.lang.String r3 = "id"
            lC0 r2 = r2.m29756w(r3)     // Catch: java.lang.Throwable -> L45
            java.lang.String r2 = r2.mo5561n()     // Catch: java.lang.Throwable -> L45
            goto L4a
        L45:
            r2 = move-exception
            iI1 r2 = p000.AbstractC13426uh0.m34972o(r2)
        L4a:
            boolean r3 = r2 instanceof p000.C11411iI1
            if (r3 == 0) goto L4f
            r2 = r0
        L4f:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L54
            goto L35
        L54:
            java.lang.Class<com.adapty.ui.AdaptyCustomAsset> r3 = com.adapty.p007ui.AdaptyCustomAsset.class
            r4 = r8
            GU1 r4 = (p000.GU1) r4
            java.lang.Object r1 = r4.m2632b(r1, r3)
            com.adapty.ui.AdaptyCustomAsset r1 = (com.adapty.p007ui.AdaptyCustomAsset) r1
            if (r1 != 0) goto L62
            goto L35
        L62:
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r1)
        L67:
            if (r3 == 0) goto L25
            r7.add(r3)
            goto L25
        L6d:
            boolean r6 = r7.isEmpty()
            if (r6 != 0) goto L7e
            com.adapty.ui.AdaptyCustomAssets$Companion r6 = com.adapty.p007ui.AdaptyCustomAssets.INSTANCE
            java.util.Map r7 = p000.AbstractC10949fW0.m29447t0(r7)
            com.adapty.ui.AdaptyCustomAssets r6 = r6.m11235of(r7)
            goto L80
        L7e:
            com.adapty.ui.AdaptyCustomAssets r6 = com.adapty.p007ui.AdaptyCustomAssets.Empty
        L80:
            return r6
        L81:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyCustomAssetsDeserializer.deserialize(PB0, java.lang.reflect.Type, LB0):com.adapty.ui.AdaptyCustomAssets");
    }
}
