package p000;

import java.util.ArrayList;

/* renamed from: Up1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9765Up1 {

    /* renamed from: a */
    public final long f15744a;

    /* renamed from: b */
    public final long f15745b;

    /* renamed from: c */
    public final long f15746c;

    /* renamed from: d */
    public final boolean f15747d;

    /* renamed from: e */
    public final float f15748e;

    /* renamed from: f */
    public final long f15749f;

    /* renamed from: g */
    public final long f15750g;

    /* renamed from: h */
    public final boolean f15751h;

    /* renamed from: i */
    public final int f15752i;

    /* renamed from: j */
    public final long f15753j;

    /* renamed from: k */
    public final ArrayList f15754k;

    /* renamed from: l */
    public final long f15755l;

    /* renamed from: m */
    public boolean f15756m;

    /* renamed from: n */
    public boolean f15757n;

    /* renamed from: o */
    public C9765Up1 f15758o;

    public C9765Up1(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6) {
        this.f15744a = j;
        this.f15745b = j2;
        this.f15746c = j3;
        this.f15747d = z;
        this.f15748e = f;
        this.f15749f = j4;
        this.f15750g = j5;
        this.f15751h = z2;
        this.f15752i = i;
        this.f15753j = j6;
        this.f15755l = 0L;
        this.f15756m = z3;
        this.f15757n = z3;
    }

    /* renamed from: a */
    public final void m7423a() {
        C9765Up1 c9765Up1 = this.f15758o;
        if (c9765Up1 == null) {
            this.f15756m = true;
            this.f15757n = true;
        } else if (c9765Up1 != null) {
            c9765Up1.m7423a();
        }
    }

    /* renamed from: b */
    public final boolean m7424b() {
        C9765Up1 c9765Up1 = this.f15758o;
        return c9765Up1 != null ? c9765Up1.m7424b() : this.f15756m || this.f15757n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) Y51.m8416W(this.f15744a));
        sb.append(", uptimeMillis=");
        sb.append(this.f15745b);
        sb.append(", position=");
        sb.append((Object) C13089sd1.m34284i(this.f15746c));
        sb.append(", pressed=");
        sb.append(this.f15747d);
        sb.append(", pressure=");
        sb.append(this.f15748e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f15749f);
        sb.append(", previousPosition=");
        sb.append((Object) C13089sd1.m34284i(this.f15750g));
        sb.append(", previousPressed=");
        sb.append(this.f15751h);
        sb.append(", isConsumed=");
        sb.append(m7424b());
        sb.append(", type=");
        sb.append((Object) C10680dq1.m28922a(this.f15752i));
        sb.append(", historical=");
        Object obj = this.f15754k;
        if (obj == null) {
            obj = C12994s00.f56619a;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) C13089sd1.m34284i(this.f15753j));
        sb.append(')');
        return sb.toString();
    }

    public C9765Up1(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, ArrayList arrayList, long j6, long j7) {
        this(j, j2, j3, z, f, j4, j5, z2, false, i, j6);
        this.f15754k = arrayList;
        this.f15755l = j7;
    }
}
