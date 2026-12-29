package p000;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GS1 implements InterfaceC12298nm1, InterfaceC8258um, ZF0 {

    /* renamed from: b */
    public final String f5012b;

    /* renamed from: c */
    public final boolean f5013c;

    /* renamed from: d */
    public final IU0 f5014d;

    /* renamed from: e */
    public final OS1 f5015e;

    /* renamed from: f */
    public boolean f5016f;

    /* renamed from: a */
    public final Path f5011a = new Path();

    /* renamed from: g */
    public final C1473WC f5017g = new C1473WC(0);

    public GS1(IU0 iu0, AbstractC8526ym abstractC8526ym, XS1 xs1) {
        this.f5012b = xs1.f17682a;
        this.f5013c = xs1.f17685d;
        this.f5014d = iu0;
        OS1 os1 = new OS1((List) xs1.f17684c.f1b);
        this.f5015e = os1;
        abstractC8526ym.m36208f(os1);
        os1.m35837a(this);
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f5016f = false;
        this.f5014d.invalidateSelf();
    }

    @Override // p000.InterfaceC0278EE
    /* renamed from: b */
    public final void mo1844b(List list, List list2) {
        ArrayList arrayList = null;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i >= arrayList2.size()) {
                this.f5015e.f10905m = arrayList;
                return;
            }
            InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) arrayList2.get(i);
            if (interfaceC0278EE instanceof Se2) {
                Se2 se2 = (Se2) interfaceC0278EE;
                if (se2.f14047c == 1) {
                    this.f5017g.f16786a.add(se2);
                    se2.m6765c(this);
                    i++;
                }
            }
            if (interfaceC0278EE instanceof WJ1) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                WJ1 wj1 = (WJ1) interfaceC0278EE;
                wj1.f16847b.m35837a(this);
                arrayList.add(wj1);
            }
            i++;
        }
    }

    @Override // p000.YF0
    /* renamed from: c */
    public final void mo2628c(XF0 xf0, int i, ArrayList arrayList, XF0 xf02) {
        AbstractC14135z01.m36264g(xf0, i, arrayList, xf02, this);
    }

    @Override // p000.InterfaceC12298nm1
    /* renamed from: d */
    public final Path mo2629d() {
        boolean z = this.f5016f;
        OS1 os1 = this.f5015e;
        Path path = this.f5011a;
        if (z && os1.f60589e == null) {
            return path;
        }
        path.reset();
        if (this.f5013c) {
            this.f5016f = true;
            return path;
        }
        Path path2 = (Path) os1.mo1903e();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f5017g.m7868a(path);
        this.f5016f = true;
        return path;
    }

    @Override // p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        if (obj == NU0.f10165N) {
            this.f5015e.m35840j(c9076Hw0);
        }
    }

    @Override // p000.InterfaceC0278EE
    public final String getName() {
        return this.f5012b;
    }
}
