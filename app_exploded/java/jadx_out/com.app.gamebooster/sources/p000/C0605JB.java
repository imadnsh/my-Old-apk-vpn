package p000;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.apache.commons.p027io.IOUtils;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, m32050d2 = {"LJB;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "runtime"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: JB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class C0605JB extends RuntimeException {

    /* renamed from: a */
    public final E31 f6947a;

    /* renamed from: b */
    public final E31 f6948b;

    /* renamed from: c */
    public final C12349o31 f6949c;

    /* renamed from: d */
    public final int f6950d;

    public C0605JB(E31 e31, E31 e312, C12349o31 c12349o31, int i, Exception exc) {
        super(exc);
        this.f6947a = e31;
        this.f6948b = e312;
        this.f6949c = c12349o31;
        this.f6950d = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        List list;
        StringBuilder sb = new StringBuilder("\n            |Failed to execute op number ");
        sb.append(this.f6950d);
        sb.append(":\n            |");
        C12734qQ1 m10831N = AbstractC10379bz0.m10831N(new C0541IB(this, null));
        if (m10831N.hasNext()) {
            Object next = m10831N.next();
            if (m10831N.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (m10831N.hasNext()) {
                    arrayList.add(m10831N.next());
                }
                list = arrayList;
            } else {
                list = Uv2.m7483R(next);
            }
        } else {
            list = C12994s00.f56619a;
        }
        sb.append(AbstractC8207tz.m34802X0(AbstractC8207tz.m34821q1(50, list), IOUtils.LINE_SEPARATOR_UNIX, null, null, null, 62));
        sb.append("\n            ");
        return AbstractC13977y12.m35974f0(sb.toString());
    }
}
