.class public final Lw11;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ln11;

.field public final b:Lq11;

.field public c:Z

.field public final d:Lv42;


# direct methods
.method public constructor <init>(Ln11;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lw11;->a:Ln11;

    invoke-virtual {p1}, Ln11;->a()Lq11;

    move-result-object p1

    iput-object p1, p0, Lw11;->b:Lq11;

    new-instance p1, LfG;

    const/16 v0, 0x10

    invoke-direct {p1, p0, v0}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lw11;->d:Lv42;

    return-void
.end method

.method public static final a(Lw11;Lhg;LRc1;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V
    .locals 9

    const-string p0, "[ExpoModulesCore] Exporting constants"

    invoke-static {p0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget-object p0, p2, LRc1;->a:Lte0;

    invoke-interface {p0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/Map;

    invoke-static {p0}, Lcom/facebook/react/bridge/Arguments;->makeNativeMap(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableNativeMap;

    move-result-object p0

    const-string v0, "makeNativeMap(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3, p0}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerConstants(Lcom/facebook/react/bridge/NativeMap;)V

    iget-object p0, p2, LRc1;->f:Ljava/util/LinkedHashMap;

    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LID;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lm;

    const/16 v2, 0xa

    invoke-direct {v1, v0, v2}, Lm;-><init>(Ljava/lang/Object;I)V

    iget-object v0, v0, LID;->a:Ljava/lang/String;

    invoke-virtual {p3, v0, v1}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerConstant(Ljava/lang/String;Lexpo/modules/kotlin/jni/JNINoArgsFunctionBody;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    goto :goto_0

    :cond_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    const-string p0, "[ExpoModulesCore] Attaching functions"

    invoke-static {p0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_1
    invoke-virtual {p2}, LRc1;->a()LaD;

    move-result-object p0

    :goto_1
    invoke-virtual {p0}, LaD;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LaD;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lhe;

    invoke-virtual {v0, p1, p3, p4}, Lhe;->a(Lhg;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :cond_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    const-string p0, "[ExpoModulesCore] Attaching properties"

    invoke-static {p0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_2
    iget-object p0, p2, LRc1;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_6

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map$Entry;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lwt1;

    iget-object p4, p2, Lwt1;->b:Lr42;

    if-eqz p4, :cond_2

    new-instance v0, Lzg;

    const/16 v1, 0x10

    invoke-direct {v0, v1, p2, p1}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    :goto_3
    move-object v5, v0

    goto :goto_4

    :cond_2
    const/4 v0, 0x0

    goto :goto_3

    :goto_4
    iget-object v2, p2, Lwt1;->a:Ljava/lang/String;

    const/4 p2, 0x0

    if-eqz p4, :cond_3

    invoke-virtual {p4}, Lhe;->d()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_3

    move v3, v1

    goto :goto_5

    :cond_3
    move v3, p2

    :goto_5
    if-eqz p4, :cond_5

    invoke-virtual {p4}, Lhe;->c()Ljava/util/ArrayList;

    move-result-object p4

    new-array v0, p2, [Lexpo/modules/kotlin/jni/ExpectedType;

    invoke-virtual {p4, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p4

    check-cast p4, [Lexpo/modules/kotlin/jni/ExpectedType;

    if-nez p4, :cond_4

    goto :goto_7

    :cond_4
    :goto_6
    move-object v4, p4

    goto :goto_8

    :cond_5
    :goto_7
    new-array p4, p2, [Lexpo/modules/kotlin/jni/ExpectedType;

    goto :goto_6

    :goto_8
    new-array v7, p2, [Lexpo/modules/kotlin/jni/ExpectedType;

    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object v1, p3

    invoke-virtual/range {v1 .. v8}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerProperty(Ljava/lang/String;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object p3, v1

    goto :goto_2

    :cond_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_0
    move-exception v0

    move-object p0, v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p0

    :catchall_1
    move-exception v0

    move-object p0, v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p0

    :catchall_2
    move-exception v0

    move-object p0, v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p0
.end method


# virtual methods
.method public final b(Ljava/lang/String;[Ljava/lang/Object;LZE0;)V
    .locals 4

    iget-object v0, p0, Lw11;->b:Lq11;

    const-string v1, "Cannot call a "

    :try_start_0
    iget-object v2, v0, Lq11;->f:Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lem;

    if-eqz v2, :cond_1

    instance-of v3, v2, LIi;

    if-eqz v3, :cond_0

    check-cast v2, LIi;

    iget-object v1, p0, Lw11;->a:Ln11;

    invoke-virtual {v1}, Ln11;->b()Lhg;

    move-result-object v1

    invoke-virtual {v2, p2, p3, v1}, LIi;->g([Ljava/lang/Object;Lkt1;Lhg;)V

    return-void

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " method in test context"

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1
    new-instance p2, Lexpo/modules/kotlin/exception/MethodNotFoundException;

    invoke-direct {p2}, Lexpo/modules/kotlin/exception/MethodNotFoundException;-><init>()V

    throw p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    instance-of p3, p2, Lexpo/modules/kotlin/exception/CodedException;

    if-nez p3, :cond_3

    instance-of p3, p2, Lexpo/modules/core/errors/CodedException;

    if-eqz p3, :cond_2

    new-instance p3, Lexpo/modules/kotlin/exception/CodedException;

    check-cast p2, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p2}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p2

    invoke-direct {p3, v1, v2, p2}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_2
    new-instance p3, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {p3, p2}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_3
    move-object p3, p2

    check-cast p3, Lexpo/modules/kotlin/exception/CodedException;

    :goto_1
    new-instance p2, Lexpo/modules/kotlin/exception/FunctionCallException;

    iget-object v0, v0, Lq11;->a:Ljava/lang/String;

    invoke-direct {p2, p1, v0, p3}, Lexpo/modules/kotlin/exception/FunctionCallException;-><init>(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/kotlin/exception/CodedException;)V

    throw p2
.end method

.method public final c(LA20;)V
    .locals 1

    iget-object v0, p0, Lw11;->b:Lq11;

    iget-object v0, v0, Lq11;->d:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LWm;

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, LWm;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_2

    iget-object p1, p1, LWm;->a:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    :cond_2
    :goto_1
    return-void
.end method
