package p000;

import java.util.ArrayList;

/* renamed from: Qk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1121Qk extends AbstractC11593jS0 {

    /* renamed from: a */
    public final long f12636a;

    /* renamed from: b */
    public final long f12637b;

    /* renamed from: c */
    public final C0651Jk f12638c;

    /* renamed from: d */
    public final Integer f12639d;

    /* renamed from: e */
    public final String f12640e;

    /* renamed from: f */
    public final ArrayList f12641f;

    public C1121Qk(long j, long j2, C0651Jk c0651Jk, Integer num, String str, ArrayList arrayList) {
        EnumC9237Kv1 enumC9237Kv1 = EnumC9237Kv1.f8278a;
        this.f12636a = j;
        this.f12637b = j2;
        this.f12638c = c0651Jk;
        this.f12639d = num;
        this.f12640e = str;
        this.f12641f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC11593jS0)) {
            return false;
        }
        C1121Qk c1121Qk = (C1121Qk) ((AbstractC11593jS0) obj);
        if (this.f12636a != c1121Qk.f12636a) {
            return false;
        }
        c1121Qk.getClass();
        Object obj2 = EnumC9237Kv1.f8278a;
        ArrayList arrayList = c1121Qk.f12641f;
        String str = c1121Qk.f12640e;
        Integer num = c1121Qk.f12639d;
        C0651Jk c0651Jk = c1121Qk.f12638c;
        if (this.f12637b != c1121Qk.f12637b || !this.f12638c.equals(c0651Jk)) {
            return false;
        }
        Integer num2 = this.f12639d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str2 = this.f12640e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return this.f12641f.equals(arrayList) && obj2.equals(obj2);
    }

    public final int hashCode() {
        long j = this.f12636a;
        long j2 = this.f12637b;
        int hashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f12638c.hashCode()) * 1000003;
        Integer num = this.f12639d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f12640e;
        return ((((hashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ this.f12641f.hashCode()) * 1000003) ^ EnumC9237Kv1.f8278a.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f12636a + ", requestUptimeMs=" + this.f12637b + ", clientInfo=" + this.f12638c + ", logSource=" + this.f12639d + ", logSourceName=" + this.f12640e + ", logEvents=" + this.f12641f + ", qosTier=" + EnumC9237Kv1.f8278a + "}";
    }
}
