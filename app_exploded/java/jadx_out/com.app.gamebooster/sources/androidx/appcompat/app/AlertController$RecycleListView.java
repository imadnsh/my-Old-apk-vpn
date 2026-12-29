package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import p000.AbstractC10535cw1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AlertController$RecycleListView extends ListView {

    /* renamed from: a */
    public final int f20383a;

    /* renamed from: b */
    public final int f20384b;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC10535cw1.f42938t);
        this.f20384b = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f20383a = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
