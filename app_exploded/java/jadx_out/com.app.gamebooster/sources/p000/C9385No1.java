package p000;

import android.content.Context;
import android.os.LocaleList;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: No1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9385No1 {

    /* renamed from: a */
    public final InterfaceC0481HG f10440a;

    /* renamed from: b */
    public final Context f10441b;

    /* renamed from: c */
    public final EnumC12240nP1 f10442c;

    /* renamed from: d */
    public final JQ0 f10443d;

    /* renamed from: f */
    public TextClassifier f10445f;

    /* renamed from: e */
    public final C11537j41 f10444e = new C11537j41();

    /* renamed from: g */
    public final C9433Ol1 f10446g = AbstractC11621je0.m31648I(null);

    /* renamed from: h */
    public final Object f10447h = new Object();

    public C9385No1(InterfaceC0481HG interfaceC0481HG, Context context, EnumC12240nP1 enumC12240nP1, JQ0 jq0) {
        this.f10440a = interfaceC0481HG;
        this.f10441b = context;
        this.f10442c = enumC12240nP1;
        this.f10443d = jq0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0082 A[Catch: all -> 0x0097, TryCatch #1 {all -> 0x0097, blocks: (B:24:0x007a, B:26:0x0082, B:28:0x008c), top: B:23:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m5036a(p000.C9385No1 r16, java.lang.CharSequence r17, long r18, android.view.textclassifier.TextClassifier r20, p000.AbstractC0017AF r21) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9385No1.m5036a(No1, java.lang.CharSequence, long, android.view.textclassifier.TextClassifier, AF):java.lang.Object");
    }

    /* renamed from: b */
    public final LocaleList m5037b() {
        JQ0 jq0 = this.f10443d;
        if (jq0 == null) {
            return new LocaleList(((IQ0) AbstractC13448uo1.f58660a.m3156C().f7132a.get(0)).f6358a);
        }
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(jq0, 10));
        Iterator it = jq0.f7132a.iterator();
        while (it.hasNext()) {
            arrayList.add(((IQ0) it.next()).f6358a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
