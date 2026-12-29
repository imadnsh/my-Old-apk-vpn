package io.sentry.android.replay;

import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.GD0;

/* renamed from: io.sentry.android.replay.y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7115y {

    /* renamed from: a */
    public final int f48567a;

    /* renamed from: b */
    public final int f48568b;

    /* renamed from: c */
    public final float f48569c;

    /* renamed from: d */
    public final float f48570d;

    /* renamed from: e */
    public final int f48571e;

    /* renamed from: f */
    public final int f48572f;

    public C7115y(int i, int i2, float f, float f2, int i3, int i4) {
        this.f48567a = i;
        this.f48568b = i2;
        this.f48569c = f;
        this.f48570d = f2;
        this.f48571e = i3;
        this.f48572f = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7115y)) {
            return false;
        }
        C7115y c7115y = (C7115y) obj;
        return this.f48567a == c7115y.f48567a && this.f48568b == c7115y.f48568b && Float.compare(this.f48569c, c7115y.f48569c) == 0 && Float.compare(this.f48570d, c7115y.f48570d) == 0 && this.f48571e == c7115y.f48571e && this.f48572f == c7115y.f48572f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f48572f) + GD0.m2519a(this.f48571e, AbstractC8432xM.m35716b(this.f48570d, AbstractC8432xM.m35716b(this.f48569c, GD0.m2519a(this.f48568b, Integer.hashCode(this.f48567a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenshotRecorderConfig(recordingWidth=");
        sb.append(this.f48567a);
        sb.append(", recordingHeight=");
        sb.append(this.f48568b);
        sb.append(", scaleFactorX=");
        sb.append(this.f48569c);
        sb.append(", scaleFactorY=");
        sb.append(this.f48570d);
        sb.append(", frameRate=");
        sb.append(this.f48571e);
        sb.append(", bitRate=");
        return AbstractC8323vk.m35204o(sb, this.f48572f, ')');
    }
}
