.class public final LE41;
.super LB41;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(III)V
    .locals 0

    iput p3, p0, LE41;->b:I

    iput p1, p0, LE41;->c:I

    iput p2, p0, LE41;->d:I

    invoke-direct {p0}, LB41;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LL41;)V
    .locals 2

    iget v0, p0, LE41;->b:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LE41;->c:I

    iget v1, p0, LE41;->d:I

    invoke-virtual {p1, v0, v1}, LL41;->f(II)V

    return-void

    :pswitch_0
    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LE41;->c:I

    iget v1, p0, LE41;->d:I

    invoke-virtual {p1, v0, v1}, LL41;->e(II)V

    return-void

    :pswitch_1
    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LE41;->c:I

    iget v1, p0, LE41;->d:I

    invoke-virtual {p1, v0, v1}, LL41;->c(II)V

    return-void

    :pswitch_2
    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LE41;->c:I

    iget v1, p0, LE41;->d:I

    invoke-virtual {p1, v0, v1}, LL41;->b(II)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
