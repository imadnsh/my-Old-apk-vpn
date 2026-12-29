package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Pq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9497Pq1 {

    /* renamed from: a */
    public final C13262tg2 f11913a;

    /* renamed from: b */
    public final ArrayList f11914b;

    /* renamed from: c */
    public final String f11915c;

    /* renamed from: d */
    public final C9497Pq1 f11916d;

    public C9497Pq1(C13262tg2 c13262tg2, ArrayList arrayList, String str) {
        this.f11913a = c13262tg2;
        this.f11914b = arrayList;
        this.f11915c = str;
        C9497Pq1 c9497Pq1 = null;
        if (str != null) {
            C13262tg2 m34680a = c13262tg2 != null ? c13262tg2.m34680a() : null;
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C13262tg2 c13262tg22 = (C13262tg2) it.next();
                arrayList2.add(c13262tg22 != null ? c13262tg22.m34680a() : null);
            }
            c9497Pq1 = new C9497Pq1(m34680a, arrayList2, null);
        }
        this.f11916d = c9497Pq1;
    }
}
