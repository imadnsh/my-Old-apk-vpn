package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class G90 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f4795f;

    /* renamed from: g */
    public int f4796g;

    /* renamed from: h */
    public final /* synthetic */ H90 f4797h;

    /* renamed from: i */
    public Object f4798i;

    /* renamed from: j */
    public A90 f4799j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G90(H90 h90, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f4797h = h90;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f4795f = obj;
        this.f4796g |= Integer.MIN_VALUE;
        return this.f4797h.collect(null, this);
    }
}
