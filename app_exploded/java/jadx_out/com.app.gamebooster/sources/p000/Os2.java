package p000;

import com.ironsource.C5126m4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Os2 {

    /* renamed from: f */
    public static int f11183f;

    /* renamed from: a */
    public ArrayList f11184a;

    /* renamed from: b */
    public int f11185b;

    /* renamed from: c */
    public int f11186c;

    /* renamed from: d */
    public ArrayList f11187d;

    /* renamed from: e */
    public int f11188e;

    /* renamed from: a */
    public final void m5423a(ArrayList arrayList) {
        int size = this.f11184a.size();
        if (this.f11188e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                Os2 os2 = (Os2) arrayList.get(i);
                if (this.f11188e == os2.f11185b) {
                    m5425c(this.f11186c, os2);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* renamed from: b */
    public final int m5424b(GO0 go0, int i) {
        int m2575n;
        int m2575n2;
        ArrayList arrayList = this.f11184a;
        if (arrayList.size() == 0) {
            return 0;
        }
        C7725nE c7725nE = (C7725nE) ((C7662mE) arrayList.get(0)).f52229T;
        go0.m2594t();
        c7725nE.mo7998b(go0, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((C7662mE) arrayList.get(i2)).mo7998b(go0, false);
        }
        if (i == 0 && c7725nE.f53070z0 > 0) {
            AbstractC12937rh0.m33917k(c7725nE, go0, arrayList, 0);
        }
        if (i == 1 && c7725nE.f53049A0 > 0) {
            AbstractC12937rh0.m33917k(c7725nE, go0, arrayList, 1);
        }
        try {
            go0.m2590p();
        } catch (Exception e) {
            System.err.println(e.toString() + IOUtils.LINE_SEPARATOR_UNIX + Arrays.toString(e.getStackTrace()).replace(C5126m4.j.f36037d, "   at ").replace(",", "\n   at").replace(C5126m4.j.f36039e, ""));
        }
        this.f11187d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            C7662mE c7662mE = (C7662mE) arrayList.get(i3);
            C10021Zi1 c10021Zi1 = new C10021Zi1(10);
            new WeakReference(c7662mE);
            GO0.m2575n(c7662mE.f52218I);
            GO0.m2575n(c7662mE.f52219J);
            GO0.m2575n(c7662mE.f52220K);
            GO0.m2575n(c7662mE.f52221L);
            GO0.m2575n(c7662mE.f52222M);
            this.f11187d.add(c10021Zi1);
        }
        if (i == 0) {
            m2575n = GO0.m2575n(c7725nE.f52218I);
            m2575n2 = GO0.m2575n(c7725nE.f52220K);
            go0.m2594t();
        } else {
            m2575n = GO0.m2575n(c7725nE.f52219J);
            m2575n2 = GO0.m2575n(c7725nE.f52221L);
            go0.m2594t();
        }
        return m2575n2 - m2575n;
    }

    /* renamed from: c */
    public final void m5425c(int i, Os2 os2) {
        Iterator it = this.f11184a.iterator();
        while (it.hasNext()) {
            C7662mE c7662mE = (C7662mE) it.next();
            ArrayList arrayList = os2.f11184a;
            if (!arrayList.contains(c7662mE)) {
                arrayList.add(c7662mE);
            }
            int i2 = os2.f11185b;
            if (i == 0) {
                c7662mE.f52263n0 = i2;
            } else {
                c7662mE.f52265o0 = i2;
            }
        }
        this.f11188e = os2.f11185b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.f11186c;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown");
        sb.append(" [");
        String m4590g = AbstractC0804Lz.m4590g(this.f11185b, "] <", sb);
        Iterator it = this.f11184a.iterator();
        while (it.hasNext()) {
            C7662mE c7662mE = (C7662mE) it.next();
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(m4590g, " ");
            m4816w.append(c7662mE.f52251h0);
            m4590g = m4816w.toString();
        }
        return AbstractC0804Lz.m4593j(m4590g, " >");
    }
}
