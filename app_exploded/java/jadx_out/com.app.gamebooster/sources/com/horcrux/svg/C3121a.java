package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import p000.C12464om1;
import p000.C9063Hp1;
import p000.CK1;

/* renamed from: com.horcrux.svg.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3121a extends RenderableView {

    /* renamed from: a */
    public CK1 f27494a;

    /* renamed from: b */
    public CK1 f27495b;

    /* renamed from: c */
    public CK1 f27496c;

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        double relativeOnWidth = relativeOnWidth(this.f27494a);
        double relativeOnHeight = relativeOnHeight(this.f27495b);
        double relativeOnOther = relativeOnOther(this.f27496c);
        path.addCircle((float) relativeOnWidth, (float) relativeOnHeight, (float) relativeOnOther, Path.Direction.CW);
        ArrayList<C12464om1> arrayList = new ArrayList<>();
        this.elements = arrayList;
        double d = relativeOnHeight - relativeOnOther;
        arrayList.add(new C12464om1(3, new C9063Hp1[]{new C9063Hp1(relativeOnWidth, d)}));
        double d2 = relativeOnWidth + relativeOnOther;
        this.elements.add(new C12464om1(4, new C9063Hp1[]{new C9063Hp1(relativeOnWidth, d), new C9063Hp1(d2, relativeOnHeight)}));
        double d3 = relativeOnHeight + relativeOnOther;
        this.elements.add(new C12464om1(4, new C9063Hp1[]{new C9063Hp1(d2, relativeOnHeight), new C9063Hp1(relativeOnWidth, d3)}));
        double d4 = relativeOnWidth - relativeOnOther;
        this.elements.add(new C12464om1(4, new C9063Hp1[]{new C9063Hp1(relativeOnWidth, d3), new C9063Hp1(d4, relativeOnHeight)}));
        this.elements.add(new C12464om1(4, new C9063Hp1[]{new C9063Hp1(d4, relativeOnHeight), new C9063Hp1(relativeOnWidth, d)}));
        return path;
    }
}
