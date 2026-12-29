.class public final Lu62;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lvk2;
.implements Lr3;
.implements LrB2;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lr62;

    invoke-direct {v0}, Lr62;-><init>()V

    iput-object v0, p0, Lu62;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu62;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)Lorg/json/JSONObject;
    .locals 4

    const/4 p1, 0x0

    invoke-static {p1, p1, p1, p1}, LUx2;->a(IIII)Lorg/json/JSONObject;

    move-result-object v0

    sget-object v1, LKr2;->b:Landroid/app/UiModeManager;

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/app/UiModeManager;->getCurrentModeType()I

    move-result v1

    if-eq v1, v2, :cond_1

    const/4 v3, 0x4

    if-eq v1, v3, :cond_0

    goto :goto_0

    :cond_0
    sget v1, LIs2;->a:I

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x2

    :goto_1
    sget-object v3, LJx2;->a:[I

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

.method public b()Ljava/nio/channels/FileChannel;
    .locals 5

    iget-object v0, p0, Lu62;->a:Ljava/lang/Object;

    check-cast v0, Landroid/os/ParcelFileDescriptor;

    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->getStatSize()J

    move-result-wide v1

    const-wide/16 v3, -0x1

    cmp-long v1, v1, v3

    if-eqz v1, :cond_0

    new-instance v1, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;

    invoke-direct {v1, v0}, Landroid/os/ParcelFileDescriptor$AutoCloseInputStream;-><init>(Landroid/os/ParcelFileDescriptor;)V

    invoke-virtual {v1}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V

    new-instance v1, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Not a file: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public c()V
    .locals 2

    iget-object v0, p0, Lu62;->a:Ljava/lang/Object;

    check-cast v0, Lr62;

    invoke-virtual {v0}, Lr62;->i()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot cancel a completed task."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public d(Ljava/lang/Exception;)V
    .locals 3

    iget-object v0, p0, Lu62;->a:Ljava/lang/Object;

    check-cast v0, Lr62;

    iget-object v1, v0, Lr62;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-boolean v2, v0, Lr62;->b:Z

    if-nez v2, :cond_0

    const/4 v2, 0x1

    iput-boolean v2, v0, Lr62;->b:Z

    iput-object p1, v0, Lr62;->e:Ljava/lang/Exception;

    iget-object p1, v0, Lr62;->a:Ljava/lang/Object;

    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    invoke-virtual {v0}, Lr62;->h()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    monitor-exit v1

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot set the error on a completed task."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_0
    monitor-exit v1

    throw p1
.end method

.method public e(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lu62;->a:Ljava/lang/Object;

    check-cast v0, Lr62;

    invoke-virtual {v0, p1}, Lr62;->j(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot set the result of a completed task."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public n(Landroid/view/View;)Z
    .locals 3

    check-cast p1, LGo2;

    iget-object v0, p0, Lu62;->a:Ljava/lang/Object;

    check-cast v0, LRQ1;

    invoke-virtual {p1}, LGo2;->getCurrentItem()I

    move-result p1

    const/4 v1, 0x1

    add-int/2addr p1, v1

    iget-object v0, v0, LRQ1;->d:Ljava/lang/Object;

    check-cast v0, LGo2;

    iget-boolean v2, v0, LGo2;->r:Z

    if-eqz v2, :cond_0

    invoke-virtual {v0, p1, v1}, LGo2;->c(IZ)V

    :cond_0
    return v1
.end method

.method public zza()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lu62;->a:Ljava/lang/Object;

    check-cast v0, LDh2;

    iget-object v0, v0, LDh2;->a:Ljava/lang/Object;

    check-cast v0, Liw;

    iget-object v0, v0, Liw;->a:Landroid/content/Context;

    new-instance v1, LvC2;

    invoke-direct {v1, v0}, LvC2;-><init>(Landroid/content/Context;)V

    return-object v1
.end method
