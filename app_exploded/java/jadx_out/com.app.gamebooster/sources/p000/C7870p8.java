package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import androidx.compose.p003ui.node.LayoutNode;
import com.app.gamebooster.MainActivity;
import com.app.gamebooster.features.overlay.OverlayService;
import com.safedk.android.utils.Logger;

/* renamed from: p8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7870p8 extends C10319bf0 implements InterfaceC13254te0 {

    /* renamed from: b */
    public final /* synthetic */ int f54597b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7870p8(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.f54597b = i3;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C10754eG0 keyboardCallback;
        C7954qN c7954qN;
        boolean m31634y0;
        switch (this.f54597b) {
            case 0:
                View view = (View) this.receiver;
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    AbstractC1331U2.m7221h(view);
                }
                if (i >= 29 && (r3 = AbstractC0572Ig.m3631i(view)) != null) {
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                ((Runnable) this.receiver).run();
                break;
            case 3:
                break;
            case 4:
                keyboardCallback = ((C2024cZ) this.receiver).getKeyboardCallback();
                break;
            case 5:
                C9516Qa0 c9516Qa0 = (C9516Qa0) this.receiver;
                P31 p31 = c9516Qa0.f12537c;
                P31 p312 = c9516Qa0.f12538d;
                C9786Va0 c9786Va0 = c9516Qa0.f12535a;
                C11612jb0 m7678f = c9786Va0.m7678f();
                if (m7678f == null) {
                    Object[] objArr = p312.f11324b;
                    long[] jArr = p312.f11323a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((j & 255) < 128) {
                                        ((InterfaceC9084Ia0) objArr[(i2 << 3) + i4]).mo2667q(EnumC10797eb0.f44252c);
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
                } else if (m7678f.isAttached()) {
                    if (p31.m5521c(m7678f)) {
                        m7678f.m31633x0();
                    }
                    EnumC10797eb0 m31632w0 = m7678f.m31632w0();
                    if (!m7678f.getNode().isAttached()) {
                        AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
                    }
                    AbstractC11039g11 node = m7678f.getNode();
                    LayoutNode m3494s0 = IK1.m3494s0(m7678f);
                    int i5 = 0;
                    while (m3494s0 != null) {
                        if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 5120) != 0) {
                            while (node != null) {
                                if ((node.getKindSet$ui() & 5120) != 0) {
                                    if ((node.getKindSet$ui() & 1024) != 0) {
                                        i5++;
                                    }
                                    if ((node instanceof InterfaceC9084Ia0) && p312.m5521c(node)) {
                                        if (i5 <= 1) {
                                            ((InterfaceC9084Ia0) node).mo2667q(m31632w0);
                                        } else {
                                            ((InterfaceC9084Ia0) node).mo2667q(EnumC10797eb0.f44251b);
                                        }
                                        p312.m5530l(node);
                                    }
                                }
                                node = node.getParent$ui();
                            }
                        }
                        m3494s0 = m3494s0.m9509w();
                        node = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
                    }
                    Object[] objArr2 = p312.f11324b;
                    long[] jArr2 = p312.f11323a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j2 = jArr2[i6];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                for (int i8 = 0; i8 < i7; i8++) {
                                    if ((j2 & 255) < 128) {
                                        ((InterfaceC9084Ia0) objArr2[(i6 << 3) + i8]).mo2667q(EnumC10797eb0.f44252c);
                                    }
                                    j2 >>= 8;
                                }
                                if (i7 != 8) {
                                }
                            }
                            if (i6 != length2) {
                                i6++;
                            }
                        }
                    }
                }
                if (c9786Va0.m7678f() == null || c9786Va0.f16341c.m31632w0() == EnumC10797eb0.f44252c) {
                    c9786Va0.m7675c();
                }
                p31.m5520b();
                p312.m5520b();
                c9516Qa0.f12539e = false;
                break;
            case 6:
                m31634y0 = ((C12756qb0) this.receiver).f55684h.m31634y0(7);
                break;
            case 7:
                ((C9741Ud1) this.receiver).m7374f();
                break;
            case 8:
                ((C9741Ud1) this.receiver).m7374f();
                break;
            case 9:
                OverlayService overlayService = (OverlayService) this.receiver;
                int i9 = OverlayService.f26618t;
                overlayService.m16038m();
                break;
            case 10:
                OverlayService overlayService2 = (OverlayService) this.receiver;
                int i10 = OverlayService.f26618t;
                overlayService2.m16031f();
                break;
            case 11:
                OverlayService overlayService3 = (OverlayService) this.receiver;
                int i11 = OverlayService.f26618t;
                overlayService3.getClass();
                Intent intent = new Intent(overlayService3, (Class<?>) MainActivity.class);
                intent.addFlags(268435456);
                try {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(overlayService3, intent);
                } catch (Throwable th) {
                    AbstractC13426uh0.m34972o(th);
                }
                break;
            case 12:
                OverlayService overlayService4 = (OverlayService) this.receiver;
                C11197gz2 c11197gz2 = overlayService4.f26630m;
                c11197gz2.m29964m(new C9373Ni1(EnumC9766Uq0.f15765c));
                c11197gz2.m29964m(C8725Bi1.f1248a);
                c11197gz2.m29964m(C8671Ai1.f469a);
                overlayService4.m16034i();
                break;
            case 13:
                OverlayService overlayService5 = (OverlayService) this.receiver;
                C11197gz2 c11197gz22 = overlayService5.f26630m;
                c11197gz22.m29964m(C14243zi1.f61972a);
                c11197gz22.m29964m(C14081yi1.f61344a);
                overlayService5.m16034i();
                break;
            case 14:
                OverlayService overlayService6 = (OverlayService) this.receiver;
                int i12 = OverlayService.f26618t;
                overlayService6.m16033h();
                break;
            case 15:
                OverlayService overlayService7 = (OverlayService) this.receiver;
                C11197gz2 c11197gz23 = overlayService7.f26630m;
                C9913Xi1 c9913Xi1 = (C9913Xi1) ((C13360uD1) c11197gz23.f45980c).f58302a.getValue();
                c11197gz23.m29964m(new C9373Ni1(EnumC9766Uq0.f15765c));
                if (c9913Xi1.f17919b == EnumC9766Uq0.f15763a || !c9913Xi1.f17920c) {
                    c11197gz23.m29964m(C8725Bi1.f1248a);
                    c11197gz23.m29964m(C8671Ai1.f469a);
                } else {
                    c11197gz23.m29964m(C14081yi1.f61344a);
                }
                overlayService7.m16034i();
                break;
            case 16:
                OverlayService overlayService8 = (OverlayService) this.receiver;
                C11197gz2 c11197gz24 = overlayService8.f26630m;
                c11197gz24.m29964m(new C9373Ni1(EnumC9766Uq0.f15765c));
                c11197gz24.m29964m(C8725Bi1.f1248a);
                c11197gz24.m29964m(C8671Ai1.f469a);
                overlayService8.m16034i();
                break;
            default:
                OverlayService overlayService9 = (OverlayService) this.receiver;
                int i13 = OverlayService.f26618t;
                overlayService9.m16037l();
                break;
        }
        return Ti2.f14964a;
    }
}
