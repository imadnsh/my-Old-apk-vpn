package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Util;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.math.BigInteger;

/* renamed from: jP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7468jP implements VO1 {

    /* renamed from: a */
    public final /* synthetic */ C7532kP f49985a;

    public C7468jP(C7532kP c7532kP) {
        this.f49985a = c7532kP;
    }

    @Override // p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        C7532kP c7532kP = this.f49985a;
        long j2 = (c7532kP.f50806d.f45348i * j) / C1848C.MICROS_PER_SECOND;
        long j3 = c7532kP.f50804b;
        BigInteger valueOf = BigInteger.valueOf(j2);
        long j4 = c7532kP.f50805c;
        XO1 xo1 = new XO1(j, Util.constrainValue((valueOf.multiply(BigInteger.valueOf(j4 - j3)).divide(BigInteger.valueOf(c7532kP.f50808f)).longValue() + j3) - DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, c7532kP.f50804b, j4 - 1));
        return new UO1(xo1, xo1);
    }

    @Override // p000.VO1
    /* renamed from: g */
    public final boolean mo384g() {
        return true;
    }

    @Override // p000.VO1
    /* renamed from: k */
    public final long mo385k() {
        return (this.f49985a.f50808f * C1848C.MICROS_PER_SECOND) / r0.f50806d.f45348i;
    }
}
