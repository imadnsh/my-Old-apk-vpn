package p000;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: xz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8471xz extends AbstractC8402wz {
    /* renamed from: v0 */
    public static void m35963v0(List list) {
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    /* renamed from: w0 */
    public static void m35964w0(List list, Comparator comparator) {
        AbstractC10379bz0.m10865q(list, "<this>");
        AbstractC10379bz0.m10865q(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
