package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.ironsource.C5216o9;
import com.safedk.android.analytics.brandsafety.FileUploadManager;

/* renamed from: mk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7694mk implements ObjectEncoder {

    /* renamed from: a */
    public static final C7694mk f52658a = new C7694mk();

    /* renamed from: b */
    public static final FieldDescriptor f52659b = FieldDescriptor.m16548of("sdkVersion");

    /* renamed from: c */
    public static final FieldDescriptor f52660c = FieldDescriptor.m16548of(C4933c7.f34604B);

    /* renamed from: d */
    public static final FieldDescriptor f52661d = FieldDescriptor.m16548of("hardware");

    /* renamed from: e */
    public static final FieldDescriptor f52662e = FieldDescriptor.m16548of(C5126m4.i.f35930J);

    /* renamed from: f */
    public static final FieldDescriptor f52663f = FieldDescriptor.m16548of("product");

    /* renamed from: g */
    public static final FieldDescriptor f52664g = FieldDescriptor.m16548of("osBuild");

    /* renamed from: h */
    public static final FieldDescriptor f52665h = FieldDescriptor.m16548of("manufacturer");

    /* renamed from: i */
    public static final FieldDescriptor f52666i = FieldDescriptor.m16548of(FileUploadManager.f38892c);

    /* renamed from: j */
    public static final FieldDescriptor f52667j = FieldDescriptor.m16548of("locale");

    /* renamed from: k */
    public static final FieldDescriptor f52668k = FieldDescriptor.m16548of(C5216o9.f36910i);

    /* renamed from: l */
    public static final FieldDescriptor f52669l = FieldDescriptor.m16548of("mccMnc");

    /* renamed from: m */
    public static final FieldDescriptor f52670m = FieldDescriptor.m16548of("applicationBuild");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        C0447Gk c0447Gk = (C0447Gk) ((AbstractC6544f8) obj);
        objectEncoderContext2.add(f52659b, c0447Gk.f5204a);
        objectEncoderContext2.add(f52660c, c0447Gk.f5205b);
        objectEncoderContext2.add(f52661d, c0447Gk.f5206c);
        objectEncoderContext2.add(f52662e, c0447Gk.f5207d);
        objectEncoderContext2.add(f52663f, c0447Gk.f5208e);
        objectEncoderContext2.add(f52664g, c0447Gk.f5209f);
        objectEncoderContext2.add(f52665h, c0447Gk.f5210g);
        objectEncoderContext2.add(f52666i, c0447Gk.f5211h);
        objectEncoderContext2.add(f52667j, c0447Gk.f5212i);
        objectEncoderContext2.add(f52668k, c0447Gk.f5213j);
        objectEncoderContext2.add(f52669l, c0447Gk.f5214k);
        objectEncoderContext2.add(f52670m, c0447Gk.f5215l);
    }
}
