package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: wd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8380wd implements CharSequence {

    /* renamed from: a */
    public final List f59822a;

    /* renamed from: b */
    public final String f59823b;

    /* renamed from: c */
    public final ArrayList f59824c;

    /* renamed from: d */
    public final ArrayList f59825d;

    static {
        PH1 ph1 = PL1.f11493a;
    }

    public C8380wd(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.f59822a = list;
        this.f59823b = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                C8315vd c8315vd = (C8315vd) list.get(i);
                Object obj = c8315vd.f59219a;
                if (obj instanceof PX1) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(c8315vd);
                } else if (obj instanceof C12787ql1) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(c8315vd);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.f59824c = arrayList;
        this.f59825d = arrayList2;
        List m34819o1 = arrayList2 != null ? AbstractC8207tz.m34819o1(new C12101mb0(8), arrayList2) : null;
        List list2 = m34819o1;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        int i2 = ((C8315vd) AbstractC8207tz.m34795Q0(m34819o1)).f59221c;
        C12349o31 c12349o31 = AbstractC13474ux0.f58731a;
        C12349o31 c12349o312 = new C12349o31(1);
        c12349o312.m32900a(i2);
        int size2 = m34819o1.size();
        for (int i3 = 1; i3 < size2; i3++) {
            C8315vd c8315vd2 = (C8315vd) m34819o1.get(i3);
            while (true) {
                if (c12349o312.f53714b != 0) {
                    int m32903d = c12349o312.m32903d();
                    int i4 = c8315vd2.f59220b;
                    int i5 = c8315vd2.f59221c;
                    if (i4 >= m32903d) {
                        c12349o312.m32904e(c12349o312.f53714b - 1);
                    } else if (i5 > m32903d) {
                        AbstractC13308tw0.m34767a("Paragraph overlap not allowed, end " + i5 + " should be less than or equal to " + m32903d);
                    }
                }
            }
            c12349o312.m32900a(c8315vd2.f59221c);
        }
    }

    /* renamed from: a */
    public final List m35483a(int i) {
        List list = this.f59822a;
        if (list == null) {
            return C12994s00.f56619a;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            C8315vd c8315vd = (C8315vd) obj;
            if ((c8315vd.f59219a instanceof LO0) && AbstractC8449xd.m35811b(0, i, c8315vd.f59220b, c8315vd.f59221c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x009f, code lost:
    
        if (r3.isEmpty() != false) goto L29;
     */
    @Override // java.lang.CharSequence
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C8380wd subSequence(int r11, int r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 > r12) goto L5
            r1 = 1
            goto L6
        L5:
            r1 = r0
        L6:
            r2 = 41
            java.lang.String r3 = "start ("
            if (r1 != 0) goto L26
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r11)
            java.lang.String r4 = ") should be less or equal to end ("
            r1.append(r4)
            r1.append(r12)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            p000.AbstractC13308tw0.m34767a(r1)
        L26:
            java.lang.String r1 = r10.f59823b
            if (r11 != 0) goto L31
            int r4 = r1.length()
            if (r12 != r4) goto L31
            return r10
        L31:
            java.lang.String r1 = r1.substring(r11, r12)
            java.lang.String r4 = "substring(...)"
            p000.AbstractC10379bz0.m10864p(r1, r4)
            wd r4 = p000.AbstractC8449xd.f60474a
            if (r11 > r12) goto L3f
            goto L59
        L3f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            r4.append(r11)
            java.lang.String r3 = ") should be less than or equal to end ("
            r4.append(r3)
            r4.append(r12)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            p000.AbstractC13308tw0.m34767a(r2)
        L59:
            java.util.List r2 = r10.f59822a
            if (r2 != 0) goto L5e
            goto La1
        L5e:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r2.size()
            r3.<init>(r4)
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
        L6e:
            if (r0 >= r4) goto L9b
            java.lang.Object r5 = r2.get(r0)
            vd r5 = (p000.C8315vd) r5
            int r6 = r5.f59220b
            int r7 = r5.f59221c
            boolean r6 = p000.AbstractC8449xd.m35811b(r11, r12, r6, r7)
            if (r6 == 0) goto L98
            vd r6 = new vd
            java.lang.Object r8 = r5.f59219a
            int r9 = r5.f59220b
            int r9 = java.lang.Math.max(r11, r9)
            int r9 = r9 - r11
            int r7 = java.lang.Math.min(r12, r7)
            int r7 = r7 - r11
            java.lang.String r5 = r5.f59222d
            r6.<init>(r5, r9, r7, r8)
            r3.add(r6)
        L98:
            int r0 = r0 + 1
            goto L6e
        L9b:
            boolean r11 = r3.isEmpty()
            if (r11 == 0) goto La2
        La1:
            r3 = 0
        La2:
            wd r11 = new wd
            r11.<init>(r3, r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8380wd.subSequence(int, int):wd");
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f59823b.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8380wd)) {
            return false;
        }
        C8380wd c8380wd = (C8380wd) obj;
        return AbstractC10379bz0.m10859k(this.f59823b, c8380wd.f59823b) && AbstractC10379bz0.m10859k(this.f59822a, c8380wd.f59822a);
    }

    public final int hashCode() {
        int hashCode = this.f59823b.hashCode() * 31;
        List list = this.f59822a;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f59823b.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f59823b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C8380wd(int r1, java.lang.String r2, java.util.ArrayList r3) {
        /*
            r0 = this;
            r1 = r1 & 2
            if (r1 == 0) goto L6
            s00 r3 = p000.C12994s00.f56619a
        L6:
            wd r1 = p000.AbstractC8449xd.f60474a
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto Lf
            r3 = 0
        Lf:
            r0.<init>(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8380wd.<init>(int, java.lang.String, java.util.ArrayList):void");
    }

    public /* synthetic */ C8380wd(String str) {
        this(str, C12994s00.f56619a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C8380wd(java.lang.String r2, java.util.List r3) {
        /*
            r1 = this;
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L9
            r3 = 0
        L9:
            java.util.List r3 = (java.util.List) r3
            r1.<init>(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8380wd.<init>(java.lang.String, java.util.List):void");
    }
}
