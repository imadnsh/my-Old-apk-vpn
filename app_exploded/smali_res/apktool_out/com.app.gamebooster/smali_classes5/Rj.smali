.class public final synthetic LRj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LbA2;

.field public final synthetic c:Ljava/lang/Exception;


# direct methods
.method public synthetic constructor <init>(LbA2;Ljava/lang/Exception;I)V
    .locals 0

    iput p3, p0, LRj;->a:I

    iput-object p1, p0, LRj;->b:LbA2;

    iput-object p2, p0, LRj;->c:Ljava/lang/Exception;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LRj;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LRj;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVj;

    iget-object v1, p0, LRj;->c:Ljava/lang/Exception;

    invoke-interface {v0, v1}, LVj;->onAudioSinkError(Ljava/lang/Exception;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LRj;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVj;

    iget-object v1, p0, LRj;->c:Ljava/lang/Exception;

    invoke-interface {v0, v1}, LVj;->onAudioCodecError(Ljava/lang/Exception;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
