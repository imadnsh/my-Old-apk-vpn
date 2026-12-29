.class public abstract LgT1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Llm1;->o:Llm1;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LgT1;->a:LD02;

    return-void
.end method

.method public static final a(LXB;I)LAS1;
    .locals 6

    sget-object v0, LgT1;->a:LD02;

    check-cast p0, LfC;

    invoke-virtual {p0, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LfT1;

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :pswitch_0
    iget-object p0, p0, LfT1;->b:LSJ1;

    return-object p0

    :pswitch_1
    sget-object p0, LeM;->d:Lcl0;

    return-object p0

    :pswitch_2
    iget-object p0, p0, LfT1;->c:LSJ1;

    return-object p0

    :pswitch_3
    iget-object p0, p0, LfT1;->d:LSJ1;

    invoke-static {p0}, LgT1;->b(LSJ1;)LSJ1;

    move-result-object p0

    return-object p0

    :pswitch_4
    iget-object v0, p0, LfT1;->d:LSJ1;

    const-wide/16 p0, 0x0

    double-to-float p0, p0

    new-instance v1, LHV;

    invoke-direct {v1, p0}, LHV;-><init>(F)V

    new-instance v4, LHV;

    invoke-direct {v4, p0}, LHV;-><init>(F)V

    const/4 v5, 0x6

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, LSJ1;->a(LSJ1;LHV;LHV;LHV;LHV;I)LSJ1;

    move-result-object p0

    return-object p0

    :pswitch_5
    iget-object p0, p0, LfT1;->d:LSJ1;

    return-object p0

    :pswitch_6
    sget-object p0, LTJ1;->a:LSJ1;

    return-object p0

    :pswitch_7
    iget-object p0, p0, LfT1;->a:LSJ1;

    invoke-static {p0}, LgT1;->b(LSJ1;)LSJ1;

    move-result-object p0

    return-object p0

    :pswitch_8
    iget-object p0, p0, LfT1;->a:LSJ1;

    return-object p0

    :pswitch_9
    iget-object p0, p0, LfT1;->e:LSJ1;

    invoke-static {p0}, LgT1;->b(LSJ1;)LSJ1;

    move-result-object p0

    return-object p0

    :pswitch_a
    iget-object p0, p0, LfT1;->e:LSJ1;

    return-object p0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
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

.method public static final b(LSJ1;)LSJ1;
    .locals 7

    const-wide/16 v0, 0x0

    double-to-float v0, v0

    new-instance v5, LHV;

    invoke-direct {v5, v0}, LHV;-><init>(F)V

    new-instance v4, LHV;

    invoke-direct {v4, v0}, LHV;-><init>(F)V

    const/4 v3, 0x0

    const/4 v6, 0x3

    const/4 v2, 0x0

    move-object v1, p0

    invoke-static/range {v1 .. v6}, LSJ1;->a(LSJ1;LHV;LHV;LHV;LHV;I)LSJ1;

    move-result-object p0

    return-object p0
.end method
