package p000;

import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import androidx.media3.common.C1848C;
import java.io.InputStream;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: td1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13252td1 implements InterfaceC13578vd1, InterfaceC9925Xo1, IX1, GT1, InterfaceC0195Cy, W01, CB2 {

    /* renamed from: a */
    public final /* synthetic */ int f57871a;

    public /* synthetic */ C13252td1(int i) {
        this.f57871a = i;
    }

    /* renamed from: c */
    public static final int m34668c(int i, long j) {
        int i2 = Dc2.f2790b;
        return ((int) (j >> (i * 15))) & 32767;
    }

    /* renamed from: e */
    public static Typeface m34669e(String str, C12432oc0 c12432oc0, int i) {
        Typeface create;
        if (i == 0 && AbstractC10379bz0.m10859k(c12432oc0, C12432oc0.f54095e) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        create = Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), c12432oc0.f54099a, i == 1);
        return create;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static EnumC9495Pp1 m34670g(View view) {
        EnumC9441Op1 pointerEvents = view instanceof InterfaceC13354uB1 ? ((InterfaceC13354uB1) view).getPointerEvents() : EnumC9441Op1.f11162e;
        if (!view.isEnabled()) {
            if (pointerEvents == EnumC9441Op1.f11162e) {
                return EnumC9495Pp1.f11904b;
            }
            if (pointerEvents == EnumC9441Op1.f11161d) {
                return EnumC9495Pp1.f11903a;
            }
        }
        int ordinal = pointerEvents.ordinal();
        if (ordinal == 0) {
            return EnumC9495Pp1.f11903a;
        }
        if (ordinal == 1) {
            return EnumC9495Pp1.f11904b;
        }
        if (ordinal == 2) {
            return EnumC9495Pp1.f11905c;
        }
        if (ordinal == 3) {
            return EnumC9495Pp1.f11906d;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: h */
    public static long m34671h(int i, int i2, int i3, int i4) {
        return ((i2 & 32767) << 15) | (i & 32767) | ((i3 & 32767) << 30) | ((i4 & 32767) << 45) | Long.MIN_VALUE;
    }

    @Override // p000.InterfaceC13578vd1
    /* renamed from: A */
    public int mo237A(int i) {
        return i;
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C12999s12(c1320Ts.m7115Q(C8776Ch0.class, InputStream.class), 1);
    }

    @Override // p000.InterfaceC13578vd1
    /* renamed from: N */
    public int mo238N(int i) {
        return i;
    }

    @Override // p000.GT1
    /* renamed from: a */
    public InterfaceC13999y90 mo2630a(C12513p22 c12513p22) {
        return new C6556fK(new TZ1(c12513p22, null));
    }

    @Override // p000.InterfaceC9925Xo1
    /* renamed from: b */
    public Typeface mo8270b(C12432oc0 c12432oc0, int i) {
        return m34669e(null, c12432oc0, i);
    }

    @Override // p000.InterfaceC9925Xo1
    /* renamed from: d */
    public Typeface mo8271d(C10485cg0 c10485cg0, C12432oc0 c12432oc0, int i) {
        c10485cg0.getClass();
        return m34669e(C1848C.SANS_SERIF_NAME, c12432oc0, i);
    }

    public String toString() {
        switch (this.f57871a) {
            case 5:
                return "NO_SOURCE";
            case 6:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }

    @Override // p000.CB2
    public Object zza(IBinder iBinder) {
        int i = AB2.f105a;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.hsdp.protocol.IHpoaService");
        return queryLocalInterface instanceof IB2 ? (IB2) queryLocalInterface : new C11233hB2(iBinder, "com.google.android.play.core.hsdp.protocol.IHpoaService");
    }
}
