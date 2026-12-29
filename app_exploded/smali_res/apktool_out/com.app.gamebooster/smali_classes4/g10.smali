.class public final Lg10;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lo10;

.field public final synthetic k:LP30;


# direct methods
.method public synthetic constructor <init>(Lo10;LP30;I)V
    .locals 0

    iput p3, p0, Lg10;->i:I

    iput-object p1, p0, Lg10;->j:Lo10;

    iput-object p2, p0, Lg10;->k:LP30;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lg10;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ld10;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_1

    const/4 v0, 0x2

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lg10;->k:LP30;

    iget-object p1, p1, LP30;->a:Lee2;

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    :goto_0
    const/high16 p1, 0x3f800000    # 1.0f

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, LXd2;

    sget-object v0, Ld10;->a:Ld10;

    sget-object v1, Ld10;->b:Ld10;

    invoke-interface {p1, v0, v1}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p1, Lj10;->b:LMY1;

    goto :goto_1

    :cond_2
    sget-object v0, Ld10;->c:Ld10;

    invoke-interface {p1, v1, v0}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Lg10;->k:LP30;

    iget-object p1, p1, LP30;->a:Lee2;

    sget-object p1, Lj10;->b:LMY1;

    goto :goto_1

    :cond_3
    sget-object p1, Lj10;->b:LMY1;

    :goto_1
    return-object p1

    :pswitch_1
    check-cast p1, Ld10;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    const/high16 v0, 0x3f800000    # 1.0f

    if-eqz p1, :cond_5

    const/4 v1, 0x1

    if-eq p1, v1, :cond_6

    const/4 v1, 0x2

    if-ne p1, v1, :cond_4

    iget-object p1, p0, Lg10;->k:LP30;

    iget-object p1, p1, LP30;->a:Lee2;

    iget-object p1, p1, Lee2;->a:LJ50;

    if-eqz p1, :cond_6

    iget v0, p1, LJ50;->a:F

    goto :goto_2

    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_5
    iget-object p1, p0, Lg10;->j:Lo10;

    iget-object p1, p1, Lo10;->a:Lee2;

    iget-object p1, p1, Lee2;->a:LJ50;

    if-eqz p1, :cond_6

    iget v0, p1, LJ50;->a:F

    :cond_6
    :goto_2
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, LXd2;

    sget-object v0, Ld10;->a:Ld10;

    sget-object v1, Ld10;->b:Ld10;

    invoke-interface {p1, v0, v1}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object p1, p0, Lg10;->j:Lo10;

    iget-object p1, p1, Lo10;->a:Lee2;

    iget-object p1, p1, Lee2;->a:LJ50;

    if-eqz p1, :cond_7

    iget-object p1, p1, LJ50;->b:Lf80;

    if-nez p1, :cond_b

    :cond_7
    sget-object p1, Lj10;->b:LMY1;

    goto :goto_3

    :cond_8
    sget-object v0, Ld10;->c:Ld10;

    invoke-interface {p1, v1, v0}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result p1

    if-eqz p1, :cond_a

    iget-object p1, p0, Lg10;->k:LP30;

    iget-object p1, p1, LP30;->a:Lee2;

    iget-object p1, p1, Lee2;->a:LJ50;

    if-eqz p1, :cond_9

    iget-object p1, p1, LJ50;->b:Lf80;

    if-nez p1, :cond_b

    :cond_9
    sget-object p1, Lj10;->b:LMY1;

    goto :goto_3

    :cond_a
    sget-object p1, Lj10;->b:LMY1;

    :cond_b
    :goto_3
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
