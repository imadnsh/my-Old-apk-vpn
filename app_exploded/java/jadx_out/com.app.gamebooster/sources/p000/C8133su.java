package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: su */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8133su implements InterfaceC0344FG, InterfaceC0409GG {

    /* renamed from: b */
    public static final C6505eZ f57324b = new C6505eZ(15);

    /* renamed from: c */
    public static final C8133su f57325c = new C8133su(1);

    /* renamed from: a */
    public final /* synthetic */ int f57326a;

    public /* synthetic */ C8133su(int i) {
        this.f57326a = i;
    }

    @Override // p000.InterfaceC0481HG
    public final Object fold(Object obj, Function2 function2) {
        switch (this.f57326a) {
        }
        return function2.invoke(obj, this);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        switch (this.f57326a) {
        }
        return AbstractC13032sC2.m34202z(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0344FG
    public final InterfaceC0409GG getKey() {
        switch (this.f57326a) {
            case 0:
                return f57324b;
            default:
                return this;
        }
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        switch (this.f57326a) {
        }
        return AbstractC13032sC2.m34154H(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        switch (this.f57326a) {
        }
        return AbstractC13032sC2.m34158L(this, interfaceC0481HG);
    }
}
