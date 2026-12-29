package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: FV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0361FV implements InterfaceC0481HG {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC0481HG f4279a;

    /* renamed from: b */
    public final Throwable f4280b;

    public C0361FV(InterfaceC0481HG interfaceC0481HG, Throwable th) {
        this.f4279a = interfaceC0481HG;
        this.f4280b = th;
    }

    @Override // p000.InterfaceC0481HG
    public final Object fold(Object obj, Function2 function2) {
        return this.f4279a.fold(obj, function2);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        return this.f4279a.get(interfaceC0409GG);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        return this.f4279a.minusKey(interfaceC0409GG);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        return this.f4279a.plus(interfaceC0481HG);
    }
}
