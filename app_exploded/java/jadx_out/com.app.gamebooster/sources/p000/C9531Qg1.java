package p000;

/* renamed from: Qg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9531Qg1 {

    /* renamed from: a */
    public final String f12588a;

    /* renamed from: b */
    public final C12612ph1 f12589b;

    /* renamed from: c */
    public final float f12590c;

    /* renamed from: d */
    public final long f12591d;

    /* renamed from: e */
    public long f12592e;

    public C9531Qg1(String str, C12612ph1 c12612ph1, float f, long j, long j2) {
        AbstractC10379bz0.m10865q(str, "outcomeId");
        this.f12588a = str;
        this.f12589b = c12612ph1;
        this.f12590c = f;
        this.f12591d = j;
        this.f12592e = j2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutcomeEventParams{outcomeId='");
        sb.append(this.f12588a);
        sb.append("', outcomeSource=");
        sb.append(this.f12589b);
        sb.append(", weight=");
        sb.append(this.f12590c);
        sb.append(", timestamp=");
        sb.append(this.f12592e);
        sb.append(", sessionTime=");
        return AbstractC8432xM.m35721g(sb, this.f12591d, '}');
    }
}
