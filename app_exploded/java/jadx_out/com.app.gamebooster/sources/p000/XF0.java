package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class XF0 {

    /* renamed from: c */
    public static final XF0 f17536c = new XF0("COMPOSITION");

    /* renamed from: a */
    public final List f17537a;

    /* renamed from: b */
    public YF0 f17538b;

    public XF0(String... strArr) {
        this.f17537a = Arrays.asList(strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m8171a(int r8, java.lang.String r9) {
        /*
            r7 = this;
            java.util.List r0 = r7.f17537a
            int r1 = r0.size()
            r2 = 0
            if (r8 < r1) goto Lb
            goto L87
        Lb:
            int r1 = r0.size()
            r3 = 1
            int r1 = r1 - r3
            if (r8 != r1) goto L15
            r1 = r3
            goto L16
        L15:
            r1 = r2
        L16:
            java.lang.Object r4 = r0.get(r8)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "**"
            boolean r6 = r4.equals(r5)
            if (r6 != 0) goto L4f
            boolean r9 = r4.equals(r9)
            if (r9 != 0) goto L35
            java.lang.String r9 = "*"
            boolean r9 = r4.equals(r9)
            if (r9 == 0) goto L33
            goto L35
        L33:
            r9 = r2
            goto L36
        L35:
            r9 = r3
        L36:
            if (r1 != 0) goto L4c
            int r1 = r0.size()
            int r1 = r1 + (-2)
            if (r8 != r1) goto L87
            java.lang.Object r8 = p000.AbstractC8323vk.m35197h(r3, r0)
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r8.equals(r5)
            if (r8 == 0) goto L87
        L4c:
            if (r9 == 0) goto L87
            goto L7e
        L4f:
            if (r1 != 0) goto L7c
            int r4 = r8 + 1
            java.lang.Object r4 = r0.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = r4.equals(r9)
            if (r4 == 0) goto L7c
            int r9 = r0.size()
            int r9 = r9 + (-2)
            if (r8 == r9) goto L7e
            int r9 = r0.size()
            int r9 = r9 + (-3)
            if (r8 != r9) goto L87
            java.lang.Object r8 = p000.AbstractC8323vk.m35197h(r3, r0)
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r8.equals(r5)
            if (r8 == 0) goto L87
            goto L7e
        L7c:
            if (r1 == 0) goto L7f
        L7e:
            return r3
        L7f:
            int r8 = r8 + r3
            int r1 = r0.size()
            int r1 = r1 - r3
            if (r8 >= r1) goto L88
        L87:
            return r2
        L88:
            java.lang.Object r8 = r0.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r8.equals(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.XF0.m8171a(int, java.lang.String):boolean");
    }

    /* renamed from: b */
    public final int m8172b(int i, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List list = this.f17537a;
        if (((String) list.get(i)).equals("**")) {
            return (i != list.size() - 1 && ((String) list.get(i + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    /* renamed from: c */
    public final boolean m8173c(int i, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f17537a;
        if (i >= list.size()) {
            return false;
        }
        return ((String) list.get(i)).equals(str) || ((String) list.get(i)).equals("**") || ((String) list.get(i)).equals("*");
    }

    /* renamed from: d */
    public final boolean m8174d(int i, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f17537a;
        return i < list.size() - 1 || ((String) list.get(i)).equals("**");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && XF0.class == obj.getClass()) {
            XF0 xf0 = (XF0) obj;
            if (!this.f17537a.equals(xf0.f17537a)) {
                return false;
            }
            YF0 yf0 = this.f17538b;
            YF0 yf02 = xf0.f17538b;
            if (yf0 != null) {
                return yf0.equals(yf02);
            }
            if (yf02 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f17537a.hashCode() * 31;
        YF0 yf0 = this.f17538b;
        return hashCode + (yf0 != null ? yf0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyPath{keys=");
        sb.append(this.f17537a);
        sb.append(",resolved=");
        return GD0.m2532n(sb, this.f17538b != null, '}');
    }

    public XF0(XF0 xf0) {
        this.f17537a = new ArrayList(xf0.f17537a);
        this.f17538b = xf0.f17538b;
    }
}
