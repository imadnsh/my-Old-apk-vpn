package p000;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class ZP1 {

    /* renamed from: a */
    public static final Comparator[] f19253a;

    /* renamed from: b */
    public static final C11089gK1 f19254b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            comparatorArr[i] = new W70(new W70(i == 0 ? C12101mb0.f52593f : C12101mb0.f52590c), 4);
            i++;
        }
        f19253a = comparatorArr;
        f19254b = C11089gK1.f45518F;
    }

    /* renamed from: a */
    public static final void m8958a(QP1 qp1, ArrayList arrayList, C8150t7 c8150t7, C8150t7 c8150t72, C12515p31 c12515p31) {
        KP1 kp1 = qp1.f12459d;
        Object m5135g = kp1.f7900a.m5135g(UP1.f15421m);
        if (m5135g == null) {
            m5135g = Boolean.FALSE;
        }
        boolean booleanValue = ((Boolean) m5135g).booleanValue();
        if ((booleanValue || ((Boolean) c8150t72.invoke(qp1)).booleanValue()) && ((Boolean) c8150t7.invoke(qp1)).booleanValue()) {
            arrayList.add(qp1);
        }
        if (booleanValue) {
            c12515p31.m33137i(qp1.f12462g, m8959b(qp1, c8150t7, c8150t72, QP1.m6015j(7, qp1)));
            return;
        }
        List m6015j = QP1.m6015j(7, qp1);
        int size = m6015j.size();
        for (int i = 0; i < size; i++) {
            m8958a((QP1) m6015j.get(i), arrayList, c8150t7, c8150t72, c12515p31);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00eb A[LOOP:1: B:11:0x0047->B:29:0x00eb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f1 A[EDGE_INSN: B:30:0x00f1->B:31:0x00f1 BREAK  A[LOOP:1: B:11:0x0047->B:29:0x00eb], SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.ArrayList m8959b(p000.QP1 r17, p000.C8150t7 r18, p000.C8150t7 r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZP1.m8959b(QP1, t7, t7, java.util.List):java.util.ArrayList");
    }
}
