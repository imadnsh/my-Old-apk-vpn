package p000;

import androidx.media3.common.PlaybackException;
import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: iM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6754iM extends AbstractC1500Wc {

    /* renamed from: e */
    public double f47075e;

    /* renamed from: f */
    public double f47076f;

    /* renamed from: g */
    public long f47077g;

    /* renamed from: h */
    public double f47078h;

    /* renamed from: i */
    public double f47079i;

    /* renamed from: j */
    public int f47080j;

    /* renamed from: k */
    public int f47081k;

    @Override // p000.AbstractC1500Wc
    /* renamed from: a */
    public final void mo3602a(ReadableMap readableMap) {
        AbstractC10379bz0.m10865q(readableMap, "config");
        this.f47075e = readableMap.getDouble("velocity");
        this.f47076f = readableMap.getDouble("deceleration");
        this.f47077g = -1L;
        this.f47078h = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f47079i = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        int i = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.f47080j = i;
        this.f47081k = 1;
        this.f17043a = i == 0;
    }

    @Override // p000.AbstractC1500Wc
    /* renamed from: b */
    public final void mo3603b(long j) {
        C13766wl2 c13766wl2 = this.f17044b;
        if (c13766wl2 == null) {
            throw new IllegalArgumentException("Animated value should not be null");
        }
        long j2 = j / PlaybackException.CUSTOM_ERROR_CODE_BASE;
        if (this.f47077g == -1) {
            this.f47077g = j2 - 16;
            double d = this.f47078h;
            if (d == this.f47079i) {
                this.f47078h = c13766wl2.f59943e;
            } else {
                c13766wl2.f59943e = d;
            }
            this.f47079i = c13766wl2.f59943e;
        }
        double d2 = this.f47078h;
        double d3 = this.f47075e;
        double d4 = 1;
        double d5 = this.f47076f;
        double exp = ((d4 - Math.exp((-(d4 - d5)) * (j2 - this.f47077g))) * (d3 / (d4 - d5))) + d2;
        if (Math.abs(this.f47079i - exp) < 0.1d) {
            int i = this.f47080j;
            if (i != -1 && this.f47081k >= i) {
                this.f17043a = true;
                return;
            } else {
                this.f47077g = -1L;
                this.f47081k++;
            }
        }
        this.f47079i = exp;
        c13766wl2.f59943e = exp;
    }
}
