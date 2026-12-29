package p000;

import android.content.DialogInterface;
import com.applovin.impl.AbstractActivityC2632l;
import com.applovin.impl.adview.C2508a;
import com.vungle.ads.internal.presenter.C6207b0;

/* renamed from: nw2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class DialogInterfaceOnDismissListenerC12329nw2 implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public final /* synthetic */ int f53641a;

    /* renamed from: b */
    public final /* synthetic */ Object f53642b;

    public /* synthetic */ DialogInterfaceOnDismissListenerC12329nw2(Object obj, int i) {
        this.f53641a = i;
        this.f53642b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f53641a) {
            case 0:
                ((C2508a) this.f53642b).m11615a(dialogInterface);
                break;
            case 1:
                C6207b0.m28228a((C6207b0) this.f53642b, dialogInterface);
                break;
            default:
                ((AbstractActivityC2632l) this.f53642b).m12864a(dialogInterface);
                break;
        }
    }
}
