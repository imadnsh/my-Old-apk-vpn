package p000;

import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: rP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C12895rP1 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f56146a;

    /* renamed from: b */
    public final /* synthetic */ int f56147b;

    /* renamed from: c */
    public final /* synthetic */ Object f56148c;

    public /* synthetic */ C12895rP1(Object obj, int i, int i2) {
        this.f56146a = i2;
        this.f56148c = obj;
        this.f56147b = i;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f56146a) {
            case 0:
                return Integer.valueOf(((C10738e92) ((C0997Ow) this.f56148c).f11263e).f43866b.m6609d(this.f56147b));
            default:
                Iterator it = ((ArrayList) this.f56148c).iterator();
                while (it.hasNext()) {
                    ((ViewManager) it.next()).onSurfaceStopped(this.f56147b);
                }
                return Ti2.f14964a;
        }
    }
}
