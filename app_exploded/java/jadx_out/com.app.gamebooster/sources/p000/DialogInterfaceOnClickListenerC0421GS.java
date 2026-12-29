package p000;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.applovin.impl.C2830v0;
import com.google.android.gms.common.GoogleApiAvailability;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;

/* renamed from: GS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0421GS implements DialogInterface.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f4982a;

    /* renamed from: b */
    public final /* synthetic */ Object f4983b;

    /* renamed from: c */
    public final /* synthetic */ Object f4984c;

    public /* synthetic */ DialogInterfaceOnClickListenerC0421GS(int i, Object obj, Object obj2) {
        this.f4982a = i;
        this.f4983b = obj;
        this.f4984c = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f4982a;
        Object obj = this.f4984c;
        Object obj2 = this.f4983b;
        switch (i2) {
            case 0:
                ((InterfaceC8102sS[]) obj2)[i].mo2284a();
                ((AbstractC0622JS) obj).f7158r = null;
                break;
            case 1:
                C10491ci0 c10491ci0 = (C10491ci0) obj2;
                Activity activity = (Activity) obj;
                int i3 = C10491ci0.f22716d;
                c10491ci0.getClass();
                try {
                    GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
                    AbstractC10379bz0.m10864p(googleApiAvailability, "getInstance(...)");
                    Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c10491ci0.f22717a).f38468e;
                    AbstractC10379bz0.m10862n(context);
                    PendingIntent errorResolutionPendingIntent = googleApiAvailability.getErrorResolutionPendingIntent(activity, googleApiAvailability.isGooglePlayServicesAvailable(context), 9000);
                    if (errorResolutionPendingIntent != null) {
                        errorResolutionPendingIntent.send();
                        break;
                    }
                } catch (PendingIntent.CanceledException e) {
                    e.printStackTrace();
                    return;
                }
                break;
            default:
                ((C2830v0) obj2).m15397a((Uri) obj, dialogInterface, i);
                break;
        }
    }
}
