package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: j30, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C11533j30 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f49727a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f49728b;

    /* renamed from: c */
    public final /* synthetic */ boolean f49729c;

    public /* synthetic */ C11533j30(Function1 function1, boolean z, int i) {
        this.f49727a = i;
        this.f49728b = function1;
        this.f49729c = z;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f49727a) {
            case 0:
                this.f49728b.invoke(Boolean.valueOf(!this.f49729c));
                break;
            default:
                this.f49728b.invoke(Boolean.valueOf(!this.f49729c));
                break;
        }
        return Ti2.f14964a;
    }
}
