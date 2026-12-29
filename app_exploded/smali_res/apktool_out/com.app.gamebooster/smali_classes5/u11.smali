.class public final Lu11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lexpo/modules/kotlin/jni/JNIDeallocator;

.field public final synthetic b:Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;

.field public final synthetic c:Lw11;

.field public final synthetic d:Lhg;


# direct methods
.method public constructor <init>(Lexpo/modules/kotlin/jni/JNIDeallocator;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Lw11;Lhg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu11;->a:Lexpo/modules/kotlin/jni/JNIDeallocator;

    iput-object p2, p0, Lu11;->b:Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;

    iput-object p3, p0, Lu11;->c:Lw11;

    iput-object p4, p0, Lu11;->d:Lhg;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, Ljava/lang/String;

    check-cast p2, LTn2;

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "definition"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p2, LTn2;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_3

    :cond_0
    iget-object v1, p0, Lu11;->a:Lexpo/modules/kotlin/jni/JNIDeallocator;

    iget-object v2, p0, Lu11;->b:Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;

    iget-object v3, p0, Lu11;->c:Lw11;

    iget-object v3, v3, Lw11;->b:Lq11;

    iget-object v4, p0, Lu11;->d:Lhg;

    const-string v5, "[ExpoModulesCore] Attaching view prototype"

    invoke-static {v5}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v5, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;

    invoke-direct {v5, v1}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;-><init>(Lexpo/modules/kotlin/jni/JNIDeallocator;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lem;

    iget-object v6, v3, Lq11;->a:Ljava/lang/String;

    invoke-virtual {v1, v4, v5, v6}, Lhe;->a(Lhg;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, 0x2d8c8b7a

    if-eq v0, v1, :cond_2

    goto :goto_1

    :cond_2
    const-string v0, "DEFAULT_MODULE_VIEW"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, v3, Lq11;->a:Ljava/lang/String;

    goto :goto_2

    :cond_3
    :goto_1
    iget-object p1, v3, Lq11;->a:Ljava/lang/String;

    iget-object p2, p2, LTn2;->a:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "_"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_2
    invoke-virtual {v2, p1, v5}, Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;->registerObject(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method
