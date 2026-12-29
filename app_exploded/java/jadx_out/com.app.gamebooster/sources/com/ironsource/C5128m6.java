package com.ironsource;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.C5087k6;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.m6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5128m6 {

    /* renamed from: a */
    private final Context f36077a;

    /* renamed from: b */
    private final C5361u5 f36078b;

    /* renamed from: c */
    private final HandlerC5106l6 f36079c;

    /* renamed from: d */
    private final C5055ic f36080d;

    /* renamed from: e */
    private final InterfaceC3528N7 f36081e = C4957dc.m21521o0().mo20255a();

    public C5128m6(Context context, C5361u5 c5361u5, HandlerC5106l6 handlerC5106l6, C5055ic c5055ic) {
        this.f36077a = context;
        this.f36078b = c5361u5;
        this.f36079c = handlerC5106l6;
        this.f36080d = c5055ic;
    }

    /* renamed from: b */
    public void m22411b(C3565P8 c3565p8) throws Exception {
        if (c3565p8.exists()) {
            ArrayList<C3565P8> filesInFolderRecursive = IronSourceStorageUtils.getFilesInFolderRecursive(c3565p8);
            if (!IronSourceStorageUtils.deleteFolderContentRecursive(c3565p8) || !c3565p8.delete()) {
                throw new Exception("Failed to delete folder");
            }
            this.f36080d.m22055a(filesInFolderRecursive);
        }
    }

    /* renamed from: c */
    public JSONObject m22412c(C3565P8 c3565p8) throws Exception {
        if (c3565p8.exists()) {
            return IronSourceStorageUtils.buildFilesMapOfDirectory(c3565p8, this.f36080d.m22056b());
        }
        throw new Exception("Folder does not exist");
    }

    /* renamed from: d */
    public long m22413d(C3565P8 c3565p8) throws Exception {
        if (c3565p8.exists()) {
            return IronSourceStorageUtils.getTotalSizeOfDir(c3565p8);
        }
        throw new Exception("Folder does not exist");
    }

    /* renamed from: a */
    public void m22409a(C3565P8 c3565p8, String str, int i, int i2, InterfaceC5094kd interfaceC5094kd) throws Exception {
        if (TextUtils.isEmpty(str)) {
            throw new Exception(C5087k6.a.f35378a);
        }
        if (this.f36081e.mo19125a(this.f36078b.m24350a()) <= 0) {
            throw new Exception(C5211o4.f36830A);
        }
        if (!C5047i4.m21999h(this.f36077a)) {
            throw new Exception(C5211o4.f36832C);
        }
        this.f36079c.m22249a(c3565p8.getPath(), new a(interfaceC5094kd));
        if (!c3565p8.exists()) {
            this.f36078b.mo19235a(c3565p8, str, i, i2, this.f36079c);
            return;
        }
        Message message = new Message();
        message.obj = c3565p8;
        message.what = 1015;
        this.f36079c.sendMessage(message);
    }

    /* renamed from: com.ironsource.m6$a */
    public class a implements InterfaceC5094kd {

        /* renamed from: a */
        final /* synthetic */ InterfaceC5094kd f36082a;

        /* renamed from: com.ironsource.m6$a$a, reason: collision with other inner class name */
        public class C8633a extends JSONObject {
            public C8633a() throws JSONException {
                put("lastReferencedTime", System.currentTimeMillis());
            }
        }

        public a(InterfaceC5094kd interfaceC5094kd) {
            this.f36082a = interfaceC5094kd;
        }

        @Override // com.ironsource.InterfaceC5094kd
        /* renamed from: a */
        public void mo21258a(C3565P8 c3565p8) {
            this.f36082a.mo21258a(c3565p8);
            try {
                C5128m6.this.f36080d.m22054a(c3565p8.getName(), SafeIronSourceIronsourceBridge.com_ironsource_m6$a$a_jsonObjectInit(this));
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }

        @Override // com.ironsource.InterfaceC5094kd
        /* renamed from: a */
        public void mo21259a(C3565P8 c3565p8, C3403G8 c3403g8) {
            this.f36082a.mo21259a(c3565p8, c3403g8);
        }
    }

    /* renamed from: a */
    public void m22408a(C3565P8 c3565p8) throws Exception {
        if (c3565p8.exists()) {
            if (c3565p8.delete()) {
                this.f36080d.m22053a(c3565p8.getName());
                return;
            }
            throw new Exception("Failed to delete file");
        }
    }

    /* renamed from: a */
    public void m22410a(C3565P8 c3565p8, JSONObject jSONObject) throws Exception {
        if (jSONObject != null) {
            if (c3565p8.exists()) {
                if (!this.f36080d.m22057b(c3565p8.getName(), jSONObject)) {
                    throw new Exception("Failed to update attribute");
                }
                return;
            }
            throw new Exception("File does not exist");
        }
        throw new Exception("Missing attributes to update");
    }
}
