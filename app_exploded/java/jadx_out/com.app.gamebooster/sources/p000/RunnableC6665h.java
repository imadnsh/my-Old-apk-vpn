package p000;

import com.ironsource.AbstractC3286A;
import java.util.Map;

/* renamed from: h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC6665h implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f45981a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC3286A f45982b;

    /* renamed from: c */
    public final /* synthetic */ Map f45983c;

    public /* synthetic */ RunnableC6665h(AbstractC3286A abstractC3286A, Map map, int i) {
        this.f45981a = i;
        this.f45982b = abstractC3286A;
        this.f45983c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f45981a) {
            case 0:
                AbstractC3286A.m17494a(this.f45982b, this.f45983c);
                break;
            default:
                AbstractC3286A.m17503b(this.f45982b, this.f45983c);
                break;
        }
    }
}
