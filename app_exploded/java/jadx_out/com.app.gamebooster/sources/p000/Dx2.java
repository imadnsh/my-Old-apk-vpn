package p000;

import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class Dx2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f3026a;

    /* renamed from: b */
    public final /* synthetic */ AdapterBaseInterface f3027b;

    /* renamed from: c */
    public final /* synthetic */ String f3028c;

    /* renamed from: d */
    public final /* synthetic */ List f3029d;

    public /* synthetic */ Dx2(AdapterBaseInterface adapterBaseInterface, String str, List list, int i) {
        this.f3026a = i;
        this.f3027b = adapterBaseInterface;
        this.f3028c = str;
        this.f3029d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3026a) {
            case 0:
                C5141c.m22516a(this.f3027b, this.f3028c, this.f3029d);
                break;
            default:
                C5141c.m22533b(this.f3027b, this.f3028c, this.f3029d);
                break;
        }
    }
}
