package p000;

import android.text.Html;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class VX1 {

    /* renamed from: a */
    public static final Pattern f16313a = Pattern.compile("(&#13;)?&#10;");

    /* renamed from: a */
    public static String m7664a(CharSequence charSequence) {
        return f16313a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
