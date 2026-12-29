package com.safedk.android.analytics.brandsafety;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.InterfaceC5522b;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.C5651d;
import com.safedk.android.p017a.AbstractC5514g;
import com.safedk.android.p017a.C5510c;
import com.safedk.android.utils.C5667i;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistableBase;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class FileUploadManager {

    /* renamed from: A */
    private static final String f38867A = "upload_url";

    /* renamed from: B */
    private static final String f38868B = "url";

    /* renamed from: C */
    private static final String f38869C = "query_params";

    /* renamed from: D */
    private static final String f38870D = "return_params";

    /* renamed from: E */
    private static final String f38871E = "base_url";

    /* renamed from: F */
    private static final String f38872F = "attributes";

    /* renamed from: G */
    private static final String f38873G = "bucket";

    /* renamed from: H */
    private static final String f38874H = "x-amz-date";

    /* renamed from: I */
    private static final String f38875I = "signature";

    /* renamed from: J */
    private static final String f38876J = "AWSAccessKeyId";

    /* renamed from: K */
    private static final String f38877K = "acl";

    /* renamed from: L */
    private static final String f38878L = "x-amz-server-side-encryption";

    /* renamed from: M */
    private static final String f38879M = "x-amz-algorithm";

    /* renamed from: N */
    private static final String f38880N = "x-amz-credential";

    /* renamed from: O */
    private static final String f38881O = "policy";

    /* renamed from: P */
    private static final String f38882P = "s3_key_prefix";

    /* renamed from: Q */
    private static final String f38883Q = "image_id";

    /* renamed from: R */
    private static final String f38884R = "Content-Type";

    /* renamed from: S */
    private static final String f38885S = "type";

    /* renamed from: T */
    private static final String f38886T = "sha1";

    /* renamed from: U */
    private static FileUploadManager f38887U = null;

    /* renamed from: V */
    private static LimitedConcurrentHashMap<String, FileUploadData> f38888V = null;

    /* renamed from: W */
    private static LimitedConcurrentHashMap<String, HashSet<FileUploadData>> f38889W = null;

    /* renamed from: a */
    public static final String f38890a = "original_url";

    /* renamed from: b */
    public static final String f38891b = "resolved_url";

    /* renamed from: c */
    public static final String f38892c = "fingerprint";

    /* renamed from: d */
    public static final String f38893d = "sdk_uuid";

    /* renamed from: e */
    public static final String f38894e = "impression_id";

    /* renamed from: f */
    public static final String f38895f = "package";

    /* renamed from: g */
    public static final String f38896g = "id";

    /* renamed from: h */
    public static final String f38897h = "file";

    /* renamed from: i */
    public static final String f38898i = "files";

    /* renamed from: j */
    public static final String f38899j = "action";

    /* renamed from: k */
    public static final String f38900k = "id";

    /* renamed from: l */
    public static final String f38901l = "upload";

    /* renamed from: m */
    public static final String f38902m = "discard";

    /* renamed from: n */
    public static final int f38903n = 200;

    /* renamed from: o */
    public static final String f38904o = ".snk";

    /* renamed from: p */
    public static String f38905p = null;

    /* renamed from: q */
    private static final String f38906q = "FileUploadManager";

    /* renamed from: r */
    private static final String f38907r = "images_to_upload";

    /* renamed from: s */
    private static final String f38908s = "images_to_discard";

    /* renamed from: t */
    private static final String f38909t = "s3_access_tokens";

    /* renamed from: u */
    private static final String f38910u = "resolve_urls";

    /* renamed from: v */
    private static final String f38911v = "url";

    /* renamed from: w */
    private static final String f38912w = "key_prefix";

    /* renamed from: x */
    private static final String f38913x = "key";

    /* renamed from: y */
    private static final String f38914y = "gcs_params";

    /* renamed from: z */
    private static final String f38915z = "headers";

    /* renamed from: X */
    private final ScheduledExecutorService f38916X = Executors.newScheduledThreadPool(1);

    private FileUploadManager() {
        m25479b();
        int m26680A = C5651d.m26680A();
        f38888V = new LimitedConcurrentHashMap<>(m26680A);
        f38889W = new LimitedConcurrentHashMap<>(m26680A);
        f38905p = SafeDK.getInstance().m25122ae() + "Files" + File.separator;
        m25485d();
        m25487e();
    }

    /* renamed from: b */
    private void m25479b() {
        AppLovinBridge.registerListener(AppLovinBridge.f38618b, new InterfaceC5522b() { // from class: com.safedk.android.analytics.brandsafety.FileUploadManager.1
            @Override // com.safedk.android.analytics.InterfaceC5522b
            /* renamed from: a */
            public void mo25234a(String str, Bundle bundle) {
                Logger.m26788d(FileUploadManager.f38906q, "Response received");
                FileUploadManager.this.m25480b(bundle);
            }
        });
    }

    /* renamed from: a */
    private C5551a m25471a(Bundle bundle) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Logger.printFullVerboseLog(f38906q, "Extract AWS upload parameters from response body: ", bundle);
        if (bundle.containsKey(f38909t)) {
            Bundle bundle2 = bundle.getBundle(f38909t);
            Logger.m26788d(f38906q, "s3AccessTokens=", bundle2.toString());
            String string = bundle2.getString(f38871E);
            Bundle bundle3 = bundle2.getBundle("attributes");
            String string2 = bundle3.getString(f38873G);
            String string3 = bundle3.getString(f38874H);
            String string4 = bundle3.getString("signature");
            String string5 = bundle3.getString(f38876J);
            String string6 = bundle3.getString(f38877K);
            String string7 = bundle3.getString(f38878L);
            String string8 = bundle3.getString(f38879M);
            String string9 = bundle3.getString(f38880N);
            String string10 = bundle3.getString(f38881O);
            String string11 = bundle3.getString("Content-Type");
            Logger.m26788d(f38906q, "s3 credentials collected");
            str11 = string11;
            str3 = string2;
            str8 = string3;
            str4 = string;
            str2 = string4;
            str5 = string5;
            str6 = string6;
            str9 = string7;
            str7 = string8;
            str10 = string9;
            str = string10;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
            str10 = null;
            str11 = null;
        }
        return new C5551a(str5, str, str2, null, str3, str4, str5, str6, str7, str8, str9, str10, str11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m25480b(Bundle bundle) {
        C5552b c5552b;
        try {
            Logger.m26788d(f38906q, "Response from server: ", bundle.toString());
            ArrayList<C5553c> arrayList = new ArrayList();
            if (bundle.containsKey(f38907r)) {
                ArrayList<String> stringArrayList = bundle.getStringArrayList(f38907r);
                Logger.m26788d(f38906q, "imagesToUploadArrayList=", stringArrayList.toString());
                Iterator<String> it = stringArrayList.iterator();
                C5551a c5551a = null;
                while (it.hasNext()) {
                    Bundle bundle2 = (Bundle) it.next();
                    String string = bundle2.getString(f38892c);
                    String string2 = bundle2.getString("image_id");
                    if (bundle2.containsKey(f38914y)) {
                        String string3 = bundle2.getString(f38912w);
                        String string4 = bundle2.getString("key");
                        Bundle bundle3 = bundle2.getBundle(f38914y);
                        c5552b = new C5552b(string3, string4, bundle3.getBundle(f38915z), bundle3.getString(f38867A));
                    } else {
                        if (c5551a == null) {
                            c5551a = m25471a(bundle);
                        }
                        c5552b = null;
                    }
                    if (c5551a != null) {
                        String string5 = bundle2.getString(f38882P);
                        c5551a.m25504a(string5);
                        Logger.m26788d(f38906q, "imagesToUploadBundle item : fingerprint=", string, ", imageId=", string2, ", s3KeyPrefix=", string5);
                    }
                    C5573c m25689k = AbstractC5572b.m25689k(string2);
                    if (m25689k != null) {
                        Logger.m26788d(f38906q, "Image for upload added : image id ", string2);
                        arrayList.add(new C5553c(m25689k.f39161p, string2, string, c5552b, c5551a));
                    }
                }
                for (C5553c c5553c : arrayList) {
                    if (c5553c.f38953a != null) {
                        InterfaceC5571a m25114a = SafeDK.getInstance().m25114a(c5553c.f38953a);
                        if (m25114a != null) {
                            Logger.m26788d(f38906q, "Executing image upload request for ad type ", c5553c.f38953a.name());
                            m25114a.mo25692a(c5553c.f38957e, c5553c.f38956d, c5553c.f38954b, c5553c.f38955c);
                        } else {
                            Logger.m26788d(f38906q, "Upload: finder not found for ad type ", c5553c.f38953a.name());
                        }
                    } else {
                        Logger.m26788d(f38906q, "Upload: finder not found for ad type null");
                    }
                }
            }
            if (bundle.containsKey(f38910u)) {
                ArrayList<String> stringArrayList2 = bundle.getStringArrayList(f38910u);
                Logger.m26788d(f38906q, "clickUrlsToResolveArrayList=", stringArrayList2.toString());
                Iterator<String> it2 = stringArrayList2.iterator();
                while (it2.hasNext()) {
                    Bundle bundle4 = (Bundle) it2.next();
                    String string6 = bundle4.getString(f38892c);
                    String string7 = bundle4.getString("sdk_uuid");
                    String string8 = bundle4.getString("impression_id");
                    String string9 = bundle4.getString("url");
                    Logger.m26788d(f38906q, "clickUrlsToResolveBundle item : fingerprint=", string6, ", url=", string9);
                    if (string6 != null && string9 != null) {
                        C5622i.m26487a().m26499a(string9, string6, string7, string8);
                    } else {
                        Logger.m26788d(f38906q, "fingerprint and url are null, skipping");
                    }
                }
            }
            if (bundle.containsKey(f38908s)) {
                ArrayList<String> stringArrayList3 = bundle.getStringArrayList(f38908s);
                Logger.m26788d(f38906q, "Images to discard : ", stringArrayList3.toString());
                Iterator<String> it3 = stringArrayList3.iterator();
                while (it3.hasNext()) {
                    String next = it3.next();
                    C5573c m25689k2 = AbstractC5572b.m25689k(next);
                    if (m25689k2 != null) {
                        InterfaceC5571a m25114a2 = SafeDK.getInstance().m25114a(m25689k2.f39161p);
                        if (m25114a2 != null) {
                            Logger.m26788d(f38906q, "Executing image discard request for hash ", next);
                            m25114a2.mo25708g(next);
                        } else {
                            Logger.m26788d(f38906q, "Discard : finder not found for image id ", next);
                        }
                    }
                }
            }
            if (bundle.isEmpty() || !bundle.containsKey(f38907r)) {
                m25482c();
            }
            if (bundle.containsKey(f38898i)) {
                m25483c(bundle);
                m25487e();
            }
        } catch (Throwable th) {
            Logger.m26790e(f38906q, "Failed to handle response from server", th);
            new CrashReporter().caughtException(th);
        }
    }

    /* renamed from: c */
    private void m25483c(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList(f38898i);
        Logger.m26788d(f38906q, "fileArrayList=", stringArrayList.toString());
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            Bundle bundle2 = (Bundle) it.next();
            String string = bundle2.getString("id", null);
            String string2 = bundle2.getString("action");
            if (string != null && string2 != null) {
                if (string2.equals(f38901l)) {
                    Logger.m26788d(f38906q, "edge server responded to upload the file id: ", string);
                    if (bundle2.containsKey(f38914y)) {
                        m25474a(bundle2, string);
                    }
                } else if (string2.equals(f38902m)) {
                    Logger.m26788d(f38906q, "edge server responded to discard the file id: ", string);
                    m25492c(string);
                } else {
                    Logger.m26788d(f38906q, "edge server responded with an unknown action value or it does not exist: ", string2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m25474a(Bundle bundle, String str) {
        String str2;
        Bundle bundle2;
        Bundle bundle3 = bundle.getBundle(f38914y);
        Bundle bundle4 = bundle3.getBundle(f38915z);
        String string = bundle3.getString("url");
        String string2 = bundle3.getString(f38869C);
        if (string != null && string2 != null) {
            str2 = string + "?" + string2;
        } else {
            str2 = null;
        }
        if (bundle.containsKey(f38870D)) {
            bundle2 = bundle.getBundle(f38870D);
        } else {
            bundle2 = null;
        }
        m25477a(str, new C5552b(null, null, bundle4, str2), string, bundle2);
    }

    /* renamed from: a */
    private void m25477a(final String str, final C5552b c5552b, final String str2, final Bundle bundle) {
        this.f38916X.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.FileUploadManager.2
            @Override // java.lang.Runnable
            public void run() {
                FileUploadManager.this.m25478a(str, c5552b, str2, bundle, 0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25478a(final String str, final C5552b c5552b, final String str2, final Bundle bundle, final int i) {
        AbstractC5514g.a aVar;
        String str3;
        FileUploadData fileUploadData = f38888V.get(str);
        if (fileUploadData == null) {
            Logger.m26788d(f38906q, "File upload - did not find file with id: ", str);
            return;
        }
        if (fileUploadData.m25497d() == null || fileUploadData.m25497d().length() == 0) {
            Logger.m26788d(f38906q, "File upload - file with id: ", str, " is empty");
            return;
        }
        Logger.m26788d(f38906q, "Uploading file Upload Data ", fileUploadData, " to server, ms, isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (c5552b != null) {
            try {
                aVar = new C5510c(fileUploadData.m25496c(), SafeDK.getInstance().m25100L(), c5552b, fileUploadData.m25497d()).m25160b();
            } catch (IOException e) {
                if (i < 2) {
                    int i2 = AbstractC5514g.f38590h[i];
                    Logger.m26788d(f38906q, "IOException when uploading file, next retry in ", Integer.valueOf(i2), " ms, file: ", fileUploadData.m25496c());
                    this.f38916X.schedule(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.FileUploadManager.3
                        @Override // java.lang.Runnable
                        public void run() {
                            FileUploadManager.this.m25478a(str, c5552b, str2, bundle, i + 1);
                        }
                    }, i2, TimeUnit.MILLISECONDS);
                    return;
                }
                Logger.m26788d(f38906q, "IOException when uploading file ", fileUploadData.m25496c(), " : ", e.getMessage(), e);
                return;
            } catch (Throwable th) {
                Logger.m26790e(f38906q, "Failed to upload file ", fileUploadData.m25496c(), " : ", th.getMessage(), th);
                aVar = null;
            }
        } else {
            aVar = null;
        }
        if (bundle != null && bundle.containsKey(f38892c)) {
            str3 = bundle.getString(f38892c);
            bundle.remove(f38892c);
        } else {
            str3 = null;
        }
        if (aVar != null && aVar.m25187b() == 200) {
            String m25186a = aVar.m25186a();
            Logger.m26788d(f38906q, "Upload file succeeded: ", m25186a, "gcsResponse: ", aVar);
            if (m25186a != null && !m25186a.isEmpty()) {
                Bundle bundle2 = new Bundle();
                Bundle bundle3 = new Bundle();
                try {
                    bundle3.putString("url", str2);
                    bundle3.putString("id", fileUploadData.m25493a());
                    bundle3.putString("type", fileUploadData.m25495b());
                    bundle3.putString(f38886T, fileUploadData.m25496c());
                    if (str3 != null) {
                        bundle3.putString(f38892c, str3);
                    }
                    if (bundle != null) {
                        Logger.m26788d(f38906q, "Upload file - entering return params into the file data to return: ", bundle);
                        bundle3.putAll(bundle);
                    }
                    bundle2.putBundle("file", bundle3);
                } catch (Throwable th2) {
                    Logger.m26790e(f38906q, th2.getMessage(), th2);
                    new CrashReporter().caughtException(th2);
                }
                Logger.m26788d(f38906q, "going to report back to edge: ", bundle2);
                C5620g.m26481b(bundle2);
            }
        } else if (aVar != null && aVar.m25187b() != 200) {
            Logger.m26788d(f38906q, "upload file failed, returned code is: ", Integer.valueOf(aVar.m25187b()), " for fingerprint: ", str3);
        } else {
            Logger.m26788d(f38906q, "upload file failed, gcsResponse is null, fingerprint = ", str3);
        }
        m25492c(str);
    }

    /* renamed from: c */
    private void m25482c() {
        Iterator<AbstractC5572b> it = SafeDK.getInstance().m25151y().iterator();
        while (it.hasNext()) {
            it.next().mo25326b((C5625l) null);
        }
    }

    /* renamed from: a */
    public static FileUploadManager m25472a() {
        if (f38887U == null) {
            f38887U = new FileUploadManager();
        }
        return f38887U;
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.FileUploadManager$b */
    public static class C5552b {

        /* renamed from: a */
        String f38949a;

        /* renamed from: b */
        String f38950b;

        /* renamed from: c */
        Bundle f38951c;

        /* renamed from: d */
        String f38952d;

        public C5552b(String str, String str2, Bundle bundle, String str3) {
            this.f38949a = str;
            this.f38950b = str2;
            this.f38951c = bundle;
            this.f38952d = str3;
            Logger.m26788d(FileUploadManager.f38906q, "GcsUploadParams ctor, keyPrefix=", str, ", key=", str2, ", headers=", bundle, ", uploadUrl=", str3);
        }

        /* renamed from: a */
        public String m25516a() {
            return this.f38949a;
        }

        /* renamed from: b */
        public String m25517b() {
            return this.f38950b;
        }

        /* renamed from: c */
        public Bundle m25518c() {
            return this.f38951c;
        }

        /* renamed from: d */
        public String m25519d() {
            return this.f38952d;
        }

        public String toString() {
            return "keyPrefix=" + this.f38949a + ", key = " + this.f38950b + ", headers=" + this.f38951c + ", uploadUrl=" + this.f38952d;
        }
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.FileUploadManager$a */
    public static class C5551a {

        /* renamed from: a */
        String f38936a;

        /* renamed from: b */
        String f38937b;

        /* renamed from: c */
        String f38938c;

        /* renamed from: d */
        String f38939d;

        /* renamed from: e */
        String f38940e;

        /* renamed from: f */
        String f38941f;

        /* renamed from: g */
        String f38942g;

        /* renamed from: h */
        String f38943h;

        /* renamed from: i */
        String f38944i;

        /* renamed from: j */
        String f38945j;

        /* renamed from: k */
        String f38946k;

        /* renamed from: l */
        String f38947l;

        /* renamed from: m */
        String f38948m;

        public C5551a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
            this.f38936a = str;
            this.f38937b = str2;
            this.f38938c = str3;
            this.f38939d = str4;
            this.f38940e = str5;
            this.f38941f = str6;
            this.f38942g = str7;
            this.f38943h = str8;
            this.f38944i = str9;
            this.f38945j = str10;
            this.f38946k = str11;
            this.f38947l = str12;
            this.f38948m = str13;
            Logger.m26788d(FileUploadManager.f38906q, "AwsUploadParams ctor, awsAccessKey=", str, ", keyPrefix=", str4, ", bucket=", str5);
        }

        /* renamed from: a */
        public String m25503a() {
            return this.f38936a;
        }

        /* renamed from: b */
        public String m25505b() {
            return this.f38937b;
        }

        /* renamed from: c */
        public String m25506c() {
            return this.f38938c;
        }

        /* renamed from: d */
        public String m25507d() {
            return this.f38939d;
        }

        /* renamed from: e */
        public String m25508e() {
            return this.f38940e;
        }

        /* renamed from: f */
        public String m25509f() {
            return this.f38941f;
        }

        /* renamed from: g */
        public String m25510g() {
            return this.f38943h;
        }

        /* renamed from: h */
        public String m25511h() {
            return this.f38944i;
        }

        /* renamed from: i */
        public String m25512i() {
            return this.f38945j;
        }

        /* renamed from: j */
        public String m25513j() {
            return this.f38946k;
        }

        /* renamed from: k */
        public String m25514k() {
            return this.f38947l;
        }

        /* renamed from: a */
        public void m25504a(String str) {
            this.f38939d = str;
        }

        /* renamed from: l */
        public String m25515l() {
            return this.f38948m;
        }

        public String toString() {
            return "BaseUrl=" + this.f38941f + ", keyPrefix = " + this.f38939d;
        }
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.FileUploadManager$c */
    static class C5553c implements Comparable {

        /* renamed from: a */
        BrandSafetyUtils.AdType f38953a;

        /* renamed from: b */
        String f38954b;

        /* renamed from: c */
        String f38955c;

        /* renamed from: d */
        C5551a f38956d;

        /* renamed from: e */
        C5552b f38957e;

        C5553c(BrandSafetyUtils.AdType adType, String str, String str2, C5552b c5552b, C5551a c5551a) {
            this.f38953a = adType;
            this.f38954b = str;
            this.f38955c = str2;
            this.f38957e = c5552b;
            this.f38956d = c5551a;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object compareTo) {
            return this.f38953a.ordinal() - ((C5553c) compareTo).f38953a.ordinal();
        }
    }

    /* renamed from: a */
    public static String m25473a(String str) {
        if (str == null || !str.contains("_")) {
            return null;
        }
        return str.substring(str.lastIndexOf("_") + 1);
    }

    /* renamed from: d */
    private void m25485d() {
        FileUploadData m25491b;
        File[] listFiles = new File(f38905p).listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            Logger.m26788d(f38906q, "loading saved file: ", file.getAbsolutePath());
            if (file.isFile() && file.getName().endsWith(f38904o) && (m25491b = m25491b(file.getAbsolutePath())) != null) {
                m25490a(m25491b, false);
            }
        }
    }

    /* renamed from: b */
    public FileUploadData m25491b(String str) {
        FileUploadData fileUploadData;
        FileInputStream fileInputStream;
        File file = new File(str);
        FileInputStream fileInputStream2 = null;
        if (TextUtils.isEmpty(str) || !file.exists()) {
            return null;
        }
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        byte[] m26991b = C5672n.m26991b((InputStream) fileInputStream);
                        fileUploadData = (FileUploadData) C5667i.m26875a(new String(m26991b));
                        try {
                            Logger.m26788d(f38906q, "File retrieved with ID: ", fileUploadData.m25493a(), " amount of bytes: ", Integer.valueOf(m26991b.length));
                            C5672n.m26968a((Closeable) fileInputStream);
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream2 = fileInputStream;
                            Logger.m26788d(f38906q, "Exception retrieving file content", th);
                            m25486d(str);
                            C5672n.m26968a((Closeable) fileInputStream2);
                            return fileUploadData;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        C5672n.m26968a((Closeable) fileInputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileUploadData = null;
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = fileInputStream2;
            }
        } catch (Throwable th5) {
            th = th5;
            fileUploadData = null;
        }
        return fileUploadData;
    }

    /* renamed from: b */
    private void m25481b(FileUploadData fileUploadData) {
        FileOutputStream fileOutputStream;
        if (fileUploadData == null || TextUtils.isEmpty(fileUploadData.m25497d())) {
            return;
        }
        String m25499f = fileUploadData.m25499f();
        Logger.m26788d(f38906q, "file for save path is: ", m25499f);
        File file = new File(m25499f);
        if (file.exists()) {
            return;
        }
        Logger.m26788d(f38906q, "file for save name is: ", file.getName());
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileOutputStream.write(C5667i.m26876a(fileUploadData).getBytes());
            Logger.m26788d(f38906q, "File saved with ID: ", fileUploadData.m25493a());
            C5672n.m26968a((Closeable) fileOutputStream);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            Logger.m26788d(f38906q, "Error saving file content ", th.getMessage(), th);
            C5672n.m26968a((Closeable) fileOutputStream2);
        }
    }

    /* renamed from: d */
    private boolean m25486d(String str) {
        Logger.m26788d(f38906q, "Removing file from disk started for: ", str);
        File file = new File(str);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }

    /* renamed from: e */
    private void m25487e() {
        Logger.m26788d(f38906q, "Removing outdated files scan started");
        synchronized (f38888V) {
            for (FileUploadData fileUploadData : f38888V.values()) {
                if (fileUploadData.m25500g()) {
                    m25492c(fileUploadData.m25493a());
                }
            }
        }
    }

    /* renamed from: c */
    private void m25484c(FileUploadData fileUploadData) {
        String m25498e = fileUploadData.m25498e();
        HashSet<FileUploadData> hashSet = f38889W.get(m25498e);
        if (hashSet != null) {
            hashSet.remove(fileUploadData);
            if (hashSet.size() == 0) {
                f38889W.remove(m25498e);
            }
        }
    }

    /* renamed from: a */
    public void m25489a(FileUploadData fileUploadData) {
        m25490a(fileUploadData, true);
    }

    /* renamed from: a */
    public void m25490a(FileUploadData fileUploadData, boolean z) {
        String m25493a = fileUploadData.m25493a();
        String m25498e = fileUploadData.m25498e();
        Logger.m26788d(f38906q, "add file upload data - file id: ", m25493a, " for CI id: ", m25498e);
        if (f38888V.size() == f38888V.m26783b()) {
            m25484c(f38888V.m26782a());
        }
        synchronized (f38888V) {
            f38888V.put(m25493a, fileUploadData);
        }
        if (!f38889W.containsKey(m25498e)) {
            f38889W.put(m25498e, new HashSet<>());
        }
        f38889W.get(m25498e).add(fileUploadData);
        if (z) {
            m25481b(fileUploadData);
        }
    }

    /* renamed from: c */
    public void m25492c(String str) {
        FileUploadData remove;
        Logger.m26788d(f38906q, "Removing file upload data with id: ", str);
        synchronized (f38888V) {
            remove = f38888V.remove(str);
        }
        if (remove != null) {
            m25484c(remove);
            m25486d(remove.m25499f());
        }
    }

    /* renamed from: a */
    public HashSet<FileUploadData> m25488a(CreativeInfo creativeInfo) {
        if (creativeInfo == null || creativeInfo.m26313L() == null) {
            return null;
        }
        return f38889W.get(creativeInfo.m26313L());
    }

    public static class FileUploadData extends PersistableBase {

        /* renamed from: g */
        private static final String f38929g = "FileUploadData";
        private static final long serialVersionUID = 1;

        /* renamed from: a */
        String f38930a;

        /* renamed from: b */
        String f38931b;

        /* renamed from: c */
        String f38932c;

        /* renamed from: d */
        String f38933d;

        /* renamed from: e */
        String f38934e;

        /* renamed from: f */
        long f38935f;

        public FileUploadData() {
        }

        public FileUploadData(String type, String fileContent) {
            this(type, fileContent, null);
        }

        public FileUploadData(String type, String fileContent, String adId) {
            this.f38930a = UUID.randomUUID().toString();
            this.f38931b = type;
            this.f38932c = C5669k.m26934o(fileContent);
            this.f38933d = fileContent;
            this.f38935f = System.currentTimeMillis();
            this.f38934e = adId;
            Logger.m26788d(f38929g, "FileUploadData ctor, fileId=", this.f38930a, ", type=", type, ", hash=", this.f38932c, " ad id=", adId);
        }

        /* renamed from: a */
        public String m25493a() {
            return this.f38930a;
        }

        /* renamed from: b */
        public String m25495b() {
            return this.f38931b;
        }

        /* renamed from: c */
        public String m25496c() {
            return this.f38932c;
        }

        /* renamed from: d */
        public String m25497d() {
            return this.f38933d;
        }

        /* renamed from: e */
        public String m25498e() {
            return this.f38934e;
        }

        /* renamed from: f */
        public String m25499f() {
            return FileUploadManager.f38905p + this.f38931b + "_" + this.f38930a + FileUploadManager.f38904o;
        }

        /* renamed from: g */
        public boolean m25500g() {
            boolean z = System.currentTimeMillis() - this.f38935f > 86400000;
            if (z) {
                Logger.m26788d(f38929g, "is outdated returned true for file with id: ", this.f38930a);
            }
            return z;
        }

        /* renamed from: h */
        public Bundle m25501h() {
            Bundle bundle = new Bundle();
            bundle.putString("id", this.f38930a);
            bundle.putString("type", this.f38931b);
            bundle.putString(FileUploadManager.f38886T, this.f38932c);
            return bundle;
        }

        public int hashCode() {
            return this.f38930a.hashCode();
        }

        public String toString() {
            return "fileId=" + this.f38930a + ", type=" + this.f38931b + ", hash=" + this.f38932c + ", creation=" + this.f38935f;
        }

        @Override // com.safedk.android.utils.InterfaceC5664f
        /* renamed from: i */
        public JSONObject mo25502i() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(this.f38930a)) {
                jSONObject.put("fileId", this.f38930a);
            }
            if (!TextUtils.isEmpty(this.f38931b)) {
                jSONObject.put("type", this.f38931b);
            }
            if (!TextUtils.isEmpty(this.f38932c)) {
                jSONObject.put("sha1Value", this.f38932c);
            }
            if (!TextUtils.isEmpty(this.f38933d)) {
                jSONObject.put("fileContent", this.f38933d);
            }
            if (!TextUtils.isEmpty(this.f38934e)) {
                jSONObject.put("adId", this.f38934e);
            }
            jSONObject.put("creationTime", this.f38935f);
            return jSONObject;
        }

        @Override // com.safedk.android.utils.InterfaceC5664f
        /* renamed from: a */
        public void mo25494a(JSONObject jSONObject) throws JSONException {
            this.f38930a = jSONObject.optString("fileId", "");
            this.f38931b = jSONObject.optString("type", "");
            this.f38932c = jSONObject.optString("sha1Value", "");
            this.f38933d = jSONObject.optString("fileContent", "");
            this.f38934e = jSONObject.optString("adId", "");
            this.f38935f = jSONObject.optLong("creationTime", 0L);
        }
    }
}
