package p000;

import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.C2603i0;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.ironsource.C3638Ta;
import com.ironsource.sdk.controller.C5328v;

/* renamed from: a52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC10073a52 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f19803a;

    /* renamed from: b */
    public final /* synthetic */ boolean f19804b;

    /* renamed from: c */
    public final /* synthetic */ Object f19805c;

    /* renamed from: d */
    public final /* synthetic */ Object f19806d;

    public /* synthetic */ RunnableC10073a52(Object obj, boolean z, Object obj2, int i) {
        this.f19803a = i;
        this.f19805c = obj;
        this.f19804b = z;
        this.f19806d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19803a) {
            case 0:
                C3638Ta.m19735a(this.f19804b, (C12400oN0) this.f19805c, (C3638Ta) this.f19806d);
                break;
            case 1:
                ((C2603i0) this.f19805c).m12540a(this.f19804b, (Runnable) this.f19806d);
                break;
            case 2:
                ((C5328v.s) this.f19805c).m24117a(this.f19804b, (String) this.f19806d);
                break;
            case 3:
                AbstractC2850x2.m15577a(this.f19804b, (MaxAdRevenueListener) this.f19805c, (MaxAd) this.f19806d);
                break;
            default:
                AbstractC2850x2.m15576a(this.f19804b, (MaxAdRequestListener) this.f19805c, (String) this.f19806d);
                break;
        }
    }

    public /* synthetic */ RunnableC10073a52(boolean z, Object obj, Object obj2, int i) {
        this.f19803a = i;
        this.f19804b = z;
        this.f19805c = obj;
        this.f19806d = obj2;
    }
}
