package p000;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: Fg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8936Fg0 extends AbstractC10302bZ0 {

    /* renamed from: d */
    public static final /* synthetic */ InterfaceC12711qF0[] f4451d = {IF1.f6249a.mo3774h(new C8963Ft1(AbstractC8936Fg0.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};

    /* renamed from: b */
    public final AbstractC0935O f4452b;

    /* renamed from: c */
    public final C13550vR0 f4453c;

    public AbstractC8936Fg0(C14038yR0 c14038yR0, AbstractC0935O abstractC0935O) {
        AbstractC10379bz0.m10865q(c14038yR0, "storageManager");
        this.f4452b = abstractC0935O;
        this.f4453c = new C13550vR0(c14038yR0, new C6733i2(this, 14));
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: b */
    public final Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        Collection collection;
        AbstractC10379bz0.m10865q(c12352o41, "name");
        List list = (List) R81.m6211I(this.f4453c, f4451d[0]);
        if (list.isEmpty()) {
            collection = C12994s00.f56619a;
        } else {
            C13887xW1 c13887xW1 = new C13887xW1();
            for (Object obj : list) {
                if ((obj instanceof InterfaceC14276zt1) && AbstractC10379bz0.m10859k(((InterfaceC14276zt1) obj).getName(), c12352o41)) {
                    c13887xW1.add(obj);
                }
            }
            collection = c13887xW1;
        }
        return collection;
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: c */
    public final Collection mo1497c(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        Collection collection;
        AbstractC10379bz0.m10865q(c12352o41, "name");
        List list = (List) R81.m6211I(this.f4453c, f4451d[0]);
        if (list.isEmpty()) {
            collection = C12994s00.f56619a;
        } else {
            C13887xW1 c13887xW1 = new C13887xW1();
            for (Object obj : list) {
                if ((obj instanceof AU1) && AbstractC10379bz0.m10859k(((AU1) obj).getName(), c12352o41)) {
                    c13887xW1.add(obj);
                }
            }
            collection = c13887xW1;
        }
        return collection;
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: d */
    public final Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        if (!c8501yR.m36090a(C8501yR.f61131n.f61138b)) {
            return C12994s00.f56619a;
        }
        return (List) R81.m6211I(this.f4453c, f4451d[0]);
    }

    /* renamed from: h */
    public abstract List mo2331h();
}
