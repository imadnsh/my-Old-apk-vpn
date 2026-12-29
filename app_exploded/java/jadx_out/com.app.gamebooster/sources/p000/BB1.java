package p000;

import android.graphics.BlendMode;
import android.graphics.RenderNode;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.view.WindowInsets;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class BB1 {
    /* renamed from: C */
    public static /* bridge */ /* synthetic */ boolean m462C(Object obj) {
        return obj instanceof BlendMode;
    }

    /* renamed from: D */
    public static /* synthetic */ void m463D() {
    }

    /* renamed from: b */
    public static /* bridge */ /* synthetic */ BlendMode m465b(Object obj) {
        return (BlendMode) obj;
    }

    /* renamed from: d */
    public static /* synthetic */ RenderNode m467d() {
        return new RenderNode("AndroidEdgeEffectOverscrollEffect");
    }

    /* renamed from: e */
    public static /* synthetic */ Typeface.CustomFallbackBuilder m468e(FontFamily fontFamily) {
        return new Typeface.CustomFallbackBuilder(fontFamily);
    }

    /* renamed from: j */
    public static /* synthetic */ FontFamily.Builder m473j(Font font) {
        return new FontFamily.Builder(font);
    }

    /* renamed from: m */
    public static /* synthetic */ WindowInsets.Builder m476m() {
        return new WindowInsets.Builder();
    }

    /* renamed from: o */
    public static /* synthetic */ void m478o() {
    }
}
