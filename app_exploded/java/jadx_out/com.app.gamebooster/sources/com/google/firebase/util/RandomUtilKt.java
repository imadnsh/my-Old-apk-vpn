package com.google.firebase.util;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10541cy1;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC9327Mm1;
import p000.C10987fk0;
import p000.C8700Ax0;
import p000.C8754Bx0;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0006\u001a\u00020\u00038\u0002X\u0082T¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\b\u0010\t¨\u0006\n"}, m32050d2 = {"Lcy1;", "", "length", "", "nextAlphanumericString", "(Lcy1;I)Ljava/lang/String;", "ALPHANUMERIC_ALPHABET", "Ljava/lang/String;", "getALPHANUMERIC_ALPHABET$annotations", "()V", "com.google.firebase-firebase-common"}, m32051k = 2, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RandomUtilKt {
    private static final String ALPHANUMERIC_ALPHABET = "23456789abcdefghjkmnpqrstvwxyz";

    private static /* synthetic */ void getALPHANUMERIC_ALPHABET$annotations() {
    }

    public static final String nextAlphanumericString(AbstractC10541cy1 abstractC10541cy1, int i) {
        AbstractC10379bz0.m10865q(abstractC10541cy1, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "invalid length: ").toString());
        }
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, i);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29598w0, 10));
        C8700Ax0 it = m29598w0.iterator();
        while (it.f700c) {
            it.nextInt();
            arrayList.add(Character.valueOf(ALPHANUMERIC_ALPHABET.charAt(abstractC10541cy1.mo4228c(30))));
        }
        return AbstractC8207tz.m34802X0(arrayList, "", null, null, null, 62);
    }
}
