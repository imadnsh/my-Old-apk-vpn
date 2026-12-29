package com.applovin.shadow.okio.internal;

import com.applovin.shadow.okio.FileSystem;
import com.applovin.shadow.okio.Path;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC11248hI1;
import p000.AbstractC12897rQ1;
import p000.AbstractC13426uh0;
import p000.C1181Rh;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.applovin.shadow.okio.internal.-FileSystem$commonListRecursively$1", m28806f = "FileSystem.kt", m28807l = {96}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LrQ1;", "Lcom/applovin/shadow/okio/Path;", "LTi2;", "<anonymous>", "(LrQ1;)V"}, m32051k = 3, m32052mv = {1, 9, 0})
/* renamed from: com.applovin.shadow.okio.internal.-FileSystem$commonListRecursively$1, reason: invalid class name */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FileSystem$commonListRecursively$1 extends AbstractC11248hI1 implements Function2 {
    final /* synthetic */ Path $dir;
    final /* synthetic */ boolean $followSymlinks;
    final /* synthetic */ FileSystem $this_commonListRecursively;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystem$commonListRecursively$1(Path path, FileSystem fileSystem, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$dir = path;
        this.$this_commonListRecursively = fileSystem;
        this.$followSymlinks = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        FileSystem$commonListRecursively$1 fileSystem$commonListRecursively$1 = new FileSystem$commonListRecursively$1(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, interfaceC8489yF);
        fileSystem$commonListRecursively$1.L$0 = obj;
        return fileSystem$commonListRecursively$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC12897rQ1 abstractC12897rQ1, InterfaceC8489yF interfaceC8489yF) {
        return ((FileSystem$commonListRecursively$1) create(abstractC12897rQ1, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AbstractC12897rQ1 abstractC12897rQ1;
        C1181Rh c1181Rh;
        Iterator<Path> it;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            AbstractC12897rQ1 abstractC12897rQ12 = (AbstractC12897rQ1) this.L$0;
            C1181Rh c1181Rh2 = new C1181Rh();
            c1181Rh2.addLast(this.$dir);
            abstractC12897rQ1 = abstractC12897rQ12;
            c1181Rh = c1181Rh2;
            it = this.$this_commonListRecursively.list(this.$dir).iterator();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$2;
            C1181Rh c1181Rh3 = (C1181Rh) this.L$1;
            abstractC12897rQ1 = (AbstractC12897rQ1) this.L$0;
            AbstractC13426uh0.m34954S(obj);
            c1181Rh = c1181Rh3;
        }
        while (it.hasNext()) {
            Path next = it.next();
            FileSystem fileSystem = this.$this_commonListRecursively;
            boolean z = this.$followSymlinks;
            this.L$0 = abstractC12897rQ1;
            this.L$1 = c1181Rh;
            this.L$2 = it;
            this.label = 1;
            if (FileSystem.collectRecursively(abstractC12897rQ1, fileSystem, c1181Rh, next, z, false, this) == enumC1281TG) {
                return enumC1281TG;
            }
        }
        return Ti2.f14964a;
    }
}
