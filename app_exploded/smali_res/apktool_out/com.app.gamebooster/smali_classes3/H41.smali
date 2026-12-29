.class public final LH41;
.super LB41;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;I)V
    .locals 0

    iput p3, p0, LH41;->b:I

    iput p1, p0, LH41;->c:I

    iput-object p2, p0, LH41;->d:Ljava/lang/Object;

    invoke-direct {p0}, LB41;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LL41;)V
    .locals 2

    iget v0, p0, LH41;->b:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LH41;->d:Ljava/lang/Object;

    check-cast v0, Lw41;

    iget v1, p0, LH41;->c:I

    invoke-virtual {p1, v1, v0}, LL41;->r(ILw41;)V

    return-void

    :pswitch_0
    const-string v0, "animatedNodesManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LH41;->d:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/Callback;

    iget v1, p0, LH41;->c:I

    invoke-virtual {p1, v1, v0}, LL41;->j(ILcom/facebook/react/bridge/Callback;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
