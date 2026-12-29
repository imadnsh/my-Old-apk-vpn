.class public final synthetic LcD;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/ThreadFactory;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(ILjava/io/Serializable;)V
    .locals 0

    iput p1, p0, LcD;->a:I

    iput-object p2, p0, LcD;->b:Ljava/io/Serializable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 2

    iget v0, p0, LcD;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LcD;->b:Ljava/io/Serializable;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {v0, p1}, Lcom/qmdeve/blurview/BlurNative;->b(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/lang/Runnable;)Ljava/lang/Thread;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, LcD;->b:Ljava/io/Serializable;

    check-cast v0, Ljava/lang/String;

    invoke-static {p1, v0}, Landroidx/media3/common/util/Util;->d(Ljava/lang/Runnable;Ljava/lang/String;)Ljava/lang/Thread;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, LcD;->b:Ljava/io/Serializable;

    check-cast v0, Ljava/lang/String;

    invoke-static {p1, v0}, Landroidx/media3/common/util/Util;->e(Ljava/lang/Runnable;Ljava/lang/String;)Ljava/lang/Thread;

    move-result-object p1

    return-object p1

    :pswitch_2
    iget-object v0, p0, LcD;->b:Ljava/io/Serializable;

    check-cast v0, Ljava/lang/String;

    new-instance v1, Ljava/lang/Thread;

    invoke-direct {v1, p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/16 p1, 0xa

    invoke-virtual {v1, p1}, Ljava/lang/Thread;->setPriority(I)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
