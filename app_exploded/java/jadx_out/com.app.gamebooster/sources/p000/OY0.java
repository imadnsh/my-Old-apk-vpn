package p000;

import android.app.Activity;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.C2586g3;
import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.mediation.MaxAdapterParametersImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class OY0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f10944a = 1;

    /* renamed from: b */
    public final /* synthetic */ MediationServiceImpl f10945b;

    /* renamed from: c */
    public final /* synthetic */ C2683h f10946c;

    /* renamed from: d */
    public final /* synthetic */ Activity f10947d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC2671a.a f10948e;

    /* renamed from: f */
    public final /* synthetic */ Object f10949f;

    /* renamed from: g */
    public final /* synthetic */ Object f10950g;

    /* renamed from: h */
    public final /* synthetic */ Object f10951h;

    public /* synthetic */ OY0(MediationServiceImpl mediationServiceImpl, C2586g3 c2586g3, C2683h c2683h, Activity activity, AbstractC2671a.a aVar, Map map, Map map2) {
        this.f10945b = mediationServiceImpl;
        this.f10949f = c2586g3;
        this.f10946c = c2683h;
        this.f10947d = activity;
        this.f10948e = aVar;
        this.f10950g = map;
        this.f10951h = map2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10944a) {
            case 0:
                this.f10945b.m13083a(this.f10946c, (String) this.f10949f, (MaxAdapterParametersImpl) this.f10950g, (AbstractC2546c3) this.f10951h, this.f10947d, this.f10948e);
                break;
            default:
                this.f10945b.m13072a((C2586g3) this.f10949f, this.f10946c, this.f10947d, this.f10948e, (Map) this.f10950g, (Map) this.f10951h);
                break;
        }
    }

    public /* synthetic */ OY0(MediationServiceImpl mediationServiceImpl, C2683h c2683h, String str, MaxAdapterParametersImpl maxAdapterParametersImpl, AbstractC2546c3 abstractC2546c3, Activity activity, AbstractC2671a.a aVar) {
        this.f10945b = mediationServiceImpl;
        this.f10946c = c2683h;
        this.f10949f = str;
        this.f10950g = maxAdapterParametersImpl;
        this.f10951h = abstractC2546c3;
        this.f10947d = activity;
        this.f10948e = aVar;
    }
}
