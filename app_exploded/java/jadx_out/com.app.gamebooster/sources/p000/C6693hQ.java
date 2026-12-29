package p000;

import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Util;
import com.ironsource.C5211o4;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: hQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6693hQ extends TrackSelectionParameters {

    /* renamed from: A */
    public static final String f46265A;

    /* renamed from: B */
    public static final String f46266B;

    /* renamed from: j */
    public static final String f46267j;

    /* renamed from: k */
    public static final String f46268k;

    /* renamed from: l */
    public static final String f46269l;

    /* renamed from: m */
    public static final String f46270m;

    /* renamed from: n */
    public static final String f46271n;

    /* renamed from: o */
    public static final String f46272o;

    /* renamed from: p */
    public static final String f46273p;

    /* renamed from: q */
    public static final String f46274q;

    /* renamed from: r */
    public static final String f46275r;

    /* renamed from: s */
    public static final String f46276s;

    /* renamed from: t */
    public static final String f46277t;

    /* renamed from: u */
    public static final String f46278u;

    /* renamed from: v */
    public static final String f46279v;

    /* renamed from: w */
    public static final String f46280w;

    /* renamed from: x */
    public static final String f46281x;

    /* renamed from: y */
    public static final String f46282y;

    /* renamed from: z */
    public static final String f46283z;

    /* renamed from: a */
    public final boolean f46284a;

    /* renamed from: b */
    public final boolean f46285b;

    /* renamed from: c */
    public final boolean f46286c;

    /* renamed from: d */
    public final boolean f46287d;

    /* renamed from: e */
    public final boolean f46288e;

    /* renamed from: f */
    public final boolean f46289f;

    /* renamed from: g */
    public final boolean f46290g;

    /* renamed from: h */
    public final SparseArray f46291h;

    /* renamed from: i */
    public final SparseBooleanArray f46292i;

    static {
        new C6693hQ(new C6627gQ());
        f46267j = Util.intToStringMaxRadix(1000);
        f46268k = Util.intToStringMaxRadix(1001);
        f46269l = Util.intToStringMaxRadix(1002);
        f46270m = Util.intToStringMaxRadix(1003);
        f46271n = Util.intToStringMaxRadix(1004);
        f46272o = Util.intToStringMaxRadix(1005);
        f46273p = Util.intToStringMaxRadix(1006);
        f46274q = Util.intToStringMaxRadix(1007);
        f46275r = Util.intToStringMaxRadix(1008);
        f46276s = Util.intToStringMaxRadix(1009);
        f46277t = Util.intToStringMaxRadix(1010);
        f46278u = Util.intToStringMaxRadix(1011);
        f46279v = Util.intToStringMaxRadix(1012);
        f46280w = Util.intToStringMaxRadix(C5211o4.f36846i);
        f46281x = Util.intToStringMaxRadix(C5211o4.f36847j);
        f46282y = Util.intToStringMaxRadix(1015);
        f46283z = Util.intToStringMaxRadix(C5211o4.f36849l);
        f46265A = Util.intToStringMaxRadix(1017);
        f46266B = Util.intToStringMaxRadix(1018);
    }

    public C6693hQ(C6627gQ c6627gQ) {
        super(c6627gQ);
        this.f46284a = c6627gQ.f45587a;
        this.f46285b = c6627gQ.f45588b;
        this.f46286c = c6627gQ.f45589c;
        this.f46287d = c6627gQ.f45590d;
        this.f46288e = c6627gQ.f45591e;
        this.f46289f = c6627gQ.f45592f;
        this.f46290g = c6627gQ.f45593g;
        this.f46291h = c6627gQ.f45594h;
        this.f46292i = c6627gQ.f45595i;
    }

    @Override // androidx.media3.common.TrackSelectionParameters
    public final TrackSelectionParameters.Builder buildUpon() {
        return new C6627gQ(this);
    }

    @Override // androidx.media3.common.TrackSelectionParameters
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6693hQ.class == obj.getClass()) {
            C6693hQ c6693hQ = (C6693hQ) obj;
            if (super.equals(c6693hQ) && this.f46284a == c6693hQ.f46284a && this.f46285b == c6693hQ.f46285b && this.f46286c == c6693hQ.f46286c && this.f46287d == c6693hQ.f46287d && this.f46288e == c6693hQ.f46288e && this.f46289f == c6693hQ.f46289f && this.f46290g == c6693hQ.f46290g) {
                SparseBooleanArray sparseBooleanArray = c6693hQ.f46292i;
                SparseBooleanArray sparseBooleanArray2 = this.f46292i;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            SparseArray sparseArray = c6693hQ.f46291h;
                            SparseArray sparseArray2 = this.f46291h;
                            int size2 = sparseArray2.size();
                            if (sparseArray.size() == size2) {
                                for (int i2 = 0; i2 < size2; i2++) {
                                    int indexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i2));
                                    if (indexOfKey >= 0) {
                                        Map map = (Map) sparseArray2.valueAt(i2);
                                        Map map2 = (Map) sparseArray.valueAt(indexOfKey);
                                        if (map2.size() == map.size()) {
                                            for (Map.Entry entry : map.entrySet()) {
                                                Vc2 vc2 = (Vc2) entry.getKey();
                                                if (map2.containsKey(vc2) && Util.areEqual(entry.getValue(), map2.get(vc2))) {
                                                }
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        } else {
                            if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i)) < 0) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.media3.common.TrackSelectionParameters
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.f46284a ? 1 : 0)) * 961) + (this.f46285b ? 1 : 0)) * 961) + (this.f46286c ? 1 : 0)) * 28629151) + (this.f46287d ? 1 : 0)) * 31) + (this.f46288e ? 1 : 0)) * 31) + (this.f46289f ? 1 : 0)) * 961) + (this.f46290g ? 1 : 0)) * 31;
    }

    @Override // androidx.media3.common.TrackSelectionParameters
    public final Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putBoolean(f46267j, this.f46284a);
        bundle.putBoolean(f46268k, false);
        bundle.putBoolean(f46269l, this.f46285b);
        bundle.putBoolean(f46281x, false);
        bundle.putBoolean(f46270m, this.f46286c);
        bundle.putBoolean(f46271n, false);
        bundle.putBoolean(f46272o, false);
        bundle.putBoolean(f46273p, false);
        bundle.putBoolean(f46282y, false);
        bundle.putBoolean(f46266B, this.f46287d);
        bundle.putBoolean(f46283z, this.f46288e);
        bundle.putBoolean(f46274q, this.f46289f);
        bundle.putBoolean(f46275r, false);
        bundle.putBoolean(f46276s, this.f46290g);
        bundle.putBoolean(f46265A, false);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        int i = 0;
        while (true) {
            SparseArray sparseArray2 = this.f46291h;
            if (i >= sparseArray2.size()) {
                SparseBooleanArray sparseBooleanArray = this.f46292i;
                int[] iArr = new int[sparseBooleanArray.size()];
                for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
                    iArr[i2] = sparseBooleanArray.keyAt(i2);
                }
                bundle.putIntArray(f46280w, iArr);
                return bundle;
            }
            int keyAt = sparseArray2.keyAt(i);
            for (Map.Entry entry : ((Map) sparseArray2.valueAt(i)).entrySet()) {
                if (entry.getValue() != null) {
                    throw new ClassCastException();
                }
                arrayList2.add((Vc2) entry.getKey());
                arrayList.add(Integer.valueOf(keyAt));
            }
            bundle.putIntArray(f46277t, Uv2.m7527r0(arrayList));
            bundle.putParcelableArrayList(f46278u, BundleCollectionUtil.toBundleArrayList(arrayList2, new C0658Jr(5)));
            bundle.putSparseParcelableArray(f46279v, BundleCollectionUtil.toBundleSparseArray(sparseArray, new C0658Jr(6)));
            i++;
        }
    }
}
