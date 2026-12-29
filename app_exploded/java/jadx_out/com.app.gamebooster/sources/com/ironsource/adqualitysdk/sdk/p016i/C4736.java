package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import p000.AbstractC8432xM;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.וֹ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4736 {

    /* renamed from: ｋ */
    public final long f34048;

    /* renamed from: ﾇ */
    public final byte[] f34049;

    /* renamed from: ﾒ */
    public final String f34050;

    public C4736(String str, byte[] bArr, long j) {
        this.f34050 = str;
        this.f34049 = bArr;
        this.f34048 = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4736) {
            return this.f34050.equals(((C4736) obj).f34050);
        }
        return false;
    }

    public final int hashCode() {
        return this.f34050.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("zpic6SqYWn/5jp71IIVVXvmMmPk8n2dIodo=\n", "nP3tnE/rLiw=\n"));
        sb.append(this.f34050);
        sb.append('\'');
        sb.append(StringFog.decrypt("LIJrRTEqqSY=\n", "AKIAIEhjzRs=\n"));
        sb.append(1);
        sb.append(StringFog.decrypt("EfUOGl/xUT5PuEM=\n", "PdV+dj6FN1E=\n"));
        sb.append(2);
        sb.append(StringFog.decrypt("v97uibvL0Aj3v/m2rZc=\n", "k/6N+96qpG0=\n"));
        return AbstractC8432xM.m35721g(sb, this.f34048, '}');
    }
}
