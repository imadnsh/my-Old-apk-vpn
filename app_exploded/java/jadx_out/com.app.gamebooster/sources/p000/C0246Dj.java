package p000;

import androidx.media3.common.util.Util;
import com.ironsource.C5126m4;
import java.util.Set;

/* renamed from: Dj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0246Dj {

    /* renamed from: d */
    public static final C0246Dj f2861d;

    /* renamed from: a */
    public final int f2862a;

    /* renamed from: b */
    public final int f2863b;

    /* renamed from: c */
    public final AbstractC13622vs0 f2864c;

    static {
        C0246Dj c0246Dj;
        if (Util.SDK_INT >= 33) {
            C13459us0 c13459us0 = new C13459us0(4);
            for (int i = 1; i <= 10; i++) {
                c13459us0.m29208a(Integer.valueOf(Util.getAudioTrackChannelConfig(i)));
            }
            c0246Dj = new C0246Dj(2, c13459us0.mo35004h());
        } else {
            c0246Dj = new C0246Dj(2, 10);
        }
        f2861d = c0246Dj;
    }

    public C0246Dj(int i, Set set) {
        this.f2862a = i;
        AbstractC13622vs0 m35233o = AbstractC13622vs0.m35233o(set);
        this.f2864c = m35233o;
        AbstractC13434uj2 it = m35233o.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 = Math.max(i2, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.f2863b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0246Dj)) {
            return false;
        }
        C0246Dj c0246Dj = (C0246Dj) obj;
        return this.f2862a == c0246Dj.f2862a && this.f2863b == c0246Dj.f2863b && Util.areEqual(this.f2864c, c0246Dj.f2864c);
    }

    public final int hashCode() {
        int i = ((this.f2862a * 31) + this.f2863b) * 31;
        AbstractC13622vs0 abstractC13622vs0 = this.f2864c;
        return i + (abstractC13622vs0 == null ? 0 : abstractC13622vs0.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.f2862a + ", maxChannelCount=" + this.f2863b + ", channelMasks=" + this.f2864c + C5126m4.j.f36039e;
    }

    public C0246Dj(int i, int i2) {
        this.f2862a = i;
        this.f2863b = i2;
        this.f2864c = null;
    }
}
