.class public final synthetic LM41;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/io/Serializable;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/replay/capture/e;JLjava/util/Date;Lio/sentry/protocol/w;Lio/sentry/android/replay/y;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LM41;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM41;->c:Ljava/lang/Object;

    iput-wide p2, p0, LM41;->b:J

    iput-object p4, p0, LM41;->d:Ljava/io/Serializable;

    iput-object p5, p0, LM41;->e:Ljava/lang/Object;

    iput-object p6, p0, LM41;->f:Ljava/lang/Object;

    check-cast p7, LEI0;

    iput-object p7, p0, LM41;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/atomic/AtomicReference;Landroid/app/DownloadManager;JLiG;Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LM41;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM41;->c:Ljava/lang/Object;

    iput-object p2, p0, LM41;->d:Ljava/io/Serializable;

    iput-object p3, p0, LM41;->e:Ljava/lang/Object;

    iput-wide p4, p0, LM41;->b:J

    iput-object p6, p0, LM41;->f:Ljava/lang/Object;

    iput-object p7, p0, LM41;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    iget v0, p0, LM41;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LM41;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lio/sentry/android/replay/capture/e;

    iget-object v0, p0, LM41;->d:Ljava/io/Serializable;

    move-object v4, v0

    check-cast v4, Ljava/util/Date;

    iget-object v0, p0, LM41;->e:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Lio/sentry/protocol/w;

    iget-object v0, p0, LM41;->f:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/y;

    iget-object v2, p0, LM41;->g:Ljava/lang/Object;

    move-object v11, v2

    check-cast v11, LEI0;

    invoke-virtual {v1}, Lio/sentry/android/replay/capture/c;->i()I

    move-result v6

    iget v7, v0, Lio/sentry/android/replay/y;->b:I

    iget v8, v0, Lio/sentry/android/replay/y;->a:I

    iget v9, v0, Lio/sentry/android/replay/y;->e:I

    iget v10, v0, Lio/sentry/android/replay/y;->f:I

    iget-wide v2, p0, LM41;->b:J

    invoke-static/range {v1 .. v10}, Lio/sentry/android/replay/capture/c;->g(Lio/sentry/android/replay/capture/c;JLjava/util/Date;Lio/sentry/protocol/w;IIIII)Lio/sentry/android/replay/capture/j;

    move-result-object v0

    invoke-interface {v11, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :pswitch_0
    iget-object v0, p0, LM41;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v0, p0, LM41;->d:Ljava/io/Serializable;

    move-object v2, v0

    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v0, p0, LM41;->e:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Landroid/app/DownloadManager;

    iget-object v0, p0, LM41;->f:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, LiG;

    iget-object v0, p0, LM41;->g:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;

    iget-wide v4, p0, LM41;->b:J

    invoke-static/range {v1 .. v7}, Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;->a(Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/atomic/AtomicReference;Landroid/app/DownloadManager;JLiG;Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
