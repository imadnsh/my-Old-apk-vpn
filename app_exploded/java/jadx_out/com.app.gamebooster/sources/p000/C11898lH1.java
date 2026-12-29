package p000;

import android.net.Uri;
import android.util.Base64;
import com.facebook.react.bridge.ReactApplicationContext;
import com.ironsource.C5211o4;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.p017a.AbstractC5514g;
import io.sentry.config.AbstractC7152a;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.ByteString;

/* renamed from: lH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11898lH1 {
    /* renamed from: a */
    public static FileInputStream m32193a(ReactApplicationContext reactApplicationContext, Uri uri) {
        File createTempFile = File.createTempFile("RequestBodyUtil", C5211o4.f36833D, reactApplicationContext.getApplicationContext().getCacheDir());
        createTempFile.deleteOnExit();
        URL url = new URL(uri.toString());
        FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(createTempFile), createTempFile);
        try {
            InputStream openStream = url.openStream();
            try {
                ReadableByteChannel newChannel = Channels.newChannel(openStream);
                try {
                    m31041k.getChannel().transferFrom(newChannel, 0L, Long.MAX_VALUE);
                    FileInputStream m31037g = AbstractC7152a.m31037g(new FileInputStream(createTempFile), createTempFile);
                    AbstractC8978Ga2.m2713q(newChannel, null);
                    AbstractC8978Ga2.m2713q(openStream, null);
                    m31041k.close();
                    return m31037g;
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: b */
    public static final RequestBody m32194b(String str) {
        int hashCode = str.hashCode();
        if (hashCode == 79599 ? str.equals(AbstractC5514g.f38588f) : hashCode == 2461856 ? str.equals("POST") : hashCode == 75900968 && str.equals("PATCH")) {
            return RequestBody.INSTANCE.create((MediaType) null, ByteString.EMPTY);
        }
        return null;
    }

    /* renamed from: c */
    public static final InputStream m32195c(ReactApplicationContext reactApplicationContext, String str) {
        List list;
        Collection collection;
        try {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            if (scheme != null && E12.m1735v0(scheme, C5614g.f40092e, false)) {
                return m32193a(reactApplicationContext, parse);
            }
            if (!E12.m1735v0(str, "data:", false)) {
                return reactApplicationContext.getContentResolver().openInputStream(parse);
            }
            Pattern compile = Pattern.compile(",");
            AbstractC10379bz0.m10864p(compile, "compile(...)");
            AbstractC13814x12.m35610V0(0);
            Matcher matcher = compile.matcher(str);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int i = 0;
                do {
                    arrayList.add(str.subSequence(i, matcher.start()).toString());
                    i = matcher.end();
                } while (matcher.find());
                arrayList.add(str.subSequence(i, str.length()).toString());
                list = arrayList;
            } else {
                list = Uv2.m7483R(str.toString());
            }
            if (!list.isEmpty()) {
                ListIterator listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        collection = AbstractC8207tz.m34820p1(list, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            collection = C12994s00.f56619a;
            return new ByteArrayInputStream(Base64.decode(((String[]) collection.toArray(new String[0]))[1], 0));
        } catch (Exception e) {
            AbstractC13498v50.m35063i("ReactNative", "Could not retrieve file for contentUri ".concat(str), e);
            return null;
        }
    }
}
