package p000;

import kotlin.Pair;
import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class B10 extends AbstractC0682KD {

    /* renamed from: b */
    public final C7576kx f767b;

    /* renamed from: c */
    public final C12352o41 f768c;

    public B10(C7576kx c7576kx, C12352o41 c12352o41) {
        super(new Pair(c7576kx, c12352o41));
        this.f767b = c7576kx;
        this.f768c = c12352o41;
    }

    @Override // p000.AbstractC0682KD
    /* renamed from: a */
    public final AbstractC13206tI0 mo269a(InterfaceC12998s11 interfaceC12998s11) {
        KU1 mo2810h;
        AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
        C7576kx c7576kx = this.f767b;
        InterfaceC6464dx m33614H = AbstractC12776qh2.m33614H(interfaceC12998s11, c7576kx);
        if (m33614H != null) {
            int i = AbstractC0420GR.f4973a;
            if (!AbstractC0420GR.m2611m(m33614H, EnumC7707mx.f52835c)) {
                m33614H = null;
            }
            if (m33614H != null && (mo2810h = m33614H.mo2810h()) != null) {
                return mo2810h;
            }
        }
        return X10.m8101c(W10.f16645A, c7576kx.toString(), this.f768c.f53731a);
    }

    @Override // p000.AbstractC0682KD
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f767b.m32099f());
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb.append(this.f768c);
        return sb.toString();
    }
}
