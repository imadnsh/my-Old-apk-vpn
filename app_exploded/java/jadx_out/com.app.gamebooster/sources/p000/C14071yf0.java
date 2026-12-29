package p000;

import android.content.Context;
import android.content.Intent;

/* renamed from: yf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C14071yf0 {

    /* renamed from: a */
    public final Context f61319a;

    /* renamed from: b */
    public final Intent f61320b;

    /* renamed from: c */
    public final boolean f61321c;

    public C14071yf0(Context context, Intent intent, boolean z) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f61319a = context;
        this.f61320b = intent;
        this.f61321c = z;
    }

    /* renamed from: a */
    public final Intent m36168a() {
        Intent intent = this.f61320b;
        if (intent != null) {
            return intent;
        }
        if (this.f61321c) {
            Context context = this.f61319a;
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setPackage(null);
                launchIntentForPackage.setFlags(270532608);
                return launchIntentForPackage;
            }
        }
        return null;
    }
}
