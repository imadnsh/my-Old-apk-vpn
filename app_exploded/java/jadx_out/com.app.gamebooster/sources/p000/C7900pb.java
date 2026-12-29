package p000;

import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: pb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7900pb {

    /* renamed from: a */
    public final XmlPullParser f54923a;

    /* renamed from: b */
    public int f54924b = 0;

    /* renamed from: c */
    public final C13316ty2 f54925c;

    public C7900pb(XmlResourceParser xmlResourceParser) {
        this.f54923a = xmlResourceParser;
        C13316ty2 c13316ty2 = new C13316ty2();
        c13316ty2.f58126a = new float[64];
        this.f54925c = c13316ty2;
    }

    /* renamed from: a */
    public final float m33314a(TypedArray typedArray, String str, int i, float f) {
        if (AbstractC14007yB2.m36004H(this.f54923a, str)) {
            f = typedArray.getFloat(i, f);
        }
        m33315b(typedArray.getChangingConfigurations());
        return f;
    }

    /* renamed from: b */
    public final void m33315b(int i) {
        this.f54924b = i | this.f54924b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7900pb)) {
            return false;
        }
        C7900pb c7900pb = (C7900pb) obj;
        return AbstractC10379bz0.m10859k(this.f54923a, c7900pb.f54923a) && this.f54924b == c7900pb.f54924b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f54924b) + (this.f54923a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.f54923a);
        sb.append(", config=");
        return AbstractC8323vk.m35204o(sb, this.f54924b, ')');
    }
}
