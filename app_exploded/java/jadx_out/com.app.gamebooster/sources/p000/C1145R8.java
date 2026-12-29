package p000;

/* renamed from: R8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1145R8 extends AbstractC0017AF {

    /* renamed from: f */
    public C6523er f12907f;

    /* renamed from: g */
    public /* synthetic */ Object f12908g;

    /* renamed from: h */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC1210S8 f12909h;

    /* renamed from: i */
    public int f12910i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1145R8(ViewOnAttachStateChangeListenerC1210S8 viewOnAttachStateChangeListenerC1210S8, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f12909h = viewOnAttachStateChangeListenerC1210S8;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f12908g = obj;
        this.f12910i |= Integer.MIN_VALUE;
        return this.f12909h.m6649a(this);
    }
}
