package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* renamed from: hE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6680hE {

    /* renamed from: n */
    public static final SparseIntArray f46171n;

    /* renamed from: a */
    public float f46172a;

    /* renamed from: b */
    public float f46173b;

    /* renamed from: c */
    public float f46174c;

    /* renamed from: d */
    public float f46175d;

    /* renamed from: e */
    public float f46176e;

    /* renamed from: f */
    public float f46177f;

    /* renamed from: g */
    public float f46178g;

    /* renamed from: h */
    public int f46179h;

    /* renamed from: i */
    public float f46180i;

    /* renamed from: j */
    public float f46181j;

    /* renamed from: k */
    public float f46182k;

    /* renamed from: l */
    public boolean f46183l;

    /* renamed from: m */
    public float f46184m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f46171n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    /* renamed from: a */
    public final void m29990a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9777Uv1.f15867i);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            switch (f46171n.get(index)) {
                case 1:
                    this.f46172a = obtainStyledAttributes.getFloat(index, this.f46172a);
                    break;
                case 2:
                    this.f46173b = obtainStyledAttributes.getFloat(index, this.f46173b);
                    break;
                case 3:
                    this.f46174c = obtainStyledAttributes.getFloat(index, this.f46174c);
                    break;
                case 4:
                    this.f46175d = obtainStyledAttributes.getFloat(index, this.f46175d);
                    break;
                case 5:
                    this.f46176e = obtainStyledAttributes.getFloat(index, this.f46176e);
                    break;
                case 6:
                    this.f46177f = obtainStyledAttributes.getDimension(index, this.f46177f);
                    break;
                case 7:
                    this.f46178g = obtainStyledAttributes.getDimension(index, this.f46178g);
                    break;
                case 8:
                    this.f46180i = obtainStyledAttributes.getDimension(index, this.f46180i);
                    break;
                case 9:
                    this.f46181j = obtainStyledAttributes.getDimension(index, this.f46181j);
                    break;
                case 10:
                    this.f46182k = obtainStyledAttributes.getDimension(index, this.f46182k);
                    break;
                case 11:
                    this.f46183l = true;
                    this.f46184m = obtainStyledAttributes.getDimension(index, this.f46184m);
                    break;
                case 12:
                    this.f46179h = C6746iE.m30260f(obtainStyledAttributes, index, this.f46179h);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }
}
