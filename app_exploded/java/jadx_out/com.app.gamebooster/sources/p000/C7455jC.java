package p000;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: jC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7455jC extends LayerDrawable {

    /* renamed from: a */
    public final Context f49864a;

    /* renamed from: b */
    public final Drawable f49865b;

    /* renamed from: c */
    public final List f49866c;

    /* renamed from: d */
    public final C0058As f49867d;

    /* renamed from: e */
    public final C8324vl f49868e;

    /* renamed from: f */
    public final C8461xp f49869f;

    /* renamed from: g */
    public final Drawable f49870g;

    /* renamed from: h */
    public final List f49871h;

    /* renamed from: i */
    public final C13753wh1 f49872i;

    /* renamed from: j */
    public C13132sr2 f49873j;

    /* renamed from: k */
    public C0316Ep f49874k;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C7455jC(android.content.Context r3, android.graphics.drawable.Drawable r4, java.util.List r5, p000.C0058As r6, p000.C8324vl r7, p000.C8461xp r8, android.graphics.drawable.Drawable r9, java.util.List r10, p000.C13753wh1 r11, p000.C13132sr2 r12, p000.C0316Ep r13) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            java.lang.String r0 = "outerShadows"
            p000.AbstractC10379bz0.m10865q(r5, r0)
            java.lang.String r0 = "innerShadows"
            p000.AbstractC10379bz0.m10865q(r10, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r4 == 0) goto L19
            r0.add(r4)
        L19:
            qW0 r1 = p000.AbstractC8207tz.m34785G0(r5)
            r0.addAll(r1)
            if (r6 == 0) goto L25
            r0.add(r6)
        L25:
            if (r7 == 0) goto L2a
            r0.add(r7)
        L2a:
            if (r8 == 0) goto L2f
            r0.add(r8)
        L2f:
            if (r9 == 0) goto L34
            r0.add(r9)
        L34:
            qW0 r1 = p000.AbstractC8207tz.m34785G0(r10)
            r0.addAll(r1)
            if (r11 == 0) goto L40
            r0.add(r11)
        L40:
            r1 = 0
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            android.graphics.drawable.Drawable[] r0 = (android.graphics.drawable.Drawable[]) r0
            r2.<init>(r0)
            r2.f49864a = r3
            r2.f49865b = r4
            r2.f49866c = r5
            r2.f49867d = r6
            r2.f49868e = r7
            r2.f49869f = r8
            r2.f49870g = r9
            r2.f49871h = r10
            r2.f49872i = r11
            r2.f49873j = r12
            r2.f49874k = r13
            r3 = 1
            r2.setPaddingMode(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7455jC.<init>(android.content.Context, android.graphics.drawable.Drawable, java.util.List, As, vl, xp, android.graphics.drawable.Drawable, java.util.List, wh1, sr2, Ep):void");
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        AbstractC10379bz0.m10865q(outline, "outline");
        C0316Ep c0316Ep = this.f49874k;
        if (c0316Ep == null || !c0316Ep.m2010c()) {
            outline.setRect(getBounds());
            return;
        }
        Path path = new Path();
        C0316Ep c0316Ep2 = this.f49874k;
        Context context = this.f49864a;
        C1538XC m2011d = c0316Ep2 != null ? c0316Ep2.m2011d(getLayoutDirection(), context, getBounds().width(), getBounds().height()) : null;
        C13132sr2 c13132sr2 = this.f49873j;
        RectF m34445V = c13132sr2 != null ? c13132sr2.m34445V(getLayoutDirection(), context) : null;
        if (m2011d != null) {
            C0018AG c0018ag = m2011d.f17526c;
            C0018AG c0018ag2 = m2011d.f17527d;
            C0018AG c0018ag3 = m2011d.f17525b;
            C0018AG c0018ag4 = m2011d.f17524a;
            RectF rectF = new RectF(getBounds());
            float f = c0018ag4.f128a;
            float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            float m34703X = AbstractC13263th0.m34703X(f + (m34445V != null ? m34445V.left : 0.0f));
            float m34703X2 = AbstractC13263th0.m34703X(c0018ag4.f129b + (m34445V != null ? m34445V.top : 0.0f));
            float m34703X3 = AbstractC13263th0.m34703X(c0018ag3.f128a + (m34445V != null ? m34445V.right : 0.0f));
            float m34703X4 = AbstractC13263th0.m34703X(c0018ag3.f129b + (m34445V != null ? m34445V.top : 0.0f));
            float m34703X5 = AbstractC13263th0.m34703X(c0018ag2.f128a + (m34445V != null ? m34445V.right : 0.0f));
            float m34703X6 = AbstractC13263th0.m34703X(c0018ag2.f129b + (m34445V != null ? m34445V.bottom : 0.0f));
            float m34703X7 = AbstractC13263th0.m34703X(c0018ag.f128a + (m34445V != null ? m34445V.left : 0.0f));
            float f3 = c0018ag.f129b;
            if (m34445V != null) {
                f2 = m34445V.bottom;
            }
            path.addRoundRect(rectF, new float[]{m34703X, m34703X2, m34703X3, m34703X4, m34703X5, m34703X6, m34703X7, AbstractC13263th0.m34703X(f3 + f2)}, Path.Direction.CW);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(path);
        } else {
            outline.setConvexPath(path);
        }
    }
}
