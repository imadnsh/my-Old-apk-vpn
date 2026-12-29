package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: bZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10302bZ0 implements InterfaceC10139aZ0 {
    @Override // p000.InterfaceC10139aZ0
    /* renamed from: a */
    public Set mo386a() {
        Collection mo387d = mo387d(C8501yR.f61133p, C10.f1514d);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : mo387d) {
            if (obj instanceof AU1) {
                C12352o41 name = ((AU1) obj).getName();
                AbstractC10379bz0.m10864p(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: b */
    public Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return C12994s00.f56619a;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: c */
    public Collection mo1497c(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return C12994s00.f56619a;
    }

    @Override // p000.GH1
    /* renamed from: d */
    public Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        return C12994s00.f56619a;
    }

    @Override // p000.GH1
    /* renamed from: e */
    public InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        return null;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: f */
    public Set mo389f() {
        return null;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: g */
    public Set mo390g() {
        Collection mo387d = mo387d(C8501yR.f61134q, C10.f1514d);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : mo387d) {
            if (obj instanceof AU1) {
                C12352o41 name = ((AU1) obj).getName();
                AbstractC10379bz0.m10864p(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }
}
