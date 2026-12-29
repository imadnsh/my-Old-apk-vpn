package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import p000.C12464om1;
import p000.C9063Hp1;
import p000.CK1;

/* renamed from: com.horcrux.svg.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3133j extends RenderableView {

    /* renamed from: a */
    public CK1 f27538a;

    /* renamed from: b */
    public CK1 f27539b;

    /* renamed from: c */
    public CK1 f27540c;

    /* renamed from: d */
    public CK1 f27541d;

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        double relativeOnWidth = relativeOnWidth(this.f27538a);
        double relativeOnHeight = relativeOnHeight(this.f27539b);
        double relativeOnWidth2 = relativeOnWidth(this.f27540c);
        double relativeOnHeight2 = relativeOnHeight(this.f27541d);
        path.moveTo((float) relativeOnWidth, (float) relativeOnHeight);
        path.lineTo((float) relativeOnWidth2, (float) relativeOnHeight2);
        ArrayList<C12464om1> arrayList = new ArrayList<>();
        this.elements = arrayList;
        arrayList.add(new C12464om1(3, new C9063Hp1[]{new C9063Hp1(relativeOnWidth, relativeOnHeight)}));
        this.elements.add(new C12464om1(4, new C9063Hp1[]{new C9063Hp1(relativeOnWidth2, relativeOnHeight2)}));
        return path;
    }
}
