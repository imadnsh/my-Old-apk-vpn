.class public final LFz0;
.super Ljava/lang/Thread;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lexpo/modules/kotlin/jni/JNIDeallocator;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LFz0;->a:I

    .line 1
    iput-object p1, p0, LFz0;->b:Ljava/lang/Object;

    const-string p1, "Expo JNI deallocator"

    invoke-direct {p0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lte0;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LFz0;->a:I

    iput-object p1, p0, LFz0;->b:Ljava/lang/Object;

    .line 2
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method

.method public constructor <init>(LyU1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LFz0;->a:I

    .line 3
    iput-object p1, p0, LFz0;->b:Ljava/lang/Object;

    const-string p1, "ExoPlayer:SimpleDecoder"

    invoke-direct {p0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LFz0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LFz0;->b:Ljava/lang/Object;

    check-cast v0, Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_0
    iget-object v0, p0, LFz0;->b:Ljava/lang/Object;

    check-cast v0, LyU1;

    :goto_0
    :try_start_0
    invoke-virtual {v0}, LyU1;->j()Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :pswitch_1
    iget-object v0, p0, LFz0;->b:Ljava/lang/Object;

    check-cast v0, Lexpo/modules/kotlin/jni/JNIDeallocator;

    :goto_1
    invoke-virtual {p0}, Ljava/lang/Thread;->isInterrupted()Z

    move-result v1

    if-nez v1, :cond_1

    :try_start_1
    iget-object v1, v0, Lexpo/modules/kotlin/jni/JNIDeallocator;->a:Ljava/lang/ref/ReferenceQueue;

    invoke-virtual {v1}, Ljava/lang/ref/ReferenceQueue;->remove()Ljava/lang/ref/Reference;

    move-result-object v1

    monitor-enter v0
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    iget-object v2, v0, Lexpo/modules/kotlin/jni/JNIDeallocator;->b:Ljava/util/LinkedHashMap;

    invoke-static {v2}, LCg2;->m(Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/ref/WeakReference;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    monitor-exit v0

    goto :goto_1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_1

    :catch_1
    :cond_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
