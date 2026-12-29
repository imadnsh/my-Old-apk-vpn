package p000;

import java.util.Objects;

/* renamed from: us0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C13459us0 extends AbstractC10848es0 {
    @Override // p000.AbstractC10848es0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C13459us0 mo29210c(Object obj) {
        obj.getClass();
        m29208a(obj);
        return this;
    }

    /* renamed from: h */
    public AbstractC13622vs0 mo35004h() {
        int i = this.f44437b;
        if (i == 0) {
            int i2 = AbstractC13622vs0.f59376c;
            return C12059mG1.f52299j;
        }
        if (i != 1) {
            AbstractC13622vs0 m35232n = AbstractC13622vs0.m35232n(i, this.f44436a);
            this.f44437b = m35232n.size();
            this.f44438c = true;
            return m35232n;
        }
        Object obj = this.f44436a[0];
        Objects.requireNonNull(obj);
        int i3 = AbstractC13622vs0.f59376c;
        return new C11600jV1(obj);
    }
}
