package p000;

/* renamed from: Zu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1716Zu extends U22 implements Comparable {

    /* renamed from: k */
    public long f19680k;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1716Zu c1716Zu = (C1716Zu) obj;
        if (m7988i(4) != c1716Zu.m7988i(4)) {
            return m7988i(4) ? 1 : -1;
        }
        long j = this.f7067g - c1716Zu.f7067g;
        if (j == 0) {
            j = this.f19680k - c1716Zu.f19680k;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
