package p000;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: xu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8466xu extends View implements InterfaceC10230b32 {

    /* renamed from: a */
    public final ArrayList f60728a;

    /* renamed from: b */
    public List f60729b;

    /* renamed from: c */
    public float f60730c;

    /* renamed from: d */
    public C8534yu f60731d;

    /* renamed from: e */
    public float f60732e;

    public C8466xu(Context context, int i) {
        super(context, null);
        this.f60728a = new ArrayList();
        this.f60729b = Collections.EMPTY_LIST;
        this.f60730c = 0.0533f;
        this.f60731d = C8534yu.f61484g;
        this.f60732e = 0.08f;
    }

    @Override // p000.InterfaceC10230b32
    /* renamed from: a */
    public final void mo10541a(List list, C8534yu c8534yu, float f, float f2) {
        this.f60729b = list;
        this.f60731d = c8534yu;
        this.f60730c = f;
        this.f60732e = f2;
        while (true) {
            ArrayList arrayList = this.f60728a;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new V22(getContext()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0467  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchDraw(android.graphics.Canvas r37) {
        /*
            Method dump skipped, instructions count: 1174
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8466xu.dispatchDraw(android.graphics.Canvas):void");
    }
}
