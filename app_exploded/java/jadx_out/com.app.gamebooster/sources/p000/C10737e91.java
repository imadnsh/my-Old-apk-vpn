package p000;

import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.compose.p003ui.node.LayoutNode;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: e91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C10737e91 implements InterfaceC11063g91, InterfaceC7739nS, InterfaceC8853Ds1, InterfaceC8091sH, InterfaceC13170t41, Nm2, InterfaceC0409GG {
    /* renamed from: j */
    public static final void m29005j(C10900f91 c10900f91) {
        C11037g02 c11037g02;
        InterfaceC8789Cn1 interfaceC8789Cn1;
        C8735Bn1 c8735Bn1;
        C11037g02 c11037g022 = VD1.f16131A;
        do {
            c11037g02 = VD1.f16131A;
            interfaceC8789Cn1 = (InterfaceC8789Cn1) c11037g02.getValue();
            c8735Bn1 = (C8735Bn1) interfaceC8789Cn1;
            C13282tn1 c13282tn1 = c8735Bn1.f1297c;
            TO0 to0 = (TO0) c13282tn1.get(c10900f91);
            if (to0 != null) {
                Object obj = to0.f14681a;
                Object obj2 = to0.f14682b;
                He2 he2 = c13282tn1.f58001a;
                He2 m3268v = he2.m3268v(c10900f91 != null ? c10900f91.hashCode() : 0, 0, c10900f91);
                if (he2 != m3268v) {
                    c13282tn1 = m3268v == null ? C13282tn1.f58000c : new C13282tn1(m3268v, c13282tn1.f58002b - 1);
                }
                U81 u81 = U81.f15235e;
                if (obj != u81) {
                    Object obj3 = c13282tn1.get(obj);
                    AbstractC10379bz0.m10862n(obj3);
                    c13282tn1 = c13282tn1.m34754a(obj, new TO0(((TO0) obj3).f14681a, obj2));
                }
                if (obj2 != u81) {
                    Object obj4 = c13282tn1.get(obj2);
                    AbstractC10379bz0.m10862n(obj4);
                    c13282tn1 = c13282tn1.m34754a(obj2, new TO0(obj, ((TO0) obj4).f14682b));
                }
                Object obj5 = obj != u81 ? c8735Bn1.f1295a : obj2;
                if (obj2 != u81) {
                    obj = c8735Bn1.f1296b;
                }
                c8735Bn1 = new C8735Bn1(obj5, obj, c13282tn1);
            }
            if (interfaceC8789Cn1 == c8735Bn1) {
                return;
            }
        } while (!c11037g02.m29680i(interfaceC8789Cn1, c8735Bn1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [g11] */
    /* JADX WARN: Type inference failed for: r8v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [g11] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // p000.InterfaceC11063g91
    /* renamed from: a */
    public boolean mo29006a(AbstractC11039g11 abstractC11039g11) {
        ?? r1 = 0;
        while (true) {
            int i = 0;
            if (abstractC11039g11 == 0) {
                return false;
            }
            if (abstractC11039g11 instanceof InterfaceC9927Xp1) {
                ((InterfaceC9927Xp1) abstractC11039g11).mo4508w();
            } else if ((abstractC11039g11.getKindSet$ui() & 16) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                AbstractC11039g11 abstractC11039g112 = abstractC11039g11.f8682b;
                r1 = r1;
                abstractC11039g11 = abstractC11039g11;
                while (abstractC11039g112 != null) {
                    if ((abstractC11039g112.getKindSet$ui() & 16) != 0) {
                        i++;
                        r1 = r1;
                        if (i == 1) {
                            abstractC11039g11 = abstractC11039g112;
                        } else {
                            if (r1 == 0) {
                                r1 = new X31(new AbstractC11039g11[16]);
                            }
                            if (abstractC11039g11 != 0) {
                                r1.m8107b(abstractC11039g11);
                                abstractC11039g11 = 0;
                            }
                            r1.m8107b(abstractC11039g112);
                        }
                    }
                    abstractC11039g112 = abstractC11039g112.getChild$ui();
                    r1 = r1;
                    abstractC11039g11 = abstractC11039g11;
                }
                if (i == 1) {
                }
            }
            abstractC11039g11 = IK1.m3465M(r1);
        }
    }

    @Override // p000.InterfaceC7739nS
    /* renamed from: b */
    public void mo5455b() {
    }

    @Override // p000.InterfaceC11063g91
    /* renamed from: c */
    public int mo29007c() {
        return 16;
    }

    @Override // p000.Nm2
    /* renamed from: d */
    public void mo5029d(MediaExtractor mediaExtractor, Object obj) {
        mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // p000.InterfaceC8853Ds1
    /* renamed from: e */
    public void mo1666e() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p000.InterfaceC8853Ds1
    /* renamed from: f */
    public void mo1667f(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            AbstractC6925S.m30752i("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // p000.InterfaceC11063g91
    /* renamed from: g */
    public void mo29008g(LayoutNode layoutNode, long j, C11802kk0 c11802kk0, int i, boolean z) {
        layoutNode.m9462C(j, c11802kk0, i, z);
    }

    @Override // p000.InterfaceC13170t41
    public String getEventName() {
        return "topWillAppear";
    }

    @Override // p000.InterfaceC13170t41
    /* renamed from: h */
    public String mo7068h() {
        return "onWillAppear";
    }

    @Override // p000.Nm2
    /* renamed from: i */
    public void mo5030i(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // p000.InterfaceC11063g91
    /* renamed from: k */
    public boolean mo29009k(LayoutNode layoutNode) {
        return true;
    }

    /* renamed from: l */
    public boolean mo3661l(CharSequence charSequence) {
        return charSequence instanceof AbstractC9065Hq1;
    }
}
