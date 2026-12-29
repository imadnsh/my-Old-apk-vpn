package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import android.util.Xml;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* renamed from: SD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1215SD {

    /* renamed from: a */
    public boolean f13743a = false;

    /* renamed from: b */
    public int f13744b;

    /* renamed from: c */
    public int f13745c;

    /* renamed from: d */
    public float f13746d;

    /* renamed from: e */
    public String f13747e;

    /* renamed from: f */
    public boolean f13748f;

    /* renamed from: g */
    public int f13749g;

    public C1215SD(C1215SD c1215sd, Object obj) {
        c1215sd.getClass();
        this.f13744b = c1215sd.f13744b;
        m6671b(obj);
    }

    /* renamed from: a */
    public static void m6670a(Context context, XmlResourceParser xmlResourceParser, HashMap hashMap) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC9777Uv1.f15862d);
        int indexCount = obtainStyledAttributes.getIndexCount();
        String str = null;
        int i = 0;
        boolean z = false;
        Object obj = null;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            int i3 = 1;
            if (index == 0) {
                str = obtainStyledAttributes.getString(index);
                if (str != null && str.length() > 0) {
                    str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                }
            } else if (index == 10) {
                str = obtainStyledAttributes.getString(index);
                z = true;
            } else if (index == 1) {
                obj = Boolean.valueOf(obtainStyledAttributes.getBoolean(index, false));
                i = 6;
            } else {
                int i4 = 3;
                if (index == 3) {
                    obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                } else {
                    i4 = 4;
                    if (index == 2) {
                        obj = Integer.valueOf(obtainStyledAttributes.getColor(index, 0));
                    } else {
                        if (index == 7) {
                            obj = Float.valueOf(TypedValue.applyDimension(1, obtainStyledAttributes.getDimension(index, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), context.getResources().getDisplayMetrics()));
                        } else if (index == 4) {
                            obj = Float.valueOf(obtainStyledAttributes.getDimension(index, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                        } else {
                            i4 = 5;
                            if (index == 5) {
                                obj = Float.valueOf(obtainStyledAttributes.getFloat(index, Float.NaN));
                                i = 2;
                            } else {
                                if (index == 6) {
                                    obj = Integer.valueOf(obtainStyledAttributes.getInteger(index, -1));
                                } else if (index == 9) {
                                    obj = obtainStyledAttributes.getString(index);
                                } else {
                                    i3 = 8;
                                    if (index == 8) {
                                        int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                                        if (resourceId == -1) {
                                            resourceId = obtainStyledAttributes.getInt(index, -1);
                                        }
                                        obj = Integer.valueOf(resourceId);
                                    }
                                }
                                i = i3;
                            }
                        }
                        i = 7;
                    }
                }
                i = i4;
            }
        }
        if (str != null && obj != null) {
            C1215SD c1215sd = new C1215SD();
            c1215sd.f13744b = i;
            c1215sd.f13743a = z;
            c1215sd.m6671b(obj);
            hashMap.put(str, c1215sd);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public final void m6671b(Object obj) {
        switch (AbstractC0804Lz.m4582A(this.f13744b)) {
            case 0:
            case 7:
                this.f13745c = ((Integer) obj).intValue();
                break;
            case 1:
                this.f13746d = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.f13749g = ((Integer) obj).intValue();
                break;
            case 4:
                this.f13747e = (String) obj;
                break;
            case 5:
                this.f13748f = ((Boolean) obj).booleanValue();
                break;
            case 6:
                this.f13746d = ((Float) obj).floatValue();
                break;
        }
    }
}
