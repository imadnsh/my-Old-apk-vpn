package p000;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: Ck0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8782Ck0 extends AbstractC8836Dk0 {

    /* renamed from: n */
    public static final C8782Ck0 f2179n;

    /* renamed from: d */
    public final List f2180d;

    /* renamed from: e */
    public final List f2181e;

    /* renamed from: f */
    public final List f2182f;

    /* renamed from: g */
    public final List f2183g;

    /* renamed from: h */
    public final List f2184h;

    /* renamed from: i */
    public final List f2185i;

    /* renamed from: j */
    public final Format f2186j;

    /* renamed from: k */
    public final List f2187k;

    /* renamed from: l */
    public final Map f2188l;

    /* renamed from: m */
    public final List f2189m;

    static {
        List list = Collections.EMPTY_LIST;
        f2179n = new C8782Ck0("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public C8782Ck0(String str, List list, List list2, List list3, List list4, List list5, List list6, Format format, List list7, boolean z, Map map, List list8) {
        super(str, list, z);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list2.size(); i++) {
            Uri uri = ((C8728Bk0) list2.get(i)).f1260a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m1376b(list3, arrayList);
        m1376b(list4, arrayList);
        m1376b(list5, arrayList);
        m1376b(list6, arrayList);
        this.f2180d = Collections.unmodifiableList(arrayList);
        this.f2181e = Collections.unmodifiableList(list2);
        this.f2182f = Collections.unmodifiableList(list3);
        this.f2183g = Collections.unmodifiableList(list4);
        this.f2184h = Collections.unmodifiableList(list5);
        this.f2185i = Collections.unmodifiableList(list6);
        this.f2186j = format;
        this.f2187k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f2188l = Collections.unmodifiableMap(map);
        this.f2189m = Collections.unmodifiableList(list8);
    }

    /* renamed from: b */
    public static void m1376b(List list, ArrayList arrayList) {
        for (int i = 0; i < list.size(); i++) {
            Uri uri = ((C8674Ak0) list.get(i)).f480a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    /* renamed from: c */
    public static ArrayList m1377c(List list, int i, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            Object obj = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    StreamKey streamKey = (StreamKey) list2.get(i3);
                    if (streamKey.groupIndex == i && streamKey.streamIndex == i2) {
                        arrayList.add(obj);
                        break;
                    }
                    i3++;
                }
            }
        }
        return arrayList;
    }

    @Override // p000.AbstractC8836Dk0
    /* renamed from: a */
    public final Object mo1378a(List list) {
        ArrayList m1377c = m1377c(this.f2181e, 0, list);
        List list2 = Collections.EMPTY_LIST;
        return new C8782Ck0(this.f2870a, this.f2871b, m1377c, list2, m1377c(this.f2183g, 1, list), m1377c(this.f2184h, 2, list), list2, this.f2186j, this.f2187k, this.f2872c, this.f2188l, this.f2189m);
    }
}
