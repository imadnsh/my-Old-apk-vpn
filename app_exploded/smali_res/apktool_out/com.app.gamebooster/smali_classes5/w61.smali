.class public final synthetic Lw61;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(ZI)V
    .locals 0

    iput p2, p0, Lw61;->a:I

    iput-boolean p1, p0, Lw61;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lw61;->a:I

    packed-switch v0, :pswitch_data_0

    iget-boolean v0, p0, Lw61;->b:Z

    invoke-static {v0}, Lio/invertase/firebase/messaging/NativeRNFBTurboMessaging;->h(Z)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-boolean v0, p0, Lw61;->b:Z

    invoke-static {v0}, Lio/invertase/firebase/messaging/NativeRNFBTurboMessaging;->c(Z)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-boolean v0, p0, Lw61;->b:Z

    invoke-static {v0}, Lio/invertase/firebase/messaging/NativeRNFBTurboMessaging;->e(Z)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
