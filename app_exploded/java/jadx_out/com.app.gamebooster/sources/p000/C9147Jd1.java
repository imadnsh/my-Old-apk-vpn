package p000;

import android.content.Intent;

/* renamed from: Jd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9147Jd1 {

    /* renamed from: a */
    public final int f7280a;

    /* renamed from: b */
    public final int f7281b;

    /* renamed from: c */
    public final Intent f7282c;

    public C9147Jd1(int i, int i2, Intent intent) {
        this.f7280a = i;
        this.f7281b = i2;
        this.f7282c = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9147Jd1)) {
            return false;
        }
        C9147Jd1 c9147Jd1 = (C9147Jd1) obj;
        return this.f7280a == c9147Jd1.f7280a && this.f7281b == c9147Jd1.f7281b && AbstractC10379bz0.m10859k(this.f7282c, c9147Jd1.f7282c);
    }

    public final int hashCode() {
        int m2519a = GD0.m2519a(this.f7281b, Integer.hashCode(this.f7280a) * 31, 31);
        Intent intent = this.f7282c;
        return m2519a + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        StringBuilder m2533o = GD0.m2533o(this.f7280a, "OnActivityResultPayload(requestCode=", this.f7281b, ", resultCode=", ", data=");
        m2533o.append(this.f7282c);
        m2533o.append(")");
        return m2533o.toString();
    }
}
