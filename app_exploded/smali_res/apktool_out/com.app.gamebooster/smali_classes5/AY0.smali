.class public final synthetic LAY0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LbA2;

.field public final synthetic c:Landroid/util/Pair;

.field public final synthetic d:LhY0;


# direct methods
.method public synthetic constructor <init>(LbA2;Landroid/util/Pair;LhY0;I)V
    .locals 0

    iput p4, p0, LAY0;->a:I

    iput-object p1, p0, LAY0;->b:LbA2;

    iput-object p2, p0, LAY0;->c:Landroid/util/Pair;

    iput-object p3, p0, LAY0;->d:LhY0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, LAY0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LAY0;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LGY0;

    iget-object v0, v0, LGY0;->h:LJ7;

    iget-object v1, p0, LAY0;->c:Landroid/util/Pair;

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, LrY0;

    check-cast v0, LWM;

    iget-object v3, p0, LAY0;->d:LhY0;

    invoke-virtual {v0, v2, v1, v3}, LWM;->v(ILrY0;LhY0;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LAY0;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LGY0;

    iget-object v0, v0, LGY0;->h:LJ7;

    iget-object v1, p0, LAY0;->c:Landroid/util/Pair;

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, LrY0;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LrY0;

    check-cast v0, LWM;

    iget-object v3, p0, LAY0;->d:LhY0;

    invoke-virtual {v0, v2, v1, v3}, LWM;->d(ILrY0;LhY0;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
