package p000;

import androidx.media3.common.DrmInitData;

/* renamed from: wk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC13761wk0 implements Comparable {

    /* renamed from: a */
    public final String f59917a;

    /* renamed from: b */
    public final C13598vk0 f59918b;

    /* renamed from: c */
    public final long f59919c;

    /* renamed from: d */
    public final int f59920d;

    /* renamed from: e */
    public final long f59921e;

    /* renamed from: f */
    public final DrmInitData f59922f;

    /* renamed from: g */
    public final String f59923g;

    /* renamed from: h */
    public final String f59924h;

    /* renamed from: i */
    public final long f59925i;

    /* renamed from: j */
    public final long f59926j;

    /* renamed from: k */
    public final boolean f59927k;

    public AbstractC13761wk0(String str, C13598vk0 c13598vk0, long j, int i, long j2, DrmInitData drmInitData, String str2, String str3, long j3, long j4, boolean z) {
        this.f59917a = str;
        this.f59918b = c13598vk0;
        this.f59919c = j;
        this.f59920d = i;
        this.f59921e = j2;
        this.f59922f = drmInitData;
        this.f59923g = str2;
        this.f59924h = str3;
        this.f59925i = j3;
        this.f59926j = j4;
        this.f59927k = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long longValue = l.longValue();
        long j = this.f59921e;
        if (j > longValue) {
            return 1;
        }
        return j < l.longValue() ? -1 : 0;
    }
}
