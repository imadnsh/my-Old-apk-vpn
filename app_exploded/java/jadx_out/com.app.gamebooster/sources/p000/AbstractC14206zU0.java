package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;

/* renamed from: zU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC14206zU0 {

    /* renamed from: a */
    public static final HashMap f61845a = new HashMap();

    /* renamed from: b */
    public static final HashSet f61846b = new HashSet();

    /* renamed from: c */
    public static final byte[] f61847c = {80, 75, 3, 4};

    /* renamed from: d */
    public static final byte[] f61848d = {31, -117, 8};

    /* renamed from: a */
    public static QU0 m36315a(final String str, Callable callable, Runnable runnable) {
        C13393uU0 m35138a = str == null ? null : C13556vU0.f59080b.m35138a(str);
        QU0 qu0 = m35138a != null ? new QU0(m35138a) : null;
        HashMap hashMap = f61845a;
        if (str != null && hashMap.containsKey(str)) {
            qu0 = (QU0) hashMap.get(str);
        }
        if (qu0 != null) {
            if (runnable != null) {
                runnable.run();
            }
            return qu0;
        }
        QU0 qu02 = new QU0(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final int i = 0;
            qu02.m6040b(new MU0() { // from class: xU0
                @Override // p000.MU0
                public final void onResult(Object obj) {
                    switch (i) {
                        case 0:
                            HashMap hashMap2 = AbstractC14206zU0.f61845a;
                            hashMap2.remove(str);
                            atomicBoolean.set(true);
                            if (hashMap2.size() == 0) {
                                AbstractC14206zU0.m36324j();
                                break;
                            }
                            break;
                        default:
                            HashMap hashMap3 = AbstractC14206zU0.f61845a;
                            hashMap3.remove(str);
                            atomicBoolean.set(true);
                            if (hashMap3.size() == 0) {
                                AbstractC14206zU0.m36324j();
                                break;
                            }
                            break;
                    }
                }
            });
            final int i2 = 1;
            qu02.m6039a(new MU0() { // from class: xU0
                @Override // p000.MU0
                public final void onResult(Object obj) {
                    switch (i2) {
                        case 0:
                            HashMap hashMap2 = AbstractC14206zU0.f61845a;
                            hashMap2.remove(str);
                            atomicBoolean.set(true);
                            if (hashMap2.size() == 0) {
                                AbstractC14206zU0.m36324j();
                                break;
                            }
                            break;
                        default:
                            HashMap hashMap3 = AbstractC14206zU0.f61845a;
                            hashMap3.remove(str);
                            atomicBoolean.set(true);
                            if (hashMap3.size() == 0) {
                                AbstractC14206zU0.m36324j();
                                break;
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                hashMap.put(str, qu02);
                if (hashMap.size() == 1) {
                    m36324j();
                }
            }
        }
        return qu02;
    }

    /* renamed from: b */
    public static OU0 m36316b(Context context, String str, String str2) {
        C13393uU0 m35138a = str2 == null ? null : C13556vU0.f59080b.m35138a(str2);
        if (m35138a != null) {
            return new OU0(m35138a);
        }
        try {
            return m36317c(context, context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new OU0(e);
        }
    }

    /* renamed from: c */
    public static OU0 m36317c(Context context, InputStream inputStream, String str) {
        C13393uU0 m35138a = str == null ? null : C13556vU0.f59080b.m35138a(str);
        if (m35138a != null) {
            return new OU0(m35138a);
        }
        try {
            BufferedSource buffer = Okio.buffer(Okio.source(inputStream));
            if (m36323i(buffer, f61847c).booleanValue()) {
                return m36321g(context, new ZipInputStream(buffer.inputStream()), str);
            }
            if (m36323i(buffer, f61848d).booleanValue()) {
                return m36318d(new GZIPInputStream(buffer.inputStream()), str);
            }
            String[] strArr = AbstractC12704qC0.f55395e;
            return m36319e(new FC0(buffer), str, true);
        } catch (IOException e) {
            return new OU0(e);
        }
    }

    /* renamed from: d */
    public static OU0 m36318d(InputStream inputStream, String str) {
        BufferedSource buffer = Okio.buffer(Okio.source(inputStream));
        String[] strArr = AbstractC12704qC0.f55395e;
        return m36319e(new FC0(buffer), str, true);
    }

    /* renamed from: e */
    public static OU0 m36319e(FC0 fc0, String str, boolean z) {
        C13393uU0 m35138a;
        try {
            if (str == null) {
                m35138a = null;
            } else {
                try {
                    m35138a = C13556vU0.f59080b.m35138a(str);
                } catch (Exception e) {
                    OU0 ou0 = new OU0(e);
                    if (z) {
                        AbstractC11644jl2.m31760b(fc0);
                    }
                    return ou0;
                }
            }
            if (m35138a != null) {
                OU0 ou02 = new OU0(m35138a);
                if (z) {
                    AbstractC11644jl2.m31760b(fc0);
                }
                return ou02;
            }
            C13393uU0 m182a = AU0.m182a(fc0);
            if (str != null) {
                C13556vU0.f59080b.f59081a.put(str, m182a);
            }
            OU0 ou03 = new OU0(m182a);
            if (z) {
                AbstractC11644jl2.m31760b(fc0);
            }
            return ou03;
        } catch (Throwable th) {
            if (z) {
                AbstractC11644jl2.m31760b(fc0);
            }
            throw th;
        }
    }

    /* renamed from: f */
    public static OU0 m36320f(Context context, int i, String str) {
        C13393uU0 m35138a = str == null ? null : C13556vU0.f59080b.m35138a(str);
        if (m35138a != null) {
            return new OU0(m35138a);
        }
        try {
            BufferedSource buffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i)));
            if (m36323i(buffer, f61847c).booleanValue()) {
                return m36321g(context, new ZipInputStream(buffer.inputStream()), str);
            }
            if (!m36323i(buffer, f61848d).booleanValue()) {
                String[] strArr = AbstractC12704qC0.f55395e;
                return m36319e(new FC0(buffer), str, true);
            }
            try {
                return m36318d(new GZIPInputStream(buffer.inputStream()), str);
            } catch (IOException e) {
                return new OU0(e);
            }
        } catch (Resources.NotFoundException e2) {
            return new OU0(e2);
        }
    }

    /* renamed from: g */
    public static OU0 m36321g(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return m36322h(context, zipInputStream, str);
        } finally {
            AbstractC11644jl2.m31760b(zipInputStream);
        }
    }

    /* renamed from: h */
    public static OU0 m36322h(Context context, ZipInputStream zipInputStream, String str) {
        C13393uU0 m35138a;
        LU0 lu0;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (str == null) {
            m35138a = null;
        } else {
            try {
                m35138a = C13556vU0.f59080b.m35138a(str);
            } catch (IOException e) {
                return new OU0(e);
            }
        }
        if (m35138a != null) {
            return new OU0(m35138a);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        C13393uU0 c13393uU0 = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                BufferedSource buffer = Okio.buffer(Okio.source(zipInputStream));
                String[] strArr = AbstractC12704qC0.f55395e;
                c13393uU0 = m36319e(new FC0(buffer), null, false).f10912a;
            } else {
                if (!name.contains(".png") && !name.contains(".webp") && !name.contains(BrandSafetyUtils.f38767a) && !name.contains(".jpeg")) {
                    if (!name.contains(".ttf") && !name.contains(".otf")) {
                        zipInputStream.closeEntry();
                    }
                    String[] split = name.split("/");
                    String str2 = split[split.length - 1];
                    String str3 = str2.split("\\.")[0];
                    if (context == null) {
                        return new OU0(new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                    }
                    File file = new File(context.getCacheDir(), str2);
                    try {
                        FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file), file);
                        try {
                            FileOutputStream m31041k2 = AbstractC7152a.m31041k(new FileOutputStream(file), file);
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int read = zipInputStream.read(bArr);
                                    if (read == -1) {
                                        break;
                                    }
                                    m31041k2.write(bArr, 0, read);
                                }
                                m31041k2.flush();
                                m31041k2.close();
                                m31041k.close();
                            } catch (Throwable th) {
                                try {
                                    m31041k2.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                m31041k.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        AS0.m178c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th5);
                    }
                    Typeface createFromFile = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        AS0.m177b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                    }
                    hashMap2.put(str3, createFromFile);
                }
                String[] split2 = name.split("/");
                hashMap.put(split2[split2.length - 1], BitmapFactory.decodeStream(zipInputStream));
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (c13393uU0 == null) {
            return new OU0(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator it = ((HashMap) c13393uU0.m34909c()).values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    lu0 = null;
                    break;
                }
                lu0 = (LU0) it.next();
                if (lu0.f8706d.equals(str4)) {
                    break;
                }
            }
            if (lu0 != null) {
                lu0.f8708f = AbstractC11644jl2.m31762d(lu0.f8703a, lu0.f8704b, (Bitmap) entry.getValue());
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            boolean z = false;
            for (C8709Bb0 c8709Bb0 : c13393uU0.f58471f.values()) {
                if (c8709Bb0.f1165a.equals(entry2.getKey())) {
                    c8709Bb0.f1168d = (Typeface) entry2.getValue();
                    z = true;
                }
            }
            if (!z) {
                AS0.m177b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (hashMap.isEmpty()) {
            Iterator it2 = ((HashMap) c13393uU0.m34909c()).entrySet().iterator();
            while (it2.hasNext()) {
                LU0 lu02 = (LU0) ((Map.Entry) it2.next()).getValue();
                if (lu02 == null) {
                    return null;
                }
                String str5 = lu02.f8706d;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                    try {
                        byte[] decode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
                        if (decodeByteArray != null) {
                            lu02.f8708f = AbstractC11644jl2.m31762d(lu02.f8703a, lu02.f8704b, decodeByteArray);
                        }
                    } catch (IllegalArgumentException e2) {
                        AS0.m178c("data URL did not have correct base64 format.", e2);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            C13556vU0.f59080b.f59081a.put(str, c13393uU0);
        }
        return new OU0(c13393uU0);
    }

    /* renamed from: i */
    public static Boolean m36323i(BufferedSource bufferedSource, byte[] bArr) {
        try {
            BufferedSource peek = bufferedSource.peek();
            for (byte b : bArr) {
                if (peek.readByte() != b) {
                    return Boolean.FALSE;
                }
            }
            peek.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            AS0.f222a.getClass();
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    /* renamed from: j */
    public static void m36324j() {
        ArrayList arrayList = new ArrayList(f61846b);
        if (arrayList.size() > 0) {
            throw AbstractC13186t92.m34590h(0, arrayList);
        }
    }

    /* renamed from: k */
    public static String m36325k(int i, Context context) {
        return AbstractC13186t92.m34591i(i, (context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_", new StringBuilder("rawRes"));
    }
}
