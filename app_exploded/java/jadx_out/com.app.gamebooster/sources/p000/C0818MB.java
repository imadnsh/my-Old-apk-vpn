package p000;

/* renamed from: MB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0818MB extends AbstractC0017AF {

    /* renamed from: f */
    public Object f9208f;

    /* renamed from: g */
    public C8808Cx0 f9209g;

    /* renamed from: h */
    public int f9210h;

    /* renamed from: i */
    public int f9211i;

    /* renamed from: j */
    public /* synthetic */ Object f9212j;

    /* renamed from: k */
    public final /* synthetic */ ScrollCaptureCallbackC0947OB f9213k;

    /* renamed from: l */
    public int f9214l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0818MB(ScrollCaptureCallbackC0947OB scrollCaptureCallbackC0947OB, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f9213k = scrollCaptureCallbackC0947OB;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f9212j = obj;
        this.f9214l |= Integer.MIN_VALUE;
        return ScrollCaptureCallbackC0947OB.m5184a(this.f9213k, null, null, this);
    }
}
