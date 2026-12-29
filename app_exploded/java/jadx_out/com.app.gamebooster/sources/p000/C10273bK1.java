package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* renamed from: bK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10273bK1 {

    /* renamed from: a */
    public int f21754a;

    /* renamed from: b */
    public float[] f21755b;

    /* renamed from: c */
    public int f21756c;

    /* renamed from: d */
    public boolean f21757d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C10273bK1.class != obj.getClass()) {
            return false;
        }
        C10273bK1 c10273bK1 = (C10273bK1) obj;
        if (this.f21756c == c10273bK1.f21756c && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && this.f21754a == c10273bK1.f21754a && this.f21757d == c10273bK1.f21757d) {
            return Arrays.equals(this.f21755b, c10273bK1.f21755b);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f21754a;
        int m4582A = (i != 0 ? AbstractC0804Lz.m4582A(i) : 0) * 961;
        float[] fArr = this.f21755b;
        return ((((m4582A + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.f21756c) * 28629151) + (this.f21757d ? 1 : 0);
    }
}
