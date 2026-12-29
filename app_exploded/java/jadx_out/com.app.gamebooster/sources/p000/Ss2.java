package p000;

import android.content.Context;
import com.ironsource.mediationsdk.C5142d;
import java.io.File;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class Ss2 {
    /* renamed from: a */
    public static void m6799a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: b */
    public static File m6800b(Context context, String str) {
        AbstractC10379bz0.m10865q(context, C5142d.f36183E);
        File file = new File(context.getCacheDir(), "widget_logos");
        file.mkdirs();
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!Character.isLetterOrDigit(charAt)) {
                charAt = '_';
            }
            arrayList.add(Character.valueOf(charAt));
        }
        return new File(file, AbstractC0804Lz.m4593j(AbstractC8207tz.m34802X0(arrayList, "", null, null, null, 62), ".png"));
    }
}
