package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C42 extends View {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f1584a;

    /* renamed from: b */
    public final /* synthetic */ D42 f1585b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C42(D42 d42, Context context, ViewGroup viewGroup) {
        super(context);
        this.f1585b = d42;
        this.f1584a = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        D42 d42 = this.f1585b;
        ArrayList arrayList = d42.f2417b;
        Drawable background = this.f1584a.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        if (d42.f2420e != color) {
            d42.f2420e = color;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ArrayList arrayList2 = ((C9233Kt1) arrayList.get(size)).f8254a;
                int size2 = arrayList2.size() - 1;
                if (size2 >= 0) {
                    throw AbstractC13186t92.m34590h(size2, arrayList2);
                }
            }
        }
    }
}
