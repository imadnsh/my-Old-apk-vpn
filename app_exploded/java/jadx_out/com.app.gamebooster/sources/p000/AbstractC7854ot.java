package p000;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* renamed from: ot */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7854ot implements SD0, Serializable {
    public static final Object NO_RECEIVER = C7769nt.f53595a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient SD0 reflected;
    private final String signature;

    public AbstractC7854ot(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // p000.SD0
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p000.SD0
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public SD0 compute() {
        SD0 sd0 = this.reflected;
        if (sd0 != null) {
            return sd0;
        }
        SD0 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public abstract SD0 computeReflected();

    @Override // p000.RD0
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // p000.SD0
    public String getName() {
        return this.name;
    }

    public InterfaceC12217nE0 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? IF1.f6249a.mo3769c(cls) : IF1.f6249a.mo3768b(cls);
    }

    @Override // p000.SD0
    public List<VE0> getParameters() {
        return getReflected().getParameters();
    }

    public abstract SD0 getReflected();

    @Override // p000.SD0
    public InterfaceC14176zF0 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p000.SD0
    public List<CF0> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p000.SD0
    public JF0 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p000.SD0
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p000.SD0
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p000.SD0
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // p000.SD0, p000.InterfaceC13198tE0
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
