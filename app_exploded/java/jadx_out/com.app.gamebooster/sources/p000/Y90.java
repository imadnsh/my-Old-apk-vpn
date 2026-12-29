package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Y90 extends AbstractC0017AF {

    /* renamed from: f */
    public Z90 f18307f;

    /* renamed from: g */
    public /* synthetic */ Object f18308g;

    /* renamed from: h */
    public int f18309h;

    /* renamed from: i */
    public final /* synthetic */ Z90 f18310i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y90(Z90 z90, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f18310i = z90;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f18308g = obj;
        this.f18309h |= Integer.MIN_VALUE;
        return this.f18310i.emit(null, this);
    }
}
