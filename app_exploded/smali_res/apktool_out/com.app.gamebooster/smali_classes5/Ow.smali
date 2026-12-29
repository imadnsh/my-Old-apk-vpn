.class public final LOw;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    iput p1, p0, LOw;->a:I

    packed-switch p1, :pswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 p1, 0x8

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->bitCount(I)I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    const/4 p1, 0x7

    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->highestOneBit(I)I

    move-result p1

    shl-int/2addr p1, v1

    :cond_0
    add-int/lit8 v0, p1, -0x1

    .line 5
    iput v0, p0, LOw;->d:I

    .line 6
    new-array p1, p1, [I

    iput-object p1, p0, LOw;->e:Ljava/lang/Object;

    return-void

    .line 7
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(IIILe92;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LOw;->a:I

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput p1, p0, LOw;->b:I

    .line 10
    iput p2, p0, LOw;->c:I

    .line 11
    iput p3, p0, LOw;->d:I

    .line 12
    iput-object p4, p0, LOw;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LOw;->a:I

    iput-object p1, p0, LOw;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 6

    iget-object v0, p0, LOw;->e:Ljava/lang/Object;

    check-cast v0, [I

    iget v1, p0, LOw;->c:I

    aput p1, v0, v1

    add-int/lit8 v1, v1, 0x1

    iget p1, p0, LOw;->d:I

    and-int/2addr p1, v1

    iput p1, p0, LOw;->c:I

    iget v1, p0, LOw;->b:I

    if-ne p1, v1, :cond_1

    array-length p1, v0

    sub-int v2, p1, v1

    shl-int/lit8 v3, p1, 0x1

    if-ltz v3, :cond_0

    new-array v4, v3, [I

    const/4 v5, 0x0

    invoke-static {v5, v1, p1, v0, v4}, Lli;->g0(III[I[I)V

    iget-object v0, p0, LOw;->e:Ljava/lang/Object;

    check-cast v0, [I

    iget v1, p0, LOw;->b:I

    invoke-static {v2, v5, v1, v0, v4}, Lli;->g0(III[I[I)V

    iput-object v4, p0, LOw;->e:Ljava/lang/Object;

    iput v5, p0, LOw;->b:I

    iput p1, p0, LOw;->c:I

    add-int/lit8 v3, v3, -0x1

    iput v3, p0, LOw;->d:I

    return-void

    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    const-string v0, "Max array capacity exceeded"

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    return-void
.end method

.method public b(I)LoP1;
    .locals 4

    new-instance v0, LoP1;

    iget-object v1, p0, LOw;->e:Ljava/lang/Object;

    check-cast v1, Le92;

    invoke-static {v1, p1}, Lrh0;->A(Le92;I)LIH1;

    move-result-object v1

    const-wide/16 v2, 0x1

    invoke-direct {v0, v1, p1, v2, v3}, LoP1;-><init>(LIH1;IJ)V

    return-object v0
.end method

.method public c()V
    .locals 4

    iget-object v0, p0, LOw;->e:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    iget v1, p0, LOw;->d:I

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v2

    iget v3, p0, LOw;->b:I

    sub-int/2addr v2, v3

    sub-int/2addr v1, v2

    sget-object v2, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v0, v1}, Landroid/view/View;->offsetTopAndBottom(I)V

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v1

    iget v2, p0, LOw;->c:I

    sub-int/2addr v1, v2

    rsub-int/lit8 v1, v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->offsetLeftAndRight(I)V

    return-void
.end method

.method public d()I
    .locals 2

    iget v0, p0, LOw;->d:I

    iget v1, p0, LOw;->c:I

    sub-int/2addr v0, v1

    return v0
.end method

.method public e(I)I
    .locals 2

    iget-object v0, p0, LOw;->e:Ljava/lang/Object;

    check-cast v0, Ljg1;

    iget-object v0, v0, Ljg1;->h:[I

    iget v1, p0, LOw;->c:I

    add-int/2addr v1, p1

    aget p1, v0, v1

    return p1
.end method

.method public f(I)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LOw;->e:Ljava/lang/Object;

    check-cast v0, Ljg1;

    iget-object v0, v0, Ljg1;->j:[Ljava/lang/Object;

    iget v1, p0, LOw;->d:I

    add-int/2addr v1, p1

    aget-object p1, v0, v1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget v0, p0, LOw;->a:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SelectionInfo(id=1, range=("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LOw;->b:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v2, 0x2d

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v3, p0, LOw;->e:Ljava/lang/Object;

    check-cast v3, Le92;

    invoke-static {v3, v1}, Lrh0;->A(Le92;I)LIH1;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x2c

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget v1, p0, LOw;->c:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {v3, v1}, Lrh0;->A(Le92;I)LIH1;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "), prevOffset="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LOw;->d:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_2
    const-string v0, ""

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
