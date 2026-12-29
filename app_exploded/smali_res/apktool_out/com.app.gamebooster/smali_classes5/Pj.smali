.class public final synthetic LPj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LbA2;

.field public final synthetic c:LIM;


# direct methods
.method public synthetic constructor <init>(LbA2;LIM;I)V
    .locals 0

    iput p3, p0, LPj;->a:I

    iput-object p1, p0, LPj;->b:LbA2;

    iput-object p2, p0, LPj;->c:LIM;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LPj;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LPj;->b:LbA2;

    iget-object v1, p0, LPj;->c:LIM;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter v1

    monitor-exit v1

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVj;

    invoke-interface {v0, v1}, LVj;->onAudioDisabled(LIM;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LPj;->b:LbA2;

    iget-object v1, p0, LPj;->c:LIM;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVj;

    invoke-interface {v0, v1}, LVj;->onAudioEnabled(LIM;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
