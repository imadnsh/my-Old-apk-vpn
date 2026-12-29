package p000;

import java.util.function.Consumer;

/* renamed from: EF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0279EF implements InterfaceC8489yF {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC0481HG f3255a;

    /* renamed from: b */
    public final /* synthetic */ Consumer f3256b;

    public C0279EF(InterfaceC0481HG interfaceC0481HG, Consumer<C0408GF> consumer) {
        this.f3255a = interfaceC0481HG;
        this.f3256b = consumer;
    }

    @Override // p000.InterfaceC8489yF
    public final InterfaceC0481HG getContext() {
        return this.f3255a;
    }

    @Override // p000.InterfaceC8489yF
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof C11411iI1;
        this.f3256b.accept(new C0408GF(!z, z ? null : obj, C11574jI1.m31478a(obj)));
    }
}
