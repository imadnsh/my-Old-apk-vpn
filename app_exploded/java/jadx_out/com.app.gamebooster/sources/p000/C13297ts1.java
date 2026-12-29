package p000;

/* renamed from: ts1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13297ts1 implements V31, InterfaceC1218SG {

    /* renamed from: a */
    public final /* synthetic */ V31 f58038a;

    /* renamed from: b */
    public final InterfaceC0481HG f58039b;

    public C13297ts1(V31 v31, InterfaceC0481HG interfaceC0481HG) {
        this.f58038a = v31;
        this.f58039b = interfaceC0481HG;
    }

    @Override // p000.InterfaceC1218SG
    public final InterfaceC0481HG getCoroutineContext() {
        return this.f58039b;
    }

    @Override // p000.InterfaceC10548d02
    public final Object getValue() {
        return this.f58038a.getValue();
    }

    @Override // p000.V31
    public final void setValue(Object obj) {
        this.f58038a.setValue(obj);
    }
}
