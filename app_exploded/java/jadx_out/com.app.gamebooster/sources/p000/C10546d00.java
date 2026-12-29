package p000;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* renamed from: d00, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10546d00 extends AbstractC11188gw2 {

    /* renamed from: d */
    public final TextView f42968d;

    /* renamed from: e */
    public final C1561XZ f42969e;

    /* renamed from: f */
    public boolean f42970f = true;

    public C10546d00(TextView textView) {
        this.f42968d = textView;
        this.f42969e = new C1561XZ(textView);
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: J */
    public final boolean mo28626J() {
        return this.f42970f;
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: T */
    public final void mo28627T(boolean z) {
        if (z) {
            TextView textView = this.f42968d;
            textView.setTransformationMethod(mo28629j0(textView.getTransformationMethod()));
        }
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: V */
    public final void mo28628V(boolean z) {
        this.f42970f = z;
        TextView textView = this.f42968d;
        textView.setTransformationMethod(mo28629j0(textView.getTransformationMethod()));
        textView.setFilters(mo28630y(textView.getFilters()));
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: j0 */
    public final TransformationMethod mo28629j0(TransformationMethod transformationMethod) {
        return this.f42970f ? ((transformationMethod instanceof C11198h00) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C11198h00(transformationMethod) : transformationMethod instanceof C11198h00 ? ((C11198h00) transformationMethod).f45985a : transformationMethod;
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: y */
    public final InputFilter[] mo28630y(InputFilter[] inputFilterArr) {
        if (!this.f42970f) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof C1561XZ) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            C1561XZ c1561xz = this.f42969e;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c1561xz;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == c1561xz) {
                return inputFilterArr;
            }
            i4++;
        }
    }
}
