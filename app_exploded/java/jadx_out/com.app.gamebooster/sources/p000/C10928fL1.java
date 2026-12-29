package p000;

import com.ironsource.C5126m4;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: fL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C10928fL1 implements Iterable {

    /* renamed from: a */
    public C10438cL1 f44901a;

    /* renamed from: b */
    public C10438cL1 f44902b;

    /* renamed from: c */
    public final WeakHashMap f44903c = new WeakHashMap();

    /* renamed from: d */
    public int f44904d = 0;

    /* renamed from: a */
    public C10438cL1 mo5874a(Object obj) {
        C10438cL1 c10438cL1 = this.f44901a;
        while (c10438cL1 != null && !c10438cL1.f22429a.equals(obj)) {
            c10438cL1 = c10438cL1.f22431c;
        }
        return c10438cL1;
    }

    /* renamed from: b */
    public Object mo5875b(Object obj) {
        C10438cL1 mo5874a = mo5874a(obj);
        if (mo5874a == null) {
            return null;
        }
        this.f44904d--;
        WeakHashMap weakHashMap = this.f44903c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC10765eL1) it.next()).mo10640a(mo5874a);
            }
        }
        C10438cL1 c10438cL1 = mo5874a.f22432d;
        if (c10438cL1 != null) {
            c10438cL1.f22431c = mo5874a.f22431c;
        } else {
            this.f44901a = mo5874a.f22431c;
        }
        C10438cL1 c10438cL12 = mo5874a.f22431c;
        if (c10438cL12 != null) {
            c10438cL12.f22432d = c10438cL1;
        } else {
            this.f44902b = c10438cL1;
        }
        mo5874a.f22431c = null;
        mo5874a.f22432d = null;
        return mo5874a.f22430b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((p000.C10275bL1) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof p000.C10928fL1
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            fL1 r7 = (p000.C10928fL1) r7
            int r1 = r6.f44904d
            int r3 = r7.f44904d
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            bL1 r3 = (p000.C10275bL1) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            bL1 r4 = (p000.C10275bL1) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            bL1 r7 = (p000.C10275bL1) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            return r0
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10928fL1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            C10275bL1 c10275bL1 = (C10275bL1) it;
            if (!c10275bL1.hasNext()) {
                return i;
            }
            i += ((Map.Entry) c10275bL1.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C10275bL1 c10275bL1 = new C10275bL1(this.f44901a, this.f44902b, 0);
        this.f44903c.put(c10275bL1, Boolean.FALSE);
        return c10275bL1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(C5126m4.j.f36037d);
        Iterator it = iterator();
        while (true) {
            C10275bL1 c10275bL1 = (C10275bL1) it;
            if (!c10275bL1.hasNext()) {
                sb.append(C5126m4.j.f36039e);
                return sb.toString();
            }
            sb.append(((Map.Entry) c10275bL1.next()).toString());
            if (c10275bL1.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
