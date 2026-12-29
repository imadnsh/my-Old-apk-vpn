package p000;

import com.vungle.ads.internal.executor.FutureC5932b;
import java.util.Comparator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class W61 implements Comparator {

    /* renamed from: b */
    public static final W61 f16716b = new W61(0);

    /* renamed from: c */
    public static final W61 f16717c = new W61(1);

    /* renamed from: a */
    public final /* synthetic */ int f16718a;

    public /* synthetic */ W61(int i) {
        this.f16718a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f16718a) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                AbstractC10379bz0.m10865q(comparable, "a");
                AbstractC10379bz0.m10865q(comparable2, FutureC5932b.f41786b);
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                AbstractC10379bz0.m10865q(comparable3, "a");
                AbstractC10379bz0.m10865q(comparable4, FutureC5932b.f41786b);
                return comparable4.compareTo(comparable3);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f16718a) {
            case 0:
                return f16717c;
            default:
                return f16716b;
        }
    }
}
