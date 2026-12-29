package p000;

import android.content.Context;
import com.safedk.android.internal.C5651d;
import com.speedchecker.android.sdk.Models.UPnPDevice;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.Iterator;

/* renamed from: jA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11556jA2 extends Thread {

    /* renamed from: d */
    public final Context f49852d;

    /* renamed from: e */
    public InterfaceC11067gA2 f49853e;

    /* renamed from: a */
    public String f49849a = "";

    /* renamed from: b */
    public String f49850b = "";

    /* renamed from: c */
    public String f49851c = null;

    /* renamed from: f */
    public final long f49854f = 1000;

    /* renamed from: g */
    public boolean f49855g = false;

    public C11556jA2(Context context, InterfaceC11067gA2 interfaceC11067gA2) {
        this.f49852d = context;
        this.f49853e = interfaceC11067gA2;
    }

    /* renamed from: a */
    public final boolean m31445a() {
        String str;
        try {
            String m6525b = Rx2.m6525b(this.f49852d);
            if (this.f49851c != null && !m6525b.isEmpty() && !m6525b.contains("ERROR") && this.f49851c.contentEquals(m6525b) && (str = this.f49850b) != null) {
                if (!str.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return false;
        }
    }

    /* renamed from: b */
    public final boolean m31446b(UPnPDevice uPnPDevice) {
        try {
            String descriptionXML = uPnPDevice.getDescriptionXML();
            String str = "";
            if (descriptionXML.contains("WANCommonInterfaceConfig")) {
                int indexOf = descriptionXML.indexOf("<controlURL>", descriptionXML.indexOf("WANCommonInterfaceConfig"));
                int indexOf2 = descriptionXML.indexOf("</controlURL>", indexOf);
                if (indexOf >= 0 && indexOf2 >= 0) {
                    str = descriptionXML.substring(indexOf + 12, indexOf2);
                }
            }
            if (!str.isEmpty()) {
                this.f49850b = uPnPDevice.getLocation().substring(0, uPnPDevice.getLocation().lastIndexOf("/")) + str;
                return true;
            }
            this.f49849a += "[UPnPIS]controlURL.isEmpty():" + uPnPDevice.getFriendlyName() + ";";
            return false;
        } catch (Throwable th) {
            this.f49849a += "[UPnPIS:1]" + th.getMessage() + ";";
            return false;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        InterfaceC11067gA2 interfaceC11067gA2;
        C12371oA2 c12371oA2;
        Context context = this.f49852d;
        try {
            try {
                this.f49851c = Rx2.m6525b(context);
                c12371oA2 = new C12371oA2(context);
                c12371oA2.start();
                Thread.sleep(4000L);
                if (!c12371oA2.f53820f.isEmpty()) {
                    this.f49849a += c12371oA2.f53820f;
                }
            } catch (Exception e) {
                InterfaceC11067gA2 interfaceC11067gA22 = this.f49853e;
                if (interfaceC11067gA22 != null) {
                    interfaceC11067gA22.mo11151d(C5651d.f40912a, this.f49849a + ";[UPnPIS:0]" + e.getMessage() + ";");
                }
            }
            if (c12371oA2.f53815a.isEmpty()) {
                String str = this.f49849a + "[UPnPIS]Devices not found;";
                this.f49849a = str;
                InterfaceC11067gA2 interfaceC11067gA23 = this.f49853e;
                if (interfaceC11067gA23 != null) {
                    interfaceC11067gA23.mo11151d(C5651d.f40912a, str);
                }
                this.f49855g = true;
                return;
            }
            Iterator it = c12371oA2.f53815a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                UPnPDevice uPnPDevice = (UPnPDevice) it.next();
                if (m31446b(uPnPDevice)) {
                    EDebug.m27038l("mainRouter::Location: " + uPnPDevice.getLocation());
                    break;
                }
            }
            this.f49855g = true;
            if (this.f49849a.isEmpty() || (interfaceC11067gA2 = this.f49853e) == null) {
                return;
            }
            interfaceC11067gA2.mo11151d(C5651d.f40912a, this.f49849a);
        } catch (Throwable th) {
            this.f49855g = true;
            throw th;
        }
    }
}
