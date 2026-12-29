package p000;

import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Vc2 {

    /* renamed from: d */
    public static final Vc2 f16373d = new Vc2(new TrackGroup[0]);

    /* renamed from: e */
    public static final String f16374e = Util.intToStringMaxRadix(0);

    /* renamed from: a */
    public final int f16375a;

    /* renamed from: b */
    public final C11081gG1 f16376b;

    /* renamed from: c */
    public int f16377c;

    public Vc2(TrackGroup... trackGroupArr) {
        C11081gG1 m32844r = AbstractC12315ns0.m32844r(trackGroupArr);
        this.f16376b = m32844r;
        this.f16375a = trackGroupArr.length;
        int i = 0;
        while (i < m32844r.f45493d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < m32844r.f45493d; i3++) {
                if (((TrackGroup) m32844r.get(i)).equals(m32844r.get(i3))) {
                    Log.m10129e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    /* renamed from: a */
    public final TrackGroup m7690a(int i) {
        return (TrackGroup) this.f16376b.get(i);
    }

    /* renamed from: b */
    public final int m7691b(TrackGroup trackGroup) {
        int indexOf = this.f16376b.indexOf(trackGroup);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Vc2.class != obj.getClass()) {
            return false;
        }
        Vc2 vc2 = (Vc2) obj;
        return this.f16375a == vc2.f16375a && this.f16376b.equals(vc2.f16376b);
    }

    public final int hashCode() {
        if (this.f16377c == 0) {
            this.f16377c = this.f16376b.hashCode();
        }
        return this.f16377c;
    }
}
