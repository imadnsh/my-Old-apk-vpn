package cl.json;

import android.content.ActivityNotFoundException;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import io.sentry.android.core.AbstractC6925S;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p000.AbstractC0804Lz;
import p000.AbstractC7457jE;
import p000.AbstractC9327Mm1;
import p000.C10649dg0;
import p000.C11707k62;
import p000.C9457Ox1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class RNShare extends NativeRNShareSpec {
    private final C9457Ox1 delegate;

    public RNShare(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        C9457Ox1 c9457Ox1 = new C9457Ox1();
        C9457Ox1.f11280a = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(c9457Ox1);
        this.delegate = c9457Ox1;
    }

    @Override // cl.json.NativeRNShareSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeRNShareSpec.NAME;
    }

    @Override // cl.json.NativeRNShareSpec
    public Map<String, Object> getTypedExportedConstants() {
        this.delegate.getClass();
        HashMap hashMap = new HashMap();
        for (int i : AbstractC0804Lz.m4583B(19)) {
            hashMap.put(AbstractC9327Mm1.m4818y(i).toUpperCase(Locale.ROOT), AbstractC9327Mm1.m4818y(i));
        }
        return hashMap;
    }

    @Override // cl.json.NativeRNShareSpec
    public void isBase64File(String str, Promise promise) {
        this.delegate.getClass();
        try {
            String scheme = Uri.parse(str).getScheme();
            if (scheme == null || !scheme.equals("data")) {
                promise.resolve(Boolean.FALSE);
            } else {
                promise.resolve(Boolean.TRUE);
            }
        } catch (Exception e) {
            AbstractC6925S.m30751h(NativeRNShareSpec.NAME, e.getMessage());
            e.printStackTrace(System.out);
            promise.reject(e.getMessage());
        }
    }

    @Override // cl.json.NativeRNShareSpec
    public void isPackageInstalled(String str, Promise promise) {
        this.delegate.getClass();
        try {
            boolean z = true;
            try {
                C9457Ox1.f11280a.getPackageManager().getPackageInfo(str, 1);
            } catch (PackageManager.NameNotFoundException unused) {
                z = false;
            }
            promise.resolve(Boolean.valueOf(z));
        } catch (Exception e) {
            AbstractC6925S.m30751h(NativeRNShareSpec.NAME, e.getMessage());
            promise.reject(e.getMessage());
        }
    }

    @Override // cl.json.NativeRNShareSpec
    public void open(ReadableMap readableMap, Promise promise) {
        this.delegate.getClass();
        C11707k62.f50607e = promise;
        try {
            new C10649dg0(C9457Ox1.f11280a).mo28824f(readableMap);
        } catch (ActivityNotFoundException e) {
            AbstractC6925S.m30751h(NativeRNShareSpec.NAME, e.getMessage());
            e.printStackTrace(System.out);
            C11707k62.m31843a("not_available");
        } catch (Exception e2) {
            AbstractC6925S.m30751h(NativeRNShareSpec.NAME, e2.getMessage());
            e2.printStackTrace(System.out);
            C11707k62.m31843a(e2.getMessage());
        }
    }

    @Override // cl.json.NativeRNShareSpec
    public void shareSingle(ReadableMap readableMap, Promise promise) {
        this.delegate.getClass();
        C11707k62.f50607e = promise;
        if (!AbstractC7457jE.m31452e(readableMap, "social")) {
            C11707k62.m31843a("key 'social' missing in options");
            return;
        }
        try {
            AbstractC7457jE m4795b = AbstractC9327Mm1.m4795b(C9457Ox1.f11280a, readableMap.getString("social"));
            if (m4795b == null) {
                throw new ActivityNotFoundException("Invalid share activity");
            }
            m4795b.mo28824f(readableMap);
        } catch (ActivityNotFoundException e) {
            AbstractC6925S.m30751h(NativeRNShareSpec.NAME, e.getMessage());
            e.printStackTrace(System.out);
            C11707k62.m31843a(e.getMessage());
        } catch (Exception e2) {
            AbstractC6925S.m30751h(NativeRNShareSpec.NAME, e2.getMessage());
            e2.printStackTrace(System.out);
            C11707k62.m31843a(e2.getMessage());
        }
    }
}
