package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;

/* renamed from: Pg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9477Pg1 {

    /* renamed from: g */
    public static final C1046a f11746g = new C1046a(null);

    /* renamed from: a */
    public final EnumC12653pv0 f11747a;

    /* renamed from: b */
    public final JSONArray f11748b;

    /* renamed from: c */
    public final String f11749c;

    /* renamed from: d */
    public final long f11750d;

    /* renamed from: e */
    public final long f11751e;

    /* renamed from: f */
    public final float f11752f;

    /* renamed from: Pg1$a */
    public static final class C1046a {
        public /* synthetic */ C1046a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static C9477Pg1 m5670a(C9531Qg1 c9531Qg1) {
            JSONArray jSONArray;
            AbstractC10379bz0.m10865q(c9531Qg1, "outcomeEventParams");
            EnumC12653pv0 enumC12653pv0 = EnumC12653pv0.UNATTRIBUTED;
            C12612ph1 c12612ph1 = c9531Qg1.f12589b;
            if (c12612ph1 != null) {
                C12775qh1 c12775qh1 = c12612ph1.f54978a;
                if (c12775qh1 != null && c12775qh1.f55712a != null) {
                    AbstractC10379bz0.m10862n(c12775qh1);
                    JSONArray jSONArray2 = c12775qh1.f55712a;
                    AbstractC10379bz0.m10862n(jSONArray2);
                    if (jSONArray2.length() > 0) {
                        enumC12653pv0 = EnumC12653pv0.DIRECT;
                        C12775qh1 c12775qh12 = c12612ph1.f54978a;
                        AbstractC10379bz0.m10862n(c12775qh12);
                        jSONArray = c12775qh12.f55712a;
                        return new C9477Pg1(enumC12653pv0, jSONArray, c9531Qg1.f12588a, c9531Qg1.f12592e, c9531Qg1.f12591d, c9531Qg1.f12590c);
                    }
                }
                C12775qh1 c12775qh13 = c12612ph1.f54979b;
                if (c12775qh13 != null && c12775qh13.f55712a != null) {
                    AbstractC10379bz0.m10862n(c12775qh13);
                    JSONArray jSONArray3 = c12775qh13.f55712a;
                    AbstractC10379bz0.m10862n(jSONArray3);
                    if (jSONArray3.length() > 0) {
                        enumC12653pv0 = EnumC12653pv0.INDIRECT;
                        C12775qh1 c12775qh14 = c12612ph1.f54979b;
                        AbstractC10379bz0.m10862n(c12775qh14);
                        jSONArray = c12775qh14.f55712a;
                        return new C9477Pg1(enumC12653pv0, jSONArray, c9531Qg1.f12588a, c9531Qg1.f12592e, c9531Qg1.f12591d, c9531Qg1.f12590c);
                    }
                }
            }
            jSONArray = null;
            return new C9477Pg1(enumC12653pv0, jSONArray, c9531Qg1.f12588a, c9531Qg1.f12592e, c9531Qg1.f12591d, c9531Qg1.f12590c);
        }

        private C1046a() {
        }
    }

    public C9477Pg1(EnumC12653pv0 enumC12653pv0, JSONArray jSONArray, String str, long j, long j2, float f) {
        AbstractC10379bz0.m10865q(enumC12653pv0, "session");
        AbstractC10379bz0.m10865q(str, "name");
        this.f11747a = enumC12653pv0;
        this.f11748b = jSONArray;
        this.f11749c = str;
        this.f11750d = j;
        this.f11751e = j2;
        this.f11752f = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9477Pg1.class.equals(obj.getClass())) {
            C9477Pg1 c9477Pg1 = (C9477Pg1) obj;
            if (this.f11747a == c9477Pg1.f11747a && AbstractC10379bz0.m10859k(this.f11748b, c9477Pg1.f11748b) && AbstractC10379bz0.m10859k(this.f11749c, c9477Pg1.f11749c) && this.f11750d == c9477Pg1.f11750d && this.f11751e == c9477Pg1.f11751e && this.f11752f == c9477Pg1.f11752f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object[] objArr = {this.f11747a, this.f11748b, this.f11749c, Long.valueOf(this.f11750d), Long.valueOf(this.f11751e), Float.valueOf(this.f11752f)};
        int i = 1;
        for (int i2 = 0; i2 < 6; i2++) {
            Object obj = objArr[i2];
            i = (i * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutcomeEvent{session=");
        sb.append(this.f11747a);
        sb.append(", notificationIds=");
        sb.append(this.f11748b);
        sb.append(", name='");
        sb.append(this.f11749c);
        sb.append("', timestamp=");
        sb.append(this.f11750d);
        sb.append(", sessionTime=");
        sb.append(this.f11751e);
        sb.append(", weight=");
        return AbstractC0804Lz.m4596m(sb, this.f11752f, '}');
    }
}
