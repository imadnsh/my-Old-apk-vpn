package p000;

import com.google.protobuf.AbstractC3086e;
import java.util.List;

/* renamed from: rs2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12972rs2 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int ADDITIONAL_FILES_FIELD_NUMBER = 3;
    private static final C12972rs2 DEFAULT_INSTANCE;
    public static final int ENTRY_POINT_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 4;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int version_;
    private String entryPoint_ = "";
    private InterfaceC11844ky0 additionalFiles_ = AbstractC3086e.emptyProtobufList();
    private String type_ = "";

    static {
        C12972rs2 c12972rs2 = new C12972rs2();
        DEFAULT_INSTANCE = c12972rs2;
        AbstractC3086e.registerDefaultInstance(C12972rs2.class, c12972rs2);
    }

    /* renamed from: e */
    public static C12972rs2 m33989e() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.AbstractC3086e
    public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
        InterfaceC9865Wl1 interfaceC9865Wl1;
        switch (enumC9690Tf0.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003Ț\u0004Ȉ", new Object[]{"version_", "entryPoint_", "additionalFiles_", "type_"});
            case 3:
                return new C12972rs2();
            case 4:
                return new C12619pj2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12972rs2.class) {
                    try {
                        interfaceC9865Wl1 = PARSER;
                        if (interfaceC9865Wl1 == null) {
                            interfaceC9865Wl1 = new C9258Lf0();
                            PARSER = interfaceC9865Wl1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC9865Wl1;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final List getAdditionalFilesList() {
        return this.additionalFiles_;
    }

    public final String getEntryPoint() {
        return this.entryPoint_;
    }

    public final String getType() {
        return this.type_;
    }

    public final int getVersion() {
        return this.version_;
    }
}
