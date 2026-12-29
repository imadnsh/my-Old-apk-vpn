package p000;

import android.webkit.WebView;
import java.util.Date;
import org.json.JSONObject;

/* renamed from: I5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0535I5 {

    /* renamed from: a */
    public final /* synthetic */ int f6180a;

    /* renamed from: b */
    public final Object f6181b;

    /* renamed from: c */
    public int f6182c;

    /* renamed from: d */
    public long f6183d;

    /* renamed from: e */
    public Object f6184e;

    /* renamed from: f */
    public Object f6185f;

    public AbstractC0535I5(String str, int i) {
        this.f6180a = i;
        switch (i) {
            case 1:
                this.f6183d = System.nanoTime();
                this.f6182c = 1;
                this.f6181b = str;
                this.f6184e = new C11825kr2(null);
                break;
            default:
                this.f6183d = System.nanoTime();
                this.f6182c = 1;
                this.f6181b = str;
                this.f6184e = new C11825kr2(null);
                break;
        }
    }

    /* renamed from: j */
    private void m3415j() {
    }

    /* renamed from: k */
    private void m3416k() {
    }

    /* renamed from: a */
    public void mo3417a(Ww2 ww2, C0333F5 c0333f5) {
        m3418b(ww2, c0333f5, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x005a, code lost:
    
        if (r1 != 4) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0063  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m3418b(p000.Ww2 r6, p000.C0333F5 r7, org.json.JSONObject r8) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0535I5.m3418b(Ww2, F5, org.json.JSONObject):void");
    }

    /* renamed from: c */
    public void mo399c(Xw2 xw2, Xx2 xx2) {
        m3419d(xw2, xx2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x005c, code lost:
    
        if (r1 != 4) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0065  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m3419d(p000.Xw2 r6, p000.Xx2 r7, org.json.JSONObject r8) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0535I5.m3419d(Xw2, Xx2, org.json.JSONObject):void");
    }

    /* renamed from: e */
    public void m3420e(Date date) {
        switch (this.f6180a) {
            case 0:
                if (date != null) {
                    JSONObject jSONObject = new JSONObject();
                    Wx2.m8088b(jSONObject, "timestamp", Long.valueOf(date.getTime()));
                    C8364wN.f59691n.m35383j(m3422h(), "setLastActivity", jSONObject);
                    break;
                }
                break;
            default:
                if (date != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    Ux2.m7542b(jSONObject2, "timestamp", Long.valueOf(date.getTime()));
                    C6505eZ.f44227k.m29151r(m3422h(), "setLastActivity", jSONObject2);
                    break;
                }
                break;
        }
    }

    /* renamed from: f */
    public void mo400f() {
        switch (this.f6180a) {
            case 0:
                ((C11825kr2) this.f6184e).clear();
                break;
            default:
                ((C11825kr2) this.f6184e).clear();
                break;
        }
    }

    /* renamed from: g */
    public InterfaceC14111ys1 m3421g() {
        return ((C0249Dm) ((InterfaceC13623vs1) this.f6184e)).f2889c;
    }

    /* renamed from: h */
    public WebView m3422h() {
        switch (this.f6180a) {
        }
        return (WebView) ((C11825kr2) this.f6184e).get();
    }

    /* renamed from: i */
    public void mo401i() {
        int i = this.f6180a;
    }

    public AbstractC0535I5(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        this.f6180a = 2;
        this.f6181b = abstractC7491jm;
        this.f6184e = interfaceC13623vs1;
        this.f6183d = 0L;
    }
}
