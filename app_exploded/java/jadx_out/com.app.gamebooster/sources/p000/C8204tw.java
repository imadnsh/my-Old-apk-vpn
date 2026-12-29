package p000;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* renamed from: tw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8204tw extends AbstractC10216az0 {

    /* renamed from: k */
    public final /* synthetic */ int f58081k;

    /* renamed from: l */
    public final /* synthetic */ Object f58082l;

    public /* synthetic */ C8204tw(Object obj, int i) {
        this.f58081k = i;
        this.f58082l = obj;
    }

    /* renamed from: M */
    private final void m34766M(int i) {
    }

    @Override // p000.AbstractC10216az0
    /* renamed from: y */
    public final void mo6200y(int i) {
        switch (this.f58081k) {
            case 0:
                break;
            default:
                D72 d72 = (D72) this.f58082l;
                d72.f2451e = true;
                C72 c72 = (C72) d72.f2452f.get();
                if (c72 != null) {
                    c72.mo1005a();
                    break;
                }
                break;
        }
    }

    @Override // p000.AbstractC10216az0
    /* renamed from: z */
    public final void mo6201z(Typeface typeface, boolean z) {
        switch (this.f58081k) {
            case 0:
                Chip chip = (Chip) this.f58082l;
                C8468xw c8468xw = chip.f27084e;
                chip.setText(c8468xw.f60775M0 ? c8468xw.f60778O : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    D72 d72 = (D72) this.f58082l;
                    d72.f2451e = true;
                    C72 c72 = (C72) d72.f2452f.get();
                    if (c72 != null) {
                        c72.mo1005a();
                        break;
                    }
                }
                break;
        }
    }
}
