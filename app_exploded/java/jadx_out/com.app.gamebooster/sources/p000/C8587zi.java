package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.p027io.IOUtils;

/* renamed from: zi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8587zi implements V01 {

    /* renamed from: a */
    public final /* synthetic */ int f61947a;

    /* renamed from: b */
    public final Object f61948b;

    /* renamed from: c */
    public final Object f61949c;

    public /* synthetic */ C8587zi(int i, Object obj, Object obj2) {
        this.f61947a = i;
        this.f61949c = obj;
        this.f61948b = obj2;
    }

    @Override // p000.V01
    /* renamed from: a */
    public final boolean mo296a(Object obj) {
        switch (this.f61947a) {
            case 0:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                return true;
            case 2:
                Iterator it = ((ArrayList) this.f61949c).iterator();
                while (it.hasNext()) {
                    if (((V01) it.next()).mo296a(obj)) {
                        return true;
                    }
                }
                return false;
            case 3:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) this.f61949c).getPackageName().equals(uri2.getAuthority());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, yi] */
    /* JADX WARN: Type inference failed for: r2v0, types: [ZT, java.lang.Object] */
    @Override // p000.V01
    /* renamed from: b */
    public final U01 mo297b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        U01 mo297b;
        Uri uri;
        switch (this.f61947a) {
            case 0:
                Uri uri2 = (Uri) obj;
                return new U01(new C9685Tc1(uri2), this.f61948b.mo5157i((AssetManager) this.f61949c, uri2.toString().substring(22)));
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) c8721Bg1.m711a(QH1.f12384b);
                return new U01(new C9685Tc1(num), new C1620YT(theme, theme != null ? theme.getResources() : ((Context) this.f61949c).getResources(), this.f61948b, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) this.f61949c;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                KF0 kf0 = null;
                for (int i3 = 0; i3 < size; i3++) {
                    V01 v01 = (V01) arrayList.get(i3);
                    if (v01.mo296a(obj) && (mo297b = v01.mo297b(obj, i, i2, c8721Bg1)) != null) {
                        kf0 = mo297b.f15132a;
                        arrayList2.add(mo297b.f15134c);
                    }
                }
                if (arrayList2.isEmpty() || kf0 == null) {
                    return null;
                }
                return new U01(kf0, new Q21(arrayList2, (InterfaceC13291tq1) this.f61948b));
            case 3:
                Integer num2 = (Integer) obj;
                try {
                    uri = Uri.parse("android.resource://" + ((Resources) this.f61948b).getResourcePackageName(num2.intValue()) + IOUtils.DIR_SEPARATOR_UNIX + num2);
                } catch (Resources.NotFoundException e) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        AbstractC6925S.m30742A("ResourceLoader", "Received invalid resource id: " + num2, e);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((V01) this.f61949c).mo297b(uri, i, i2, c8721Bg1);
            default:
                Uri uri3 = (Uri) obj;
                V01 v012 = (V01) this.f61948b;
                List<String> pathSegments = uri3.getPathSegments();
                U01 u01 = null;
                if (pathSegments.size() == 1) {
                    try {
                        int parseInt = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (parseInt != 0) {
                            u01 = v012.mo297b(Integer.valueOf(parseInt), i, i2, c8721Bg1);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            AbstractC6925S.m30769z("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return u01;
                    } catch (NumberFormatException e2) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return u01;
                        }
                        AbstractC6925S.m30742A("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e2);
                        return u01;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    AbstractC6925S.m30769z("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                String str = pathSegments2.get(0);
                String str2 = pathSegments2.get(1);
                Context context = (Context) this.f61949c;
                int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
                if (identifier != 0) {
                    return v012.mo297b(Integer.valueOf(identifier), i, i2, c8721Bg1);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                AbstractC6925S.m30769z("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
    }

    public String toString() {
        switch (this.f61947a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.f61949c).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public C8587zi(Resources resources, V01 v01) {
        this.f61947a = 3;
        this.f61948b = resources;
        this.f61949c = v01;
    }

    public C8587zi(Context context, InterfaceC1687ZT interfaceC1687ZT) {
        this.f61947a = 1;
        this.f61949c = context.getApplicationContext();
        this.f61948b = interfaceC1687ZT;
    }

    public C8587zi(Context context, V01 v01) {
        this.f61947a = 4;
        this.f61949c = context.getApplicationContext();
        this.f61948b = v01;
    }
}
