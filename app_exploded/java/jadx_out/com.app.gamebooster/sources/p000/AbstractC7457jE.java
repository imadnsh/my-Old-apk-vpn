package p000;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.gms.common.Scopes;
import com.ironsource.C5126m4;
import com.safedk.android.internal.SafeDKWebAppInterface;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: jE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7457jE {

    /* renamed from: a */
    public final Object f49882a;

    /* renamed from: b */
    public Object f49883b;

    /* renamed from: c */
    public Object f49884c;

    /* renamed from: d */
    public Object f49885d;

    /* renamed from: e */
    public Object f49886e;

    public AbstractC7457jE(Context context, C10859ev2 c10859ev2) {
        this.f49882a = c10859ev2;
        Context applicationContext = context.getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "context.applicationContext");
        this.f49883b = applicationContext;
        this.f49884c = new Object();
        this.f49886e = new LinkedHashSet();
    }

    /* renamed from: e */
    public static boolean m31452e(ReadableMap readableMap, String str) {
        return (readableMap == null || !readableMap.hasKey(str) || readableMap.isNull(str)) ? false : true;
    }

    /* renamed from: a */
    public String mo29431a() {
        return null;
    }

    /* renamed from: b */
    public abstract String mo29432b();

    /* renamed from: c */
    public abstract String mo29433c();

    /* renamed from: d */
    public abstract String mo29434d();

    /* renamed from: f */
    public void mo28824f(ReadableMap readableMap) {
        C8500yQ c8500yQ;
        ArrayList arrayList;
        int i;
        int i2;
        String sb;
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f49882a;
        this.f49886e = readableMap;
        if (m31452e(readableMap, "isNewTask") && readableMap.getBoolean("isNewTask")) {
            ((Intent) this.f49883b).addFlags(268468224);
        }
        if (m31452e(readableMap, "subject")) {
            ((Intent) this.f49883b).putExtra("android.intent.extra.SUBJECT", readableMap.getString("subject"));
        }
        if (m31452e(readableMap, Scopes.EMAIL)) {
            ((Intent) this.f49883b).putExtra("android.intent.extra.EMAIL", new String[]{readableMap.getString(Scopes.EMAIL)});
        }
        if (m31452e(readableMap, C5126m4.i.f35925G0)) {
            this.f49884c = readableMap.getString(C5126m4.i.f35925G0);
        }
        String string = m31452e(readableMap, "message") ? readableMap.getString("message") : "";
        String string2 = m31452e(readableMap, "social") ? readableMap.getString("social") : "";
        if (string2.equals("sms")) {
            String string3 = readableMap.getString("recipient");
            if (!string3.isEmpty()) {
                ((Intent) this.f49883b).putExtra(SafeDKWebAppInterface.f40850j, string3);
            }
        }
        if (string2.equals("whatsapp") && readableMap.hasKey("whatsAppNumber")) {
            ((Intent) this.f49883b).putExtra("jid", AbstractC0804Lz.m4593j(readableMap.getString("whatsAppNumber"), "@s.whatsapp.net"));
        }
        if (string2.equals("whatsappbusiness") && readableMap.hasKey("whatsAppNumber")) {
            ((Intent) this.f49883b).putExtra("jid", AbstractC0804Lz.m4593j(readableMap.getString("whatsAppNumber"), "@s.whatsapp.net"));
        }
        int i3 = 0;
        if (!m31452e(readableMap, "urls")) {
            if (!m31452e(readableMap, "url")) {
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                ((Intent) this.f49883b).putExtra("android.intent.extra.TEXT", string);
                return;
            }
            String string4 = m31452e(readableMap, "filename") ? readableMap.getString("filename") : null;
            Boolean bool = Boolean.FALSE;
            if (m31452e(readableMap, "useInternalStorage")) {
                bool = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
            }
            Boolean bool2 = bool;
            Xx2 xx2 = m31452e(readableMap, "type") ? new Xx2(readableMap.getString("url"), readableMap.getString("type"), string4, bool2, (ReactApplicationContext) this.f49882a) : new Xx2(readableMap.getString("url"), string4, bool2, reactApplicationContext);
            this.f49885d = xx2;
            if (!(xx2.m8337R() || xx2.m8339T())) {
                if (TextUtils.isEmpty(string)) {
                    ((Intent) this.f49883b).putExtra("android.intent.extra.TEXT", readableMap.getString("url"));
                    return;
                }
                Intent intent = (Intent) this.f49883b;
                StringBuilder m4816w = AbstractC9327Mm1.m4816w(string, " ");
                m4816w.append(readableMap.getString("url"));
                intent.putExtra("android.intent.extra.TEXT", m4816w.toString());
                return;
            }
            Uri m8334O = ((Xx2) this.f49885d).m8334O();
            ClipData newUri = ClipData.newUri(reactApplicationContext.getContentResolver(), "File", m8334O);
            Intent intent2 = (Intent) this.f49883b;
            String str = (String) ((Xx2) this.f49885d).f18151d;
            intent2.setType(str != null ? str : "*/*");
            ((Intent) this.f49883b).setClipData(newUri);
            ((Intent) this.f49883b).putExtra("android.intent.extra.STREAM", m8334O);
            ((Intent) this.f49883b).addFlags(1);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            ((Intent) this.f49883b).putExtra("android.intent.extra.TEXT", string);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        if (m31452e(readableMap, "filenames")) {
            ReadableArray array = readableMap.getArray("filenames");
            for (int i4 = 0; i4 < array.size(); i4++) {
                arrayList2.add(array.getString(i4));
            }
        }
        Boolean bool3 = Boolean.FALSE;
        if (m31452e(readableMap, "useInternalStorage")) {
            bool3 = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
        }
        if (m31452e(readableMap, "type")) {
            ReadableArray array2 = readableMap.getArray("urls");
            String string5 = readableMap.getString("type");
            c8500yQ = new C8500yQ(array2, arrayList2, bool3, reactApplicationContext);
            c8500yQ.f61104c = string5;
        } else {
            c8500yQ = new C8500yQ(readableMap.getArray("urls"), arrayList2, bool3, reactApplicationContext);
        }
        ArrayList arrayList3 = (ArrayList) c8500yQ.f61105d;
        Iterator it = arrayList3.iterator();
        boolean z = true;
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            z = c8500yQ.m36087g(uri) || c8500yQ.m36088h(uri);
            if (!z) {
                break;
            }
        }
        if (!z) {
            if (TextUtils.isEmpty(string)) {
                ((Intent) this.f49883b).putExtra("android.intent.extra.TEXT", readableMap.getArray("urls").getString(0));
                return;
            }
            Intent intent3 = (Intent) this.f49883b;
            StringBuilder m4816w2 = AbstractC9327Mm1.m4816w(string, " ");
            m4816w2.append(readableMap.getArray("urls").getString(0));
            intent3.putExtra("android.intent.extra.TEXT", m4816w2.toString());
            return;
        }
        ArrayList arrayList4 = (ArrayList) c8500yQ.f61106e;
        ReactApplicationContext reactApplicationContext2 = (ReactApplicationContext) c8500yQ.f61103b;
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        int i5 = 0;
        while (i5 < arrayList3.size()) {
            Uri uri2 = (Uri) arrayList3.get(i5);
            if (c8500yQ.m36087g(uri2)) {
                arrayList = arrayList3;
                String extensionFromMimeType = singleton.getExtensionFromMimeType(uri2.getSchemeSpecificPart().substring(i3, uri2.getSchemeSpecificPart().indexOf(";")));
                String substring = uri2.getSchemeSpecificPart().substring(uri2.getSchemeSpecificPart().indexOf(";base64,") + 8);
                if (arrayList4.size() >= i5 + 1) {
                    sb = (String) arrayList4.get(i5);
                    i = i5;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    i = i5;
                    sb2.append(System.currentTimeMillis());
                    sb2.append(".");
                    sb2.append(extensionFromMimeType);
                    sb = sb2.toString();
                }
                try {
                    File file = new File(((Boolean) c8500yQ.f61107f).booleanValue() ? reactApplicationContext2.getCacheDir() : reactApplicationContext2.getExternalCacheDir(), Environment.DIRECTORY_DOWNLOADS);
                    if (!file.exists() && !file.mkdirs()) {
                        throw new IOException("mkdirs failed on " + file.getAbsolutePath());
                    }
                    File file2 = new File(file, sb);
                    FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file2), file2);
                    m31041k.write(Base64.decode(substring, 0));
                    m31041k.flush();
                    m31041k.close();
                    arrayList5.add(AbstractC9511Px1.m5784a(reactApplicationContext2, file2));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                arrayList = arrayList3;
                i = i5;
                if (c8500yQ.m36088h(uri2) && uri2.getPath() != null) {
                    if (arrayList4.size() >= i + 1) {
                        i2 = i;
                        arrayList5.add(AbstractC9511Px1.m5784a(reactApplicationContext2, new File(uri2.getPath(), (String) arrayList4.get(i2))));
                    } else {
                        i2 = i;
                        arrayList5.add(AbstractC9511Px1.m5784a(reactApplicationContext2, new File(uri2.getPath())));
                    }
                    i5 = i2 + 1;
                    arrayList3 = arrayList;
                    i3 = 0;
                }
            }
            i2 = i;
            i5 = i2 + 1;
            arrayList3 = arrayList;
            i3 = 0;
        }
        String str2 = (String) c8500yQ.f61104c;
        if (str2 == null) {
            str2 = "*/*";
        }
        ClipData clipData = new ClipData(new ClipDescription("Files", new String[]{str2}), new ClipData.Item((Uri) arrayList5.get(0)));
        for (int i6 = 1; i6 < arrayList5.size(); i6++) {
            clipData.addItem(new ClipData.Item((Uri) arrayList5.get(i6)));
        }
        ((Intent) this.f49883b).setClipData(clipData);
        ((Intent) this.f49883b).setAction("android.intent.action.SEND_MULTIPLE");
        Intent intent4 = (Intent) this.f49883b;
        String str3 = (String) c8500yQ.f61104c;
        intent4.setType(str3 != null ? str3 : "*/*");
        ((Intent) this.f49883b).putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList5);
        ((Intent) this.f49883b).addFlags(1);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        ((Intent) this.f49883b).putExtra("android.intent.extra.TEXT", string);
    }

    /* renamed from: g */
    public abstract Object mo31453g();

    /* renamed from: h */
    public void m31454h(Object obj) {
        synchronized (this.f49884c) {
            Object obj2 = this.f49885d;
            if (obj2 == null || !obj2.equals(obj)) {
                this.f49885d = obj;
                ((C10859ev2) this.f49882a).f44479d.execute(new RunnableC7579l(24, AbstractC8207tz.m34825u1((LinkedHashSet) this.f49886e), this));
            }
        }
    }

    /* renamed from: i */
    public abstract void mo31455i();

    /* renamed from: j */
    public abstract void mo31456j();

    public AbstractC7457jE(ReactApplicationContext reactApplicationContext) {
        this.f49884c = "Share";
        this.f49882a = reactApplicationContext;
        Intent intent = new Intent("android.intent.action.SEND");
        this.f49883b = intent;
        intent.setType("text/plain");
    }
}
