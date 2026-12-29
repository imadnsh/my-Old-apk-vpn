package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RP1 {

    /* renamed from: a */
    public final KP1 f13103a;

    /* renamed from: b */
    public final C12678q31 f13104b;

    public RP1(QP1 qp1, AbstractC13800wx0 abstractC13800wx0) {
        this.f13103a = qp1.f12459d;
        this.f13104b = new C12678q31(QP1.m6015j(4, qp1).size());
        List m6015j = QP1.m6015j(4, qp1);
        int size = m6015j.size();
        for (int i = 0; i < size; i++) {
            QP1 qp12 = (QP1) m6015j.get(i);
            if (abstractC13800wx0.m35547a(qp12.f12462g)) {
                this.f13104b.m33468a(qp12.f12462g);
            }
        }
    }
}
