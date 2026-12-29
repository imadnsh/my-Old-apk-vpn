package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class BU0 implements HU0 {

    /* renamed from: a */
    public final /* synthetic */ int f1089a;

    /* renamed from: b */
    public final /* synthetic */ IU0 f1090b;

    /* renamed from: c */
    public final /* synthetic */ String f1091c;

    public /* synthetic */ BU0(IU0 iu0, String str, int i) {
        this.f1089a = i;
        this.f1090b = iu0;
        this.f1091c = str;
    }

    @Override // p000.HU0
    public final void run() {
        switch (this.f1089a) {
            case 0:
                this.f1090b.m3576t(this.f1091c);
                break;
            case 1:
                this.f1090b.m3574r(this.f1091c);
                break;
            default:
                this.f1090b.m3578v(this.f1091c);
                break;
        }
    }
}
