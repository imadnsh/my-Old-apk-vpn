.class public final synthetic Ldn2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LhJ1;

.field public final synthetic c:LIM;


# direct methods
.method public synthetic constructor <init>(LhJ1;LIM;I)V
    .locals 0

    iput p3, p0, Ldn2;->a:I

    iput-object p1, p0, Ldn2;->b:LhJ1;

    iput-object p2, p0, Ldn2;->c:LIM;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Ldn2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ldn2;->b:LhJ1;

    iget-object v1, p0, Ldn2;->c:LIM;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter v1

    monitor-exit v1

    iget-object v0, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v0, Len2;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Len2;

    invoke-interface {v0, v1}, Len2;->onVideoDisabled(LIM;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Ldn2;->b:LhJ1;

    iget-object v1, p0, Ldn2;->c:LIM;

    iget-object v0, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v0, Len2;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Len2;

    invoke-interface {v0, v1}, Len2;->onVideoEnabled(LIM;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
