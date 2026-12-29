.class public final Lar;
.super Lm1;
.source "SourceFile"


# instance fields
.field public final synthetic c:I

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lar;->c:I

    .line 3
    invoke-direct {p0, p2, v0}, Lm1;-><init>(II)V

    iput-object p1, p0, Lar;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>([Ljava/lang/Object;II)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lar;->c:I

    .line 1
    invoke-direct {p0, p2, p3}, Lm1;-><init>(II)V

    .line 2
    iput-object p1, p0, Lar;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final next()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lar;->c:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, Lm1;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lm1;->a:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lm1;->a:I

    iget-object v0, p0, Lar;->d:Ljava/lang/Object;

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_0
    invoke-virtual {p0}, Lm1;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lar;->d:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    iget v1, p0, Lm1;->a:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lm1;->a:I

    aget-object v0, v0, v1

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final previous()Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lar;->c:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, Lm1;->hasPrevious()Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lm1;->a:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lm1;->a:I

    iget-object v0, p0, Lar;->d:Ljava/lang/Object;

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_0
    invoke-virtual {p0}, Lm1;->hasPrevious()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lar;->d:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    iget v1, p0, Lm1;->a:I

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Lm1;->a:I

    aget-object v0, v0, v1

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
