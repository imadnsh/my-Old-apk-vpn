package p000;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LQ0 {

    /* renamed from: b */
    public static final LQ0 f8683b = new LQ0(new MQ0(new LocaleList(new Locale[0])));

    /* renamed from: a */
    public final MQ0 f8684a;

    public LQ0(MQ0 mq0) {
        this.f8684a = mq0;
    }

    /* renamed from: a */
    public static LQ0 m4340a(String str) {
        if (str == null || str.isEmpty()) {
            return f8683b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = KQ0.f7905a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return new LQ0(new MQ0(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LQ0) {
            return this.f8684a.equals(((LQ0) obj).f8684a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8684a.f9321a.hashCode();
    }

    public final String toString() {
        return this.f8684a.f9321a.toString();
    }
}
