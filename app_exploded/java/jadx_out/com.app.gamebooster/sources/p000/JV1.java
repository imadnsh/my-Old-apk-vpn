package p000;

import android.content.ComponentName;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.provider.Settings;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class JV1 {

    /* renamed from: a */
    public static final Object f7197a = AbstractC10949fW0.m29437j0(new Pair("com.android.inputmethod.latin", new Pair(2132018721, 2132018721)), new Pair("com.google.android.inputmethod.latin", new Pair(2132018751, 2132018750)), new Pair("com.touchtype.swiftkey", new Pair(2132018758, 2132018757)), new Pair("com.google.android.googlequicksearchbox", new Pair(2132018753, 2132018752)), new Pair("com.google.android.tts", new Pair(2132018753, 2132018752)), new Pair("ru.yandex.androidkeyboard", new Pair(2132018760, 2132018759)), new Pair("com.samsung.android.honeyboard", new Pair(2132018756, 2132018755)));

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public static final int m3804a(S92 s92) {
        ComponentName unflattenFromString;
        AbstractC10379bz0.m10865q(s92, "<this>");
        String string = Settings.Secure.getString(s92.getContentResolver(), "default_input_method");
        String str = null;
        if (string != null && (unflattenFromString = ComponentName.unflattenFromString(string)) != null) {
            str = unflattenFromString.getPackageName();
        }
        boolean m3485j0 = IK1.m3485j0(s92);
        AbstractC10379bz0.m10865q("Current IME: " + str, "message");
        Pair pair = (Pair) f7197a.get(str);
        if (pair == null) {
            pair = new Pair(2132018751, 2132018750);
        }
        int intValue = ((Number) pair.f51157a).intValue();
        int intValue2 = ((Number) pair.f51158b).intValue();
        if (m3485j0 && Build.VERSION.SDK_INT > 29) {
            intValue = intValue2;
        }
        TypedArray obtainStyledAttributes = s92.obtainStyledAttributes(intValue, AbstractC9669Sv1.f14234a);
        AbstractC10379bz0.m10864p(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int color = obtainStyledAttributes.getColor(0, -16777216);
            int i = obtainStyledAttributes.getInt(1, 0);
            obtainStyledAttributes.recycle();
            return Color.argb(Color.alpha(color), C10987fk0.m29587r(Color.red(color) + i, 0, 255), C10987fk0.m29587r(Color.green(color) + i, 0, 255), C10987fk0.m29587r(Color.blue(color) + i, 0, 255));
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
