package p000;

/* renamed from: z8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8550z8 extends AbstractC0017AF {

    /* renamed from: f */
    public C12678q31 f61641f;

    /* renamed from: g */
    public C6523er f61642g;

    /* renamed from: h */
    public /* synthetic */ Object f61643h;

    /* renamed from: i */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC0141C8 f61644i;

    /* renamed from: j */
    public int f61645j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8550z8(ViewOnAttachStateChangeListenerC0141C8 viewOnAttachStateChangeListenerC0141C8, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f61644i = viewOnAttachStateChangeListenerC0141C8;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f61643h = obj;
        this.f61645j |= Integer.MIN_VALUE;
        return this.f61644i.m1029l(this);
    }
}
