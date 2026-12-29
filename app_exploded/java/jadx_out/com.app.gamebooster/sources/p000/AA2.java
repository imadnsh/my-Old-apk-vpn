package p000;

import com.ironsource.C5218ob;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class AA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f96a;

    /* renamed from: b */
    public final /* synthetic */ C5218ob f97b;

    public /* synthetic */ AA2(C5218ob c5218ob, int i) {
        this.f96a = i;
        this.f97b = c5218ob;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f96a) {
            case 0:
                C5218ob.m23247a(this.f97b);
                break;
            default:
                C5218ob.m23262c(this.f97b);
                break;
        }
    }
}
