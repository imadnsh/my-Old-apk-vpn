.class public final Lks;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field public final synthetic a:I

.field public b:I

.field public final c:I

.field public final synthetic d:Ljava/lang/Iterable;


# direct methods
.method public constructor <init>(LOP0;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lks;->a:I

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lks;->d:Ljava/lang/Iterable;

    const/4 v0, 0x0

    .line 14
    iput v0, p0, Lks;->b:I

    .line 15
    iget-object p1, p1, LOP0;->b:[B

    array-length p1, p1

    .line 16
    iput p1, p0, Lks;->c:I

    return-void
.end method

.method public constructor <init>(Lqs;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lks;->a:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, Lks;->d:Ljava/lang/Iterable;

    .line 11
    iput v0, p0, Lks;->b:I

    .line 12
    invoke-virtual {p1}, Lqs;->size()I

    move-result p1

    iput p1, p0, Lks;->c:I

    return-void
.end method

.method public constructor <init>(Lrs;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lks;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lks;->d:Ljava/lang/Iterable;

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lks;->b:I

    .line 4
    invoke-virtual {p1}, Lus;->size()I

    move-result p1

    iput p1, p0, Lks;->c:I

    return-void
.end method

.method public constructor <init>(Lss;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lks;->a:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lks;->d:Ljava/lang/Iterable;

    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lks;->b:I

    .line 8
    invoke-virtual {p1}, Lss;->size()I

    move-result p1

    iput p1, p0, Lks;->c:I

    return-void
.end method


# virtual methods
.method public a()B
    .locals 3

    :try_start_0
    iget-object v0, p0, Lks;->d:Ljava/lang/Iterable;

    check-cast v0, LOP0;

    iget-object v0, v0, LOP0;->b:[B

    iget v1, p0, Lks;->b:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lks;->b:I

    aget-byte v0, v0, v1
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/util/NoSuchElementException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final hasNext()Z
    .locals 2

    iget v0, p0, Lks;->a:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, Lks;->b:I

    iget v1, p0, Lks;->c:I

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    :pswitch_0
    iget v0, p0, Lks;->b:I

    iget v1, p0, Lks;->c:I

    if-ge v0, v1, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    return v0

    :pswitch_1
    iget v0, p0, Lks;->b:I

    iget v1, p0, Lks;->c:I

    if-ge v0, v1, :cond_2

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    return v0

    :pswitch_2
    iget v0, p0, Lks;->b:I

    iget v1, p0, Lks;->c:I

    if-ge v0, v1, :cond_3

    const/4 v0, 0x1

    goto :goto_3

    :cond_3
    const/4 v0, 0x0

    :goto_3
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lks;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, Lks;->a()B

    move-result v0

    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget v0, p0, Lks;->b:I

    iget v1, p0, Lks;->c:I

    if-ge v0, v1, :cond_0

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Lks;->b:I

    iget-object v1, p0, Lks;->d:Ljava/lang/Iterable;

    check-cast v1, Lss;

    invoke-virtual {v1, v0}, Lss;->k(I)B

    move-result v0

    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_1
    iget v0, p0, Lks;->b:I

    iget v1, p0, Lks;->c:I

    if-ge v0, v1, :cond_1

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Lks;->b:I

    iget-object v1, p0, Lks;->d:Ljava/lang/Iterable;

    check-cast v1, Lrs;

    invoke-virtual {v1, v0}, Lus;->l(I)B

    move-result v0

    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_2
    iget v0, p0, Lks;->b:I

    iget v1, p0, Lks;->c:I

    if-ge v0, v1, :cond_2

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Lks;->b:I

    iget-object v1, p0, Lks;->d:Ljava/lang/Iterable;

    check-cast v1, Lqs;

    invoke-virtual {v1, v0}, Lqs;->j(I)B

    move-result v0

    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    return-object v0

    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final remove()V
    .locals 1

    iget v0, p0, Lks;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_2
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
