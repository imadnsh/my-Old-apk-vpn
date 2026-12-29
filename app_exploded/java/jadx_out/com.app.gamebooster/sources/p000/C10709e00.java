package p000;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* renamed from: e00, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10709e00 extends AbstractC11188gw2 {

    /* renamed from: d */
    public final C10546d00 f43746d;

    public C10709e00(TextView textView) {
        this.f43746d = new C10546d00(textView);
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: J */
    public final boolean mo28626J() {
        return this.f43746d.f42970f;
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: T */
    public final void mo28627T(boolean z) {
        if (C0972OZ.m5262d()) {
            this.f43746d.mo28627T(z);
        }
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: V */
    public final void mo28628V(boolean z) {
        boolean m5262d = C0972OZ.m5262d();
        C10546d00 c10546d00 = this.f43746d;
        if (m5262d) {
            c10546d00.mo28628V(z);
        } else {
            c10546d00.f42970f = z;
        }
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: j0 */
    public final TransformationMethod mo28629j0(TransformationMethod transformationMethod) {
        return !C0972OZ.m5262d() ? transformationMethod : this.f43746d.mo28629j0(transformationMethod);
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: y */
    public final InputFilter[] mo28630y(InputFilter[] inputFilterArr) {
        return !C0972OZ.m5262d() ? inputFilterArr : this.f43746d.mo28630y(inputFilterArr);
    }
}
