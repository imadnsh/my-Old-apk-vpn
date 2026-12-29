package p000;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.onesignal.common.AndroidUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: x9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8419x9 {

    /* renamed from: d */
    public static final /* synthetic */ int f60149d = 0;

    /* renamed from: a */
    public final Context f60150a;

    /* renamed from: b */
    public final C13497v42 f60151b;

    /* renamed from: c */
    public final C13497v42 f60152c;

    /* renamed from: x9$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: x9$b */
    public static final class b extends EI0 implements InterfaceC13254te0 {
        public b() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            AndroidUtils androidUtils = AndroidUtils.f38450a;
            Context context = C8419x9.this.f60150a;
            androidUtils.getClass();
            return AndroidUtils.m24982d(context, "gcm_defaultSenderId", null);
        }
    }

    /* renamed from: x9$c */
    public static final class c extends EI0 implements InterfaceC13254te0 {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(27:0|1|(1:76)(1:5)|6|7|8|(19:63|64|65|(5:50|51|(1:53)|57|55)(1:14)|15|16|17|(2:45|(11:47|20|21|22|23|24|25|(3:27|(2:29|(2:32|33)(1:31))|38)|39|34|35))|19|20|21|22|23|24|25|(0)|39|34|35)|10|(18:59|60|(0)(0)|15|16|17|(3:43|45|(0))|19|20|21|22|23|24|25|(0)|39|34|35)|12|(0)(0)|15|16|17|(0)|19|20|21|22|23|24|25|(0)|39|34|35|(2:(0)|(1:71))) */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ad, code lost:
        
            r9 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0078, code lost:
        
            if (p000.AbstractC13814x12.m35599K0(r0) == false) goto L32;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00c0 A[Catch: all -> 0x00d5, TryCatch #2 {all -> 0x00d5, blocks: (B:25:0x00ae, B:27:0x00c0, B:29:0x00c4), top: B:24:0x00ae }] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0095 A[Catch: all -> 0x0093, TryCatch #1 {all -> 0x0093, blocks: (B:17:0x0081, B:43:0x0095, B:45:0x009b), top: B:16:0x0081 }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // p000.InterfaceC13254te0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invoke() {
            /*
                Method dump skipped, instructions count: 242
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.C8419x9.c.invoke():java.lang.Object");
        }
    }

    static {
        new a(null);
    }

    public C8419x9(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f60150a = context;
        this.f60151b = AbstractC13019s81.m34078U(new b());
        this.f60152c = AbstractC13019s81.m34078U(new c());
    }

    /* renamed from: b */
    public static String m35655b(String str) {
        ZipFile zipFile = new ZipFile(str);
        try {
            ZipEntry entry = zipFile.getEntry("META-INF/com/android/build/gradle/app-metadata.properties");
            if (entry == null) {
                zipFile.close();
                return null;
            }
            InputStream inputStream = zipFile.getInputStream(entry);
            AbstractC10379bz0.m10864p(inputStream, "getInputStream(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, AbstractC6595fw.f45310a), 8192);
            try {
                String m7497c0 = Uv2.m7497c0(bufferedReader);
                bufferedReader.close();
                zipFile.close();
                return m7497c0;
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: a */
    public final C13664w60 m35656a(String str) {
        C13664w60 c13664w60 = (C13664w60) this.f60152c.getValue();
        boolean z = false;
        Boolean bool = null;
        try {
            String str2 = FirebaseApp.DEFAULT_APP_NAME;
            Object invoke = FirebaseApp.class.getMethod("getApps", Context.class).invoke(null, this.f60150a);
            List list = invoke instanceof List ? (List) invoke : null;
            if (list != null) {
                Method method = FirebaseApp.class.getMethod("getName", null);
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (AbstractC10379bz0.m10859k(method.invoke(it.next(), null), FirebaseApp.DEFAULT_APP_NAME)) {
                            z = true;
                            break;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        boolean z2 = z;
        String str3 = (String) this.f60151b.getValue();
        if (str != null && !AbstractC13814x12.m35599K0(str)) {
            bool = (str3 == null || AbstractC13814x12.m35599K0(str3)) ? Boolean.FALSE : Boolean.valueOf(str3.equals(str));
        }
        return new C13664w60(c13664w60.f59523a, c13664w60.f59524b, c13664w60.f59525c, c13664w60.f59526d, z2, c13664w60.f59528f, c13664w60.f59529g, c13664w60.f59530h, bool);
    }
}
