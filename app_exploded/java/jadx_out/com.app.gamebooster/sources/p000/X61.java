package p000;

import java.io.Serializable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X61 extends AbstractC8883Eg1 implements Serializable {

    /* renamed from: b */
    public static final X61 f17411b = new X61(0);

    /* renamed from: c */
    public static final X61 f17412c = new X61(1);

    /* renamed from: a */
    public final /* synthetic */ int f17413a;

    public /* synthetic */ X61(int i) {
        this.f17413a = i;
    }

    @Override // p000.AbstractC8883Eg1
    /* renamed from: a */
    public final AbstractC8883Eg1 mo1940a() {
        switch (this.f17413a) {
            case 0:
                return f17412c;
            default:
                return f17411b;
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f17413a) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.f17413a) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
