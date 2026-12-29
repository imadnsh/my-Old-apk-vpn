package p000;

import android.app.UiModeManager;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import java.nio.channels.FileChannel;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: u62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13340u62 implements InterfaceC13600vk2, InterfaceC8000r3, InterfaceC12866rB2 {

    /* renamed from: a */
    public final Object f58202a;

    public /* synthetic */ C13340u62(Object obj) {
        this.f58202a = obj;
    }

    /* renamed from: a */
    public JSONObject m34849a(View view) {
        int currentModeType;
        JSONObject m7541a = Ux2.m7541a(0, 0, 0, 0);
        UiModeManager uiModeManager = Kr2.f8239b;
        try {
            m7541a.put("noOutputDevice", Jx2.f7532a[AbstractC0804Lz.m4582A((uiModeManager == null || (currentModeType = uiModeManager.getCurrentModeType()) == 1 || currentModeType != 4) ? 2 : Is2.f6669a)] == 1);
            return m7541a;
        } catch (JSONException e) {
            Log.e("OMIDLIB", "Error with setting output device status", e);
            return m7541a;
        }
    }

    @Override // p000.InterfaceC13600vk2
    /* renamed from: b */
    public FileChannel mo30191b() {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.f58202a;
        if (parcelFileDescriptor.getStatSize() != -1) {
            return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
        }
        parcelFileDescriptor.close();
        throw new IllegalArgumentException("Not a file: " + parcelFileDescriptor);
    }

    /* renamed from: c */
    public void m34850c() {
        if (!((C12851r62) this.f58202a).m33769i()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    /* renamed from: d */
    public void m34851d(Exception exc) {
        C12851r62 c12851r62 = (C12851r62) this.f58202a;
        synchronized (c12851r62.f55955a) {
            if (c12851r62.f55956b) {
                throw new IllegalStateException("Cannot set the error on a completed task.");
            }
            c12851r62.f55956b = true;
            c12851r62.f55959e = exc;
            c12851r62.f55955a.notifyAll();
            c12851r62.m33768h();
        }
    }

    /* renamed from: e */
    public void m34852e(Object obj) {
        if (!((C12851r62) this.f58202a).m33770j(obj)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    @Override // p000.InterfaceC8000r3
    /* renamed from: n */
    public boolean mo2634n(View view) {
        RQ1 rq1 = (RQ1) this.f58202a;
        int currentItem = ((Go2) view).getCurrentItem() + 1;
        Go2 go2 = (Go2) rq1.f13112d;
        if (go2.f5276r) {
            go2.m2794c(currentItem, true);
        }
        return true;
    }

    @Override // p000.InterfaceC12866rB2
    public Object zza() {
        return new C13521vC2(((C7437iw) ((Dh2) this.f58202a).f2856a).f49648a);
    }

    public C13340u62() {
        this.f58202a = new C12851r62();
    }
}
