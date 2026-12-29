package p000;

import android.content.Context;
import android.os.Build;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Lg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC9260Lg0 {

    /* renamed from: a */
    public final C13714wR1 f8805a = AbstractC13877xR1.f60376a;

    /* renamed from: b */
    public final C13722wV1 f8806b = C13722wV1.f59759a;

    /* renamed from: c */
    public final C10272bK0 f8807c = C10272bK0.f21752c;

    /* renamed from: d */
    public static Object m4461d(AbstractC9260Lg0 abstractC9260Lg0, Context context, int i, AbstractC0017AF abstractC0017AF) {
        abstractC9260Lg0.getClass();
        AtomicBoolean atomicBoolean = Nc2.f10302a;
        if (Build.VERSION.SDK_INT >= 29 && Nc2.f10302a.get()) {
            Oc2.f10996a.m5286a("GlanceAppWidget::update", 0);
        }
        Object m35395a = abstractC9260Lg0.f8805a.m35395a(new C9206Kg0(new C0784Lg(i), null, abstractC9260Lg0, context), abstractC0017AF);
        return m35395a == EnumC1281TG.f14601a ? m35395a : Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0100 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4462a(android.content.Context r9, int r10, p000.AbstractC0017AF r11) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9260Lg0.m4462a(android.content.Context, int, AF):java.lang.Object");
    }

    /* renamed from: b */
    public InterfaceC13885xV1 mo4463b() {
        return this.f8806b;
    }

    /* renamed from: c */
    public abstract void mo4464c(Context context, AbstractC0017AF abstractC0017AF);
}
