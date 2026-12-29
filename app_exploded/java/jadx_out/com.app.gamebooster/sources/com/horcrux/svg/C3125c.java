package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import p000.C12464om1;
import p000.C9063Hp1;
import p000.CK1;

/* renamed from: com.horcrux.svg.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3125c extends RenderableView {

    /* renamed from: a */
    public CK1 f27503a;

    /* renamed from: b */
    public CK1 f27504b;

    /* renamed from: c */
    public CK1 f27505c;

    /* renamed from: d */
    public CK1 f27506d;

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        double relativeOnWidth = relativeOnWidth(this.f27503a);
        double relativeOnHeight = relativeOnHeight(this.f27504b);
        double relativeOnWidth2 = relativeOnWidth(this.f27505c);
        double relativeOnHeight2 = relativeOnHeight(this.f27506d);
        double d = relativeOnWidth - relativeOnWidth2;
        double d2 = relativeOnHeight - relativeOnHeight2;
        double d3 = relativeOnWidth + relativeOnWidth2;
        double d4 = relativeOnHeight + relativeOnHeight2;
        path.addOval(new RectF((float) d, (float) d2, (float) d3, (float) d4), Path.Direction.CW);
        ArrayList<C12464om1> arrayList = new ArrayList<>();
        this.elements = arrayList;
        arrayList.add(new C12464om1(3, new C9063Hp1[]{new C9063Hp1(relativeOnWidth, d2)}));
        this.elements.add(new C12464om1(4, new C9063Hp1[]{new C9063Hp1(relativeOnWidth, d2), new C9063Hp1(d3, relativeOnHeight)}));
        this.elements.add(new C12464om1(4, new C9063Hp1[]{new C9063Hp1(d3, relativeOnHeight), new C9063Hp1(relativeOnWidth, d4)}));
        this.elements.add(new C12464om1(4, new C9063Hp1[]{new C9063Hp1(relativeOnWidth, d4), new C9063Hp1(d, relativeOnHeight)}));
        this.elements.add(new C12464om1(4, new C9063Hp1[]{new C9063Hp1(d, relativeOnHeight), new C9063Hp1(relativeOnWidth, d2)}));
        return path;
    }
}
