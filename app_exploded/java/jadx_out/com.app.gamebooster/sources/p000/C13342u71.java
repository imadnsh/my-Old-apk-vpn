package p000;

/* renamed from: u71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13342u71 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f58203f;

    /* renamed from: g */
    public final /* synthetic */ C13505v71 f58204g;

    /* renamed from: h */
    public int f58205h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13342u71(C13505v71 c13505v71, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f58204g = c13505v71;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f58203f = obj;
        this.f58205h |= Integer.MIN_VALUE;
        return this.f58204g.m35081b(0L, this);
    }
}
