.class public abstract Lsh2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Llm1;->r:Llm1;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, Lsh2;->a:LD02;

    return-void
.end method

.method public static final a(LXB;I)LF92;
    .locals 1

    sget-object v0, Lsh2;->a:LD02;

    check-cast p0, LfC;

    invoke-virtual {p0, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lrh2;

    invoke-static {p1}, LLz;->A(I)I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :pswitch_0
    iget-object p0, p0, Lrh2;->i:LF92;

    return-object p0

    :pswitch_1
    iget-object p0, p0, Lrh2;->h:LF92;

    return-object p0

    :pswitch_2
    iget-object p0, p0, Lrh2;->g:LF92;

    return-object p0

    :pswitch_3
    iget-object p0, p0, Lrh2;->o:LF92;

    return-object p0

    :pswitch_4
    iget-object p0, p0, Lrh2;->n:LF92;

    return-object p0

    :pswitch_5
    iget-object p0, p0, Lrh2;->m:LF92;

    return-object p0

    :pswitch_6
    iget-object p0, p0, Lrh2;->f:LF92;

    return-object p0

    :pswitch_7
    iget-object p0, p0, Lrh2;->e:LF92;

    return-object p0

    :pswitch_8
    iget-object p0, p0, Lrh2;->d:LF92;

    return-object p0

    :pswitch_9
    iget-object p0, p0, Lrh2;->c:LF92;

    return-object p0

    :pswitch_a
    iget-object p0, p0, Lrh2;->b:LF92;

    return-object p0

    :pswitch_b
    iget-object p0, p0, Lrh2;->a:LF92;

    return-object p0

    :pswitch_c
    iget-object p0, p0, Lrh2;->l:LF92;

    return-object p0

    :pswitch_d
    iget-object p0, p0, Lrh2;->k:LF92;

    return-object p0

    :pswitch_e
    iget-object p0, p0, Lrh2;->j:LF92;

    return-object p0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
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
