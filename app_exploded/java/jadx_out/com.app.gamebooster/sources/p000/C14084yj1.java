package p000;

import android.content.res.AssetFileDescriptor;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.view.View;
import com.adapty.internal.utils.HashingHelper;
import com.vungle.ads.internal.executor.FutureC5932b;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: yj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14084yj1 implements InterfaceC13369uI0, InterfaceC11392iA1, E50, InterfaceC13170t41, W01, Nm2 {

    /* renamed from: a */
    public final /* synthetic */ int f61347a;

    public /* synthetic */ C14084yj1(int i) {
        this.f61347a = i;
    }

    /* renamed from: b */
    public static /* synthetic */ void m36200b(int i) {
        Object[] objArr = new Object[3];
        if (i != 1) {
            objArr[0] = "a";
        } else {
            objArr[0] = FutureC5932b.f41786b;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
        objArr[2] = "equals";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* renamed from: c */
    public static final C0504Hb m36201c(int i, String str) {
        WeakHashMap weakHashMap = Xt2.f18073w;
        return new C0504Hb(i, str);
    }

    /* renamed from: e */
    public static final Fl2 m36202e(int i, String str) {
        WeakHashMap weakHashMap = Xt2.f18073w;
        return new Fl2(new C10210ax0(0, 0, 0, 0), str);
    }

    /* renamed from: g */
    public static Xt2 m36203g(C6548fC c6548fC) {
        View view = (View) c6548fC.m29357j(AbstractC1010P8.f11361f);
        Xt2 m36205l = m36205l(view);
        boolean m29353h = c6548fC.m29353h(m36205l) | c6548fC.m29353h(view);
        Object m29325L = c6548fC.m29325L();
        if (m29353h || m29325L == C1472WB.f16785a) {
            m29325L = new UN1(16, m36205l, view);
            c6548fC.m29358j0(m29325L);
        }
        AbstractC9028Gz0.m2877e(m36205l, (Function1) m29325L, c6548fC);
        return m36205l;
    }

    /* renamed from: l */
    public static Xt2 m36205l(View view) {
        Xt2 xt2;
        WeakHashMap weakHashMap = Xt2.f18073w;
        synchronized (weakHashMap) {
            try {
                Object obj = weakHashMap.get(view);
                if (obj == null) {
                    obj = new Xt2(view);
                    weakHashMap.put(view, obj);
                }
                xt2 = (Xt2) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xt2;
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C12999s12(c1320Ts.m7115Q(Uri.class, InputStream.class), 0);
    }

    @Override // p000.InterfaceC13369uI0
    /* renamed from: a */
    public boolean mo30295a(InterfaceC11466ig2 interfaceC11466ig2, InterfaceC11466ig2 interfaceC11466ig22) {
        if (interfaceC11466ig2 == null) {
            m36200b(0);
            throw null;
        }
        if (interfaceC11466ig22 != null) {
            return interfaceC11466ig2.equals(interfaceC11466ig22);
        }
        m36200b(1);
        throw null;
    }

    @Override // p000.E50
    public Object create() {
        try {
            return new C11091gL1(MessageDigest.getInstance(HashingHelper.SHA_256));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p000.Nm2
    /* renamed from: d */
    public void mo5029d(MediaExtractor mediaExtractor, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    /* renamed from: f */
    public Og2 m36206f(InterfaceC11466ig2 interfaceC11466ig2, List list) {
        AbstractC10379bz0.m10865q(interfaceC11466ig2, "typeConstructor");
        AbstractC10379bz0.m10865q(list, "arguments");
        List parameters = interfaceC11466ig2.getParameters();
        AbstractC10379bz0.m10864p(parameters, "getParameters(...)");
        Eg2 eg2 = (Eg2) AbstractC8207tz.m34806b1(parameters);
        if (eg2 == null || !eg2.mo1942K()) {
            return new C8964Fu0((Eg2[]) parameters.toArray(new Eg2[0]), (Ig2[]) list.toArray(new Ig2[0]), false);
        }
        List parameters2 = interfaceC11466ig2.getParameters();
        AbstractC10379bz0.m10864p(parameters2, "getParameters(...)");
        List list2 = parameters2;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Eg2) it.next()).mo2811o());
        }
        return new JZ1(AbstractC10949fW0.m29447t0(AbstractC8207tz.m34782A1(arrayList, list)), 1);
    }

    @Override // p000.InterfaceC13170t41
    public String getEventName() {
        switch (this.f61347a) {
            case 5:
                return "topDidDisappear";
            default:
                return "topWillAppear";
        }
    }

    @Override // p000.InterfaceC13170t41
    /* renamed from: h */
    public String mo7068h() {
        switch (this.f61347a) {
            case 5:
                return "onDidDisappear";
            default:
                return "onWillAppear";
        }
    }

    @Override // p000.Nm2
    /* renamed from: i */
    public void mo5030i(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    /* renamed from: j */
    public void m36207j(XD0 xd0, List list) {
        AbstractC10379bz0.m10865q(xd0, "kClass");
        AbstractC10379bz0.m10865q(list, "typeArgumentsSerializers");
    }

    public C14084yj1(C12207nA1 c12207nA1) {
        this.f61347a = 2;
    }
}
