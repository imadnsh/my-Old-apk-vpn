.class public final LJ41;
.super LB41;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:D


# direct methods
.method public synthetic constructor <init>(IID)V
    .locals 0

    iput p2, p0, LJ41;->b:I

    iput p1, p0, LJ41;->c:I

    iput-wide p3, p0, LJ41;->d:D

    invoke-direct {p0}, LB41;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LL41;)V
    .locals 3

    iget v0, p0, LJ41;->b:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LJ41;->c:I

    iget-wide v1, p0, LJ41;->d:D

    invoke-virtual {p1, v0, v1, v2}, LL41;->p(ID)V

    return-void

    :pswitch_0
    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LJ41;->c:I

    iget-wide v1, p0, LJ41;->d:D

    invoke-virtual {p1, v0, v1, v2}, LL41;->o(ID)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
