package p000;

import java.util.Arrays;

/* renamed from: Pk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1050Pk extends UR0 {

    /* renamed from: a */
    public final long f11815a;

    /* renamed from: b */
    public final Integer f11816b;

    /* renamed from: c */
    public final long f11817c;

    /* renamed from: d */
    public final byte[] f11818d;

    /* renamed from: e */
    public final String f11819e;

    /* renamed from: f */
    public final long f11820f;

    /* renamed from: g */
    public final P71 f11821g;

    public C1050Pk(long j, Integer num, long j2, byte[] bArr, String str, long j3, P71 p71) {
        this.f11815a = j;
        this.f11816b = num;
        this.f11817c = j2;
        this.f11818d = bArr;
        this.f11819e = str;
        this.f11820f = j3;
        this.f11821g = p71;
    }

    public final boolean equals(Object obj) {
        Integer num;
        String str;
        P71 p71;
        if (obj == this) {
            return true;
        }
        if (obj instanceof UR0) {
            UR0 ur0 = (UR0) obj;
            if (this.f11815a == ((C1050Pk) ur0).f11815a && ((num = this.f11816b) != null ? num.equals(((C1050Pk) ur0).f11816b) : ((C1050Pk) ur0).f11816b == null)) {
                C1050Pk c1050Pk = (C1050Pk) ur0;
                P71 p712 = c1050Pk.f11821g;
                String str2 = c1050Pk.f11819e;
                if (this.f11817c == c1050Pk.f11817c) {
                    if (Arrays.equals(this.f11818d, ur0 instanceof C1050Pk ? ((C1050Pk) ur0).f11818d : c1050Pk.f11818d) && ((str = this.f11819e) != null ? str.equals(str2) : str2 == null) && this.f11820f == c1050Pk.f11820f && ((p71 = this.f11821g) != null ? p71.equals(p712) : p712 == null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f11815a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f11816b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j2 = this.f11817c;
        int hashCode2 = (((hashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f11818d)) * 1000003;
        String str = this.f11819e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.f11820f;
        int i2 = (hashCode3 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        P71 p71 = this.f11821g;
        return i2 ^ (p71 != null ? p71.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f11815a + ", eventCode=" + this.f11816b + ", eventUptimeMs=" + this.f11817c + ", sourceExtension=" + Arrays.toString(this.f11818d) + ", sourceExtensionJsonProto3=" + this.f11819e + ", timezoneOffsetSeconds=" + this.f11820f + ", networkConnectionInfo=" + this.f11821g + "}";
    }
}
