package p000;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class DG1 {

    /* renamed from: a */
    public final List f2546a;

    /* renamed from: b */
    public final String f2547b;

    /* renamed from: DG1$a */
    public static final class C0217a {
        public /* synthetic */ C0217a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0217a() {
        }
    }

    static {
        new C0217a(null);
        new DG1(C12994s00.f56619a, null);
    }

    public DG1(List<String> list, String str) {
        AbstractC10379bz0.m10865q(list, "enabledKeys");
        this.f2546a = list;
        this.f2547b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DG1)) {
            return false;
        }
        DG1 dg1 = (DG1) obj;
        return AbstractC10379bz0.m10859k(this.f2546a, dg1.f2546a) && AbstractC10379bz0.m10859k(this.f2547b, dg1.f2547b);
    }

    public final int hashCode() {
        int hashCode = this.f2546a.hashCode() * 31;
        String str = this.f2547b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteFeatureFlagsResult(enabledKeys=");
        sb.append(this.f2546a);
        sb.append(", metadataJson=");
        return GD0.m2531m(sb, this.f2547b, ')');
    }
}
