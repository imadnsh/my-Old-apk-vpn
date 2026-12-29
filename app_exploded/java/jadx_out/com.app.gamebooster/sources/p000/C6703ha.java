package p000;

import android.text.Layout;
import android.text.TextPaint;
import com.unity3d.services.UnityAdsConstants;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import kotlin.Pair;

/* renamed from: ha */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6703ha implements InterfaceC12461ol1 {

    /* renamed from: a */
    public final String f46365a;

    /* renamed from: b */
    public final F92 f46366b;

    /* renamed from: c */
    public final List f46367c;

    /* renamed from: d */
    public final List f46368d;

    /* renamed from: e */
    public final InterfaceC9033Hb0 f46369e;

    /* renamed from: f */
    public final InterfaceC2015cR f46370f;

    /* renamed from: g */
    public final C6507eb f46371g;

    /* renamed from: h */
    public final CharSequence f46372h;

    /* renamed from: i */
    public final C11738kJ0 f46373i;

    /* renamed from: j */
    public C12555pI1 f46374j;

    /* renamed from: k */
    public final boolean f46375k;

    /* renamed from: l */
    public final int f46376l;

    /* JADX WARN: Code restructure failed: missing block: B:461:0x009d, code lost:
    
        if (r7 == 1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0883 A[LOOP:6: B:282:0x0881->B:283:0x0883, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0898  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0155 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00ab  */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C6703ha(java.lang.String r41, p000.F92 r42, java.util.List r43, java.util.List r44, p000.InterfaceC9033Hb0 r45, p000.InterfaceC2015cR r46) {
        /*
            Method dump skipped, instructions count: 2391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6703ha.<init>(java.lang.String, F92, java.util.List, java.util.List, Hb0, cR):void");
    }

    @Override // p000.InterfaceC12461ol1
    /* renamed from: a */
    public final boolean mo30075a() {
        C12555pI1 c12555pI1 = this.f46374j;
        if (c12555pI1 != null ? c12555pI1.m33202m() : false) {
            return true;
        }
        if (!this.f46375k && AbstractC8978Ga2.m2694f(this.f46366b)) {
            Ow2 ow2 = C1237SZ.f13975a;
            Ow2 ow22 = C1237SZ.f13975a;
            InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) ow22.f11278a;
            if (interfaceC10548d02 == null) {
                if (C0972OZ.m5262d()) {
                    interfaceC10548d02 = ow22.m5465p();
                    ow22.f11278a = interfaceC10548d02;
                } else {
                    interfaceC10548d02 = QF0.f12350b;
                }
            }
            if (((Boolean) interfaceC10548d02.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC12461ol1
    /* renamed from: b */
    public final float mo30076b() {
        return this.f46373i.m31910c();
    }

    @Override // p000.InterfaceC12461ol1
    /* renamed from: c */
    public final float mo30077c() {
        float f;
        C11738kJ0 c11738kJ0 = this.f46373i;
        float f2 = c11738kJ0.f50753e;
        TextPaint textPaint = c11738kJ0.f50750b;
        if (!Float.isNaN(f2)) {
            return c11738kJ0.f50753e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = c11738kJ0.f50749a;
        lineInstance.setText(new C1984bw(charSequence.length(), charSequence));
        PriorityQueue priorityQueue = new PriorityQueue(10, new C8579za(15));
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new Pair(Integer.valueOf(i), Integer.valueOf(next)));
            } else {
                Pair pair = (Pair) priorityQueue.peek();
                if (pair != null && ((Number) pair.f51158b).intValue() - ((Number) pair.f51157a).intValue() < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new Pair(Integer.valueOf(i), Integer.valueOf(next)));
                }
            }
            i = next;
        }
        if (priorityQueue.isEmpty()) {
            f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        } else {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Pair pair2 = (Pair) it.next();
            float desiredWidth = Layout.getDesiredWidth(c11738kJ0.m31909b(), ((Number) pair2.f51157a).intValue(), ((Number) pair2.f51158b).intValue(), textPaint);
            while (it.hasNext()) {
                Pair pair3 = (Pair) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(c11738kJ0.m31909b(), ((Number) pair3.f51157a).intValue(), ((Number) pair3.f51158b).intValue(), textPaint));
            }
            f = desiredWidth;
        }
        c11738kJ0.f50753e = f;
        return f;
    }
}
