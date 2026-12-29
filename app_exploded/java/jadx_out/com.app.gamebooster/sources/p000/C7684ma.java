package p000;

import android.content.Context;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.p003ui.graphics.vector.VectorPainter;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.media3.common.C1848C;
import com.app.gamebooster.MainActivity;
import java.io.File;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: ma */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7684ma extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f52572i;

    /* renamed from: j */
    public final /* synthetic */ Object f52573j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7684ma(InterfaceC13254te0 interfaceC13254te0, int i) {
        super(0);
        this.f52572i = i;
        switch (i) {
            case 22:
                this.f52573j = (EI0) interfaceC13254te0;
                super(0);
                break;
            default:
                this.f52573j = (C10319bf0) interfaceC13254te0;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [bf0, te0] */
    /* JADX WARN: Type inference failed for: r0v95, types: [EI0, te0] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C10969fe0 c10969fe0;
        InterfaceC1284TJ interfaceC1284TJ;
        C0752LC c0752lc;
        YI0 parentLayoutCoordinates;
        switch (this.f52572i) {
            case 0:
                AbstractC1676ZI.m8932k(((C7818oa) this.f52573j).f54062c, null);
                return Ti2.f14964a;
            case 1:
                return Ti2.f14964a;
            case 2:
                C10645de2 c10645de2 = (C10645de2) this.f52573j;
                Object m28847c = c10645de2.m28847c();
                EnumC10549d10 enumC10549d10 = EnumC10549d10.f42981c;
                return Boolean.valueOf(m28847c == enumC10549d10 && c10645de2.f43504d.getValue() == enumC10549d10);
            case 3:
                ((C1437Vg) this.f52573j).f16422i.getValue();
                return Ti2.f14964a;
            case 4:
                return (C11403iE1) this.f52573j;
            case 5:
                C0803Ly c0803Ly = (C0803Ly) this.f52573j;
                AbstractC13263th0.m34687G(c0803Ly.getCoroutineScope(), null, null, new C0325Ey(c0803Ly, null), 3);
                return Ti2.f14964a;
            case 6:
                ((V31) this.f52573j).setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return Ti2.f14964a;
            case 7:
                return Integer.valueOf(((C13866xM0) this.f52573j).f60304e.f61775b.m4510h());
            case 8:
                Object obj = C12689q70.f55319e;
                File file = (File) this.f52573j;
                synchronized (obj) {
                    C12689q70.f55318d.remove(file.getAbsolutePath());
                }
                return Ti2.f14964a;
            case 9:
                ((C11612jb0) this.f52573j).m31629t0();
                return Ti2.f14964a;
            case 10:
                C11132ge0 c11132ge0 = (C11132ge0) this.f52573j;
                String str = c11132ge0.f45719b;
                if (str == null || !c11132ge0.f45721d) {
                    c10969fe0 = new C10969fe0(c11132ge0.f45718a, c11132ge0.f45719b, new Ow2(19), c11132ge0.f45720c, c11132ge0.f45722e);
                } else {
                    Context context = c11132ge0.f45718a;
                    AbstractC10379bz0.m10865q(context, "context");
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    AbstractC10379bz0.m10864p(noBackupFilesDir, "context.noBackupFilesDir");
                    c10969fe0 = new C10969fe0(c11132ge0.f45718a, new File(noBackupFilesDir, str).getAbsolutePath(), new Ow2(19), c11132ge0.f45720c, c11132ge0.f45722e);
                }
                c10969fe0.setWriteAheadLoggingEnabled(c11132ge0.f45724g);
                return c10969fe0;
            case 11:
                C9800Vg0 c9800Vg0 = (C9800Vg0) this.f52573j;
                synchronized (C9800Vg0.f16427d) {
                    interfaceC1284TJ = C9800Vg0.f16429f;
                    if (interfaceC1284TJ == null) {
                        interfaceC1284TJ = (InterfaceC1284TJ) C9800Vg0.f16428e.getValue(c9800Vg0.f16431a, C9422Og0.f11046a[0]);
                        C9800Vg0.f16429f = interfaceC1284TJ;
                    }
                }
                return interfaceC1284TJ;
            case 12:
                return ((C10319bf0) this.f52573j).invoke();
            case 13:
                AbstractC10516cq0 abstractC10516cq0 = (AbstractC10516cq0) this.f52573j;
                int mo24974b = abstractC10516cq0.mo24974b();
                byte[] bArr = new byte[mo24974b];
                for (int i = 0; i < mo24974b; i++) {
                    byte[] bArr2 = abstractC10516cq0.f42832a;
                    bArr[i] = bArr2[i % bArr2.length];
                }
                return bArr;
            case 14:
                Object systemService = ((View) ((C7473jU) this.f52573j).f50020b).getContext().getSystemService("input_method");
                AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            case 15:
                C9888Wx0 c9888Wx0 = (C9888Wx0) this.f52573j;
                long nanoTime = System.nanoTime();
                XE1 xe1 = new XE1();
                XE1 xe12 = new XE1();
                synchronized (c9888Wx0.f17321c) {
                    xe1.f17533a = nanoTime - c9888Wx0.f17323e;
                    xe12.f17533a = C1848C.NANOS_PER_SECOND / c9888Wx0.f17322d;
                }
                AbstractC13263th0.m34687G(c9888Wx0.f17319a, null, null, new C9780Ux0(xe1, xe12, c9888Wx0, nanoTime, null), 3);
                return Ti2.f14964a;
            case 16:
                C14022yJ0 c14022yJ0 = ((LayoutNode) this.f52573j).f20652H;
                c14022yJ0.f61021p.f52536y = true;
                C10782eU0 c10782eU0 = c14022yJ0.f61022q;
                if (c10782eU0 != null) {
                    c10782eU0.f44127s = true;
                }
                return Ti2.f14964a;
            case 17:
                AJ0 aj0 = (AJ0) this.f52573j;
                if (!((Boolean) aj0.f153g.getValue()).booleanValue() && (c0752lc = aj0.f149c) != null) {
                    c0752lc.m4299l();
                }
                return Ti2.f14964a;
            case 18:
                C13069sV0 c13069sV0 = (C13069sV0) ((C10443cO0) this.f52573j).f22476a.f58126a;
                if (!c13069sV0.f57032b) {
                    if (c13069sV0.f57033c) {
                        AbstractC9173Jq1.m3913a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    c13069sV0.m34261c();
                    c13069sV0.f57033c = true;
                }
                return Ti2.f14964a;
            case 19:
                return ((C13505v71) this.f52573j).f58854d;
            case 20:
                return ((C14156z71) this.f52573j).m36283r0();
            case 21:
                C13943xq1 c13943xq1 = (C13943xq1) this.f52573j;
                parentLayoutCoordinates = c13943xq1.getParentLayoutCoordinates();
                if (parentLayoutCoordinates == null || !parentLayoutCoordinates.mo8553k()) {
                    parentLayoutCoordinates = null;
                }
                return Boolean.valueOf((parentLayoutCoordinates == null || c13943xq1.m37046getPopupContentSizebOM6tXw() == null) ? false : true);
            case 22:
                File file2 = (File) ((EI0) this.f52573j).invoke();
                AbstractC10379bz0.m10865q(file2, "<this>");
                String name = file2.getName();
                AbstractC10379bz0.m10864p(name, "getName(...)");
                if (!AbstractC13814x12.m35618d1(FilenameUtils.EXTENSION_SEPARATOR, name, "").equals("preferences_pb")) {
                    throw new IllegalStateException(AbstractC9327Mm1.m4808o(file2, "File extension for file: ", " does not match required extension for Preferences file: preferences_pb").toString());
                }
                File absoluteFile = file2.getAbsoluteFile();
                AbstractC10379bz0.m10864p(absoluteFile, "file.absoluteFile");
                return absoluteFile;
            case 23:
                C11729kE1 c11729kE1 = (C11729kE1) this.f52573j;
                c11729kE1.f50706g = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    c11729kE1.m31893a();
                    Trace.endSection();
                    return Ti2.f14964a;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            case 24:
                AbstractC0392G abstractC0392G = (AbstractC0392G) this.f52573j;
                return ((AbstractC13372uJ1) abstractC0392G.f4717b).compileStatement(abstractC0392G.mo2471i());
            case 25:
                ((Boolean) ((C10297bW1) this.f52573j).f21844j.getValue()).booleanValue();
                return Ti2.f14964a;
            case 26:
                View inflate = View.inflate((MainActivity) ((C11250hJ1) this.f52573j).f46215a, 2131559731, null);
                AbstractC10379bz0.m10863o(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                return (ViewGroup) inflate;
            case 27:
                HJ0 m8357a = ((Y12) this.f52573j).m8357a();
                LayoutNode layoutNode = m8357a.f5611a;
                if (m8357a.f5624n != ((X31) ((C31) layoutNode.m9501o()).f1571b).f17380c) {
                    O31 o31 = m8357a.f5616f;
                    Object[] objArr = o31.f10620c;
                    long[] jArr = o31.f10618a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((255 & j) < 128) {
                                        ((AJ0) objArr[(i2 << 3) + i4]).f150d = true;
                                    }
                                    j >>= 8;
                                }
                                if (i3 != 8) {
                                }
                            }
                            if (i2 != length) {
                                i2++;
                            }
                        }
                    }
                    if (layoutNode.f20671i != null) {
                        if (!layoutNode.f20652H.f61010e) {
                            LayoutNode.m9456W(layoutNode, false, 7);
                        }
                    } else if (!layoutNode.m9504r()) {
                        LayoutNode.m9457Y(layoutNode, false, 7);
                    }
                }
                return Ti2.f14964a;
            case 28:
                return new BaseInputConnection(((Q82) this.f52573j).f12262a, false);
            default:
                VectorPainter vectorPainter = (VectorPainter) this.f52573j;
                Ti2 ti2 = Ti2.f14964a;
                vectorPainter.f20638h.setValue(ti2);
                return ti2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7684ma(Object obj, int i) {
        super(0);
        this.f52572i = i;
        this.f52573j = obj;
    }
}
