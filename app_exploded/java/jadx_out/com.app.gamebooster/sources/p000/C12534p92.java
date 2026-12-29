package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.horcrux.svg.C3120Z;

/* renamed from: p92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12534p92 extends C3120Z {

    /* renamed from: q */
    public String f54613q;

    /* renamed from: r */
    public int f54614r;

    /* renamed from: s */
    public int f54615s;

    /* renamed from: t */
    public CK1 f54616t;

    @Override // com.horcrux.svg.C3120Z, com.horcrux.svg.C3130g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f) {
        mo16834i(canvas, paint, f);
    }

    @Override // com.horcrux.svg.C3120Z, com.horcrux.svg.C3130g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        return m16831q(canvas, paint);
    }

    @Override // com.horcrux.svg.C3130g
    /* renamed from: n */
    public final void mo16837n() {
    }

    @Override // com.horcrux.svg.C3120Z, com.horcrux.svg.C3130g
    /* renamed from: o */
    public final void mo16830o() {
    }

    @Override // com.horcrux.svg.C3120Z
    /* renamed from: s */
    public final void mo16832s(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (!str.equals("align") && !str.equals("stretch")) {
            throw new IllegalArgumentException("No enum constant com.horcrux.svg.TextProperties.TextPathMethod.".concat(str));
        }
        invalidate();
    }
}
