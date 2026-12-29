.class public final synthetic LQj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LbA2;

.field public final synthetic c:LWj;


# direct methods
.method public synthetic constructor <init>(LbA2;LWj;I)V
    .locals 0

    iput p3, p0, LQj;->a:I

    iput-object p1, p0, LQj;->b:LbA2;

    iput-object p2, p0, LQj;->c:LWj;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LQj;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LQj;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVj;

    iget-object v1, p0, LQj;->c:LWj;

    invoke-interface {v0, v1}, LVj;->onAudioTrackReleased(LWj;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LQj;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVj;

    iget-object v1, p0, LQj;->c:LWj;

    invoke-interface {v0, v1}, LVj;->onAudioTrackInitialized(LWj;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
