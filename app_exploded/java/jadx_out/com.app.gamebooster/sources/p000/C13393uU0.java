package p000;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: uU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13393uU0 {

    /* renamed from: c */
    public HashMap f58468c;

    /* renamed from: d */
    public HashMap f58469d;

    /* renamed from: e */
    public float f58470e;

    /* renamed from: f */
    public HashMap f58471f;

    /* renamed from: g */
    public ArrayList f58472g;

    /* renamed from: h */
    public WX1 f58473h;

    /* renamed from: i */
    public ST0 f58474i;

    /* renamed from: j */
    public ArrayList f58475j;

    /* renamed from: k */
    public Rect f58476k;

    /* renamed from: l */
    public float f58477l;

    /* renamed from: m */
    public float f58478m;

    /* renamed from: n */
    public float f58479n;

    /* renamed from: o */
    public boolean f58480o;

    /* renamed from: a */
    public final C9975Ym1 f58466a = new C9975Ym1();

    /* renamed from: b */
    public final HashSet f58467b = new HashSet();

    /* renamed from: p */
    public int f58481p = 0;

    /* renamed from: a */
    public final void m34907a(String str) {
        AS0.m177b(str);
        this.f58467b.add(str);
    }

    /* renamed from: b */
    public final float m34908b() {
        return (long) (((this.f58478m - this.f58477l) / this.f58479n) * 1000.0f);
    }

    /* renamed from: c */
    public final Map m34909c() {
        float m31761c = AbstractC11644jl2.m31761c();
        if (m31761c != this.f58470e) {
            for (Map.Entry entry : this.f58469d.entrySet()) {
                HashMap hashMap = this.f58469d;
                String str = (String) entry.getKey();
                LU0 lu0 = (LU0) entry.getValue();
                float f = this.f58470e / m31761c;
                int i = (int) (lu0.f8703a * f);
                int i2 = (int) (lu0.f8704b * f);
                LU0 lu02 = new LU0(i, lu0.f8705c, i2, lu0.f8706d, lu0.f8707e);
                Bitmap bitmap = lu0.f8708f;
                if (bitmap != null) {
                    lu02.f8708f = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                }
                hashMap.put(str, lu02);
            }
        }
        this.f58470e = m31761c;
        return this.f58469d;
    }

    /* renamed from: d */
    public final C11275hW0 m34910d(String str) {
        int size = this.f58472g.size();
        for (int i = 0; i < size; i++) {
            C11275hW0 c11275hW0 = (C11275hW0) this.f58472g.get(i);
            String str2 = c11275hW0.f46328a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return c11275hW0;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f58475j.iterator();
        while (it.hasNext()) {
            sb.append(((KI0) it.next()).m4098a("\t"));
        }
        return sb.toString();
    }
}
