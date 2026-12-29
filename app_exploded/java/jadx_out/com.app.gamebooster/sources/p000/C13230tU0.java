package p000;

import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipInputStream;

/* renamed from: tU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13230tU0 {

    /* renamed from: a */
    public final WeakReference f57759a;

    /* renamed from: b */
    public boolean f57760b;

    /* renamed from: c */
    public String f57761c;

    /* renamed from: d */
    public ImageView.ScaleType f57762d;

    /* renamed from: e */
    public String f57763e;

    /* renamed from: f */
    public Boolean f57764f;

    /* renamed from: g */
    public Boolean f57765g;

    /* renamed from: h */
    public ReadableArray f57766h;

    /* renamed from: i */
    public ReadableArray f57767i;

    /* renamed from: j */
    public OG1 f57768j;

    /* renamed from: k */
    public Integer f57769k;

    /* renamed from: l */
    public String f57770l;

    /* renamed from: m */
    public String f57771m;

    /* renamed from: n */
    public String f57772n;

    /* renamed from: o */
    public Float f57773o;

    /* renamed from: p */
    public Boolean f57774p;

    /* renamed from: q */
    public Boolean f57775q;

    /* renamed from: r */
    public Float f57776r;

    public C13230tU0(C11923lU0 c11923lU0) {
        AbstractC10379bz0.m10865q(c11923lU0, AdaptyUiEventListener.VIEW);
        this.f57759a = new WeakReference(c11923lU0);
        c11923lU0.setFontAssetDelegate(new C13067sU0(c11923lU0));
    }

    /* renamed from: a */
    public final void m34646a() {
        int i;
        List list;
        Collection collection;
        Object m34972o;
        C11923lU0 c11923lU0 = (C11923lU0) this.f57759a.get();
        if (c11923lU0 == null) {
            return;
        }
        IU0 iu0 = c11923lU0.f51597h;
        ReadableArray readableArray = this.f57767i;
        if (readableArray != null && readableArray.size() > 0) {
            C13832x72 c13832x72 = new C13832x72(c11923lU0);
            int size = readableArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                ReadableMap map = readableArray.getMap(i2);
                if (map != null) {
                    c13832x72.f60143a.put(map.getString("find"), map.getString("replace"));
                    C11923lU0 c11923lU02 = c13832x72.f60144b;
                    if (c11923lU02 != null) {
                        c11923lU02.invalidate();
                    }
                }
            }
            c11923lU0.setTextDelegate(c13832x72);
        }
        String str = this.f57770l;
        if (str != null) {
            c11923lU0.m32227f(new ByteArrayInputStream(str.getBytes()), String.valueOf(str.hashCode()));
            this.f57770l = null;
        }
        String str2 = this.f57771m;
        if (str2 != null) {
            File file = new File(str2);
            if (file.exists()) {
                c11923lU0.m32227f(AbstractC9327Mm1.m4802i(file, file), String.valueOf(str2.hashCode()));
            } else {
                c11923lU0.m32229h(str2, String.valueOf(str2.hashCode()));
            }
            this.f57771m = null;
        }
        String str3 = this.f57772n;
        if (str3 != null) {
            File file2 = new File(str3);
            if (file2.exists()) {
                c11923lU0.m32228g(new ZipInputStream(AbstractC9327Mm1.m4802i(file2, file2)), String.valueOf(str3.hashCode()));
                this.f57772n = null;
                return;
            }
            try {
                m34972o = Uri.parse(str3).getScheme();
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            String str4 = (String) m34972o;
            if (str4 != null) {
                if (str4.equals("file")) {
                    String path = Uri.parse(str3).getPath();
                    if (path != null) {
                        File file3 = new File(path);
                        c11923lU0.m32228g(new ZipInputStream(AbstractC9327Mm1.m4802i(file3, file3)), String.valueOf(str3.hashCode()));
                    } else {
                        AbstractC6925S.m30769z("lottie-react-native", "URI path is null for asset: ".concat(str3));
                    }
                } else {
                    c11923lU0.setAnimationFromUrl(str3);
                }
                this.f57772n = null;
                return;
            }
            int identifier = c11923lU0.getResources().getIdentifier(str3, "raw", c11923lU0.getContext().getPackageName());
            if (identifier == 0) {
                String str5 = "Animation for " + str3 + " was not found in raw resources";
                AbstractC10379bz0.m10865q(str5, "message");
                AbstractC13498v50.m35062h("ReactNative", str5);
                return;
            }
            c11923lU0.setAnimation(identifier);
            this.f57760b = false;
            this.f57772n = null;
        }
        if (this.f57760b) {
            c11923lU0.setAnimation(this.f57761c);
            this.f57760b = false;
        }
        Float f = this.f57773o;
        if (f != null) {
            c11923lU0.setProgress(f.floatValue());
            this.f57773o = null;
        }
        Boolean bool = this.f57774p;
        if (bool != null) {
            c11923lU0.setRepeatCount(bool.booleanValue() ? -1 : 0);
            this.f57774p = null;
        }
        Boolean bool2 = this.f57775q;
        if (bool2 != null && bool2.booleanValue() && !iu0.m3567j()) {
            c11923lU0.m32226e();
        }
        Float f2 = this.f57776r;
        if (f2 != null) {
            c11923lU0.setSpeed(f2.floatValue());
            this.f57776r = null;
        }
        ImageView.ScaleType scaleType = this.f57762d;
        if (scaleType != null) {
            c11923lU0.setScaleType(scaleType);
            this.f57762d = null;
        }
        OG1 og1 = this.f57768j;
        if (og1 != null) {
            c11923lU0.setRenderMode(og1);
            this.f57768j = null;
        }
        Integer num = this.f57769k;
        if (num != null) {
            c11923lU0.setLayerType(num.intValue(), null);
        }
        String str6 = this.f57763e;
        if (str6 != null) {
            c11923lU0.setImageAssetsFolder(str6);
            this.f57763e = null;
        }
        Boolean bool3 = this.f57764f;
        if (bool3 != null) {
            c11923lU0.m32225d(bool3.booleanValue());
            this.f57764f = null;
        }
        Boolean bool4 = this.f57765g;
        if (bool4 != null) {
            c11923lU0.setSafeMode(bool4.booleanValue());
            this.f57765g = null;
        }
        ReadableArray readableArray2 = this.f57766h;
        if (readableArray2 == null || readableArray2.size() <= 0) {
            return;
        }
        int size2 = readableArray2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ReadableMap map2 = readableArray2.getMap(i3);
            if (map2 != null) {
                if (map2.getType(C5126m4.i.f35949V) == ReadableType.Map) {
                    ReadableMap map3 = map2.getMap(C5126m4.i.f35949V);
                    Context context = c11923lU0.getContext();
                    AbstractC10379bz0.m10864p(context, "getContext(...)");
                    Integer color = ColorPropConverter.getColor(map3, context);
                    i = color != null ? color.intValue() : 0;
                } else {
                    i = map2.getInt(C5126m4.i.f35949V);
                }
                String m4593j = AbstractC0804Lz.m4593j(map2.getString("keypath"), ".**");
                String quote = Pattern.quote(".");
                AbstractC10379bz0.m10864p(quote, "quote(...)");
                Pattern compile = Pattern.compile(quote);
                AbstractC10379bz0.m10864p(compile, "compile(...)");
                AbstractC10379bz0.m10865q(m4593j, "input");
                AbstractC13814x12.m35610V0(0);
                Matcher matcher = compile.matcher(m4593j);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    int i4 = 0;
                    do {
                        arrayList.add(m4593j.subSequence(i4, matcher.start()).toString());
                        i4 = matcher.end();
                    } while (matcher.find());
                    arrayList.add(m4593j.subSequence(i4, m4593j.length()).toString());
                    list = arrayList;
                } else {
                    list = Uv2.m7483R(m4593j.toString());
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
                String[] strArr = (String[]) collection.toArray(new String[0]);
                iu0.m3559a(new XF0((String[]) Arrays.copyOf(strArr, strArr.length)), NU0.f10160I, new C9076Hw0(new C13720wU1(i)));
            }
        }
    }
}
