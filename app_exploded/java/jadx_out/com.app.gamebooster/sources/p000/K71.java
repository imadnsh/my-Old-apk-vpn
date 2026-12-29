package p000;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.glance.appwidget.protobuf.AbstractC1834a;
import androidx.media3.common.C1848C;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.adapty.internal.utils.HashingHelper;
import com.adjust.sdk.OnIsEnabledListener;
import com.facebook.react.bridge.Callback;
import com.unity3d.services.core.fid.Constants;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class K71 implements InterfaceC12259nZ0, OnIsEnabledListener, ZH1, InterfaceC14267zq1, InterfaceC0580Io, E50, InterfaceC9418Oe0, InterfaceC13060sQ1, InterfaceC0549IJ, IX1, Lr2, InterfaceC1282TH {

    /* renamed from: c */
    public static final C8826Df0 f7667c = new C8826Df0(1);

    /* renamed from: d */
    public static K71 f7668d;

    /* renamed from: a */
    public final /* synthetic */ int f7669a;

    /* renamed from: b */
    public Object f7670b;

    public /* synthetic */ K71(int i, boolean z) {
        this.f7669a = i;
    }

    /* renamed from: q */
    public static String m3977q(String str, W60 w60, boolean z) {
        String str2 = w60.f16715a;
        if (z) {
            str2 = ".temp".concat(str2);
        }
        String replaceAll = str.replaceAll("\\W+", "");
        int length = 242 - str2.length();
        if (replaceAll.length() > length) {
            try {
                byte[] digest = MessageDigest.getInstance(HashingHelper.MD5).digest(replaceAll.getBytes());
                StringBuilder sb = new StringBuilder();
                for (byte b : digest) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                replaceAll = sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                replaceAll = replaceAll.substring(0, length);
            }
        }
        return AbstractC8323vk.m35203n("lottie_cache_", replaceAll, str2);
    }

    /* renamed from: A */
    public void m3978A(int i, Object obj, InterfaceC12234nM1 interfaceC12234nM1) {
        C6664gz c6664gz = (C6664gz) this.f7670b;
        c6664gz.m29936B0(i, 3);
        interfaceC12234nM1.mo9991h((AbstractC1834a) obj, c6664gz.f45963k);
        c6664gz.m29936B0(i, 4);
    }

    /* renamed from: B */
    public File m3979B(String str, InputStream inputStream, W60 w60) {
        File file = new File(m3994v(), m3977q(str, w60, true));
        try {
            FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file), file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        m31041k.flush();
                        m31041k.close();
                        return file;
                    }
                    m31041k.write(bArr, 0, read);
                }
            } catch (Throwable th) {
                m31041k.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }

    @Override // p000.YH1
    /* renamed from: a */
    public void mo836a(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        AbstractC10379bz0.m10865q(bitmap, "value");
        ((Set) this.f7670b).remove(bitmap);
        bitmap.recycle();
    }

    @Override // p000.InterfaceC9418Oe0
    public Object apply(Object obj) {
        return (AbstractC1206S4) this.f7670b;
    }

    @Override // p000.InterfaceC0549IJ
    /* renamed from: b */
    public void mo3443b() {
        ((C12547pE1) this.f7670b).release();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    @Override // p000.InterfaceC1282TH
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo3980c(p000.C1346UH r11, long r12) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f7670b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            long r1 = r11.f15308b
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r6 = 0
            r7 = 1
            if (r5 == 0) goto L13
            r5 = r7
            goto L14
        L13:
            r5 = r6
        L14:
            androidx.media3.common.util.Assertions.checkArgument(r5)
            int r5 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r5 > 0) goto L27
            long r8 = r11.f15310d
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 == 0) goto L25
            int r3 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r3 >= 0) goto L27
        L25:
            r3 = r7
            goto L28
        L27:
            r3 = r6
        L28:
            int r4 = r0.size()
            int r4 = r4 - r7
        L2d:
            if (r4 < 0) goto L50
            java.lang.Object r5 = r0.get(r4)
            UH r5 = (p000.C1346UH) r5
            long r8 = r5.f15308b
            int r5 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r5 < 0) goto L40
            int r4 = r4 + r7
            r0.add(r4, r11)
            return r3
        L40:
            java.lang.Object r5 = r0.get(r4)
            UH r5 = (p000.C1346UH) r5
            long r8 = r5.f15308b
            int r5 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r5 > 0) goto L4d
            r3 = r6
        L4d:
            int r4 = r4 + (-1)
            goto L2d
        L50:
            r0.add(r6, r11)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.K71.mo3980c(UH, long):boolean");
    }

    @Override // p000.InterfaceC1282TH
    public void clear() {
        ((ArrayList) this.f7670b).clear();
    }

    @Override // p000.E50
    public Object create() {
        C0473H9 c0473h9 = (C0473H9) this.f7670b;
        return new RunnableC8496yM((C13642vy2) c0473h9.f5504c, (C7473jU) c0473h9.f5505d);
    }

    @Override // p000.InterfaceC0549IJ
    /* renamed from: d */
    public Object mo3444d() {
        C12547pE1 c12547pE1 = (C12547pE1) this.f7670b;
        c12547pE1.reset();
        return c12547pE1;
    }

    @Override // p000.InterfaceC1282TH
    /* renamed from: e */
    public AbstractC12315ns0 mo3981e(long j) {
        int m3991s = m3991s(j);
        if (m3991s == 0) {
            C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
            return C11081gG1.f45491e;
        }
        C1346UH c1346uh = (C1346UH) ((ArrayList) this.f7670b).get(m3991s - 1);
        long j2 = c1346uh.f15310d;
        if (j2 == C1848C.TIME_UNSET || j < j2) {
            return c1346uh.f15307a;
        }
        C11663js0 c11663js02 = AbstractC12315ns0.f53588b;
        return C11081gG1.f45491e;
    }

    @Override // p000.InterfaceC1282TH
    /* renamed from: g */
    public long mo3982g(long j) {
        ArrayList arrayList = (ArrayList) this.f7670b;
        if (arrayList.isEmpty() || j < ((C1346UH) arrayList.get(0)).f15308b) {
            return C1848C.TIME_UNSET;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((C1346UH) arrayList.get(i)).f15308b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                C1346UH c1346uh = (C1346UH) arrayList.get(i - 1);
                long j3 = c1346uh.f15310d;
                return (j3 == C1848C.TIME_UNSET || j3 > j) ? c1346uh.f15308b : j3;
            }
        }
        C1346UH c1346uh2 = (C1346UH) AbstractC13032sC2.m34149C(arrayList);
        long j4 = c1346uh2.f15310d;
        return (j4 == C1848C.TIME_UNSET || j < j4) ? c1346uh2.f15308b : j4;
    }

    @Override // p000.InterfaceC11984lq1
    public Object get(int i) {
        Bitmap createBitmap = Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
        AbstractC10379bz0.m10864p(createBitmap, "createBitmap(...)");
        ((Set) this.f7670b).add(createBitmap);
        return createBitmap;
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: h */
    public void mo1244h(MenuC12588pZ0 menuC12588pZ0) {
        InterfaceC12259nZ0 interfaceC12259nZ0 = ((ActionMenuView) this.f7670b).f20483v;
        if (interfaceC12259nZ0 != null) {
            interfaceC12259nZ0.mo1244h(menuC12588pZ0);
        }
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: i */
    public boolean mo1245i(MenuC12588pZ0 menuC12588pZ0, MenuItem menuItem) {
        boolean onMenuItemSelected;
        InterfaceC0873N3 interfaceC0873N3 = ((ActionMenuView) this.f7670b).f20476A;
        if (interfaceC0873N3 != null) {
            Toolbar toolbar = (Toolbar) ((QU1) interfaceC0873N3).f12499a;
            if (toolbar.f20510G.m34652a(menuItem)) {
                onMenuItemSelected = true;
            } else {
                InterfaceC12761qc2 interfaceC12761qc2 = toolbar.f20512I;
                onMenuItemSelected = interfaceC12761qc2 != null ? ((C13087sc2) ((C13316ty2) interfaceC12761qc2).f58126a).f57101x.onMenuItemSelected(0, menuItem) : false;
            }
            if (onMenuItemSelected) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC1282TH
    /* renamed from: j */
    public long mo3983j(long j) {
        ArrayList arrayList = (ArrayList) this.f7670b;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((C1346UH) arrayList.get(0)).f15308b) {
            return ((C1346UH) arrayList.get(0)).f15308b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            C1346UH c1346uh = (C1346UH) arrayList.get(i);
            long j2 = c1346uh.f15308b;
            long j3 = c1346uh.f15308b;
            if (j < j2) {
                long j4 = ((C1346UH) arrayList.get(i - 1)).f15310d;
                return (j4 == C1848C.TIME_UNSET || j4 <= j || j4 >= j3) ? j3 : j4;
            }
        }
        long j5 = ((C1346UH) AbstractC13032sC2.m34149C(arrayList)).f15310d;
        if (j5 == C1848C.TIME_UNSET || j >= j5) {
            return Long.MIN_VALUE;
        }
        return j5;
    }

    @Override // p000.ZH1
    /* renamed from: k */
    public JH1 mo3984k(JH1 jh1, C8721Bg1 c8721Bg1) {
        Resources resources = (Resources) this.f7670b;
        if (jh1 == null) {
            return null;
        }
        return new C0726Ko(resources, jh1);
    }

    @Override // p000.InterfaceC14267zq1
    /* renamed from: l */
    public long mo3985l(C8808Cx0 c8808Cx0, long j, EnumC10270bJ0 enumC10270bJ0, long j2) {
        long j3 = ((C14125yx0) ((InterfaceC13254te0) this.f7670b).invoke()).f61522a;
        return (H02.m2935g(c8808Cx0.f2320a + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), enumC10270bJ0 == EnumC10270bJ0.f21742a) << 32) | (H02.m2935g(c8808Cx0.f2321b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true) & 4294967295L);
    }

    @Override // p000.InterfaceC1282TH
    /* renamed from: m */
    public void mo3986m(long j) {
        int m3991s = m3991s(j);
        if (m3991s > 0) {
            ((ArrayList) this.f7670b).subList(0, m3991s).clear();
        }
    }

    /* renamed from: n */
    public void m3987n(LayoutNode layoutNode) {
        if (!layoutNode.m9469J()) {
            AbstractC13145sw0.m34491b("DepthSortedSet.add called on an unattached node");
        }
        ((FX1) this.f7670b).add(layoutNode);
    }

    /* renamed from: o */
    public void m3988o(AbstractC12506p01... abstractC12506p01Arr) {
        AbstractC10379bz0.m10865q(abstractC12506p01Arr, "migrations");
        for (AbstractC12506p01 abstractC12506p01 : abstractC12506p01Arr) {
            int i = abstractC12506p01.f54524a;
            int i2 = abstractC12506p01.f54525b;
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f7670b;
            Integer valueOf = Integer.valueOf(i);
            Object obj = linkedHashMap.get(valueOf);
            if (obj == null) {
                obj = new TreeMap();
                linkedHashMap.put(valueOf, obj);
            }
            TreeMap treeMap = (TreeMap) obj;
            if (treeMap.containsKey(Integer.valueOf(i2))) {
                AbstractC6925S.m30769z("ROOM", "Overriding migration " + treeMap.get(Integer.valueOf(i2)) + " with " + abstractC12506p01);
            }
            treeMap.put(Integer.valueOf(i2), abstractC12506p01);
        }
    }

    @Override // p000.InterfaceC13060sQ1
    public void onContinueLoadingRequested(InterfaceC13223tQ1 interfaceC13223tQ1) {
        C13109sk0 c13109sk0 = (C13109sk0) this.f7670b;
        c13109sk0.f57196q.onContinueLoadingRequested(c13109sk0);
    }

    @Override // com.adjust.sdk.OnIsEnabledListener
    public void onIsEnabledRead(boolean z) {
        Callback callback = (Callback) this.f7670b;
        if (callback != null) {
            callback.invoke(Boolean.valueOf(z));
        }
    }

    @Override // p000.Lr2
    public void onPostMessage(WebView webView, C12969rr2 c12969rr2, Uri uri, boolean z, AbstractC14002yA0 abstractC14002yA0) {
        ((C12657pw1) this.f7670b).m33452c(c12969rr2.m33967a(), uri.toString());
    }

    /* renamed from: p */
    public void m3989p() {
        Thread currentThread = Thread.currentThread();
        if (((Thread) this.f7670b) == null) {
            this.f7670b = currentThread;
        }
        R81.m6234k(AbstractC10379bz0.m10859k((Thread) this.f7670b, currentThread));
    }

    /* renamed from: r */
    public File m3990r(String str) {
        File file = new File(m3994v(), m3977q(str, W60.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m3994v(), m3977q(str, W60.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(m3994v(), m3977q(str, W60.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    /* renamed from: s */
    public int m3991s(long j) {
        ArrayList arrayList = (ArrayList) this.f7670b;
        for (int i = 0; i < arrayList.size(); i++) {
            if (j < ((C1346UH) arrayList.get(i)).f15308b) {
                return i;
            }
        }
        return arrayList.size();
    }

    /* renamed from: t */
    public void m3992t(Exception exc) {
        Log.m10129e("MediaCodecAudioRenderer", "Audio sink error", exc);
        C10251bA2 c10251bA2 = ((LX0) this.f7670b).f8729F0;
        Handler handler = (Handler) c10251bA2.f21691a;
        if (handler != null) {
            handler.post(new RunnableC1184Rj(c10251bA2, exc, 1));
        }
    }

    public String toString() {
        switch (this.f7669a) {
            case 12:
                return ((FX1) this.f7670b).toString();
            case 19:
                StringBuilder sb = new StringBuilder();
                C10111aL0 c10111aL0 = (C10111aL0) this.f7670b;
                sb.append(c10111aL0);
                sb.append(": ");
                sb.append(((Map) R81.m6211I(c10111aL0.f19964j, C10111aL0.f19961n[0])).keySet());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public void m3993u() {
        C13109sk0 c13109sk0 = (C13109sk0) this.f7670b;
        int i = c13109sk0.f57197r - 1;
        c13109sk0.f57197r = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (C9268Lk0 c9268Lk0 : c13109sk0.f57199t) {
            c9268Lk0.m4496u();
            i2 += c9268Lk0.f8877I.f16375a;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[i2];
        int i3 = 0;
        for (C9268Lk0 c9268Lk02 : c13109sk0.f57199t) {
            c9268Lk02.m4496u();
            int i4 = c9268Lk02.f8877I.f16375a;
            int i5 = 0;
            while (i5 < i4) {
                c9268Lk02.m4496u();
                trackGroupArr[i3] = c9268Lk02.f8877I.m7690a(i5);
                i5++;
                i3++;
            }
        }
        c13109sk0.f57198s = new Vc2(trackGroupArr);
        c13109sk0.f57196q.onPrepared(c13109sk0);
    }

    /* renamed from: v */
    public File m3994v() {
        File file = new File(((BI0) this.f7670b).f944a.getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: w */
    public void m3995w() {
        C6528ew c6528ew = (C6528ew) this.f7670b;
        c6528ew.getClass();
        C1515Wr c1515Wr = C1515Wr.f17214c;
        byte[] array = c6528ew.f44482c.array();
        AbstractC10379bz0.m10864p(array, "array(...)");
        c1515Wr.getClass();
        synchronized (c1515Wr) {
            int i = c1515Wr.f18020b;
            if (array.length + i < AbstractC6514ei.f44307a) {
                c1515Wr.f18020b = i + (array.length / 2);
                c1515Wr.f18019a.addLast(array);
            }
        }
    }

    /* renamed from: x */
    public boolean m3996x(LayoutNode layoutNode) {
        if (!layoutNode.m9469J()) {
            AbstractC13145sw0.m34491b("DepthSortedSet.remove called on an unattached node");
        }
        return ((FX1) this.f7670b).remove(layoutNode);
    }

    /* renamed from: y */
    public void m3997y(int i) {
        RecyclerView recyclerView = (RecyclerView) this.f7670b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    /* renamed from: z */
    public void m3998z(int i, C7985qs c7985qs) {
        ((C6664gz) this.f7670b).m29950s0(i, c7985qs);
    }

    public /* synthetic */ K71(Object obj, int i) {
        this.f7669a = i;
        this.f7670b = obj;
    }

    public K71(InputStream inputStream, C13210tK0 c13210tK0) {
        this.f7669a = 17;
        C12547pE1 c12547pE1 = new C12547pE1(inputStream, c13210tK0);
        this.f7670b = c12547pE1;
        c12547pE1.mark(5242880);
    }

    public K71(boolean z) {
        this.f7669a = 6;
        this.f7670b = new AtomicBoolean(z);
    }

    public K71(C6664gz c6664gz) {
        this.f7669a = 9;
        Charset charset = AbstractC12170my0.f52843a;
        this.f7670b = c6664gz;
        c6664gz.f45963k = this;
    }

    public K71(int i) {
        VZ0 vz0;
        this.f7669a = i;
        switch (i) {
            case 12:
                this.f7670b = new FX1(AbstractC6490eM.f44026b);
                break;
            case 13:
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
                AbstractC10379bz0.m10864p(newSetFromMap, "newIdentityHashSet(...)");
                this.f7670b = newSetFromMap;
                break;
            case 20:
                this.f7670b = new HashSet();
                break;
            case 22:
                this.f7670b = new HashMap();
                break;
            case 27:
                this.f7670b = new ArrayList();
                break;
            case 28:
                this.f7670b = new LinkedHashMap();
                break;
            default:
                try {
                    vz0 = (VZ0) Class.forName("androidx.glance.appwidget.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                } catch (Exception unused) {
                    vz0 = f7667c;
                }
                VZ0[] vz0Arr = {C8826Df0.f2808b, vz0};
                C13232tV0 c13232tV0 = new C13232tV0();
                c13232tV0.f57778a = vz0Arr;
                Charset charset = AbstractC12170my0.f52843a;
                this.f7670b = c13232tV0;
                break;
        }
    }

    public K71(InputStream inputStream) {
        this.f7669a = 18;
        this.f7670b = new C6528ew(inputStream, AbstractC6595fw.f45310a);
    }
}
