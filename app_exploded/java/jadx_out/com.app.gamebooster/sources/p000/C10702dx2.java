package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* renamed from: dx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10702dx2 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ int f43717a;

    /* renamed from: b */
    public final /* synthetic */ boolean[] f43718b;

    public /* synthetic */ C10702dx2(boolean[] zArr, int i) {
        this.f43717a = i;
        this.f43718b = zArr;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f43717a) {
            case 0:
                this.f43718b[0] = true;
                break;
            case 1:
                this.f43718b[0] = intent.getBooleanExtra("resultsUpdated", false);
                break;
            default:
                this.f43718b[0] = intent.getBooleanExtra("resultsUpdated", false);
                break;
        }
    }
}
