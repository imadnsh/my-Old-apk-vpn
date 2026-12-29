.class public final LoF;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LlX1;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LlX1;

    invoke-direct {v0}, LlX1;-><init>()V

    iput-object v0, p0, LoF;->a:LlX1;

    return-void
.end method

.method public static b(LoF;Lkotlin/jvm/functions/Function2;LwB;Lte0;I)V
    .locals 1

    and-int/lit8 p4, p4, 0x8

    if-eqz p4, :cond_0

    const/4 p2, 0x0

    :cond_0
    iget-object p4, p0, LoF;->a:LlX1;

    new-instance v0, LFL0;

    invoke-direct {v0, p1, p0, p2, p3}, LFL0;-><init>(Lkotlin/jvm/functions/Function2;LoF;LHe0;Lte0;)V

    new-instance p0, LwB;

    const/4 p1, 0x1

    const p2, -0x6aa64e33

    invoke-direct {p0, v0, p1, p2}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {p4, p0}, LlX1;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public final a(LnF;LXB;I)V
    .locals 6

    check-cast p2, LfC;

    const v0, -0x2f9828e7

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p2, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr v0, v1

    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    const/4 v3, 0x0

    if-eq v1, v2, :cond_2

    const/4 v1, 0x1

    goto :goto_2

    :cond_2
    move v1, v3

    :goto_2
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p2, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v1, p0, LoF;->a:LlX1;

    invoke-virtual {v1}, LlX1;->size()I

    move-result v2

    :goto_3
    if-ge v3, v2, :cond_4

    invoke-virtual {v1, v3}, LlX1;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LHe0;

    and-int/lit8 v5, v0, 0xe

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v4, p1, p2, v5}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :cond_3
    invoke-virtual {p2}, LfC;->R()V

    :cond_4
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_5

    new-instance v0, Lhq;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p1, p3, v1}, Lhq;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_5
    return-void
.end method
