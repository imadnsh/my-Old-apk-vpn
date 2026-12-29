package p000;

import androidx.media3.common.PlaybackException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: Od0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9416Od0 extends AbstractC1500Wc {

    /* renamed from: e */
    public long f11000e;

    /* renamed from: f */
    public double[] f11001f;

    /* renamed from: g */
    public double f11002g;

    /* renamed from: h */
    public double f11003h;

    /* renamed from: i */
    public int f11004i;

    /* renamed from: j */
    public int f11005j;

    /* renamed from: k */
    public int f11006k;

    @Override // p000.AbstractC1500Wc
    /* renamed from: a */
    public final void mo3602a(ReadableMap readableMap) {
        int size;
        AbstractC10379bz0.m10865q(readableMap, "config");
        ReadableArray array = readableMap.getArray("frames");
        if (array != null && this.f11001f.length != (size = array.size())) {
            double[] dArr = new double[size];
            for (int i = 0; i < size; i++) {
                dArr[i] = array.getDouble(i);
            }
            this.f11001f = dArr;
        }
        this.f11002g = (readableMap.hasKey("toValue") && readableMap.getType("toValue") == ReadableType.Number) ? readableMap.getDouble("toValue") : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        int i2 = (readableMap.hasKey("iterations") && readableMap.getType("iterations") == ReadableType.Number) ? readableMap.getInt("iterations") : 1;
        this.f11004i = i2;
        this.f11005j = 1;
        this.f17043a = i2 == 0;
        this.f11000e = -1L;
    }

    @Override // p000.AbstractC1500Wc
    /* renamed from: b */
    public final void mo3603b(long j) {
        double d;
        C13766wl2 c13766wl2 = this.f17044b;
        if (c13766wl2 == null) {
            throw new IllegalArgumentException("Animated value should not be null");
        }
        if (this.f11000e < 0) {
            this.f11000e = j;
            if (this.f11005j == 1) {
                this.f11003h = c13766wl2.f59943e;
            }
        }
        int round = (int) Math.round(((j - this.f11000e) / PlaybackException.CUSTOM_ERROR_CODE_BASE) / 16.666666666666668d);
        if (round < 0) {
            long j2 = this.f11000e;
            StringBuilder m4815v = AbstractC9327Mm1.m4815v(j, "Calculated frame index should never be lower than 0. Called with frameTimeNanos ", " and mStartFrameTimeNanos ");
            m4815v.append(j2);
            String sb = m4815v.toString();
            if (this.f11006k < 100) {
                AbstractC13498v50.m35073s("ReactNative", sb);
                this.f11006k++;
                return;
            }
            return;
        }
        if (this.f17043a) {
            return;
        }
        double[] dArr = this.f11001f;
        if (round >= dArr.length - 1) {
            int i = this.f11004i;
            if (i == -1 || this.f11005j < i) {
                double d2 = this.f11003h;
                d = ((this.f11002g - d2) * dArr[dArr.length - 1]) + d2;
                this.f11000e = -1L;
                this.f11005j++;
            } else {
                d = this.f11002g;
                this.f17043a = true;
            }
        } else {
            double d3 = this.f11003h;
            d = ((this.f11002g - d3) * dArr[round]) + d3;
        }
        c13766wl2.f59943e = d;
    }
}
