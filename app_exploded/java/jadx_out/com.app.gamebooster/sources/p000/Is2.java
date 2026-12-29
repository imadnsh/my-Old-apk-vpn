package p000;

import java.util.Arrays;
import java.util.Calendar;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Is2 {

    /* renamed from: a */
    public static int f6669a = 2;

    /* renamed from: a */
    public static String m3688a(Calendar calendar) {
        return String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))}, 3));
    }
}
