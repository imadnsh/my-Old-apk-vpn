package p000;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.Exceptions$AppContextLost;
import expo.modules.kotlin.exception.InvalidSharedObjectIdException;
import expo.modules.kotlin.exception.UsingReleasedSharedObjectException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* renamed from: Zr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1712Zr extends AbstractC13348u91 {

    /* renamed from: a */
    public final /* synthetic */ int f19641a;

    public /* synthetic */ C1712Zr(int i) {
        this.f19641a = i;
    }

    @Override // p000.AbstractC13348u91, p000.InterfaceC11955lg2
    /* renamed from: b */
    public boolean mo57b() {
        switch (this.f19641a) {
            case 0:
                return false;
            case 1:
                return false;
            default:
                return super.mo57b();
        }
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        switch (this.f19641a) {
            case 0:
                return new ExpectedType(EnumC6422dH.f43283m);
            case 1:
                return new ExpectedType(EnumC6422dH.f43290t, EnumC6422dH.f43274d);
            default:
                return new ExpectedType(EnumC6422dH.f43292v);
        }
    }

    @Override // p000.AbstractC13348u91
    /* renamed from: d */
    public final Object mo179d(Object obj, C6709hg c6709hg, boolean z) {
        switch (this.f19641a) {
            case 0:
                return (byte[]) obj;
            case 1:
                int asInt = obj instanceof Dynamic ? ((Dynamic) obj).asInt() : ((Integer) obj).intValue();
                if (c6709hg == null) {
                    throw new Exceptions$AppContextLost();
                }
                C12722qK1 c12722qK1 = c6709hg.f46451b;
                AbstractC10379bz0.m10865q(c12722qK1, "runtimeContext");
                C0473H9 c0473h9 = c12722qK1.f55448g;
                LinkedHashMap linkedHashMap = (LinkedHashMap) c0473h9.f5505d;
                if (!linkedHashMap.containsKey(new C12903rT1(asInt)) && asInt != 0 && asInt < c0473h9.f5503b) {
                    throw new UsingReleasedSharedObjectException();
                }
                Pair pair = (Pair) linkedHashMap.get(new C12903rT1(asInt));
                SharedObject sharedObject = pair != null ? (SharedObject) pair.f51157a : null;
                if (sharedObject != null) {
                    return sharedObject;
                }
                throw new InvalidSharedObjectIdException();
            default:
                return Ti2.f14964a;
        }
    }
}
