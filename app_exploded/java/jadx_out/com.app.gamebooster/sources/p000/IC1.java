package p000;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class IC1 {

    /* renamed from: a */
    public final ArrayList f6236a;

    public IC1(Spanned spanned) {
        AbstractC10379bz0.m10865q(spanned, "text");
        ArrayList arrayList = new ArrayList();
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
        AbstractC10379bz0.m10862n(clickableSpanArr);
        if (clickableSpanArr.length > 1) {
            AbstractC7626li.m32273K0(clickableSpanArr, new W70(spanned, 2));
        }
        int length = clickableSpanArr.length;
        for (int i = 0; i < length; i++) {
            ClickableSpan clickableSpan = clickableSpanArr[i];
            int spanStart = spanned.getSpanStart(clickableSpan);
            int spanEnd = spanned.getSpanEnd(clickableSpan);
            if (spanStart != spanEnd && spanStart >= 0 && spanEnd >= 0 && spanStart <= spanned.length() && spanEnd <= spanned.length()) {
                HC1 hc1 = new HC1();
                hc1.f5565a = spanned.subSequence(spanStart, spanEnd).toString();
                hc1.f5566b = spanStart;
                hc1.f5567c = spanEnd;
                hc1.f5568d = i;
                arrayList.add(hc1);
            }
        }
        this.f6236a = arrayList;
    }

    /* renamed from: a */
    public final HC1 m3434a(int i) {
        Iterator it = this.f6236a.iterator();
        while (it.hasNext()) {
            HC1 hc1 = (HC1) it.next();
            if (hc1.f5568d == i) {
                return hc1;
            }
        }
        return null;
    }
}
