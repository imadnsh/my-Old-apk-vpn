.class public final synthetic LXw1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LXw1;->a:I

    iput-object p1, p0, LXw1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    iget v0, p0, LXw1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LXw1;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/t0;

    check-cast p1, Ljava/io/File;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v0, v0, Lio/sentry/android/core/t0;->a:Lio/sentry/ILogger;

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v2, "Failed to delete late Perfetto trace file %s"

    invoke-interface {v0, v1, v2, p1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, LXw1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/Promise;

    check-cast p1, LGF;

    invoke-static {v0, p1}, Lcom/onesignal/rnonesignalandroid/RNOneSignal;->a(Lcom/facebook/react/bridge/Promise;LGF;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
