package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* renamed from: fh2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C10980fh2 extends AbstractC0000A {
    /* renamed from: F0 */
    public static Font m29516F0(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int m29517I0 = m29517I0(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int m29517I02 = m29517I0(fontStyle, font2.getStyle());
            if (m29517I02 < m29517I0) {
                font = font2;
                m29517I0 = m29517I02;
            }
        }
        return font;
    }

    /* renamed from: I0 */
    public static int m29517I0(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p000.AbstractC0000A
    /* renamed from: A0 */
    public final Typeface mo3A0(Context context, Typeface typeface, int i, boolean z) {
        return Typeface.create(typeface, i, z);
    }

    @Override // p000.AbstractC0000A
    /* renamed from: B0 */
    public final C12922rc0 mo4B0(C12922rc0[] c12922rc0Arr, int i) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    /* renamed from: G0 */
    public final FontFamily m29518G0(C12922rc0[] c12922rc0Arr, ContentResolver contentResolver) {
        Font font;
        String str;
        ParcelFileDescriptor openFileDescriptor;
        FontFamily.Builder builder = null;
        for (C12922rc0 c12922rc0 : c12922rc0Arr) {
            if (Objects.equals(c12922rc0.f56248a.getScheme(), "systemfont")) {
                font = mo29519H0(c12922rc0);
            } else {
                try {
                    Uri uri = c12922rc0.f56248a;
                    str = c12922rc0.f56252e;
                    openFileDescriptor = contentResolver.openFileDescriptor(uri, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, null);
                } catch (IOException e) {
                    AbstractC6925S.m30742A("TypefaceCompatApi29Impl", "Font load failed", e);
                }
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    font = null;
                } else {
                    try {
                        Font.Builder ttcIndex = new Font.Builder(openFileDescriptor).setWeight(c12922rc0.f56250c).setSlant(c12922rc0.f56251d ? 1 : 0).setTtcIndex(c12922rc0.f56249b);
                        if (!TextUtils.isEmpty(str)) {
                            ttcIndex.setFontVariationSettings(str);
                        }
                        font = ttcIndex.build();
                        openFileDescriptor.close();
                    } catch (Throwable th) {
                        try {
                            openFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            }
            if (font != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(font);
                } else {
                    builder.addFont(font);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    /* renamed from: H0 */
    public Font mo29519H0(C12922rc0 c12922rc0) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    @Override // p000.AbstractC0000A
    /* renamed from: w0 */
    public final Typeface mo14w0(Context context, C10310bc0 c10310bc0, Resources resources, int i) {
        try {
            FontFamily.Builder builder = null;
            for (C10473cc0 c10473cc0 : c10310bc0.f21881a) {
                try {
                    Font build = new Font.Builder(resources, c10473cc0.f22644f).setWeight(c10473cc0.f22640b).setSlant(c10473cc0.f22641c ? 1 : 0).setTtcIndex(c10473cc0.f22643e).setFontVariationSettings(c10473cc0.f22642d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(m29516F0(build2, i).getStyle()).build();
        } catch (Exception e) {
            AbstractC6925S.m30742A("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.AbstractC0000A
    /* renamed from: x0 */
    public final Typeface mo15x0(Context context, C12922rc0[] c12922rc0Arr, int i) {
        try {
            FontFamily m29518G0 = m29518G0(c12922rc0Arr, context.getContentResolver());
            if (m29518G0 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(m29518G0).setStyle(m29516F0(m29518G0, i).getStyle()).build();
        } catch (Exception e) {
            AbstractC6925S.m30742A("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.AbstractC0000A
    /* renamed from: y0 */
    public final Typeface mo16y0(Context context, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily m29518G0 = m29518G0((C12922rc0[]) list.get(0), contentResolver);
            if (m29518G0 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(m29518G0);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily m29518G02 = m29518G0((C12922rc0[]) list.get(i2), contentResolver);
                if (m29518G02 != null) {
                    customFallbackBuilder.addCustomFallback(m29518G02);
                }
            }
            return customFallbackBuilder.setStyle(m29516F0(m29518G0, i).getStyle()).build();
        } catch (Exception e) {
            AbstractC6925S.m30742A("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.AbstractC0000A
    /* renamed from: z0 */
    public final Typeface mo17z0(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font build = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception e) {
            AbstractC6925S.m30742A("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }
}
