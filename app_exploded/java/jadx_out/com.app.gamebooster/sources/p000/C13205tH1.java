package p000;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: tH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13205tH1 implements InterfaceC8487yD {

    /* renamed from: a */
    public final C11437iV1 f57639a;

    /* renamed from: b */
    public final /* synthetic */ ComponentCallbacks2C13368uH1 f57640b;

    public C13205tH1(ComponentCallbacks2C13368uH1 componentCallbacks2C13368uH1, C11437iV1 c11437iV1) {
        this.f57640b = componentCallbacks2C13368uH1;
        this.f57639a = c11437iV1;
    }

    @Override // p000.InterfaceC8487yD
    /* renamed from: a */
    public final void mo30072a(boolean z) {
        if (z) {
            synchronized (this.f57640b) {
                C11437iV1 c11437iV1 = this.f57639a;
                Iterator it = AbstractC10992fl2.m29627e((Set) c11437iV1.f47148c).iterator();
                while (it.hasNext()) {
                    InterfaceC11572jH1 interfaceC11572jH1 = (InterfaceC11572jH1) it.next();
                    if (!interfaceC11572jH1.mo1538b() && !interfaceC11572jH1.mo1540d()) {
                        interfaceC11572jH1.clear();
                        if (c11437iV1.f47147b) {
                            ((HashSet) c11437iV1.f47149d).add(interfaceC11572jH1);
                        } else {
                            interfaceC11572jH1.mo1546j();
                        }
                    }
                }
            }
        }
    }
}
