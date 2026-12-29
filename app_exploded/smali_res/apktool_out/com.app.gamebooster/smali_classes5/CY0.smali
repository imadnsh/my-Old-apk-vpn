.class public final synthetic LCY0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LbA2;

.field public final synthetic c:Landroid/util/Pair;

.field public final synthetic d:LYP0;

.field public final synthetic e:LhY0;


# direct methods
.method public synthetic constructor <init>(LbA2;Landroid/util/Pair;LYP0;LhY0;I)V
    .locals 0

    iput p5, p0, LCY0;->a:I

    iput-object p1, p0, LCY0;->b:LbA2;

    iput-object p2, p0, LCY0;->c:Landroid/util/Pair;

    iput-object p3, p0, LCY0;->d:LYP0;

    iput-object p4, p0, LCY0;->e:LhY0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, LCY0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LCY0;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LGY0;

    iget-object v0, v0, LGY0;->h:LJ7;

    iget-object v1, p0, LCY0;->c:Landroid/util/Pair;

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, LrY0;

    check-cast v0, LWM;

    iget-object v3, p0, LCY0;->d:LYP0;

    iget-object v4, p0, LCY0;->e:LhY0;

    invoke-virtual {v0, v2, v1, v3, v4}, LWM;->C(ILrY0;LYP0;LhY0;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LCY0;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LGY0;

    iget-object v0, v0, LGY0;->h:LJ7;

    iget-object v1, p0, LCY0;->c:Landroid/util/Pair;

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, LrY0;

    check-cast v0, LWM;

    iget-object v3, p0, LCY0;->d:LYP0;

    iget-object v4, p0, LCY0;->e:LhY0;

    invoke-virtual {v0, v2, v1, v3, v4}, LWM;->w(ILrY0;LYP0;LhY0;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LCY0;->b:LbA2;

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LGY0;

    iget-object v0, v0, LGY0;->h:LJ7;

    iget-object v1, p0, LCY0;->c:Landroid/util/Pair;

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, LrY0;

    check-cast v0, LWM;

    iget-object v3, p0, LCY0;->d:LYP0;

    iget-object v4, p0, LCY0;->e:LhY0;

    invoke-virtual {v0, v2, v1, v3, v4}, LWM;->z(ILrY0;LYP0;LhY0;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
