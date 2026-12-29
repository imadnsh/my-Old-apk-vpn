package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: xd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8449xd {

    /* renamed from: a */
    public static final C8380wd f60474a = new C8380wd("");

    /* renamed from: a */
    public static final List m35810a(C8380wd c8380wd, int i, int i2, C0301Eb c0301Eb) {
        List list;
        if (i == i2 || (list = c8380wd.f59822a) == null) {
            return null;
        }
        if (i != 0 || i2 < c8380wd.f59823b.length()) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                C8315vd c8315vd = (C8315vd) list.get(i3);
                if ((c0301Eb != null ? ((Boolean) c0301Eb.invoke(c8315vd.f59219a)).booleanValue() : true) && m35811b(i, i2, c8315vd.f59220b, c8315vd.f59221c)) {
                    arrayList.add(new C8315vd(c8315vd.f59222d, C10987fk0.m29587r(c8315vd.f59220b, i, i2) - i, C10987fk0.m29587r(c8315vd.f59221c, i, i2) - i, (InterfaceC8113sd) c8315vd.f59219a));
                }
            }
            return arrayList;
        }
        if (c0301Eb == null) {
            return list;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            Object obj = list.get(i4);
            if (((Boolean) c0301Eb.invoke(((C8315vd) obj).f59219a)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* renamed from: b */
    public static final boolean m35811b(int i, int i2, int i3, int i4) {
        return ((i < i4) & (i3 < i2)) | (((i == i2) | (i3 == i4)) & (i == i3));
    }
}
