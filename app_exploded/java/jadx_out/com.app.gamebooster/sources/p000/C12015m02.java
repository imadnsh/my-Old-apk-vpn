package p000;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: m02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12015m02 implements BS1 {

    /* renamed from: a */
    public final int f52013a;

    /* renamed from: b */
    public final DS1 f52014b;

    /* renamed from: c */
    public final int[][] f52015c;

    /* renamed from: d */
    public final DS1[] f52016d;

    /* renamed from: e */
    public final C11689k02 f52017e;

    /* renamed from: f */
    public final C11689k02 f52018f;

    /* renamed from: g */
    public final C11689k02 f52019g;

    /* renamed from: h */
    public final C11689k02 f52020h;

    public C12015m02(C11852l02 c11852l02) {
        this.f52013a = c11852l02.f51311a;
        this.f52014b = c11852l02.f51312b;
        this.f52015c = c11852l02.f51313c;
        this.f52016d = c11852l02.f51314d;
        this.f52017e = c11852l02.f51315e;
        this.f52018f = c11852l02.f51316f;
        this.f52019g = c11852l02.f51317g;
        this.f52020h = c11852l02.f51318h;
    }

    /* renamed from: e */
    public static void m32348e(C11852l02 c11852l02, Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = AbstractC9615Rv1.f13502w;
                TypedArray obtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                DS1 m1190a = DS1.m1514e(context, obtainAttributes.getResourceId(0, 0), obtainAttributes.getResourceId(1, 0)).m1190a();
                obtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != 2130969808 && attributeNameResource != 2130969819) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i] = attributeNameResource;
                        i = i3;
                    }
                }
                c11852l02.m32120a(StateSet.trimStateSet(iArr2, i), m1190a);
            }
        }
    }

    /* renamed from: f */
    public static C12015m02 m32349f(Context context, TypedArray typedArray, int i) {
        XmlResourceParser xml;
        int next;
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0 || !Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return null;
        }
        C11852l02 c11852l02 = new C11852l02();
        c11852l02.m32121b();
        try {
            xml = context.getResources().getXml(resourceId);
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            c11852l02.m32121b();
        }
        try {
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (xml.getName().equals("selector")) {
                m32348e(c11852l02, context, xml, asAttributeSet, context.getTheme());
            }
            xml.close();
            if (c11852l02.f51311a == 0) {
                return null;
            }
            return new C12015m02(c11852l02);
        } catch (Throwable th) {
            if (xml != null) {
                try {
                    xml.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // p000.BS1
    /* renamed from: a */
    public final DS1 mo629a(float f) {
        return m32350g().mo629a(f);
    }

    @Override // p000.BS1
    /* renamed from: b */
    public final DS1 mo630b(int[] iArr) {
        int i;
        int i2;
        int[][] iArr2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = -1;
            i2 = this.f52013a;
            iArr2 = this.f52015c;
            if (i4 >= i2) {
                i4 = -1;
                break;
            }
            if (StateSet.stateSetMatches(iArr2[i4], iArr)) {
                break;
            }
            i4++;
        }
        if (i4 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                if (StateSet.stateSetMatches(iArr2[i3], iArr3)) {
                    i = i3;
                    break;
                }
                i3++;
            }
            i4 = i;
        }
        DS1[] ds1Arr = this.f52016d;
        C11689k02 c11689k02 = this.f52020h;
        C11689k02 c11689k022 = this.f52019g;
        C11689k02 c11689k023 = this.f52018f;
        C11689k02 c11689k024 = this.f52017e;
        if (c11689k024 == null && c11689k023 == null && c11689k022 == null && c11689k02 == null) {
            return ds1Arr[i4];
        }
        CS1 m1519k = ds1Arr[i4].m1519k();
        if (c11689k024 != null) {
            m1519k.f1904e = c11689k024.m31834c(iArr);
        }
        if (c11689k023 != null) {
            m1519k.f1905f = c11689k023.m31834c(iArr);
        }
        if (c11689k022 != null) {
            m1519k.f1907h = c11689k022.m31834c(iArr);
        }
        if (c11689k02 != null) {
            m1519k.f1906g = c11689k02.m31834c(iArr);
        }
        return m1519k.m1190a();
    }

    @Override // p000.BS1
    /* renamed from: c */
    public final DS1 mo631c() {
        return m32350g();
    }

    @Override // p000.BS1
    /* renamed from: d */
    public final DS1 mo632d(C12387oG1 c12387oG1) {
        return m32350g().mo632d(c12387oG1);
    }

    /* renamed from: g */
    public final DS1 m32350g() {
        DS1 ds1 = this.f52014b;
        C11689k02 c11689k02 = this.f52020h;
        C11689k02 c11689k022 = this.f52019g;
        C11689k02 c11689k023 = this.f52018f;
        C11689k02 c11689k024 = this.f52017e;
        if (c11689k024 == null && c11689k023 == null && c11689k022 == null && c11689k02 == null) {
            return ds1;
        }
        CS1 m1519k = ds1.m1519k();
        if (c11689k024 != null) {
            m1519k.f1904e = c11689k024.f50535b;
        }
        if (c11689k023 != null) {
            m1519k.f1905f = c11689k023.f50535b;
        }
        if (c11689k022 != null) {
            m1519k.f1907h = c11689k022.f50535b;
        }
        if (c11689k02 != null) {
            m1519k.f1906g = c11689k02.f50535b;
        }
        return m1519k.m1190a();
    }

    @Override // p000.BS1
    /* renamed from: j */
    public final boolean mo633j() {
        C11689k02 c11689k02;
        C11689k02 c11689k022;
        C11689k02 c11689k023;
        C11689k02 c11689k024;
        return this.f52013a > 1 || ((c11689k02 = this.f52017e) != null && c11689k02.f50534a > 1) || (((c11689k022 = this.f52018f) != null && c11689k022.f50534a > 1) || (((c11689k023 = this.f52019g) != null && c11689k023.f50534a > 1) || ((c11689k024 = this.f52020h) != null && c11689k024.f50534a > 1)));
    }
}
