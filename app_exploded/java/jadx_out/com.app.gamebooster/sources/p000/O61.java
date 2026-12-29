package p000;

import android.util.SparseBooleanArray;
import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.yoga.YogaNodeJNIBase;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class O61 {

    /* renamed from: d */
    public static final /* synthetic */ int f10652d = 0;

    /* renamed from: a */
    public final C10820ei2 f10653a;

    /* renamed from: b */
    public final C13390uS1 f10654b;

    /* renamed from: c */
    public final SparseBooleanArray f10655c = new SparseBooleanArray();

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public O61(C10820ei2 c10820ei2, C13390uS1 c13390uS1) {
        this.f10653a = c10820ei2;
        this.f10654b = c13390uS1;
    }

    /* renamed from: f */
    public static boolean m5169f(C11398iC1 c11398iC1) {
        ReadableType type;
        if (c11398iC1 == null) {
            return true;
        }
        if (c11398iC1.m30255c("collapsable") && !c11398iC1.m30253a()) {
            return false;
        }
        ReadableMapKeySetIterator keySetIterator = c11398iC1.m30256d().keySetIterator();
        while (keySetIterator.hasNextKey()) {
            ReadableMap m30256d = c11398iC1.m30256d();
            String nextKey = keySetIterator.nextKey();
            int[] iArr = No2.f10448a;
            AbstractC10379bz0.m10865q(m30256d, AdaptyImmutableMapTypeAdapterFactory.MAP);
            AbstractC10379bz0.m10865q(nextKey, "prop");
            if (!No2.f10450c.contains(nextKey)) {
                if ("pointerEvents".equals(nextKey)) {
                    String string = m30256d.getString(nextKey);
                    if (!"auto".equals(string) && !"box-none".equals(string)) {
                        return false;
                    }
                } else {
                    switch (nextKey.hashCode()) {
                        case -1989576717:
                            if (!nextKey.equals("borderRightColor") || m30256d.getType("borderRightColor") != ReadableType.Number || m30256d.getInt("borderRightColor") != 0) {
                                return false;
                            }
                            break;
                            break;
                        case -1971292586:
                            if (!nextKey.equals("borderRightWidth")) {
                                return false;
                            }
                            if (!m30256d.isNull("borderRightWidth") && m30256d.getDouble("borderRightWidth") != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                return false;
                            }
                            break;
                        case -1470826662:
                            if (!nextKey.equals("borderTopColor") || m30256d.getType("borderTopColor") != ReadableType.Number || m30256d.getInt("borderTopColor") != 0) {
                                return false;
                            }
                            break;
                        case -1452542531:
                            if (!nextKey.equals("borderTopWidth")) {
                                return false;
                            }
                            if (!m30256d.isNull("borderTopWidth") && m30256d.getDouble("borderTopWidth") != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                return false;
                            }
                            break;
                        case -1308858324:
                            if (!nextKey.equals("borderBottomColor") || m30256d.getType("borderBottomColor") != ReadableType.Number || m30256d.getInt("borderBottomColor") != 0) {
                                return false;
                            }
                            break;
                            break;
                        case -1290574193:
                            if (!nextKey.equals("borderBottomWidth")) {
                                return false;
                            }
                            if (!m30256d.isNull("borderBottomWidth") && m30256d.getDouble("borderBottomWidth") != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                return false;
                            }
                            break;
                        case -1267206133:
                            if (!nextKey.equals("opacity")) {
                                return false;
                            }
                            if (!m30256d.isNull("opacity") && m30256d.getDouble("opacity") != 1.0d) {
                                return false;
                            }
                            break;
                        case -242276144:
                            if (!nextKey.equals("borderLeftColor") || m30256d.getType("borderLeftColor") != ReadableType.Number || m30256d.getInt("borderLeftColor") != 0) {
                                return false;
                            }
                            break;
                            break;
                        case -223992013:
                            if (!nextKey.equals("borderLeftWidth")) {
                                return false;
                            }
                            if (!m30256d.isNull("borderLeftWidth") && m30256d.getDouble("borderLeftWidth") != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                return false;
                            }
                            break;
                        case 306963138:
                            if (!nextKey.equals("borderBlockStartColor") || m30256d.getType("borderBlockStartColor") != ReadableType.Number || m30256d.getInt("borderBlockStartColor") != 0) {
                                return false;
                            }
                            break;
                            break;
                        case 529642498:
                            if (!nextKey.equals("overflow")) {
                                return false;
                            }
                            if (!m30256d.isNull("overflow") && !"visible".equals(m30256d.getString("overflow"))) {
                                return false;
                            }
                            break;
                        case 684610594:
                            if (!nextKey.equals("borderBlockColor") || m30256d.getType("borderBlockColor") != ReadableType.Number || m30256d.getInt("borderBlockColor") != 0) {
                                return false;
                            }
                            break;
                        case 741115130:
                            if (!nextKey.equals("borderWidth")) {
                                return false;
                            }
                            if (!m30256d.isNull("borderWidth") && m30256d.getDouble("borderWidth") != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                return false;
                            }
                            break;
                        case 762983977:
                            if (!nextKey.equals("borderBlockEndColor") || m30256d.getType("borderBlockEndColor") != ReadableType.Number || m30256d.getInt("borderBlockEndColor") != 0) {
                                return false;
                            }
                            break;
                        case 1349188574:
                            if (!nextKey.equals(Snapshot.BORDER_RADIUS)) {
                                return false;
                            }
                            if (m30256d.hasKey("backgroundColor") && (((type = m30256d.getType("backgroundColor")) == ReadableType.Number && m30256d.getInt("backgroundColor") != 0) || type != ReadableType.Null)) {
                                return false;
                            }
                            if (m30256d.hasKey("borderWidth") && !m30256d.isNull("borderWidth") && m30256d.getDouble("borderWidth") != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m5170a(InterfaceC10746eC1 interfaceC10746eC1, InterfaceC10746eC1 interfaceC10746eC12, int i) {
        C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC12;
        R81.m6234k(c10909fC1.m29389n() != Z51.f18989a);
        for (int i2 = 0; i2 < c10909fC1.m29388m(); i2++) {
            C10909fC1 m29387l = c10909fC1.m29387l(i2);
            R81.m6234k(m29387l.f44804l == null);
            C10909fC1 c10909fC12 = (C10909fC1) interfaceC10746eC1;
            ArrayList arrayList = c10909fC12.f44805m;
            int size = arrayList == null ? 0 : arrayList.size();
            if (m29387l.m29389n() == Z51.f18991c) {
                m5170a(c10909fC12, m29387l, i);
            } else {
                m5171b(c10909fC12, m29387l, i);
            }
            ArrayList arrayList2 = c10909fC12.f44805m;
            i += (arrayList2 == null ? 0 : arrayList2.size()) - size;
        }
    }

    /* renamed from: b */
    public final void m5171b(InterfaceC10746eC1 interfaceC10746eC1, InterfaceC10746eC1 interfaceC10746eC12, int i) {
        C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC1;
        c10909fC1.getClass();
        C10909fC1 c10909fC12 = (C10909fC1) interfaceC10746eC12;
        Z51 m29389n = c10909fC1.m29389n();
        Z51 z51 = Z51.f18989a;
        R81.m6234k(m29389n == z51);
        R81.m6234k(c10909fC12.m29389n() != Z51.f18991c);
        if (c10909fC1.f44805m == null) {
            c10909fC1.f44805m = new ArrayList(4);
        }
        c10909fC1.f44805m.add(i, c10909fC12);
        c10909fC12.f44804l = c10909fC1;
        int i2 = c10909fC1.f44793a;
        C10909fC1 c10909fC13 = (C10909fC1) interfaceC10746eC12;
        C11487in2[] c11487in2Arr = {new C11487in2(c10909fC13.f44793a, i)};
        C10820ei2 c10820ei2 = this.f10653a;
        c10820ei2.f44319h.add(new Ph2(c10820ei2, i2, (int[]) null, c11487in2Arr, (int[]) null));
        if (c10909fC13.m29389n() != z51) {
            m5170a(interfaceC10746eC1, interfaceC10746eC12, i + 1);
        }
    }

    /* renamed from: c */
    public final void m5172c(InterfaceC10746eC1 interfaceC10746eC1, InterfaceC10746eC1 interfaceC10746eC12, int i) {
        C6454dm c6454dm;
        C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC1;
        int m29390o = c10909fC1.m29390o(c10909fC1.m29387l(i));
        if (c10909fC1.m29389n() != Z51.f18989a) {
            while (true) {
                C10909fC1 c10909fC12 = (C10909fC1) interfaceC10746eC1;
                if (c10909fC12.m29389n() == Z51.f18989a) {
                    c6454dm = new C6454dm(c10909fC12, m29390o, 12);
                    break;
                }
                C10909fC1 c10909fC13 = c10909fC12.f44800h;
                if (c10909fC13 == null) {
                    c6454dm = null;
                    break;
                } else {
                    m29390o = m29390o + (c10909fC12.m29389n() == Z51.f18990b ? 1 : 0) + c10909fC13.m29390o(c10909fC12);
                    interfaceC10746eC1 = c10909fC13;
                }
            }
            if (c6454dm == null) {
                return;
            }
            InterfaceC10746eC1 interfaceC10746eC13 = (C10909fC1) c6454dm.f43602c;
            m29390o = c6454dm.f43601b;
            interfaceC10746eC1 = interfaceC10746eC13;
        }
        C10909fC1 c10909fC14 = (C10909fC1) interfaceC10746eC12;
        if (c10909fC14.m29389n() != Z51.f18991c) {
            m5171b(interfaceC10746eC1, c10909fC14, m29390o);
        } else {
            m5170a(interfaceC10746eC1, c10909fC14, m29390o);
        }
    }

    /* renamed from: d */
    public final void m5173d(InterfaceC10746eC1 interfaceC10746eC1) {
        C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC1;
        int i = c10909fC1.f44793a;
        SparseBooleanArray sparseBooleanArray = this.f10655c;
        if (sparseBooleanArray.get(i)) {
            return;
        }
        sparseBooleanArray.put(i, true);
        int i2 = c10909fC1.f44806n;
        int i3 = c10909fC1.f44807o;
        for (C10909fC1 c10909fC12 = c10909fC1.f44800h; c10909fC12 != null; c10909fC12 = c10909fC12.f44800h) {
            YogaNodeJNIBase yogaNodeJNIBase = c10909fC12.f44813u;
            if (c10909fC12.m29389n() == Z51.f18989a) {
                break;
            }
            if (!c10909fC12.mo7869e()) {
                int round = Math.round(yogaNodeJNIBase.m16296e()) + i2;
                i3 = Math.round(yogaNodeJNIBase.m16297f()) + i3;
                i2 = round;
            }
        }
        m5174e(interfaceC10746eC1, i2, i3);
    }

    /* renamed from: e */
    public final void m5174e(InterfaceC10746eC1 interfaceC10746eC1, int i, int i2) {
        C10909fC1 c10909fC1;
        C10909fC1 c10909fC12 = (C10909fC1) interfaceC10746eC1;
        if (c10909fC12.m29389n() == Z51.f18991c || (c10909fC1 = c10909fC12.f44804l) == null) {
            for (int i3 = 0; i3 < c10909fC12.m29388m(); i3++) {
                C10909fC1 m29387l = c10909fC12.m29387l(i3);
                int i4 = m29387l.f44793a;
                SparseBooleanArray sparseBooleanArray = this.f10655c;
                if (!sparseBooleanArray.get(i4)) {
                    sparseBooleanArray.put(i4, true);
                    m5174e(m29387l, m29387l.f44806n + i, m29387l.f44807o + i2);
                }
            }
            return;
        }
        int i5 = c10909fC12.f44793a;
        AbstractC9783Uy1 abstractC9783Uy1 = c10909fC12.f44801i;
        if (abstractC9783Uy1 != null) {
            c10909fC1 = abstractC9783Uy1;
        }
        int i6 = c10909fC1.f44793a;
        int i7 = c10909fC12.f44808p;
        int i8 = c10909fC12.f44809q;
        Zv2 m16292a = c10909fC12.f44813u.m16292a();
        C10820ei2 c10820ei2 = this.f10653a;
        c10820ei2.f44319h.add(new C10330bi2(c10820ei2, i6, i5, i, i2, i7, i8, m16292a));
    }

    /* renamed from: g */
    public final void m5175g(InterfaceC10746eC1 interfaceC10746eC1, boolean z) {
        C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC1;
        if (c10909fC1.m29389n() != Z51.f18989a) {
            for (int m29388m = c10909fC1.m29388m() - 1; m29388m >= 0; m29388m--) {
                m5175g(c10909fC1.m29387l(m29388m), z);
            }
        }
        C10909fC1 c10909fC12 = c10909fC1.f44804l;
        if (c10909fC12 != null) {
            R81.m6236m(c10909fC12.f44805m);
            int indexOf = c10909fC12.f44805m.indexOf(c10909fC1);
            R81.m6236m(c10909fC12.f44805m);
            ((C10909fC1) c10909fC12.f44805m.remove(indexOf)).f44804l = null;
            int i = c10909fC12.f44793a;
            int[] iArr = {indexOf};
            int[] iArr2 = z ? new int[]{c10909fC1.f44793a} : null;
            C10820ei2 c10820ei2 = this.f10653a;
            c10820ei2.f44319h.add(new Ph2(c10820ei2, i, iArr, (C11487in2[]) null, iArr2));
        }
    }

    /* renamed from: h */
    public final void m5176h(InterfaceC10746eC1 interfaceC10746eC1, C11398iC1 c11398iC1) {
        C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC1;
        C10909fC1 c10909fC12 = c10909fC1.f44800h;
        if (c10909fC12 == null) {
            c10909fC1.m29378A(false);
            return;
        }
        C10909fC1 c10909fC13 = (C10909fC1) interfaceC10746eC1;
        ArrayList arrayList = c10909fC12.f44799g;
        int indexOf = arrayList == null ? -1 : arrayList.indexOf(c10909fC13);
        c10909fC12.m29394v(indexOf);
        m5175g(interfaceC10746eC1, false);
        c10909fC1.m29378A(false);
        S92 s92 = c10909fC1.f44796d;
        R81.m6236m(s92);
        int i = c10909fC1.f44793a;
        String str = c10909fC1.f44794b;
        R81.m6236m(str);
        this.f10653a.m29179b(s92, i, str, c11398iC1);
        c10909fC12.mo4762h(interfaceC10746eC1, indexOf);
        m5172c(c10909fC12, interfaceC10746eC1, indexOf);
        for (int i2 = 0; i2 < c10909fC1.m29388m(); i2++) {
            m5172c(interfaceC10746eC1, c10909fC1.m29387l(i2), i2);
        }
        StringBuilder sb = new StringBuilder("Transitioning LayoutOnlyView - tag: ");
        sb.append(c10909fC1.f44793a);
        sb.append(" - rootTag: ");
        R81.m6234k(c10909fC1.f44795c != 0);
        sb.append(c10909fC1.f44795c);
        sb.append(" - hasProps: ");
        sb.append(c11398iC1 != null);
        sb.append(" - tagsWithLayout.size: ");
        SparseBooleanArray sparseBooleanArray = this.f10655c;
        sb.append(sparseBooleanArray.size());
        AbstractC13498v50.m35065k("NativeViewHierarchyOptimizer", sb.toString());
        R81.m6234k(sparseBooleanArray.size() == 0);
        m5173d(interfaceC10746eC1);
        for (int i3 = 0; i3 < c10909fC1.m29388m(); i3++) {
            m5173d(c10909fC1.m29387l(i3));
        }
        sparseBooleanArray.clear();
    }
}
