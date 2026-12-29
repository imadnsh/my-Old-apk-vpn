.class public final LBJ1;
.super LsJ0;
.source "SourceFile"


# static fields
.field public static final c:LBJ1;


# instance fields
.field public final synthetic b:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LBJ1;

    const-string v1, "Undefined intrinsics block and it is required"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LBJ1;-><init>(Ljava/lang/String;I)V

    sput-object v0, LBJ1;->c:LBJ1;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    iput p2, p0, LBJ1;->b:I

    invoke-direct {p0, p1}, LsJ0;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 8

    iget v0, p0, LBJ1;->b:I

    packed-switch v0, :pswitch_data_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Undefined measure and it is required"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    sget-object v1, Lt00;->a:Lt00;

    if-eqz v0, :cond_2

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v0, v2, :cond_1

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    move-object v2, p2

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    move v4, v3

    move v5, v4

    :goto_0
    if-ge v3, v2, :cond_0

    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LiX0;

    invoke-interface {v6, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object v6

    iget v7, v6, Leo1;->a:I

    invoke-static {v7, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    iget v7, v6, Leo1;->b:I

    invoke-static {v7, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    invoke-static {v4, p3, p4}, LtE;->g(IJ)I

    move-result p2

    invoke-static {v5, p3, p4}, LtE;->f(IJ)I

    move-result p3

    new-instance p4, Lh9;

    const/4 v2, 0x3

    invoke-direct {p4, v2, v0}, Lh9;-><init>(ILjava/util/ArrayList;)V

    invoke-interface {p1, p2, p3, v1, p4}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    goto :goto_1

    :cond_1
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LiX0;

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget v0, p2, Leo1;->a:I

    invoke-static {v0, p3, p4}, LtE;->g(IJ)I

    move-result v0

    iget v2, p2, Leo1;->b:I

    invoke-static {v2, p3, p4}, LtE;->f(IJ)I

    move-result p3

    new-instance p4, Lk8;

    const/4 v2, 0x6

    invoke-direct {p4, p2, v2}, Lk8;-><init>(Leo1;I)V

    invoke-interface {p1, v0, p3, v1, p4}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    goto :goto_1

    :cond_2
    invoke-static {p3, p4}, LqE;->j(J)I

    move-result p2

    invoke-static {p3, p4}, LqE;->i(J)I

    move-result p3

    sget-object p4, LLj1;->v:LLj1;

    invoke-interface {p1, p2, p3, v1, p4}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    :goto_1
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
