package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: e52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10726e52 {

    /* renamed from: a */
    public final String f43820a;

    /* renamed from: b */
    public final boolean f43821b;

    /* renamed from: c */
    public final List f43822c;

    /* renamed from: d */
    public final List f43823d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    public C10726e52(String str, boolean z, List list, List list2) {
        AbstractC10379bz0.m10865q(list, "columns");
        AbstractC10379bz0.m10865q(list2, "orders");
        this.f43820a = str;
        this.f43821b = z;
        this.f43822c = list;
        this.f43823d = list2;
        List list3 = list2;
        if (list3.isEmpty()) {
            int size = list.size();
            list3 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                list3.add("ASC");
            }
        }
        this.f43823d = (List) list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10726e52) {
            C10726e52 c10726e52 = (C10726e52) obj;
            boolean z = c10726e52.f43821b;
            String str = c10726e52.f43820a;
            if (this.f43821b == z && AbstractC10379bz0.m10859k(this.f43822c, c10726e52.f43822c) && AbstractC10379bz0.m10859k(this.f43823d, c10726e52.f43823d)) {
                String str2 = this.f43820a;
                return E12.m1735v0(str2, "index_", false) ? E12.m1735v0(str, "index_", false) : str2.equals(str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f43820a;
        return this.f43823d.hashCode() + AbstractC13186t92.m34586d((((E12.m1735v0(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f43821b ? 1 : 0)) * 31, 31, this.f43822c);
    }

    public final String toString() {
        return "Index{name='" + this.f43820a + "', unique=" + this.f43821b + ", columns=" + this.f43822c + ", orders=" + this.f43823d + "'}";
    }
}
