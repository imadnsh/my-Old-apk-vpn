package p000;

import android.graphics.PorterDuff;
import android.view.View;
import java.util.WeakHashMap;

/* renamed from: hp2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC11330hp2 {
    /* renamed from: a */
    public static void m30128a(View view, InterfaceC10841ep2 interfaceC10841ep2) {
        int paddingStart = view.getPaddingStart();
        int paddingTop = view.getPaddingTop();
        int paddingEnd = view.getPaddingEnd();
        int paddingBottom = view.getPaddingBottom();
        C11004fp2 c11004fp2 = new C11004fp2();
        c11004fp2.f45220a = paddingStart;
        c11004fp2.f45221b = paddingTop;
        c11004fp2.f45222c = paddingEnd;
        c11004fp2.f45223d = paddingBottom;
        C10515cp2 c10515cp2 = new C10515cp2(interfaceC10841ep2, c11004fp2);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12631pn2.m33424m(view, c10515cp2);
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new Pn2(1));
        }
    }

    /* renamed from: b */
    public static long m30129b(float f, float f2) {
        return Float.floatToRawIntBits(f2) | (Float.floatToRawIntBits(f) << 32);
    }

    /* renamed from: c */
    public static PorterDuff.Mode m30130c(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
