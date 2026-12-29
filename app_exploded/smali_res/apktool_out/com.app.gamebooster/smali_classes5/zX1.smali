.class public final LzX1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ00;
.implements Lqd;
.implements Lr3;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    packed-switch p1, :pswitch_data_0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance p1, Lt62;

    invoke-direct {p1}, Lt62;-><init>()V

    iput-object p1, p0, LzX1;->a:Ljava/lang/Object;

    return-void

    .line 9
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance p1, Landroid/util/SparseIntArray;

    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p1, p0, LzX1;->a:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 13
    new-instance v0, LyX1;

    const/16 v1, 0x1c

    .line 14
    invoke-direct {v0, p1, v1}, LT41;-><init>(Ljava/lang/Object;I)V

    .line 15
    iput-object p1, v0, LyX1;->d:Landroid/view/View;

    .line 16
    iput-object v0, p0, LzX1;->a:Ljava/lang/Object;

    return-void

    .line 17
    :cond_0
    new-instance v0, LT41;

    const/16 v1, 0x1c

    invoke-direct {v0, p1, v1}, LT41;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LzX1;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsetsController;)V
    .locals 3

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    new-instance v0, LyX1;

    const/4 v1, 0x0

    const/16 v2, 0x1c

    .line 20
    invoke-direct {v0, v1, v2}, LT41;-><init>(Ljava/lang/Object;I)V

    .line 21
    iput-object p1, v0, LyX1;->e:Landroid/view/WindowInsetsController;

    .line 22
    iput-object v0, p0, LzX1;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Liw;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LDh2;

    invoke-direct {v0, p1}, LDh2;-><init>(Ljava/lang/Object;)V

    new-instance p1, Lu62;

    invoke-direct {p1, v0}, Lu62;-><init>(Ljava/lang/Object;)V

    invoke-static {p1}, LqB2;->a(LrB2;)LrB2;

    move-result-object p1

    new-instance v1, LhJ1;

    invoke-direct {v1, v0, p1}, LhJ1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 3
    invoke-static {v1}, LqB2;->a(LrB2;)LrB2;

    move-result-object p1

    new-instance v1, LQ22;

    invoke-direct {v1, v0}, LQ22;-><init>(Ljava/lang/Object;)V

    .line 4
    invoke-static {v1}, LqB2;->a(LrB2;)LrB2;

    move-result-object v1

    new-instance v2, LpI1;

    const/16 v3, 0x12

    invoke-direct {v2, p1, v1, v0, v3}, LpI1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 5
    invoke-static {v2}, LqB2;->a(LrB2;)LrB2;

    move-result-object p1

    new-instance v0, LCY1;

    invoke-direct {v0, p1}, LCY1;-><init>(Ljava/lang/Object;)V

    .line 6
    invoke-static {v0}, LqB2;->a(LrB2;)LrB2;

    move-result-object p1

    iput-object p1, p0, LzX1;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LzX1;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lpd;FF)V
    .locals 5

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    invoke-virtual {p1}, Lpd;->b()I

    move-result v0

    new-array v1, v0, [Lu90;

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    .line 25
    new-instance v3, Lu90;

    invoke-virtual {p1, v2}, Lpd;->a(I)F

    move-result v4

    invoke-direct {v3, p2, p3, v4}, Lu90;-><init>(FFF)V

    aput-object v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 26
    :cond_0
    iput-object v1, p0, LzX1;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)Lorg/json/JSONObject;
    .locals 4

    const/4 p1, 0x0

    invoke-static {p1, p1, p1, p1}, LWx2;->a(IIII)Lorg/json/JSONObject;

    move-result-object v0

    sget-object v1, Lkp2;->d:Landroid/app/UiModeManager;

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/app/UiModeManager;->getCurrentModeType()I

    move-result v1

    if-eq v1, v2, :cond_1

    const/4 v3, 0x4

    if-eq v1, v3, :cond_0

    goto :goto_0

    :cond_0
    sget v1, LKs2;->a:I

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x2

    :goto_1
    sget-object v3, LGx2;->a:[I

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    aget v1, v3, v1

    if-eq v1, v2, :cond_2

    goto :goto_2

    :cond_2
    move p1, v2

    :goto_2
    :try_start_0
    const-string v1, "noOutputDevice"

    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p1

    const-string v1, "Error with setting output device status"

    const-string v2, "OMIDLIB"

    invoke-static {v2, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-object v0
.end method

.method public b(Ljava/lang/Exception;)V
    .locals 3

    iget-object v0, p0, LzX1;->a:Ljava/lang/Object;

    check-cast v0, Lt62;

    iget-object v1, v0, Lt62;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-boolean v2, v0, Lt62;->b:Z

    if-nez v2, :cond_0

    const/4 v2, 0x1

    iput-boolean v2, v0, Lt62;->b:Z

    iput-object p1, v0, Lt62;->e:Ljava/lang/Exception;

    iget-object p1, v0, Lt62;->a:Ljava/lang/Object;

    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    invoke-virtual {v0}, Lt62;->e()V

    monitor-exit v1

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot set the error on a completed task."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_0
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public get(I)Ll90;
    .locals 1

    iget-object v0, p0, LzX1;->a:Ljava/lang/Object;

    check-cast v0, [Lu90;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public m(Ljava/lang/Object;Ljava/io/File;LBg1;)Z
    .locals 5

    check-cast p1, Ljava/io/InputStream;

    const-string p3, "StreamEncoder"

    iget-object v0, p0, LzX1;->a:Ljava/lang/Object;

    check-cast v0, LtK0;

    const/high16 v1, 0x10000

    const-class v2, [B

    invoke-virtual {v0, v2, v1}, LtK0;->f(Ljava/lang/Class;I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    const/4 v2, 0x0

    const/4 v3, 0x0

    :try_start_0
    new-instance v4, Ljava/io/FileOutputStream;

    invoke-direct {v4, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-static {v4, p2}, Lio/sentry/config/a;->k(Ljava/io/FileOutputStream;Ljava/io/File;)Ljava/io/FileOutputStream;

    move-result-object v3

    :goto_0
    invoke-virtual {p1, v1}, Ljava/io/InputStream;->read([B)I

    move-result p2

    const/4 v4, -0x1

    if-eq p2, v4, :cond_0

    invoke-virtual {v3, v1, v2, p2}, Ljava/io/OutputStream;->write([BII)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    invoke-virtual {v3}, Ljava/io/OutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {v3}, Ljava/io/OutputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    invoke-virtual {v0, v1}, LtK0;->k(Ljava/lang/Object;)V

    const/4 v2, 0x1

    goto :goto_2

    :goto_1
    const/4 p2, 0x3

    :try_start_2
    invoke-static {p3, p2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result p2

    if-eqz p2, :cond_1

    const-string p2, "Failed to encode data onto the OutputStream"

    invoke-static {p3, p2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_1
    if-eqz v3, :cond_2

    :try_start_3
    invoke-virtual {v3}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    :catch_2
    :cond_2
    invoke-virtual {v0, v1}, LtK0;->k(Ljava/lang/Object;)V

    :goto_2
    return v2

    :goto_3
    if-eqz v3, :cond_3

    :try_start_4
    invoke-virtual {v3}, Ljava/io/OutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    :catch_3
    :cond_3
    invoke-virtual {v0, v1}, LtK0;->k(Ljava/lang/Object;)V

    throw p1
.end method

.method public n(Landroid/view/View;)Z
    .locals 3

    check-cast p1, LGo2;

    iget-object v0, p0, LzX1;->a:Ljava/lang/Object;

    check-cast v0, LRQ1;

    invoke-virtual {p1}, LGo2;->getCurrentItem()I

    move-result p1

    const/4 v1, 0x1

    sub-int/2addr p1, v1

    iget-object v0, v0, LRQ1;->d:Ljava/lang/Object;

    check-cast v0, LGo2;

    iget-boolean v2, v0, LGo2;->r:Z

    if-eqz v2, :cond_0

    invoke-virtual {v0, p1, v1}, LGo2;->c(IZ)V

    :cond_0
    return v1
.end method
