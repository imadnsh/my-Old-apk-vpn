package p000;

import com.ironsource.AbstractC5397w3;
import com.ironsource.C3674Va;
import com.ironsource.C4929c3;

/* renamed from: tl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC13277tl2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f57983a;

    /* renamed from: b */
    public final /* synthetic */ C3674Va f57984b;

    /* renamed from: c */
    public final /* synthetic */ C4929c3 f57985c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC5397w3 f57986d;

    public /* synthetic */ RunnableC13277tl2(C3674Va c3674Va, C4929c3 c4929c3, AbstractC5397w3 abstractC5397w3, int i) {
        this.f57983a = i;
        this.f57984b = c3674Va;
        this.f57985c = c4929c3;
        this.f57986d = abstractC5397w3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f57983a) {
            case 0:
                C3674Va.m19927a(this.f57984b, this.f57985c, this.f57986d);
                break;
            default:
                C3674Va.d.m19961a(this.f57984b, this.f57985c, this.f57986d);
                break;
        }
    }
}
