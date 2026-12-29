package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import p000.AbstractC1331U2;
import p000.AbstractC7595lF;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k */
    public static final PorterDuff.Mode f20836k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a */
    public int f20837a;

    /* renamed from: b */
    public Object f20838b;

    /* renamed from: c */
    public byte[] f20839c;

    /* renamed from: d */
    public Parcelable f20840d;

    /* renamed from: e */
    public int f20841e;

    /* renamed from: f */
    public int f20842f;

    /* renamed from: g */
    public ColorStateList f20843g;

    /* renamed from: h */
    public PorterDuff.Mode f20844h;

    /* renamed from: i */
    public String f20845i;

    /* renamed from: j */
    public String f20846j;

    public IconCompat() {
        this.f20837a = -1;
        this.f20839c = null;
        this.f20840d = null;
        this.f20841e = 0;
        this.f20842f = 0;
        this.f20843g = null;
        this.f20844h = f20836k;
        this.f20845i = null;
    }

    /* renamed from: a */
    public static IconCompat m9582a(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f20841e = i;
        iconCompat.f20838b = "";
        iconCompat.f20846j = "";
        return iconCompat;
    }

    /* renamed from: b */
    public final int m9583b() {
        int i = this.f20837a;
        if (i != -1) {
            if (i == 2) {
                return this.f20841e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        int i2 = Build.VERSION.SDK_INT;
        Object obj = this.f20838b;
        if (i2 >= 28) {
            return AbstractC7595lF.m32172h(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e) {
            AbstractC6925S.m30752i("IconCompat", "Unable to get icon resource", e);
            return 0;
        } catch (NoSuchMethodException e2) {
            AbstractC6925S.m30752i("IconCompat", "Unable to get icon resource", e2);
            return 0;
        } catch (InvocationTargetException e3) {
            AbstractC6925S.m30752i("IconCompat", "Unable to get icon resource", e3);
            return 0;
        }
    }

    /* renamed from: c */
    public final int m9584c() {
        int i = this.f20837a;
        if (i != -1) {
            return i;
        }
        int i2 = Build.VERSION.SDK_INT;
        Object obj = this.f20838b;
        if (i2 >= 28) {
            return AbstractC7595lF.m32179o(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e) {
            AbstractC6925S.m30752i("IconCompat", "Unable to get icon type " + obj, e);
            return -1;
        } catch (NoSuchMethodException e2) {
            AbstractC6925S.m30752i("IconCompat", "Unable to get icon type " + obj, e2);
            return -1;
        } catch (InvocationTargetException e3) {
            AbstractC6925S.m30752i("IconCompat", "Unable to get icon type " + obj, e3);
            return -1;
        }
    }

    /* renamed from: d */
    public final Uri m9585d() {
        int i = this.f20837a;
        if (i != -1) {
            if (i == 4 || i == 6) {
                return Uri.parse((String) this.f20838b);
            }
            throw new IllegalStateException("called getUri() on " + this);
        }
        int i2 = Build.VERSION.SDK_INT;
        Object obj = this.f20838b;
        if (i2 >= 28) {
            return AbstractC7595lF.m32180p(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e) {
            AbstractC6925S.m30752i("IconCompat", "Unable to get icon uri", e);
            return null;
        } catch (NoSuchMethodException e2) {
            AbstractC6925S.m30752i("IconCompat", "Unable to get icon uri", e2);
            return null;
        } catch (InvocationTargetException e3) {
            AbstractC6925S.m30752i("IconCompat", "Unable to get icon uri", e3);
            return null;
        }
    }

    /* renamed from: e */
    public final Icon m9586e(Context context) {
        Icon createWithBitmap;
        int i = Build.VERSION.SDK_INT;
        int i2 = this.f20837a;
        String str = null;
        r2 = null;
        InputStream openInputStream = null;
        str = null;
        str = null;
        switch (i2) {
            case -1:
                return (Icon) this.f20838b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                createWithBitmap = Icon.createWithBitmap((Bitmap) this.f20838b);
                break;
            case 2:
                if (i2 == -1) {
                    Object obj = this.f20838b;
                    if (i >= 28) {
                        str = AbstractC7595lF.m32173i(obj);
                    } else {
                        try {
                            str = (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
                        } catch (IllegalAccessException e) {
                            AbstractC6925S.m30752i("IconCompat", "Unable to get icon package", e);
                        } catch (NoSuchMethodException e2) {
                            AbstractC6925S.m30752i("IconCompat", "Unable to get icon package", e2);
                        } catch (InvocationTargetException e3) {
                            AbstractC6925S.m30752i("IconCompat", "Unable to get icon package", e3);
                        }
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("called getResPackage() on " + this);
                    }
                    String str2 = this.f20846j;
                    str = (str2 == null || TextUtils.isEmpty(str2)) ? ((String) this.f20838b).split(":", -1)[0] : this.f20846j;
                }
                createWithBitmap = Icon.createWithResource(str, this.f20841e);
                break;
            case 3:
                createWithBitmap = Icon.createWithData((byte[]) this.f20838b, this.f20841e, this.f20842f);
                break;
            case 4:
                createWithBitmap = Icon.createWithContentUri((String) this.f20838b);
                break;
            case 5:
                createWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) this.f20838b);
                break;
            case 6:
                if (i >= 30) {
                    createWithBitmap = AbstractC1331U2.m7214a(m9585d());
                    break;
                } else {
                    if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + m9585d());
                    }
                    Uri m9585d = m9585d();
                    String scheme = m9585d.getScheme();
                    if ("content".equals(scheme) || "file".equals(scheme)) {
                        try {
                            openInputStream = context.getContentResolver().openInputStream(m9585d);
                        } catch (Exception e4) {
                            AbstractC6925S.m30742A("IconCompat", "Unable to load image from URI: " + m9585d, e4);
                        }
                    } else {
                        try {
                            File file = new File((String) this.f20838b);
                            openInputStream = AbstractC7152a.m31037g(new FileInputStream(file), file);
                        } catch (FileNotFoundException e5) {
                            AbstractC6925S.m30742A("IconCompat", "Unable to load image from path: " + m9585d, e5);
                        }
                    }
                    if (openInputStream == null) {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + m9585d());
                    }
                    createWithBitmap = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(openInputStream));
                    break;
                }
                break;
        }
        ColorStateList colorStateList = this.f20843g;
        if (colorStateList != null) {
            createWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f20844h;
        if (mode != f20836k) {
            createWithBitmap.setTintMode(mode);
        }
        return createWithBitmap;
    }

    public final String toString() {
        String str;
        if (this.f20837a == -1) {
            return String.valueOf(this.f20838b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f20837a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f20837a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f20838b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f20838b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f20846j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m9583b())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f20841e);
                if (this.f20842f != 0) {
                    sb.append(" off=");
                    sb.append(this.f20842f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f20838b);
                break;
        }
        if (this.f20843g != null) {
            sb.append(" tint=");
            sb.append(this.f20843g);
        }
        if (this.f20844h != f20836k) {
            sb.append(" mode=");
            sb.append(this.f20844h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i) {
        this.f20839c = null;
        this.f20840d = null;
        this.f20841e = 0;
        this.f20842f = 0;
        this.f20843g = null;
        this.f20844h = f20836k;
        this.f20845i = null;
        this.f20837a = i;
    }
}
