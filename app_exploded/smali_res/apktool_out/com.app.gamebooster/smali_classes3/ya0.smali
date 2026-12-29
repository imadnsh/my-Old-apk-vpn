.class public final synthetic Lya0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:[I

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:[Leo1;

.field public final synthetic f:Lza0;

.field public final synthetic g:I

.field public final synthetic h:LbJ0;

.field public final synthetic i:[I


# direct methods
.method public synthetic constructor <init>([IIII[Leo1;Lza0;ILbJ0;[I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lya0;->a:[I

    iput p2, p0, Lya0;->b:I

    iput p3, p0, Lya0;->c:I

    iput p4, p0, Lya0;->d:I

    iput-object p5, p0, Lya0;->e:[Leo1;

    iput-object p6, p0, Lya0;->f:Lza0;

    iput p7, p0, Lya0;->g:I

    iput-object p8, p0, Lya0;->h:LbJ0;

    iput-object p9, p0, Lya0;->i:[I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, Ldo1;

    iget-object v0, p0, Lya0;->a:[I

    if-eqz v0, :cond_0

    iget v1, p0, Lya0;->b:I

    aget v0, v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget v1, p0, Lya0;->c:I

    move v2, v1

    :goto_1
    iget v3, p0, Lya0;->d:I

    if-ge v2, v3, :cond_4

    iget-object v3, p0, Lya0;->e:[Leo1;

    aget-object v3, v3, v2

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, Leo1;->t()Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, LeK1;

    if-eqz v5, :cond_1

    check-cast v4, LeK1;

    goto :goto_2

    :cond_1
    const/4 v4, 0x0

    :goto_2
    if-eqz v4, :cond_2

    iget-object v4, v4, LeK1;->c:LHP;

    if-nez v4, :cond_3

    :cond_2
    iget-object v4, p0, Lya0;->f:Lza0;

    iget-object v4, v4, Lza0;->d:LxH;

    :cond_3
    invoke-virtual {v3}, Leo1;->i0()I

    move-result v5

    iget v6, p0, Lya0;->g:I

    iget-object v7, p0, Lya0;->h:LbJ0;

    invoke-virtual {v4, v6, v5, v7}, LHP;->h(IILbJ0;)I

    move-result v4

    add-int/2addr v4, v0

    sub-int v5, v2, v1

    iget-object v6, p0, Lya0;->i:[I

    aget v5, v6, v5

    invoke-static {p1, v3, v5, v4}, Ldo1;->m(Ldo1;Leo1;II)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
