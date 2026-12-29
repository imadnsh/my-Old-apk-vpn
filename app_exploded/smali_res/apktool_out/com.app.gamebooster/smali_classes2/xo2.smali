.class public final Lxo2;
.super LtE1;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Lxo2;->b:I

    iput-object p1, p0, Lxo2;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onChanged()V
    .locals 2

    iget v0, p0, Lxo2;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lxo2;->c:Ljava/lang/Object;

    check-cast v0, LRQ1;

    invoke-virtual {v0}, LRQ1;->s()V

    return-void

    :pswitch_0
    iget-object v0, p0, Lxo2;->c:Ljava/lang/Object;

    check-cast v0, LGo2;

    const/4 v1, 0x1

    iput-boolean v1, v0, LGo2;->e:Z

    iget-object v0, v0, LGo2;->l:LuN1;

    iput-boolean v1, v0, LuN1;->l:Z

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onItemRangeChanged(II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LtE1;->onChanged()V

    return-void
.end method

.method public final onItemRangeChanged(IILjava/lang/Object;)V
    .locals 0

    .line 2
    invoke-virtual {p0}, LtE1;->onChanged()V

    return-void
.end method

.method public final onItemRangeInserted(II)V
    .locals 0

    invoke-virtual {p0}, LtE1;->onChanged()V

    return-void
.end method

.method public final onItemRangeMoved(III)V
    .locals 0

    invoke-virtual {p0}, LtE1;->onChanged()V

    return-void
.end method

.method public final onItemRangeRemoved(II)V
    .locals 0

    invoke-virtual {p0}, LtE1;->onChanged()V

    return-void
.end method
