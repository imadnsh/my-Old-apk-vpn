package p000;

import android.widget.RemoteViews;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class JG1 {

    /* renamed from: a */
    public final RemoteViews f6997a;

    /* renamed from: b */
    public final C9454Ow0 f6998b;

    public JG1(RemoteViews remoteViews, C9454Ow0 c9454Ow0) {
        this.f6997a = remoteViews;
        this.f6998b = c9454Ow0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JG1)) {
            return false;
        }
        JG1 jg1 = (JG1) obj;
        return AbstractC10379bz0.m10859k(this.f6997a, jg1.f6997a) && AbstractC10379bz0.m10859k(this.f6998b, jg1.f6998b);
    }

    public final int hashCode() {
        return this.f6998b.hashCode() + (this.f6997a.hashCode() * 31);
    }

    public final String toString() {
        return "RemoteViewsInfo(remoteViews=" + this.f6997a + ", view=" + this.f6998b + ')';
    }
}
