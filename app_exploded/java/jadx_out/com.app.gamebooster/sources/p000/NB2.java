package p000;

import android.os.IBinder;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NB2 {

    /* renamed from: a */
    public final String f9975a;

    /* renamed from: b */
    public final String f9976b;

    /* renamed from: c */
    public final Map f9977c;

    /* renamed from: d */
    public final IBinder f9978d;

    public NB2(String str, String str2, Map map, IBinder iBinder) {
        this.f9975a = str;
        this.f9976b = str2;
        this.f9977c = map;
        this.f9978d = iBinder;
    }

    public final boolean equals(Object obj) {
        IBinder iBinder;
        if (obj == this) {
            return true;
        }
        if (obj instanceof NB2) {
            NB2 nb2 = (NB2) obj;
            String str = nb2.f9975a;
            IBinder iBinder2 = nb2.f9978d;
            if (this.f9975a.equals(str) && this.f9976b.equals(nb2.f9976b) && this.f9977c.equals(nb2.f9977c) && ((iBinder = this.f9978d) != null ? iBinder.equals(iBinder2) : iBinder2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((this.f9975a.hashCode() ^ 1000003) * 1000003) ^ this.f9976b.hashCode()) * 1000003) ^ this.f9977c.hashCode();
        IBinder iBinder = this.f9978d;
        return (hashCode * 1000003) ^ (iBinder == null ? 0 : iBinder.hashCode());
    }

    public final String toString() {
        String obj = this.f9977c.toString();
        String valueOf = String.valueOf(this.f9978d);
        StringBuilder sb = new StringBuilder("HsdpPrewarmRequest{targetAppPackageName=");
        sb.append(this.f9975a);
        sb.append(", referrer=");
        AbstractC8323vk.m35210u(sb, this.f9976b, ", extraQueryParams=", obj, ", windowToken=");
        return AbstractC0804Lz.m4595l(valueOf, "}", sb);
    }
}
