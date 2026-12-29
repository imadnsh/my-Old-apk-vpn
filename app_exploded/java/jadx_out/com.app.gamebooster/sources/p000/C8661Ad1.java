package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Rect;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.common.util.ParsableByteArray;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* renamed from: Ad1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8661Ad1 implements InterfaceC1703Zi, InterfaceC8521yh, InterfaceC13578vd1, InterfaceC12465om2, O01 {

    /* renamed from: d */
    public static final byte[] f371d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, Byte.MIN_VALUE, -69, 0, 0, 0, 0, 0};

    /* renamed from: e */
    public static final byte[] f372e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: a */
    public int f373a;

    /* renamed from: b */
    public int f374b;

    /* renamed from: c */
    public Object f375c;

    public /* synthetic */ C8661Ad1(int i, int i2, Object obj) {
        this.f373a = i;
        this.f374b = i2;
        this.f375c = obj;
    }

    /* renamed from: v */
    public static void m236v(ByteBuffer byteBuffer, long j, int i, int i2, boolean z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i);
        byteBuffer.putInt(0);
        long j2 = i2;
        Cg2.m1346s(j2, "out of range: %s", (j2 >> 8) == 0);
        byteBuffer.put((byte) j2);
    }

    @Override // p000.InterfaceC13578vd1
    /* renamed from: A */
    public int mo237A(int i) {
        int mo237A = ((InterfaceC13578vd1) this.f375c).mo237A(i);
        if (i >= 0 && i <= this.f374b) {
            AbstractC13603vl2.m35218c(mo237A, this.f373a, i);
        }
        return mo237A;
    }

    @Override // p000.InterfaceC13578vd1
    /* renamed from: N */
    public int mo238N(int i) {
        int mo238N = ((InterfaceC13578vd1) this.f375c).mo238N(i);
        if (i >= 0 && i <= this.f373a) {
            AbstractC13603vl2.m35217b(mo238N, this.f374b, i);
        }
        return mo238N;
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: c */
    public void mo239c(int i, int i2, int i3) {
        int i4 = this.f374b == 0 ? this.f373a : 0;
        ((InterfaceC8521yh) this.f375c).mo239c(i + i4, i2 + i4, i3);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: d */
    public void mo240d(int i, int i2) {
        ((InterfaceC8521yh) this.f375c).mo240d(i + (this.f374b == 0 ? this.f373a : 0), i2);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: e */
    public void mo241e(Object obj, Function2 function2) {
        ((InterfaceC8521yh) this.f375c).mo241e(obj, function2);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: f */
    public void mo242f(int i, Object obj) {
        ((InterfaceC8521yh) this.f375c).mo242f(i + (this.f374b == 0 ? this.f373a : 0), obj);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: h */
    public Object mo243h() {
        return ((InterfaceC8521yh) this.f375c).mo243h();
    }

    @Override // p000.InterfaceC12465om2
    /* renamed from: i */
    public int mo244i() {
        return this.f374b;
    }

    @Override // p000.InterfaceC1703Zi
    /* renamed from: j */
    public int mo245j() {
        int i = this.f373a;
        return i == -1 ? ((ParsableByteArray) this.f375c).readUnsignedIntToInt() : i;
    }

    @Override // p000.InterfaceC12465om2
    /* renamed from: k */
    public int mo246k() {
        return this.f373a;
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: m */
    public void mo247m(int i, Object obj) {
        ((InterfaceC8521yh) this.f375c).mo247m(i + (this.f374b == 0 ? this.f373a : 0), obj);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: n */
    public void mo248n(Object obj) {
        this.f374b++;
        ((InterfaceC8521yh) this.f375c).mo248n(obj);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: o */
    public void mo249o() {
        ((InterfaceC8521yh) this.f375c).mo249o();
    }

    @Override // p000.InterfaceC1703Zi
    /* renamed from: p */
    public int mo250p() {
        return this.f373a;
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: q */
    public AbstractC7902pd mo251q(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return ((RQ1) this.f375c).mo251q(j, abstractC7902pd, abstractC7902pd2, abstractC7902pd3);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: r */
    public void mo252r() {
        if (!(this.f374b > 0)) {
            AbstractC6613gC.m29747a("OffsetApplier up called with no corresponding down");
        }
        this.f374b--;
        ((InterfaceC8521yh) this.f375c).mo252r();
    }

    @Override // p000.InterfaceC1703Zi
    /* renamed from: s */
    public int mo253s() {
        return this.f374b;
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: t */
    public AbstractC7902pd mo254t(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return ((RQ1) this.f375c).mo254t(j, abstractC7902pd, abstractC7902pd2, abstractC7902pd3);
    }

    /* renamed from: u */
    public void m255u(EnumC13452up2 enumC13452up2, Rect rect, Rect rect2, boolean z) {
        AbstractC10379bz0.m10865q(rect, "targetRect");
        AbstractC10379bz0.m10865q(rect2, "thresholdRect");
        ((EventDispatcher) this.f375c).mo85g(new C13615vp2(this.f374b, this.f373a, enumC13452up2, rect, rect2, z));
    }

    public C8661Ad1(InterfaceC13578vd1 interfaceC13578vd1, int i, int i2) {
        this.f375c = interfaceC13578vd1;
        this.f373a = i;
        this.f374b = i2;
    }

    public C8661Ad1(Context context, XmlResourceParser xmlResourceParser) {
        this.f375c = new ArrayList();
        this.f374b = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC9777Uv1.f15866h);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.f373a = obtainStyledAttributes.getResourceId(index, this.f373a);
            } else if (index == 1) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f374b);
                this.f374b = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new C6746iE().m30264b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        obtainStyledAttributes.recycle();
    }

    public C8661Ad1(int i, int i2, InterfaceC0905NY interfaceC0905NY) {
        this.f373a = i;
        this.f374b = i2;
        this.f375c = new RQ1(new C13510v90(i, i2, interfaceC0905NY));
    }
}
