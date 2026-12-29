package p000;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* renamed from: tQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13222tQ0 {

    /* renamed from: a */
    public final IntentFilter f57690a;

    /* renamed from: b */
    public final BroadcastReceiver f57691b;

    /* renamed from: c */
    public boolean f57692c;

    /* renamed from: d */
    public boolean f57693d;

    public C13222tQ0(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.f57690a = intentFilter;
        this.f57691b = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Receiver{");
        sb.append(this.f57691b);
        sb.append(" filter=");
        sb.append(this.f57690a);
        if (this.f57693d) {
            sb.append(" DEAD");
        }
        sb.append("}");
        return sb.toString();
    }
}
