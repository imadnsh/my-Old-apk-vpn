package p000;

import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C5141c;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class Cx2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f2324a;

    /* renamed from: b */
    public final /* synthetic */ AbstractAdapter f2325b;

    /* renamed from: c */
    public final /* synthetic */ String f2326c;

    /* renamed from: d */
    public final /* synthetic */ List f2327d;

    public /* synthetic */ Cx2(AbstractAdapter abstractAdapter, String str, List list, int i) {
        this.f2324a = i;
        this.f2325b = abstractAdapter;
        this.f2326c = str;
        this.f2327d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2324a) {
            case 0:
                C5141c.m22514a(this.f2325b, this.f2326c, this.f2327d);
                break;
            default:
                C5141c.m22531b(this.f2325b, this.f2326c, this.f2327d);
                break;
        }
    }
}
