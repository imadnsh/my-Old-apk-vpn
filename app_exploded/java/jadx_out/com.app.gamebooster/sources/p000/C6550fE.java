package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* renamed from: fE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6550fE {

    /* renamed from: j */
    public static final SparseIntArray f44825j;

    /* renamed from: a */
    public int f44826a;

    /* renamed from: b */
    public int f44827b;

    /* renamed from: c */
    public int f44828c;

    /* renamed from: d */
    public float f44829d;

    /* renamed from: e */
    public float f44830e;

    /* renamed from: f */
    public float f44831f;

    /* renamed from: g */
    public int f44832g;

    /* renamed from: h */
    public String f44833h;

    /* renamed from: i */
    public int f44834i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f44825j = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    /* renamed from: a */
    public final void m29402a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9777Uv1.f15864f);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            switch (f44825j.get(index)) {
                case 1:
                    this.f44830e = obtainStyledAttributes.getFloat(index, this.f44830e);
                    break;
                case 2:
                    this.f44828c = obtainStyledAttributes.getInt(index, this.f44828c);
                    break;
                case 3:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        obtainStyledAttributes.getString(index);
                        break;
                    } else {
                        String str = AbstractC10379bz0.f22179a[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    }
                case 4:
                    obtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f44826a = C6746iE.m30260f(obtainStyledAttributes, index, this.f44826a);
                    break;
                case 6:
                    this.f44827b = obtainStyledAttributes.getInteger(index, this.f44827b);
                    break;
                case 7:
                    this.f44829d = obtainStyledAttributes.getFloat(index, this.f44829d);
                    break;
                case 8:
                    this.f44832g = obtainStyledAttributes.getInteger(index, this.f44832g);
                    break;
                case 9:
                    this.f44831f = obtainStyledAttributes.getFloat(index, this.f44831f);
                    break;
                case 10:
                    int i2 = obtainStyledAttributes.peekValue(index).type;
                    if (i2 == 1) {
                        this.f44834i = obtainStyledAttributes.getResourceId(index, -1);
                        break;
                    } else if (i2 == 3) {
                        String string = obtainStyledAttributes.getString(index);
                        this.f44833h = string;
                        if (string.indexOf("/") > 0) {
                            this.f44834i = obtainStyledAttributes.getResourceId(index, -1);
                            break;
                        } else {
                            break;
                        }
                    } else {
                        obtainStyledAttributes.getInteger(index, this.f44834i);
                        break;
                    }
            }
        }
        obtainStyledAttributes.recycle();
    }
}
