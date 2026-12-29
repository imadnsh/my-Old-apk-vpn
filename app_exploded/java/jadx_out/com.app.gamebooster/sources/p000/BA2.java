package p000;

import com.ironsource.C5218ob;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class BA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f895a = 1;

    /* renamed from: b */
    public final /* synthetic */ C5218ob f896b;

    /* renamed from: c */
    public final /* synthetic */ C12235nN0 f897c;

    public /* synthetic */ BA2(C12235nN0 c12235nN0, C5218ob c5218ob) {
        this.f897c = c12235nN0;
        this.f896b = c5218ob;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f895a) {
            case 0:
                C5218ob.m23258a(this.f897c, this.f896b);
                break;
            default:
                C5218ob.m23252a(this.f896b, this.f897c);
                break;
        }
    }

    public /* synthetic */ BA2(C5218ob c5218ob, C12235nN0 c12235nN0) {
        this.f896b = c5218ob;
        this.f897c = c12235nN0;
    }
}
