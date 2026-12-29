package p000;

import java.util.ArrayList;
import java.util.TreeSet;

/* renamed from: Ss */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1256Ss {

    /* renamed from: a */
    public final int f14172a;

    /* renamed from: b */
    public final String f14173b;

    /* renamed from: c */
    public final TreeSet f14174c = new TreeSet();

    /* renamed from: d */
    public final ArrayList f14175d = new ArrayList();

    /* renamed from: e */
    public C0287EN f14176e;

    public C1256Ss(int i, String str, C0287EN c0287en) {
        this.f14172a = i;
        this.f14173b = str;
        this.f14176e = c0287en;
    }

    /* renamed from: a */
    public final boolean m6798a(long j, long j2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f14175d;
            if (i >= arrayList.size()) {
                return false;
            }
            C1193Rs c1193Rs = (C1193Rs) arrayList.get(i);
            long j3 = c1193Rs.f13412a;
            long j4 = c1193Rs.f13413b;
            if (j4 == -1) {
                if (j >= j3) {
                    return true;
                }
            } else if (j2 != -1 && j3 <= j && j + j2 <= j3 + j4) {
                return true;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1256Ss.class == obj.getClass()) {
            C1256Ss c1256Ss = (C1256Ss) obj;
            if (this.f14172a == c1256Ss.f14172a && this.f14173b.equals(c1256Ss.f14173b) && this.f14174c.equals(c1256Ss.f14174c) && this.f14176e.equals(c1256Ss.f14176e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f14176e.hashCode() + AbstractC13186t92.m34585c(this.f14172a * 31, 31, this.f14173b);
    }
}
