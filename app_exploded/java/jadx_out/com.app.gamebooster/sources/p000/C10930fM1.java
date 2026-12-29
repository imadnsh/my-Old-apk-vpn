package p000;

import java.util.List;

/* renamed from: fM1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10930fM1 {

    /* renamed from: a */
    public final String f44913a;

    /* renamed from: b */
    public final String f44914b;

    /* renamed from: c */
    public final String f44915c;

    /* renamed from: d */
    public final int f44916d;

    /* renamed from: e */
    public final String f44917e;

    /* renamed from: f */
    public final Object f44918f;

    public C10930fM1(String str, String str2, String str3, int i, String str4, List list) {
        this.f44913a = str;
        this.f44914b = str2;
        this.f44915c = str3;
        this.f44916d = i;
        this.f44917e = str4;
        this.f44918f = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10930fM1)) {
            return false;
        }
        C10930fM1 c10930fM1 = (C10930fM1) obj;
        return this.f44913a.equals(c10930fM1.f44913a) && this.f44914b.equals(c10930fM1.f44914b) && this.f44915c.equals(c10930fM1.f44915c) && this.f44916d == c10930fM1.f44916d && this.f44917e.equals(c10930fM1.f44917e) && this.f44918f.equals(c10930fM1.f44918f);
    }

    public final int hashCode() {
        return this.f44918f.hashCode() + AbstractC13186t92.m34585c(GD0.m2519a(this.f44916d, AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.f44913a.hashCode() * 31, 31, this.f44914b), 31, this.f44915c), 31), 31, this.f44917e);
    }

    public final String toString() {
        StringBuilder m34593k = AbstractC13186t92.m34593k("ScheduledEventRequest(baseUrl=", this.f44913a, ", path=", this.f44914b, ", authToken=");
        AbstractC8323vk.m35208s(this.f44916d, this.f44915c, ", delaySeconds=", ", eventPayload=", m34593k);
        m34593k.append(this.f44917e);
        m34593k.append(", analytics=");
        m34593k.append(this.f44918f);
        m34593k.append(")");
        return m34593k.toString();
    }
}
