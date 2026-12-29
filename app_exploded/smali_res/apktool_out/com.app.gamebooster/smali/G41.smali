.class public final LG41;
.super LB41;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, LG41;->b:I

    iput p1, p0, LG41;->c:I

    invoke-direct {p0}, LB41;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LL41;)V
    .locals 2

    iget v0, p0, LG41;->b:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LG41;->c:I

    invoke-virtual {p1, v0}, LL41;->u(I)V

    return-void

    :pswitch_0
    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LG41;->c:I

    invoke-virtual {p1, v0}, LL41;->s(I)V

    return-void

    :pswitch_1
    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LG41;->c:I

    invoke-virtual {p1, v0}, LL41;->m(I)V

    return-void

    :pswitch_2
    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LG41;->c:I

    invoke-virtual {p1, v0}, LL41;->h(I)V

    return-void

    :pswitch_3
    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LG41;->c:I

    invoke-virtual {p1, v0}, LL41;->g(I)V

    return-void

    :pswitch_4
    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LL41;->b:Landroid/util/SparseArray;

    iget v1, p0, LG41;->c:I

    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->remove(I)V

    iget-object p1, p1, LL41;->d:Landroid/util/SparseArray;

    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->remove(I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
