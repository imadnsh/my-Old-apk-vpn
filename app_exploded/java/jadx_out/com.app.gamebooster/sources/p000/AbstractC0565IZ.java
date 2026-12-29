package p000;

import java.util.ArrayList;
import org.apache.commons.p027io.IOUtils;

/* renamed from: IZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0565IZ implements InterfaceC8578zZ {

    /* renamed from: a */
    public int f6463a;

    /* renamed from: b */
    public final ArrayList f6464b;

    public AbstractC0565IZ(int i, int i2) {
        this.f6463a = (i2 & 1) != 0 ? Integer.MAX_VALUE : i;
        this.f6464b = new ArrayList();
    }

    /* renamed from: c */
    public final String m3605c() {
        String m34802X0 = AbstractC8207tz.m34802X0(this.f6464b, ",\n", null, null, null, 62);
        AbstractC10379bz0.m10865q(m34802X0, "<this>");
        return AbstractC13386uQ1.m34897n0(AbstractC13386uQ1.m34898o0(new C7826oi(m34802X0, 6), new NL1(24)), IOUtils.LINE_SEPARATOR_UNIX, null, 62);
    }
}
