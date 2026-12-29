package p000;

/* renamed from: gI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC11085gI1 extends AbstractC7556km {
    public AbstractC11085gI1(InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        if (interfaceC8489yF != null && interfaceC8489yF.getContext() != C12505p00.f54523a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // p000.InterfaceC8489yF
    public InterfaceC0481HG getContext() {
        return C12505p00.f54523a;
    }
}
