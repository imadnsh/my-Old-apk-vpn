package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* renamed from: gE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6615gE {

    /* renamed from: a */
    public int f45447a;

    /* renamed from: b */
    public int f45448b;

    /* renamed from: c */
    public float f45449c;

    /* renamed from: d */
    public float f45450d;

    /* renamed from: a */
    public final void m29758a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9777Uv1.f15865g);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 1) {
                this.f45449c = obtainStyledAttributes.getFloat(index, this.f45449c);
            } else if (index == 0) {
                int i2 = obtainStyledAttributes.getInt(index, this.f45447a);
                this.f45447a = i2;
                this.f45447a = C6746iE.f46998d[i2];
            } else if (index == 4) {
                this.f45448b = obtainStyledAttributes.getInt(index, this.f45448b);
            } else if (index == 3) {
                this.f45450d = obtainStyledAttributes.getFloat(index, this.f45450d);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
