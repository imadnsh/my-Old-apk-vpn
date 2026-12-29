.class public final synthetic LBY0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LbA2;

.field public final synthetic c:Landroid/util/Pair;


# direct methods
.method public synthetic constructor <init>(LbA2;Landroid/util/Pair;I)V
    .locals 0

    iput p3, p0, LBY0;->a:I

    iput-object p1, p0, LBY0;->b:LbA2;

    iput-object p2, p0, LBY0;->c:Landroid/util/Pair;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LBY0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LBY0;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LGY0;

    iget-object v0, v0, LGY0;->h:LJ7;

    iget-object v1, p0, LBY0;->c:Landroid/util/Pair;

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, LrY0;

    check-cast v0, LWM;

    invoke-virtual {v0, v2, v1}, LWM;->j(ILrY0;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LBY0;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LGY0;

    iget-object v0, v0, LGY0;->h:LJ7;

    iget-object v1, p0, LBY0;->c:Landroid/util/Pair;

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, LrY0;

    check-cast v0, LWM;

    invoke-virtual {v0, v2, v1}, LWM;->H(ILrY0;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LBY0;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LGY0;

    iget-object v0, v0, LGY0;->h:LJ7;

    iget-object v1, p0, LBY0;->c:Landroid/util/Pair;

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, LrY0;

    check-cast v0, LWM;

    invoke-virtual {v0, v2, v1}, LWM;->l(ILrY0;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
