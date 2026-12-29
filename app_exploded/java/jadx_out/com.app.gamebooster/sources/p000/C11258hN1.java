package p000;

import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.WritableNativeMap;

/* renamed from: hN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11258hN1 extends AbstractC13824x50 {

    /* renamed from: f */
    public int f46240f;

    /* renamed from: g */
    public int f46241g;

    /* renamed from: h */
    public boolean f46242h;

    /* renamed from: i */
    public EnumC11095gN1 f46243i;

    public final C10442cN1 getConfig() {
        ViewParent parent = getParent();
        C1283TI c1283ti = parent instanceof C1283TI ? (C1283TI) parent : null;
        if (c1283ti != null) {
            return c1283ti.getConfig();
        }
        return null;
    }

    public final EnumC11095gN1 getType() {
        return this.f46243i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (this.f46242h) {
                float m34702W = AbstractC13263th0.m34702W(i5);
                float m34702W2 = AbstractC13263th0.m34702W(i6);
                float m34702W3 = AbstractC13263th0.m34702W(i);
                float m34702W4 = AbstractC13263th0.m34702W(i2);
                if (Math.abs(this.f60128b - m34702W) >= 0.9f || Math.abs(this.f60129c - m34702W2) >= 0.9f || Math.abs(this.f60130d - m34702W3) >= 0.9f || Math.abs(this.f60131e - m34702W4) >= 0.9f) {
                    this.f60128b = m34702W;
                    this.f60129c = m34702W2;
                    this.f60130d = m34702W3;
                    this.f60131e = m34702W4;
                    WritableNativeMap writableNativeMap = new WritableNativeMap();
                    writableNativeMap.putDouble("frameWidth", m34702W);
                    writableNativeMap.putDouble("frameHeight", m34702W2);
                    writableNativeMap.putDouble("contentOffsetX", m34702W3);
                    writableNativeMap.putDouble("contentOffsetY", m34702W4);
                    InterfaceC13159t02 interfaceC13159t02 = this.f60127a;
                    if (interfaceC13159t02 != null) {
                        interfaceC13159t02.updateState(writableNativeMap);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            this.f46240f = View.MeasureSpec.getSize(i);
            this.f46241g = View.MeasureSpec.getSize(i2);
            this.f46242h = true;
            Object parent = getParent();
            if (parent != null) {
                forceLayout();
                ((View) parent).requestLayout();
            }
        }
        setMeasuredDimension(this.f46240f, this.f46241g);
    }

    public final void setType(EnumC11095gN1 enumC11095gN1) {
        AbstractC10379bz0.m10865q(enumC11095gN1, "<set-?>");
        this.f46243i = enumC11095gN1;
    }
}
