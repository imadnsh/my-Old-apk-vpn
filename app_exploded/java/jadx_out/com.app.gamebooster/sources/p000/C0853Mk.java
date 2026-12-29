package p000;

import java.util.HashMap;
import java.util.Map;

/* renamed from: Mk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0853Mk {

    /* renamed from: a */
    public final String f9594a;

    /* renamed from: b */
    public final Integer f9595b;

    /* renamed from: c */
    public final H00 f9596c;

    /* renamed from: d */
    public final long f9597d;

    /* renamed from: e */
    public final long f9598e;

    /* renamed from: f */
    public final Map f9599f;

    public C0853Mk(String str, Integer num, H00 h00, long j, long j2, HashMap hashMap) {
        this.f9594a = str;
        this.f9595b = num;
        this.f9596c = h00;
        this.f9597d = j;
        this.f9598e = j2;
        this.f9599f = hashMap;
    }

    /* renamed from: a */
    public final String m4772a(String str) {
        String str2 = (String) this.f9599f.get(str);
        return str2 == null ? "" : str2;
    }

    /* renamed from: b */
    public final int m4773b(String str) {
        String str2 = (String) this.f9599f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* renamed from: c */
    public final Xx2 m4774c() {
        Xx2 xx2 = new Xx2();
        String str = this.f9594a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        xx2.f18148a = str;
        xx2.f18149b = this.f9595b;
        H00 h00 = this.f9596c;
        if (h00 == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        xx2.f18150c = h00;
        xx2.f18151d = Long.valueOf(this.f9597d);
        xx2.f18152e = Long.valueOf(this.f9598e);
        xx2.f18153f = new HashMap(this.f9599f);
        return xx2;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0853Mk) {
            C0853Mk c0853Mk = (C0853Mk) obj;
            String str = c0853Mk.f9594a;
            Integer num2 = c0853Mk.f9595b;
            if (this.f9594a.equals(str) && ((num = this.f9595b) != null ? num.equals(num2) : num2 == null) && this.f9596c.equals(c0853Mk.f9596c) && this.f9597d == c0853Mk.f9597d && this.f9598e == c0853Mk.f9598e && this.f9599f.equals(c0853Mk.f9599f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f9594a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f9595b;
        int hashCode2 = (((hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f9596c.hashCode()) * 1000003;
        long j = this.f9597d;
        int i = (hashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f9598e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f9599f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f9594a + ", code=" + this.f9595b + ", encodedPayload=" + this.f9596c + ", eventMillis=" + this.f9597d + ", uptimeMillis=" + this.f9598e + ", autoMetadata=" + this.f9599f + "}";
    }
}
