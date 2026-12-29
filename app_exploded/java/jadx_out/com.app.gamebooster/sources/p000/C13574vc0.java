package p000;

import android.app.Notification;

/* renamed from: vc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13574vc0 {

    /* renamed from: a */
    public final int f59199a;

    /* renamed from: b */
    public final int f59200b;

    /* renamed from: c */
    public final Notification f59201c;

    public C13574vc0(int i, Notification notification, int i2) {
        this.f59199a = i;
        this.f59201c = notification;
        this.f59200b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C13574vc0.class != obj.getClass()) {
            return false;
        }
        C13574vc0 c13574vc0 = (C13574vc0) obj;
        if (this.f59199a == c13574vc0.f59199a && this.f59200b == c13574vc0.f59200b) {
            return this.f59201c.equals(c13574vc0.f59201c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f59201c.hashCode() + (((this.f59199a * 31) + this.f59200b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f59199a + ", mForegroundServiceType=" + this.f59200b + ", mNotification=" + this.f59201c + '}';
    }
}
