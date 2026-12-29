package p000;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.util.SparseArray;
import java.util.LinkedHashMap;

/* renamed from: xz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13970xz1 {

    /* renamed from: c */
    public static final String[] f60854c = {"", "_bold", "_italic", "_bold_italic"};

    /* renamed from: d */
    public static final String[] f60855d = {".ttf", ".otf"};

    /* renamed from: e */
    public static final C13970xz1 f60856e = new C13970xz1();

    /* renamed from: a */
    public final LinkedHashMap f60857a = new LinkedHashMap();

    /* renamed from: b */
    public final LinkedHashMap f60858b = new LinkedHashMap();

    /* renamed from: a */
    public final Typeface m35965a(String str, C13807wz1 c13807wz1, AssetManager assetManager) {
        Typeface create;
        Typeface create2;
        boolean z = c13807wz1.f60058a;
        int i = c13807wz1.f60059b;
        AbstractC10379bz0.m10865q(str, "fontFamilyName");
        LinkedHashMap linkedHashMap = this.f60858b;
        int i2 = 3;
        if (linkedHashMap.containsKey(str)) {
            Typeface typeface = (Typeface) linkedHashMap.get(str);
            if (Build.VERSION.SDK_INT >= 28) {
                create2 = Typeface.create(typeface, i, z);
                AbstractC10379bz0.m10862n(create2);
                return create2;
            }
            if (i < 700) {
                i2 = z ? 2 : 0;
            } else if (!z) {
                i2 = 1;
            }
            Typeface create3 = Typeface.create(typeface, i2);
            AbstractC10379bz0.m10862n(create3);
            return create3;
        }
        LinkedHashMap linkedHashMap2 = this.f60857a;
        Object obj = linkedHashMap2.get(str);
        if (obj == null) {
            obj = new C13644vz1();
            linkedHashMap2.put(str, obj);
        }
        SparseArray sparseArray = ((C13644vz1) obj).f59439a;
        if (i < 700) {
            i2 = z ? 2 : 0;
        } else if (!z) {
            i2 = 1;
        }
        Typeface typeface2 = (Typeface) sparseArray.get(i2);
        if (typeface2 != null) {
            return typeface2;
        }
        if (assetManager != null) {
            String str2 = f60854c[i2];
            for (int i3 = 0; i3 < 2; i3++) {
                try {
                    create = Typeface.createFromAsset(assetManager, AbstractC9327Mm1.m4812s("fonts/", str, str2, f60855d[i3]));
                    AbstractC10379bz0.m10864p(create, "createFromAsset(...)");
                    break;
                } catch (RuntimeException unused) {
                }
            }
        }
        create = Typeface.create(str, i2);
        AbstractC10379bz0.m10864p(create, "create(...)");
        sparseArray.put(i2, create);
        return create;
    }
}
