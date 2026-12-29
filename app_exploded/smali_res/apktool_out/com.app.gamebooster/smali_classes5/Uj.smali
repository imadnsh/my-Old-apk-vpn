.class public final synthetic LUj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;IJJI)V
    .locals 0

    iput p7, p0, LUj;->a:I

    iput-object p1, p0, LUj;->e:Ljava/lang/Object;

    iput p2, p0, LUj;->b:I

    iput-wide p3, p0, LUj;->c:J

    iput-wide p5, p0, LUj;->d:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    iget v0, p0, LUj;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LUj;->e:Ljava/lang/Object;

    check-cast v0, LSl;

    iget-object v0, v0, LSl;->b:LTl;

    check-cast v0, LWM;

    iget-object v1, v0, LWM;->d:LVM;

    iget-object v2, v1, LVM;->b:Lns0;

    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    iget-object v1, v1, LVM;->b:Lns0;

    invoke-static {v1}, LsC2;->C(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LrY0;

    :goto_0
    invoke-virtual {v0, v1}, LWM;->c(LrY0;)LN7;

    move-result-object v3

    new-instance v2, LUM;

    iget v4, p0, LUj;->b:I

    iget-wide v5, p0, LUj;->c:J

    iget-wide v7, p0, LUj;->d:J

    invoke-direct/range {v2 .. v8}, LUM;-><init>(LN7;IJJ)V

    const/16 v1, 0x3ee

    invoke-virtual {v0, v3, v1, v2}, LWM;->k(LN7;ILandroidx/media3/common/util/ListenerSet$Event;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LUj;->e:Ljava/lang/Object;

    check-cast v0, LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LVj;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LVj;

    iget v2, p0, LUj;->b:I

    iget-wide v3, p0, LUj;->c:J

    iget-wide v5, p0, LUj;->d:J

    invoke-interface/range {v1 .. v6}, LVj;->onAudioUnderrun(IJJ)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
