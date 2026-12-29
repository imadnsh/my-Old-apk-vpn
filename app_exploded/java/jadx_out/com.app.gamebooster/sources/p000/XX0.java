package p000;

import android.text.TextUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class XX0 {

    /* renamed from: a */
    public final String f17715a;

    /* renamed from: b */
    public final boolean f17716b;

    /* renamed from: c */
    public final boolean f17717c;

    public XX0(String str, boolean z, boolean z2) {
        this.f17715a = str;
        this.f17716b = z;
        this.f17717c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == XX0.class) {
            XX0 xx0 = (XX0) obj;
            if (TextUtils.equals(this.f17715a, xx0.f17715a) && this.f17716b == xx0.f17716b && this.f17717c == xx0.f17717c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((AbstractC13186t92.m34585c(31, 31, this.f17715a) + (this.f17716b ? 1231 : 1237)) * 31) + (this.f17717c ? 1231 : 1237);
    }
}
