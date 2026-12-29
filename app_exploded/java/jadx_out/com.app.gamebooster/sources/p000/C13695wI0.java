package p000;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: wI0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13695wI0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f59626a = 1;

    /* renamed from: b */
    public final InterfaceC11466ig2 f59627b;

    /* renamed from: c */
    public final List f59628c;

    public C13695wI0(InterfaceC10139aZ0 interfaceC10139aZ0, C10651dg2 c10651dg2, InterfaceC11466ig2 interfaceC11466ig2, List list, boolean z) {
        this.f59627b = interfaceC11466ig2;
        this.f59628c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C14182zI0 c14182zI0 = (C14182zI0) obj;
        switch (this.f59626a) {
            case 0:
                AbstractC10379bz0.m10865q(c14182zI0, "refiner");
                this.f59627b.mo1043c();
                break;
            default:
                AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
                this.f59627b.mo1043c();
                break;
        }
        return null;
    }

    public C13695wI0(C10651dg2 c10651dg2, InterfaceC11466ig2 interfaceC11466ig2, List list, boolean z) {
        this.f59627b = interfaceC11466ig2;
        this.f59628c = list;
    }
}
