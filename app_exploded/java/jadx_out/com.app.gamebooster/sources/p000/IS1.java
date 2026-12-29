package p000;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IS1 implements Nl2 {

    /* renamed from: a */
    public static final IS1 f6365a = new IS1();

    /* renamed from: b */
    public static final C9568Qz0 f6366b = C9568Qz0.m6130w("c", "v", "i", "o");

    @Override // p000.Nl2
    /* renamed from: i */
    public final Object mo3552i(AbstractC12704qC0 abstractC12704qC0, float f) {
        if (abstractC12704qC0.mo2240g() == 1) {
            abstractC12704qC0.beginArray();
        }
        abstractC12704qC0.beginObject();
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        boolean z = false;
        while (abstractC12704qC0.hasNext()) {
            int mo2243i = abstractC12704qC0.mo2243i(f6366b);
            if (mo2243i == 0) {
                z = abstractC12704qC0.mo2239e();
            } else if (mo2243i == 1) {
                arrayList = GC0.m2510c(abstractC12704qC0, f);
            } else if (mo2243i == 2) {
                arrayList2 = GC0.m2510c(abstractC12704qC0, f);
            } else if (mo2243i != 3) {
                abstractC12704qC0.mo2244p();
                abstractC12704qC0.skipValue();
            } else {
                arrayList3 = GC0.m2510c(abstractC12704qC0, f);
            }
        }
        abstractC12704qC0.endObject();
        if (abstractC12704qC0.mo2240g() == 2) {
            abstractC12704qC0.endArray();
        }
        if (arrayList == null || arrayList2 == null || arrayList3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayList.isEmpty()) {
            return new HS1(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayList.size();
        PointF pointF = (PointF) arrayList.get(0);
        ArrayList arrayList4 = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = (PointF) arrayList.get(i);
            int i2 = i - 1;
            arrayList4.add(new C1219SH(AbstractC14135z01.m36258a((PointF) arrayList.get(i2), (PointF) arrayList3.get(i2)), AbstractC14135z01.m36258a(pointF2, (PointF) arrayList2.get(i)), pointF2));
        }
        if (z) {
            PointF pointF3 = (PointF) arrayList.get(0);
            int i3 = size - 1;
            arrayList4.add(new C1219SH(AbstractC14135z01.m36258a((PointF) arrayList.get(i3), (PointF) arrayList3.get(i3)), AbstractC14135z01.m36258a(pointF3, (PointF) arrayList2.get(0)), pointF3));
        }
        return new HS1(pointF, z, arrayList4);
    }
}
