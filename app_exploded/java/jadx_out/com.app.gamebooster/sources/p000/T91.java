package p000;

import android.app.Notification;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class T91 extends W91 {

    /* renamed from: e */
    public final /* synthetic */ int f14510e;

    /* renamed from: f */
    public Object f14511f;

    public T91(int i) {
        this.f14510e = i;
        switch (i) {
            case 1:
                this.f14511f = new ArrayList();
                break;
        }
    }

    @Override // p000.W91
    /* renamed from: a */
    public final void mo6667a(C1320Ts c1320Ts) {
        switch (this.f14510e) {
            case 0:
                Notification.BigTextStyle bigText = new Notification.BigTextStyle((Notification.Builder) c1320Ts.f15039c).setBigContentTitle((CharSequence) this.f16771c).bigText((CharSequence) this.f14511f);
                if (this.f16769a) {
                    bigText.setSummaryText((CharSequence) this.f16772d);
                    break;
                }
                break;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle((Notification.Builder) c1320Ts.f15039c).setBigContentTitle((CharSequence) this.f16771c);
                if (this.f16769a) {
                    bigContentTitle.setSummaryText((CharSequence) this.f16772d);
                }
                Iterator it = ((ArrayList) this.f14511f).iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine((CharSequence) it.next());
                }
                break;
        }
    }

    @Override // p000.W91
    /* renamed from: d */
    public final String mo6668d() {
        switch (this.f14510e) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }
}
