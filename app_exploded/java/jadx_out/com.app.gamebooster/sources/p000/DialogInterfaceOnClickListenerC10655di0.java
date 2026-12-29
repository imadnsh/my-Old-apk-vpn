package p000;

import android.content.DialogInterface;
import android.net.Uri;
import com.applovin.impl.C2813t3;
import com.applovin.impl.C2830v0;
import com.vungle.ads.internal.presenter.C6207b0;

/* renamed from: di0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC10655di0 implements DialogInterface.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f43542a;

    /* renamed from: b */
    public final /* synthetic */ Object f43543b;

    public /* synthetic */ DialogInterfaceOnClickListenerC10655di0(Object obj, int i) {
        this.f43542a = i;
        this.f43543b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f43542a) {
            case 0:
                Q01.m5827y((C7791oD) ((C10491ci0) this.f43543b).f22719c.m32482a(), "userRejectedGMSUpdate", true, 12);
                break;
            case 1:
                C6207b0.m28229a((C6207b0) this.f43543b, dialogInterface, i);
                break;
            case 2:
                ((C2813t3) this.f43543b).m15112a(dialogInterface, i);
                break;
            default:
                C2830v0.m15402b((Uri) this.f43543b, dialogInterface, i);
                break;
        }
    }
}
