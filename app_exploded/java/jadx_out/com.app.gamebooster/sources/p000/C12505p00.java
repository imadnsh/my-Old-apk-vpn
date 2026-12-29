package p000;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;

/* renamed from: p00, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12505p00 implements InterfaceC0481HG, Serializable {

    /* renamed from: a */
    public static final C12505p00 f54523a = new C12505p00();

    @Override // p000.InterfaceC0481HG
    public final Object fold(Object obj, Function2 function2) {
        return obj;
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        AbstractC10379bz0.m10865q(interfaceC0409GG, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        AbstractC10379bz0.m10865q(interfaceC0409GG, "key");
        return this;
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        AbstractC10379bz0.m10865q(interfaceC0481HG, "context");
        return interfaceC0481HG;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
