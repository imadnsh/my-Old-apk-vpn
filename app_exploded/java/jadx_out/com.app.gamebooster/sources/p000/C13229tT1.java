package p000;

/* renamed from: tT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13229tT1 extends AbstractC0017AF {

    /* renamed from: f */
    public C13392uT1 f57748f;

    /* renamed from: g */
    public /* synthetic */ Object f57749g;

    /* renamed from: h */
    public final /* synthetic */ C13392uT1 f57750h;

    /* renamed from: i */
    public int f57751i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13229tT1(C13392uT1 c13392uT1, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f57750h = c13392uT1;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f57749g = obj;
        this.f57751i |= Integer.MIN_VALUE;
        return this.f57750h.shouldMigrate(null, this);
    }
}
