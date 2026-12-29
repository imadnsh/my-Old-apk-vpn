package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: Aw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8698Aw0 extends AbstractC10302bZ0 {

    /* renamed from: b */
    public final InterfaceC10139aZ0 f696b;

    public C8698Aw0(InterfaceC10139aZ0 interfaceC10139aZ0) {
        AbstractC10379bz0.m10865q(interfaceC10139aZ0, "workerScope");
        this.f696b = interfaceC10139aZ0;
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: a */
    public final Set mo386a() {
        return this.f696b.mo386a();
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: d */
    public final Collection mo387d(C8501yR c8501yR, Function1 function1) {
        Collection collection;
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        int i = C8501yR.f61129l & c8501yR.f61138b;
        C8501yR c8501yR2 = i == 0 ? null : new C8501yR(i, c8501yR.f61137a);
        if (c8501yR2 == null) {
            collection = C12994s00.f56619a;
        } else {
            Collection mo387d = this.f696b.mo387d(c8501yR2, function1);
            ArrayList arrayList = new ArrayList();
            for (Object obj : mo387d) {
                if (obj instanceof InterfaceC0063Ax) {
                    arrayList.add(obj);
                }
            }
            collection = arrayList;
        }
        return collection;
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: e */
    public final InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        InterfaceC8602zx mo388e = this.f696b.mo388e(c12352o41, interfaceC10945fU0);
        if (mo388e != null) {
            InterfaceC6464dx interfaceC6464dx = mo388e instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo388e : null;
            if (interfaceC6464dx != null) {
                return interfaceC6464dx;
            }
            if (mo388e instanceof InterfaceC10161ag2) {
                return (InterfaceC10161ag2) mo388e;
            }
        }
        return null;
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: f */
    public final Set mo389f() {
        return this.f696b.mo389f();
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: g */
    public final Set mo390g() {
        return this.f696b.mo390g();
    }

    public final String toString() {
        return "Classes from " + this.f696b;
    }
}
