package p000;

/* renamed from: Nj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0917Nj {

    /* renamed from: a */
    public boolean f10400a;

    /* renamed from: b */
    public boolean f10401b;

    /* renamed from: c */
    public boolean f10402c;

    /* renamed from: a */
    public C0982Oj m5026a() {
        if (this.f10400a || !(this.f10401b || this.f10402c)) {
            return new C0982Oj(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }

    /* renamed from: b */
    public boolean m5027b() {
        return (this.f10402c || this.f10401b) && this.f10400a;
    }
}
