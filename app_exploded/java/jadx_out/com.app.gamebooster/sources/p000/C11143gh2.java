package p000;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.util.Objects;

/* renamed from: gh2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11143gh2 extends C10980fh2 {
    @Override // p000.C10980fh2
    /* renamed from: H0 */
    public final Font mo29519H0(C12922rc0 c12922rc0) {
        Font m11127d;
        Uri uri = c12922rc0.f56248a;
        boolean equals = Objects.equals(uri.getScheme(), "systemfont");
        String str = c12922rc0.f56252e;
        String authority = equals ? uri.getAuthority() : null;
        if (authority != null) {
            Typeface create = Typeface.create(authority, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create == null || create.equals(create2)) {
                create = null;
            }
            if (create != null && (m11127d = AbstractC10490ch2.m11127d(create)) != null) {
                if (TextUtils.isEmpty(str)) {
                    return m11127d;
                }
                try {
                    return new Font.Builder(m11127d).setFontVariationSettings(str).build();
                } catch (IOException unused) {
                    AbstractC6925S.m30751h("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
        }
        return null;
    }
}
