package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

/* renamed from: tW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13234tW0 extends ArrayAdapter {

    /* renamed from: a */
    public ColorStateList f57790a;

    /* renamed from: b */
    public ColorStateList f57791b;

    /* renamed from: c */
    public final /* synthetic */ C13397uW0 f57792c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13234tW0(C13397uW0 c13397uW0, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.f57792c = c13397uW0;
        m34647a();
    }

    /* renamed from: a */
    public final void m34647a() {
        ColorStateList colorStateList;
        C13397uW0 c13397uW0 = this.f57792c;
        ColorStateList colorStateList2 = c13397uW0.f58503l;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f57791b = colorStateList;
        if (c13397uW0.f58502k != 0 && c13397uW0.f58503l != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{AbstractC1459Vz.m7802c(c13397uW0.f58503l.getColorForState(iArr3, 0), c13397uW0.f58502k), AbstractC1459Vz.m7802c(c13397uW0.f58503l.getColorForState(iArr2, 0), c13397uW0.f58502k), c13397uW0.f58502k});
        }
        this.f57790a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            C13397uW0 c13397uW0 = this.f57792c;
            Drawable drawable = null;
            if (c13397uW0.getText().toString().contentEquals(textView.getText()) && c13397uW0.f58502k != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(c13397uW0.f58502k);
                if (this.f57791b != null) {
                    colorDrawable.setTintList(this.f57790a);
                    drawable = new RippleDrawable(this.f57791b, colorDrawable, null);
                } else {
                    drawable = colorDrawable;
                }
            }
            textView.setBackground(drawable);
        }
        return view2;
    }
}
