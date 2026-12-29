package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class W32 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f16685f;

    /* renamed from: g */
    public final /* synthetic */ X32 f16686g;

    /* renamed from: h */
    public int f16687h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W32(X32 x32, AbstractC7556km abstractC7556km) {
        super(abstractC7556km);
        this.f16686g = x32;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f16685f = obj;
        this.f16687h |= Integer.MIN_VALUE;
        return this.f16686g.m8123v(0L, null, this);
    }
}
