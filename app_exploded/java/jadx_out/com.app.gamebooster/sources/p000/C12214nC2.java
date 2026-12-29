package p000;

import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.internal.playcore_hsdp.zzf;

/* renamed from: nC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12214nC2 implements RB2 {

    /* renamed from: a */
    public final GB2 f53026a;

    /* renamed from: b */
    public final Activity f53027b;

    public C12214nC2(Activity activity, Intent intent) {
        this.f53027b = activity;
        if (zzf.zza(activity)) {
            this.f53026a = new GB2(activity.getApplicationContext(), "HpoaService", intent, new C13252td1(12));
        } else {
            this.f53026a = null;
        }
    }
}
