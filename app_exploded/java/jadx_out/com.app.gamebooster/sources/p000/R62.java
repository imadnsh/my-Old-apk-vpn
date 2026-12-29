package p000;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class R62 extends AbstractC10216az0 {

    /* renamed from: k */
    public final /* synthetic */ Context f12896k;

    /* renamed from: l */
    public final /* synthetic */ TextPaint f12897l;

    /* renamed from: m */
    public final /* synthetic */ AbstractC10216az0 f12898m;

    /* renamed from: n */
    public final /* synthetic */ S62 f12899n;

    public R62(S62 s62, Context context, TextPaint textPaint, AbstractC10216az0 abstractC10216az0) {
        this.f12899n = s62;
        this.f12896k = context;
        this.f12897l = textPaint;
        this.f12898m = abstractC10216az0;
    }

    @Override // p000.AbstractC10216az0
    /* renamed from: y */
    public final void mo6200y(int i) {
        this.f12898m.mo6200y(i);
    }

    @Override // p000.AbstractC10216az0
    /* renamed from: z */
    public final void mo6201z(Typeface typeface, boolean z) {
        this.f12899n.m6644f(this.f12896k, this.f12897l, typeface);
        this.f12898m.mo6201z(typeface, z);
    }
}
