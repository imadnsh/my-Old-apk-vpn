.class public abstract Lcom/facebook/soloader/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lws0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    new-instance v0, Lws0;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    const-string v1, "libEGL.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v1, "libGLESv2.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v1, "libGLESv3.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v1, "libOpenSLES.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v1, "libandroid.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v1, "libc.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v1, "libdl.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v1, "libjnigraphics.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v1, "liblog.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v1, "libm.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v1, "libstdc++.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v1, "libz.so"

    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    sput-object v0, Lcom/facebook/soloader/d;->a:Lws0;

    return-void
.end method

.method public static a(Ljava/lang/String;LrZ;)[Ljava/lang/String;
    .locals 6

    sget-boolean v0, Lcom/facebook/soloader/SoLoader;->a:Z

    if-eqz v0, :cond_0

    const-string v1, "soloader.NativeDeps.getDependencies["

    const-string v2, "]"

    invoke-static {v1, p0, v2}, Lcom/facebook/soloader/Api18TraceUtils;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    sget-object v1, Lmd1;->a:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lkd1;

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    array-length v5, v2

    if-gtz v5, :cond_1

    goto :goto_0

    :cond_1
    aget-object p0, v2, v3

    throw v4

    :cond_2
    :goto_0
    :try_start_0
    invoke-static {p1}, Ls81;->z(LrZ;)[Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Lt01; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lkd1;

    if-eqz p1, :cond_4

    array-length v1, p1

    if-gtz v1, :cond_3

    goto :goto_1

    :cond_3
    aget-object p0, p1, v3

    throw v4

    :cond_4
    :goto_1
    if-eqz v0, :cond_5

    invoke-static {}, Landroid/os/Trace;->endSection()V

    :cond_5
    return-object p0

    :catchall_0
    move-exception p0

    goto :goto_3

    :catch_0
    move-exception p0

    goto :goto_2

    :catch_1
    move-exception p0

    :goto_2
    :try_start_1
    throw p0

    :catch_2
    move-exception p1

    invoke-static {p0, p1}, Lrh0;->q(Ljava/lang/String;Ljava/lang/UnsatisfiedLinkError;)LsX1;

    move-result-object p0

    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    sget-object p1, Lmd1;->a:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lkd1;

    if-eqz p1, :cond_7

    array-length v0, p1

    if-gtz v0, :cond_6

    goto :goto_4

    :cond_6
    aget-object p0, p1, v3

    throw v4

    :cond_7
    :goto_4
    sget-boolean p1, Lcom/facebook/soloader/SoLoader;->a:Z

    if-eqz p1, :cond_8

    invoke-static {}, Landroid/os/Trace;->endSection()V

    :cond_8
    throw p0
.end method

.method public static b(Ljava/lang/String;LsZ;ILandroid/os/StrictMode$ThreadPolicy;)V
    .locals 3

    invoke-static {p0, p1}, Lcom/facebook/soloader/d;->a(Ljava/lang/String;LrZ;)[Ljava/lang/String;

    move-result-object p1

    const-string v0, "Loading "

    const-string v1, "\'s dependencies: "

    invoke-static {v0, p0, v1}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LpY0;->l(Ljava/lang/String;)V

    array-length p0, p1

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p0, :cond_2

    aget-object v1, p1, v0

    const-string v2, "/"

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    sget-object v2, Lcom/facebook/soloader/d;->a:Lws0;

    invoke-virtual {v2, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {v1, p2, p3}, Lcom/facebook/soloader/SoLoader;->l(Ljava/lang/String;ILandroid/os/StrictMode$ThreadPolicy;)V

    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method
