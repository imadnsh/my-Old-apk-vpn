package p000;

import android.content.Context;
import com.applovin.impl.sdk.C2784n;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;

/* renamed from: tA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC13189tA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f57589a;

    /* renamed from: b */
    public final /* synthetic */ C2784n f57590b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC2770b f57591c;

    /* renamed from: d */
    public final /* synthetic */ Context f57592d;

    public /* synthetic */ RunnableC13189tA2(C2784n c2784n, AbstractC2770b abstractC2770b, Context context, int i) {
        this.f57589a = i;
        this.f57590b = c2784n;
        this.f57591c = abstractC2770b;
        this.f57592d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f57589a) {
            case 0:
                this.f57590b.m14817a(this.f57591c, this.f57592d);
                break;
            default:
                this.f57590b.m14826b(this.f57591c, this.f57592d);
                break;
        }
    }
}
