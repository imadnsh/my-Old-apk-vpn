package p000;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Looper;
import android.text.TextPaint;
import android.view.Choreographer;
import io.sentry.util.C7396l;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Random;

/* renamed from: ib */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6769ib extends ThreadLocal {

    /* renamed from: a */
    public final /* synthetic */ int f47199a;

    public /* synthetic */ C6769ib(int i) {
        this.f47199a = i;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f47199a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper myLooper = Looper.myLooper();
                if (myLooper == null) {
                    throw new IllegalStateException("no Looper on this thread");
                }
                C7545kb c7545kb = new C7545kb(choreographer, AbstractC12602pe0.m33375n(myLooper));
                return c7545kb.plus(c7545kb.f51012k);
            case 1:
                C6769ib c6769ib = C8166tM.f57674a;
                return ByteBuffer.allocate(16384);
            case 2:
                return new Random();
            case 3:
                return new TextPaint(1);
            case 4:
                return new double[16];
            case 5:
                return new PathMeasure();
            case 6:
                return new Path();
            case 7:
                return new Path();
            case 8:
                return new float[4];
            case 9:
                return new DecimalFormat("#.################", DecimalFormatSymbols.getInstance(Locale.ROOT));
            default:
                return new C7396l();
        }
    }
}
