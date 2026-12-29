package p000;

import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;

/* renamed from: f52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10889f52 {

    /* renamed from: a */
    public final String f44645a;

    /* renamed from: b */
    public final Object f44646b;

    /* renamed from: c */
    public final Set f44647c;

    /* renamed from: d */
    public final Set f44648d;

    public C10889f52(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        AbstractC10379bz0.m10865q(abstractSet, "foreignKeys");
        this.f44645a = str;
        this.f44646b = map;
        this.f44647c = abstractSet;
        this.f44648d = abstractSet2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x01de, code lost:
    
        r9 = p000.AbstractC13019s81.m34104k(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01e2, code lost:
    
        r3.close();
     */
    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.C10889f52 m29304a(p000.C10479ce0 r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10889f52.m29304a(ce0, java.lang.String):f52");
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10889f52)) {
            return false;
        }
        C10889f52 c10889f52 = (C10889f52) obj;
        if (!this.f44645a.equals(c10889f52.f44645a) || !this.f44646b.equals(c10889f52.f44646b) || !AbstractC10379bz0.m10859k(this.f44647c, c10889f52.f44647c)) {
            return false;
        }
        Set set2 = this.f44648d;
        if (set2 == null || (set = c10889f52.f44648d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.f44647c.hashCode() + ((this.f44646b.hashCode() + (this.f44645a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f44645a + "', columns=" + this.f44646b + ", foreignKeys=" + this.f44647c + ", indices=" + this.f44648d + '}';
    }
}
