package p000;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Pr2 extends AbstractC0370Fe {

    /* renamed from: d */
    public final Pattern f11935d;

    public Pr2() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f11935d = Pattern.compile("\\A\\d+");
    }

    @Override // p000.AbstractC0370Fe
    /* renamed from: a */
    public final boolean mo1933a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // p000.AbstractC0370Fe
    /* renamed from: b */
    public final boolean mo2325b() {
        boolean mo2325b = super.mo2325b();
        if (!mo2325b || Build.VERSION.SDK_INT >= 29) {
            return mo2325b;
        }
        boolean z = Mr2.f9699a;
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage == null) {
            return false;
        }
        Matcher matcher = this.f11935d.matcher(currentWebViewPackage.versionName);
        return matcher.find() && Integer.parseInt(currentWebViewPackage.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
