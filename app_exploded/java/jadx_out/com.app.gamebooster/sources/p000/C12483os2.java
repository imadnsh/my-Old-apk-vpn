package p000;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: os2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12483os2 extends FrameLayout implements InterfaceC10230b32 {

    /* renamed from: a */
    public final C8466xu f54368a;

    /* renamed from: b */
    public final C12154ms2 f54369b;

    /* renamed from: c */
    public List f54370c;

    /* renamed from: d */
    public C8534yu f54371d;

    /* renamed from: e */
    public float f54372e;

    /* renamed from: f */
    public float f54373f;

    public C12483os2(Context context) {
        super(context, null);
        this.f54370c = Collections.EMPTY_LIST;
        this.f54371d = C8534yu.f61484g;
        this.f54372e = 0.0533f;
        this.f54373f = 0.08f;
        C8466xu c8466xu = new C8466xu(context, 0);
        this.f54368a = c8466xu;
        C12154ms2 c12154ms2 = new C12154ms2(context, null);
        this.f54369b = c12154ms2;
        c12154ms2.setBackgroundColor(0);
        addView(c8466xu);
        addView(c12154ms2);
    }

    @Override // p000.InterfaceC10230b32
    /* renamed from: a */
    public final void mo10541a(List list, C8534yu c8534yu, float f, float f2) {
        this.f54371d = c8534yu;
        this.f54372e = f;
        this.f54373f = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Cue cue = (Cue) list.get(i);
            if (cue.bitmap != null) {
                arrayList.add(cue);
            } else {
                arrayList2.add(cue);
            }
        }
        if (!this.f54370c.isEmpty() || !arrayList2.isEmpty()) {
            this.f54370c = arrayList2;
            m33100c();
        }
        this.f54368a.mo10541a(arrayList, c8534yu, f, f2);
        invalidate();
    }

    /* renamed from: b */
    public final String m33099b(float f, int i) {
        float m10944b = AbstractC10393c32.m10944b(i, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom(), f);
        return m10944b == -3.4028235E38f ? "unset" : Util.formatInvariant("%.2fpx", Float.valueOf(m10944b / getContext().getResources().getDisplayMetrics().density));
    }

    /* JADX WARN: Code restructure failed: missing block: B:257:0x01d1, code lost:
    
        if (r5 != 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x01d4, code lost:
    
        r10 = "left";
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x01d6, code lost:
    
        r26 = r10;
        r24 = "top";
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x01db, code lost:
    
        if (r5 != 0) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x021a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m33100c() {
        /*
            Method dump skipped, instructions count: 1692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12483os2.m33100c():void");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.f54370c.isEmpty()) {
            return;
        }
        m33100c();
    }
}
