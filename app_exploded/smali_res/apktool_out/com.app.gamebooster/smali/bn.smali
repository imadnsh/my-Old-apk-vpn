.class public final Lbn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln72;


# instance fields
.field public final a:LwB;

.field public final b:Lg41;

.field public final c:LOl1;


# direct methods
.method public constructor <init>(LwB;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbn;->a:LwB;

    new-instance p1, Lg41;

    invoke-direct {p1}, Lg41;-><init>()V

    iput-object p1, p0, Lbn;->b:Lg41;

    const/4 p1, 0x0

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lbn;->c:LOl1;

    return-void
.end method


# virtual methods
.method public final a(Lc72;LP32;)Ljava/lang/Object;
    .locals 4

    new-instance v0, LZm;

    invoke-direct {v0, p1}, LZm;-><init>(Lc72;)V

    new-instance p1, Lan;

    const/4 v1, 0x0

    invoke-direct {p1, p0, v0, v1}, Lan;-><init>(Lbn;LZm;LyF;)V

    sget-object v0, LZ31;->a:LZ31;

    iget-object v2, p0, Lbn;->b:Lg41;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Ld41;

    invoke-direct {v3, v0, v2, p1, v1}, Ld41;-><init>(LZ31;Lg41;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v3, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final b(Lte0;LXB;I)V
    .locals 6

    move-object v4, p2

    check-cast v4, LfC;

    const p2, 0x2b25d11e

    invoke-virtual {v4, p2}, LfC;->a0(I)LfC;

    invoke-virtual {v4, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/16 p2, 0x20

    goto :goto_0

    :cond_0
    const/16 p2, 0x10

    :goto_0
    or-int/2addr p2, p3

    and-int/lit8 v0, p2, 0x13

    const/16 v1, 0x12

    const/4 v2, 0x1

    if-eq v0, v1, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    and-int/2addr p2, v2

    invoke-virtual {v4, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p2, p0, Lbn;->c:LOl1;

    invoke-virtual {p2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p2

    move-object v1, p2

    check-cast v1, LZm;

    if-nez v1, :cond_2

    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_4

    new-instance v0, LYm;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p3, v1}, LYm;-><init>(Lbn;Lte0;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    return-void

    :cond_2
    iget-object v2, v1, LZm;->a:Lc72;

    const/16 p2, 0x180

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iget-object v0, p0, Lbn;->a:LwB;

    move-object v3, p1

    invoke-virtual/range {v0 .. v5}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_3
    move-object v3, p1

    invoke-virtual {v4}, LfC;->R()V

    :goto_2
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_4

    new-instance p2, LYm;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v3, p3, v0}, LYm;-><init>(Lbn;Lte0;II)V

    iput-object p2, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_4
    return-void
.end method
