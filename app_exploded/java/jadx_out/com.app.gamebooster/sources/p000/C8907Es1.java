package p000;

import androidx.webkit.ProfileStore;
import java.lang.reflect.InvocationHandler;
import java.util.List;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* renamed from: Es1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8907Es1 implements ProfileStore {

    /* renamed from: b */
    public static C8907Es1 f3778b;

    /* renamed from: a */
    public final ProfileStoreBoundaryInterface f3779a;

    public C8907Es1(ProfileStoreBoundaryInterface profileStoreBoundaryInterface) {
        this.f3779a = profileStoreBoundaryInterface;
    }

    @Override // androidx.webkit.ProfileStore
    public final boolean deleteProfile(String str) {
        if (Rr2.f13408k.mo2325b()) {
            return this.f3779a.deleteProfile(str);
        }
        throw Rr2.m6480a();
    }

    @Override // androidx.webkit.ProfileStore
    public final List getAllProfileNames() {
        if (Rr2.f13408k.mo2325b()) {
            return this.f3779a.getAllProfileNames();
        }
        throw Rr2.m6480a();
    }

    @Override // androidx.webkit.ProfileStore
    public final InterfaceC8799Cs1 getOrCreateProfile(String str) {
        if (Rr2.f13408k.mo2325b()) {
            return new C0941O5((ProfileBoundaryInterface) LV1.m4389k(ProfileBoundaryInterface.class, this.f3779a.getOrCreateProfile(str)), 24);
        }
        throw Rr2.m6480a();
    }

    @Override // androidx.webkit.ProfileStore
    public final InterfaceC8799Cs1 getProfile(String str) {
        if (!Rr2.f13408k.mo2325b()) {
            throw Rr2.m6480a();
        }
        InvocationHandler profile = this.f3779a.getProfile(str);
        if (profile != null) {
            return new C0941O5((ProfileBoundaryInterface) LV1.m4389k(ProfileBoundaryInterface.class, profile), 24);
        }
        return null;
    }
}
