package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* renamed from: aE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1738aE {

    /* renamed from: a */
    public final float f19888a;

    /* renamed from: b */
    public final float f19889b;

    /* renamed from: c */
    public final float f19890c;

    /* renamed from: d */
    public final float f19891d;

    /* renamed from: e */
    public final int f19892e;

    public C1738aE(Context context, XmlResourceParser xmlResourceParser) {
        this.f19888a = Float.NaN;
        this.f19889b = Float.NaN;
        this.f19890c = Float.NaN;
        this.f19891d = Float.NaN;
        this.f19892e = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC9777Uv1.f15868j);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f19892e);
                this.f19892e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new C6746iE().m30264b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f19891d = obtainStyledAttributes.getDimension(index, this.f19891d);
            } else if (index == 2) {
                this.f19889b = obtainStyledAttributes.getDimension(index, this.f19889b);
            } else if (index == 3) {
                this.f19890c = obtainStyledAttributes.getDimension(index, this.f19890c);
            } else if (index == 4) {
                this.f19888a = obtainStyledAttributes.getDimension(index, this.f19888a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        obtainStyledAttributes.recycle();
    }
}
