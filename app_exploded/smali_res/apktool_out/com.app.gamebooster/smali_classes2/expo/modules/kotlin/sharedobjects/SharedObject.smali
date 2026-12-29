.class public Lexpo/modules/kotlin/sharedobjects/SharedObject;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u0017\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0003\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lexpo/modules/kotlin/sharedobjects/SharedObject;",
        "",
        "",
        "getSharedObjectId",
        "()I",
        "expo-modules-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;-><init>(LqK1;)V

    return-void
.end method

.method public constructor <init>(LqK1;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lexpo/modules/kotlin/sharedobjects/SharedObject;->a:I

    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 5
    iput-object v0, p0, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method private final getSharedObjectId()I
    .locals 1

    iget v0, p0, Lexpo/modules/kotlin/sharedobjects/SharedObject;->a:I

    return v0
.end method


# virtual methods
.method public a()V
    .locals 0

    return-void
.end method

.method public final varargs b(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 8

    iget v0, p0, Lexpo/modules/kotlin/sharedobjects/SharedObject;->a:I

    iget-object v1, p0, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LqK1;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {v0, v1}, LrT1;->a(ILqK1;)Lexpo/modules/kotlin/sharedobjects/SharedObject;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object v1, v1, LqK1;->g:LH9;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter v1

    :try_start_0
    iget-object v3, v1, LH9;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    iget v0, v0, Lexpo/modules/kotlin/sharedobjects/SharedObject;->a:I

    new-instance v4, LrT1;

    invoke-direct {v4, v0}, LrT1;-><init>(I)V

    invoke-virtual {v3, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/Pair;

    if-eqz v0, :cond_2

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lexpo/modules/kotlin/jni/JavaScriptWeakObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_2
    :goto_0
    monitor-exit v1

    :goto_1
    if-nez v2, :cond_3

    goto :goto_4

    :cond_3
    iget-object v0, p0, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LqK1;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, LqK1;->a()Lexpo/modules/kotlin/jni/JSIContext;

    move-result-object v0

    :try_start_1
    new-instance v1, Ljava/util/ArrayList;

    array-length v3, p2

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    array-length v3, p2

    const/4 v4, 0x0

    move v5, v4

    :goto_2
    if-ge v5, v3, :cond_4

    aget-object v6, p2, v5

    const/4 v7, 0x6

    invoke-static {v7, v6}, LY81;->p(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :catchall_1
    move-exception p2

    goto :goto_3

    :cond_4
    new-array p2, v4, [Ljava/lang/Object;

    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    invoke-static {v2, v0, p1, p2}, Lexpo/modules/kotlin/jni/JNIUtils;->emitEvent(Lexpo/modules/kotlin/jni/JavaScriptWeakObject;Lexpo/modules/kotlin/jni/JSIContext;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return-void

    :goto_3
    sget-object v0, LSF;->a:LT41;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Unable to send event \'"

    const-string v3, "\' by shared object of type "

    invoke-static {v2, p1, v3, v1}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, LT41;->p(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_5
    :goto_4
    return-void

    :goto_5
    monitor-exit v1

    throw p1
.end method
