package p000;

/* renamed from: Ru0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9612Ru0 {

    /* renamed from: a */
    public final long f13442a;

    /* renamed from: b */
    public final long f13443b;

    /* renamed from: c */
    public final long f13444c;

    /* renamed from: d */
    public final boolean f13445d;

    /* renamed from: e */
    public final float f13446e;

    /* renamed from: f */
    public final long f13447f;

    /* renamed from: g */
    public final long f13448g;

    /* renamed from: h */
    public final boolean f13449h;

    /* renamed from: i */
    public boolean f13450i;

    public C9612Ru0(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2) {
        this.f13442a = j;
        this.f13443b = j2;
        this.f13444c = j3;
        this.f13445d = z;
        this.f13446e = f;
        this.f13447f = j4;
        this.f13448g = j5;
        this.f13449h = z2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IndirectPointerInputChange(id=");
        sb.append((Object) Y51.m8416W(this.f13442a));
        sb.append(", uptimeMillis=");
        sb.append(this.f13443b);
        sb.append(", position=");
        sb.append((Object) C13089sd1.m34284i(this.f13444c));
        sb.append(", pressed=");
        sb.append(this.f13445d);
        sb.append(", pressure=");
        sb.append(this.f13446e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f13447f);
        sb.append(", previousPosition=");
        sb.append((Object) C13089sd1.m34284i(this.f13448g));
        sb.append(", previousPressed=");
        sb.append(this.f13449h);
        sb.append(", isConsumed=");
        return GD0.m2532n(sb, this.f13450i, ')');
    }
}
