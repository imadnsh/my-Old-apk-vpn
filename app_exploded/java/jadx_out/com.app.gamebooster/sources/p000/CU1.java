package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CU1 implements InterfaceC9444Or0 {

    /* renamed from: a */
    public boolean f1940a;

    @Override // p000.InterfaceC9444Or0
    /* renamed from: a */
    public String mo1207a() {
        return "SimpleImageTranscoder";
    }

    @Override // p000.InterfaceC9444Or0
    /* renamed from: b */
    public boolean mo1208b(F00 f00, LJ1 lj1, FH1 fh1) {
        AbstractC10379bz0.m10865q(f00, "encodedImage");
        if (lj1 == null) {
            lj1 = LJ1.f8622b;
        }
        return this.f1940a && AbstractC12602pe0.m33383v(lj1, fh1, f00, 2048) > 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000.InterfaceC9444Or0
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.C13996y80 mo1209c(p000.F00 r20, p000.C11770kZ0 r21, p000.LJ1 r22, p000.FH1 r23, android.graphics.ColorSpace r24) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.CU1.mo1209c(F00, kZ0, LJ1, FH1, android.graphics.ColorSpace):y80");
    }

    @Override // p000.InterfaceC9444Or0
    /* renamed from: d */
    public boolean mo1210d(C10845er0 c10845er0) {
        AbstractC10379bz0.m10865q(c10845er0, "imageFormat");
        return c10845er0 == AbstractC0225DO.f2644k || c10845er0 == AbstractC0225DO.f2634a;
    }

    /* renamed from: e */
    public boolean m1211e(int i, View view) {
        if (i == 46 && !(view instanceof EditText)) {
            if (this.f1940a) {
                this.f1940a = false;
                return true;
            }
            this.f1940a = true;
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC1027PP(this, 6), 200L);
        }
        return false;
    }
}
