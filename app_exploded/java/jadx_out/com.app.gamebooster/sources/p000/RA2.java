package p000;

import com.ironsource.C5443yc;
import com.vungle.ads.internal.C6379x2;
import com.vungle.ads.internal.p022ui.C6337x;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f12935a;

    /* renamed from: b */
    public final /* synthetic */ Object f12936b;

    public /* synthetic */ RA2(Object obj, int i) {
        this.f12935a = i;
        this.f12936b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12935a) {
            case 0:
                C6337x.m28471a(true, (C6337x) this.f12936b);
                break;
            case 1:
                C6379x2.m28600a((C6379x2) this.f12936b);
                break;
            default:
                C5443yc.m24837a((C5443yc) this.f12936b);
                break;
        }
    }
}
