package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OZ0 implements InterfaceC12298nm1, InterfaceC8778Ci0 {

    /* renamed from: a */
    public final Path f10965a = new Path();

    /* renamed from: b */
    public final Path f10966b = new Path();

    /* renamed from: c */
    public final Path f10967c = new Path();

    /* renamed from: d */
    public final ArrayList f10968d = new ArrayList();

    /* renamed from: e */
    public final NZ0 f10969e;

    public OZ0(NZ0 nz0) {
        this.f10969e = nz0;
    }

    /* renamed from: a */
    public final void m5270a(Path.Op op) {
        Path path = this.f10966b;
        path.reset();
        Path path2 = this.f10965a;
        path2.reset();
        ArrayList arrayList = this.f10968d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            InterfaceC12298nm1 interfaceC12298nm1 = (InterfaceC12298nm1) arrayList.get(size);
            if (interfaceC12298nm1 instanceof C0821ME) {
                C0821ME c0821me = (C0821ME) interfaceC12298nm1;
                ArrayList arrayList2 = (ArrayList) c0821me.m4682f();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path mo2629d = ((InterfaceC12298nm1) arrayList2.get(size2)).mo2629d();
                    Matrix matrix = c0821me.f9243d;
                    Fd2 fd2 = c0821me.f9251l;
                    if (fd2 != null) {
                        matrix = fd2.m2323e();
                    } else {
                        matrix.reset();
                    }
                    mo2629d.transform(matrix);
                    path.addPath(mo2629d);
                }
            } else {
                path.addPath(interfaceC12298nm1.mo2629d());
            }
        }
        int i = 0;
        InterfaceC12298nm1 interfaceC12298nm12 = (InterfaceC12298nm1) arrayList.get(0);
        if (interfaceC12298nm12 instanceof C0821ME) {
            C0821ME c0821me2 = (C0821ME) interfaceC12298nm12;
            List m4682f = c0821me2.m4682f();
            while (true) {
                ArrayList arrayList3 = (ArrayList) m4682f;
                if (i >= arrayList3.size()) {
                    break;
                }
                Path mo2629d2 = ((InterfaceC12298nm1) arrayList3.get(i)).mo2629d();
                Matrix matrix2 = c0821me2.f9243d;
                Fd2 fd22 = c0821me2.f9251l;
                if (fd22 != null) {
                    matrix2 = fd22.m2323e();
                } else {
                    matrix2.reset();
                }
                mo2629d2.transform(matrix2);
                path2.addPath(mo2629d2);
                i++;
            }
        } else {
            path2.set(interfaceC12298nm12.mo2629d());
        }
        this.f10967c.op(path2, path, op);
    }

    @Override // p000.InterfaceC0278EE
    /* renamed from: b */
    public final void mo1844b(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f10968d;
            if (i >= arrayList.size()) {
                return;
            }
            ((InterfaceC12298nm1) arrayList.get(i)).mo1844b(list, list2);
            i++;
        }
    }

    @Override // p000.InterfaceC12298nm1
    /* renamed from: d */
    public final Path mo2629d() {
        Path path = this.f10967c;
        path.reset();
        NZ0 nz0 = this.f10969e;
        if (!nz0.f10257b) {
            int m4582A = AbstractC0804Lz.m4582A(nz0.f10256a);
            if (m4582A == 0) {
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.f10968d;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((InterfaceC12298nm1) arrayList.get(i)).mo2629d());
                    i++;
                }
            } else {
                if (m4582A == 1) {
                    m5270a(Path.Op.UNION);
                    return path;
                }
                if (m4582A == 2) {
                    m5270a(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (m4582A == 3) {
                    m5270a(Path.Op.INTERSECT);
                    return path;
                }
                if (m4582A == 4) {
                    m5270a(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }

    @Override // p000.InterfaceC8778Ci0
    /* renamed from: f */
    public final void mo1373f(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) listIterator.previous();
            if (interfaceC0278EE instanceof InterfaceC12298nm1) {
                this.f10968d.add((InterfaceC12298nm1) interfaceC0278EE);
                listIterator.remove();
            }
        }
    }
}
