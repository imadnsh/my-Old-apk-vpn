package p000;

import java.io.File;
import java.util.LinkedHashSet;

/* renamed from: YJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1610YJ extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f18474i;

    /* renamed from: j */
    public final /* synthetic */ C0022AK f18475j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1610YJ(C0022AK c0022ak, int i) {
        super(0);
        this.f18474i = i;
        this.f18475j = c0022ak;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f18474i) {
            case 0:
                return ((C13178t70) this.f18475j.f164j.getValue()).f57561c;
            default:
                C12689q70 c12689q70 = this.f18475j.f155a;
                File canonicalFile = ((File) c12689q70.f55322c.invoke()).getCanonicalFile();
                synchronized (C12689q70.f55319e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = C12689q70.f55318d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    AbstractC10379bz0.m10864p(absolutePath, "path");
                    linkedHashSet.add(absolutePath);
                }
                return new C13178t70(canonicalFile, c12689q70.f55320a, (VU1) c12689q70.f55321b.invoke(canonicalFile), new C7684ma(canonicalFile, 8));
        }
    }
}
