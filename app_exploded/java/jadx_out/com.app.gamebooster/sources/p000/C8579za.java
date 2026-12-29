package p000;

import android.view.View;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.media3.common.Format;
import com.applovin.impl.C2601h8;
import com.applovin.impl.C2611i8;
import com.swmansion.reanimated.layoutReanimation.SharedTransitionManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* renamed from: za */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8579za implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ int f61873a;

    public /* synthetic */ C8579za(int i) {
        this.f61873a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z;
        int lambda$sortViewsByTags$0;
        int m12522a;
        switch (this.f61873a) {
            case 0:
                return AbstractC10379bz0.m10869u(((C10849es1) obj2).f44439a, ((C10849es1) obj).f44439a);
            case 1:
                return ((Format) obj2).bitrate - ((Format) obj).bitrate;
            case 2:
                return Integer.compare(((C1454Vu) obj2).f16565b, ((C1454Vu) obj).f16565b);
            case 3:
                if (obj == obj2) {
                    return 0;
                }
                if (obj == null) {
                    return 1;
                }
                if (obj2 == null) {
                    return -1;
                }
                return String.CASE_INSENSITIVE_ORDER.compare(obj, obj2);
            case 4:
                return AbstractC10379bz0.m10869u(((C11847kz0) obj).f51293b, ((C11847kz0) obj2).f51293b);
            case 5:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 6:
                return Integer.compare(((C6494eQ) ((List) obj).get(0)).f44088f, ((C6494eQ) ((List) obj2).get(0)).f44088f);
            case 7:
                return ((C6431dQ) Collections.max((List) obj)).compareTo((C6431dQ) Collections.max((List) obj2));
            case 8:
                List list = (List) obj;
                List list2 = (List) obj2;
                int i = 11;
                return C0679KA.m4078f(C7737nQ.m32700c((C7737nQ) Collections.max(list, new C8579za(10)), (C7737nQ) Collections.max(list2, new C8579za(10)))).mo4079a(list.size(), list2.size()).mo4080b((C7737nQ) Collections.max(list, new C8579za(i)), (C7737nQ) Collections.max(list2, new C8579za(i)), new C8579za(i)).mo4083e();
            case 9:
                return ((C7533kQ) ((List) obj).get(0)).compareTo((C7533kQ) ((List) obj2).get(0));
            case 10:
                return C7737nQ.m32700c((C7737nQ) obj, (C7737nQ) obj2);
            case 11:
                C7737nQ c7737nQ = (C7737nQ) obj;
                C7737nQ c7737nQ2 = (C7737nQ) obj2;
                boolean z2 = c7737nQ.f53185e;
                int i2 = c7737nQ.f53190j;
                AbstractC8883Eg1 mo1940a = (z2 && c7737nQ.f53188h) ? C7804oQ.f53974j : C7804oQ.f53974j.mo1940a();
                boolean z3 = c7737nQ.f53186f.forceLowestBitrate;
                AbstractC0817MA abstractC0817MA = AbstractC0817MA.f9205a;
                if (z3) {
                    abstractC0817MA = abstractC0817MA.mo4080b(Integer.valueOf(i2), Integer.valueOf(c7737nQ2.f53190j), C7804oQ.f53974j.mo1940a());
                }
                return abstractC0817MA.mo4080b(Integer.valueOf(c7737nQ.f53191k), Integer.valueOf(c7737nQ2.f53191k), mo1940a).mo4080b(Integer.valueOf(i2), Integer.valueOf(c7737nQ2.f53190j), mo1940a).mo4083e();
            case 12:
                AbstractC10552d20 abstractC10552d20 = (AbstractC10552d20) obj;
                AbstractC10552d20 abstractC10552d202 = (AbstractC10552d20) obj2;
                if (abstractC10552d20 != null || abstractC10552d202 != null) {
                    if (abstractC10552d20 != null) {
                        if (abstractC10552d202 != null) {
                            long timestampMs = abstractC10552d20.getTimestampMs() - abstractC10552d202.getTimestampMs();
                            if (timestampMs != 0) {
                                if (timestampMs < 0) {
                                }
                            }
                        }
                        return 1;
                    }
                    return -1;
                }
                return 0;
            case 13:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    byte b = bArr[i3];
                    byte b2 = bArr2[i3];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 14:
                AbstractC11627jg0 abstractC11627jg0 = (AbstractC11627jg0) obj;
                AbstractC11627jg0 abstractC11627jg02 = (AbstractC11627jg0) obj2;
                boolean z4 = abstractC11627jg0.f50197F;
                if ((z4 && abstractC11627jg02.f50197F) || ((z = abstractC11627jg0.f50198G) && abstractC11627jg02.f50198G)) {
                    return Integer.signum(abstractC11627jg02.f50196E - abstractC11627jg0.f50196E);
                }
                if (!z4) {
                    if (!abstractC11627jg02.f50197F) {
                        if (!z) {
                            if (!abstractC11627jg02.f50198G) {
                                return 0;
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            case 15:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                return (((Number) pair.f51158b).intValue() - ((Number) pair.f51157a).intValue()) - (((Number) pair2.f51158b).intValue() - ((Number) pair2.f51157a).intValue());
            case 16:
                LayoutNode layoutNode = (LayoutNode) obj;
                LayoutNode layoutNode2 = (LayoutNode) obj2;
                float f = layoutNode.f20652H.f61021p.f52510D;
                float f2 = layoutNode2.f20652H.f61021p.f52510D;
                return f == f2 ? AbstractC10379bz0.m10869u(layoutNode.m9510x(), layoutNode2.m9510x()) : Float.compare(f, f2);
            case 17:
                return AbstractC10379bz0.m10869u(((IL0) obj).getIndex(), ((IL0) obj2).getIndex());
            case 18:
                AbstractC1129Qs abstractC1129Qs = (AbstractC1129Qs) obj;
                AbstractC1129Qs abstractC1129Qs2 = (AbstractC1129Qs) obj2;
                long j = abstractC1129Qs.f12740f;
                long j2 = abstractC1129Qs2.f12740f;
                return j - j2 == 0 ? abstractC1129Qs.compareTo(abstractC1129Qs2) : j < j2 ? -1 : 1;
            case 19:
                lambda$sortViewsByTags$0 = SharedTransitionManager.lambda$sortViewsByTags$0((View) obj, (View) obj2);
                return lambda$sortViewsByTags$0;
            case 20:
                return ((C10624dW1) obj).f43410a - ((C10624dW1) obj2).f43410a;
            case 21:
                return Float.compare(((C10624dW1) obj).f43412c, ((C10624dW1) obj2).f43412c);
            case 22:
                TX1 tx1 = (TX1) obj;
                TX1 tx12 = (TX1) obj2;
                int compare = Integer.compare(tx12.f14773b, tx1.f14773b);
                if (compare != 0) {
                    return compare;
                }
                int compareTo = tx1.f14774c.compareTo(tx12.f14774c);
                return compareTo != 0 ? compareTo : tx1.f14775d.compareTo(tx12.f14775d);
            case 23:
                TX1 tx13 = (TX1) obj;
                TX1 tx14 = (TX1) obj2;
                int compare2 = Integer.compare(tx14.f14772a, tx13.f14772a);
                if (compare2 != 0) {
                    return compare2;
                }
                int compareTo2 = tx14.f14774c.compareTo(tx13.f14774c);
                return compareTo2 != 0 ? compareTo2 : tx14.f14775d.compareTo(tx13.f14775d);
            case 24:
                return ((C11487in2) obj).f47333b - ((C11487in2) obj2).f47333b;
            case 25:
                return Integer.compare(((C13624vs2) obj).f59379a.f59998b, ((C13624vs2) obj2).f59379a.f59998b);
            case 26:
                return Long.compare(((C13461us2) obj).f58688b, ((C13461us2) obj2).f58688b);
            case 27:
                ArrayList arrayList = (ArrayList) obj2;
                Long l = 0L;
                Iterator it = ((ArrayList) obj).iterator();
                Long l2 = l;
                while (it.hasNext()) {
                    l2 = Long.valueOf(((Long) it.next()).longValue() + l2.longValue());
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    l = Long.valueOf(((Long) it2.next()).longValue() + l.longValue());
                }
                return l2.compareTo(l);
            default:
                m12522a = C2601h8.m12522a((C2611i8) obj, (C2611i8) obj2);
                return m12522a;
        }
    }
}
