.class public final Loi;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LpQ1;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x7

    iput v0, p0, Loi;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Loi;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Loi;->a:I

    iput-object p1, p0, Loi;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function2;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Loi;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    check-cast p1, LhI1;

    iput-object p1, p0, Loi;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Loi;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    new-instance v1, LDl2;

    invoke-direct {v1, p2, p1}, LDl2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 3

    iget v0, p0, Loi;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Loi;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/ViewGroup;

    new-instance v1, Li1;

    const/16 v2, 0xa

    invoke-direct {v1, v0, v2}, Li1;-><init>(Ljava/lang/Object;I)V

    return-object v1

    :pswitch_0
    iget-object v0, p0, Loi;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    return-object v0

    :pswitch_1
    new-instance v0, LHO0;

    iget-object v1, p0, Loi;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/CharSequence;

    invoke-direct {v0, v1}, LHO0;-><init>(Ljava/lang/CharSequence;)V

    return-object v0

    :pswitch_2
    new-instance v0, LwQ1;

    iget-object v1, p0, Loi;->b:Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LwQ1;-><init>(Ljava/lang/Object;I)V

    return-object v0

    :pswitch_3
    iget-object v0, p0, Loi;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/Iterator;

    return-object v0

    :pswitch_4
    iget-object v0, p0, Loi;->b:Ljava/lang/Object;

    check-cast v0, LhI1;

    invoke-static {v0}, Lbz0;->N(Lkotlin/jvm/functions/Function2;)LqQ1;

    move-result-object v0

    return-object v0

    :pswitch_5
    new-instance v0, LIO0;

    invoke-direct {v0, p0}, LIO0;-><init>(Loi;)V

    return-object v0

    :pswitch_6
    iget-object v0, p0, Loi;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    return-object v0

    :pswitch_7
    iget-object v0, p0, Loi;->b:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
