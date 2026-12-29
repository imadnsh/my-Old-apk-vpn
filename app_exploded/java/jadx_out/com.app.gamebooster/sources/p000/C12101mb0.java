package p000;

import android.view.View;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.WeakHashMap;
import kotlin.Pair;

/* renamed from: mb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12101mb0 implements Comparator {

    /* renamed from: b */
    public static final C12101mb0 f52589b = new C12101mb0(0);

    /* renamed from: c */
    public static final C12101mb0 f52590c = new C12101mb0(1);

    /* renamed from: d */
    public static final C12101mb0 f52591d = new C12101mb0(2);

    /* renamed from: e */
    public static final C12101mb0 f52592e = new C12101mb0(3);

    /* renamed from: f */
    public static final C12101mb0 f52593f = new C12101mb0(4);

    /* renamed from: g */
    public static final C12101mb0 f52594g = new C12101mb0(5);

    /* renamed from: a */
    public final /* synthetic */ int f52595a;

    public /* synthetic */ C12101mb0(int i) {
        this.f52595a = i;
    }

    /* renamed from: a */
    public static int m32499a(InterfaceC7602lM interfaceC7602lM) {
        if (interfaceC7602lM == null) {
            AbstractC0420GR.m2599a(36);
            throw null;
        }
        int i = AbstractC0420GR.f4973a;
        if (AbstractC0420GR.m2611m(interfaceC7602lM, EnumC7707mx.f52836d)) {
            return 8;
        }
        if (interfaceC7602lM instanceof InterfaceC8556zE) {
            return 7;
        }
        if (interfaceC7602lM instanceof InterfaceC14276zt1) {
            return ((InterfaceC14276zt1) interfaceC7602lM).mo899I() == null ? 6 : 5;
        }
        if (interfaceC7602lM instanceof InterfaceC9850We0) {
            return ((InterfaceC9850We0) interfaceC7602lM).mo899I() == null ? 4 : 3;
        }
        if (interfaceC7602lM instanceof InterfaceC6464dx) {
            return 2;
        }
        return interfaceC7602lM instanceof InterfaceC10161ag2 ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, java.lang.Object[]] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer valueOf;
        int i = 0;
        switch (this.f52595a) {
            case 0:
                C11612jb0 c11612jb0 = (C11612jb0) obj;
                C11612jb0 c11612jb02 = (C11612jb0) obj2;
                if (AbstractC10216az0.m10526v(c11612jb0) && AbstractC10216az0.m10526v(c11612jb02)) {
                    LayoutNode m3494s0 = IK1.m3494s0(c11612jb0);
                    LayoutNode m3494s02 = IK1.m3494s0(c11612jb02);
                    if (!AbstractC10379bz0.m10859k(m3494s0, m3494s02)) {
                        LayoutNode[] layoutNodeArr = new LayoutNode[16];
                        int i2 = 0;
                        while (m3494s0 != null) {
                            int i3 = i2 + 1;
                            if (layoutNodeArr.length < i3) {
                                int length = layoutNodeArr.length;
                                ?? r5 = new Object[Math.max(i3, length * 2)];
                                System.arraycopy(layoutNodeArr, 0, r5, 0, length);
                                layoutNodeArr = r5;
                            }
                            if (i2 != 0) {
                                System.arraycopy(layoutNodeArr, 0, layoutNodeArr, 0 + 1, i2 + 0);
                            }
                            layoutNodeArr[0] = m3494s0;
                            i2++;
                            m3494s0 = m3494s0.m9509w();
                        }
                        LayoutNode[] layoutNodeArr2 = new LayoutNode[16];
                        int i4 = 0;
                        while (m3494s02 != null) {
                            int i5 = i4 + 1;
                            if (layoutNodeArr2.length < i5) {
                                int length2 = layoutNodeArr2.length;
                                ?? r52 = new Object[Math.max(i5, length2 * 2)];
                                System.arraycopy(layoutNodeArr2, 0, r52, 0, length2);
                                layoutNodeArr2 = r52;
                            }
                            if (i4 != 0) {
                                System.arraycopy(layoutNodeArr2, 0, layoutNodeArr2, 0 + 1, i4 + 0);
                            }
                            layoutNodeArr2[0] = m3494s02;
                            i4++;
                            m3494s02 = m3494s02.m9509w();
                        }
                        int min = Math.min(i2 - 1, i4 - 1);
                        if (min >= 0) {
                            while (AbstractC10379bz0.m10859k(layoutNodeArr[i], layoutNodeArr2[i])) {
                                if (i != min) {
                                    i++;
                                }
                            }
                            return AbstractC10379bz0.m10869u(layoutNodeArr[i].m9510x(), layoutNodeArr2[i].m9510x());
                        }
                        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
                    }
                } else {
                    if (AbstractC10216az0.m10526v(c11612jb0)) {
                        return -1;
                    }
                    if (AbstractC10216az0.m10526v(c11612jb02)) {
                        return 1;
                    }
                }
                return 0;
            case 1:
                C11403iE1 m6023h = ((QP1) obj).m6023h();
                C11403iE1 m6023h2 = ((QP1) obj2).m6023h();
                int compare = Float.compare(m6023h.f47005a, m6023h2.f47005a);
                if (compare != 0) {
                    return compare;
                }
                int compare2 = Float.compare(m6023h.f47006b, m6023h2.f47006b);
                if (compare2 != 0) {
                    return compare2;
                }
                int compare3 = Float.compare(m6023h.f47008d, m6023h2.f47008d);
                return compare3 != 0 ? compare3 : Float.compare(m6023h.f47007c, m6023h2.f47007c);
            case 2:
                InterfaceC7602lM interfaceC7602lM = (InterfaceC7602lM) obj;
                InterfaceC7602lM interfaceC7602lM2 = (InterfaceC7602lM) obj2;
                int m32499a = m32499a(interfaceC7602lM2) - m32499a(interfaceC7602lM);
                if (m32499a != 0) {
                    valueOf = Integer.valueOf(m32499a);
                } else {
                    EnumC7707mx enumC7707mx = EnumC7707mx.f52836d;
                    if (AbstractC0420GR.m2611m(interfaceC7602lM, enumC7707mx) && AbstractC0420GR.m2611m(interfaceC7602lM2, enumC7707mx)) {
                        valueOf = 0;
                    } else {
                        int compareTo = interfaceC7602lM.getName().f53731a.compareTo(interfaceC7602lM2.getName().f53731a);
                        valueOf = compareTo != 0 ? Integer.valueOf(compareTo) : null;
                    }
                }
                if (valueOf != null) {
                    return valueOf.intValue();
                }
                return 0;
            case 3:
                LayoutNode layoutNode = (LayoutNode) obj;
                LayoutNode layoutNode2 = (LayoutNode) obj2;
                int m10869u = AbstractC10379bz0.m10869u(layoutNode2.f20679q, layoutNode.f20679q);
                return m10869u != 0 ? m10869u : AbstractC10379bz0.m10869u(layoutNode.hashCode(), layoutNode2.hashCode());
            case 4:
                C11403iE1 m6023h3 = ((QP1) obj).m6023h();
                C11403iE1 m6023h4 = ((QP1) obj2).m6023h();
                int compare4 = Float.compare(m6023h4.f47007c, m6023h3.f47007c);
                if (compare4 != 0) {
                    return compare4;
                }
                int compare5 = Float.compare(m6023h3.f47006b, m6023h4.f47006b);
                if (compare5 != 0) {
                    return compare5;
                }
                int compare6 = Float.compare(m6023h3.f47008d, m6023h4.f47008d);
                return compare6 != 0 ? compare6 : Float.compare(m6023h4.f47005a, m6023h3.f47005a);
            case 5:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                int compare7 = Float.compare(((C11403iE1) pair.f51157a).f47006b, ((C11403iE1) pair2.f51157a).f47006b);
                return compare7 != 0 ? compare7 : Float.compare(((C11403iE1) pair.f51157a).f47008d, ((C11403iE1) pair2.f51157a).f47008d);
            case 6:
                return AbstractC0492HP.m3133q(((Field) obj).getName(), ((Field) obj2).getName());
            case 7:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 8:
                return AbstractC0492HP.m3133q(Integer.valueOf(((C8315vd) obj).f59220b), Integer.valueOf(((C8315vd) obj2).f59220b));
            case 9:
                return AbstractC0492HP.m3133q(Integer.valueOf(((C8315vd) obj).f59220b), Integer.valueOf(((C8315vd) obj2).f59220b));
            case 10:
                return AbstractC0492HP.m3133q(AbstractC0557IR.m3546g((InterfaceC6464dx) obj).f13237a.f14001a, AbstractC0557IR.m3546g((InterfaceC6464dx) obj2).f13237a.f14001a);
            case 11:
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                float m33418g = AbstractC12631pn2.m33418g((View) obj);
                float m33418g2 = AbstractC12631pn2.m33418g((View) obj2);
                if (m33418g > m33418g2) {
                    return -1;
                }
                return m33418g < m33418g2 ? 1 : 0;
            case 12:
                long m5606a = ((C1025PN) obj).m5606a();
                long m5606a2 = ((C1025PN) obj2).m5606a();
                if (m5606a < m5606a2) {
                    return -1;
                }
                return m5606a2 == m5606a ? 0 : 1;
            case 13:
                LayoutNode layoutNode3 = (LayoutNode) obj;
                LayoutNode layoutNode4 = (LayoutNode) obj2;
                int m10869u2 = AbstractC10379bz0.m10869u(layoutNode3.f20679q, layoutNode4.f20679q);
                return m10869u2 != 0 ? m10869u2 : AbstractC10379bz0.m10869u(layoutNode3.hashCode(), layoutNode4.hashCode());
            case 14:
                Object obj3 = B11.f769a;
                Class<?> cls = ((InterfaceC9699Tj1) obj2).getClass();
                JF1 jf1 = IF1.f6249a;
                return AbstractC0492HP.m3133q(Integer.valueOf(B11.m428a(jf1.mo3768b(cls).mo8167h())), Integer.valueOf(B11.m428a(jf1.mo3768b(((InterfaceC9699Tj1) obj).getClass()).mo8167h())));
            case 15:
                C13746wf0 c13746wf0 = (C13746wf0) obj;
                C13746wf0 c13746wf02 = (C13746wf0) obj2;
                RecyclerView recyclerView = c13746wf0.f59851d;
                if ((recyclerView == null) == (c13746wf02.f59851d == null)) {
                    boolean z = c13746wf0.f59848a;
                    if (z == c13746wf02.f59848a) {
                        int i6 = c13746wf02.f59849b - c13746wf0.f59849b;
                        if (i6 != 0) {
                            return i6;
                        }
                        int i7 = c13746wf0.f59850c - c13746wf02.f59850c;
                        if (i7 != 0) {
                            return i7;
                        }
                        return 0;
                    }
                    if (!z) {
                        return 1;
                    }
                } else if (recyclerView == null) {
                    return 1;
                }
                return -1;
            case 16:
                return AbstractC0492HP.m3133q(((Method) obj).getName(), ((Method) obj2).getName());
            case 17:
                return AbstractC0492HP.m3133q(((YE0) ((VE0) obj)).getName(), ((YE0) ((VE0) obj2)).getName());
            case 18:
                C10428cG1 c10428cG1 = AbstractC12872rE0.f56022a;
                Integer m4120b = AbstractC0696KR.m4120b((C0621JR) obj, (C0621JR) obj2);
                if (m4120b != null) {
                    return m4120b.intValue();
                }
                return 0;
            case 19:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 20:
                return ((CX1) obj).f1985b - ((CX1) obj2).f1985b;
            case 21:
                return AbstractC0492HP.m3133q((Integer) ((Pair) obj).f51157a, (Integer) ((Pair) obj2).f51157a);
            case 22:
                return AbstractC0492HP.m3133q((Integer) ((Pair) obj).f51157a, (Integer) ((Pair) obj2).f51157a);
            case 23:
                Object obj4 = B11.f769a;
                Class<?> cls2 = ((InterfaceC9699Tj1) obj2).getClass();
                JF1 jf12 = IF1.f6249a;
                return AbstractC0492HP.m3133q(Integer.valueOf(B11.m428a(jf12.mo3768b(cls2).mo8167h())), Integer.valueOf(B11.m428a(jf12.mo3768b(((InterfaceC9699Tj1) obj).getClass()).mo8167h())));
            default:
                return ((View) obj).getTop() - ((View) obj2).getTop();
        }
    }
}
