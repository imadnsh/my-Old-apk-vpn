.class public final LUL;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPp2;


# instance fields
.field public final a:I

.field public final b:I

.field public c:I

.field public final d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(II)V
    .locals 1

    const/high16 v0, -0x80000000

    .line 1
    invoke-direct {p0, v0, p1, p2}, LUL;-><init>(III)V

    return-void
.end method

.method public constructor <init>(III)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-string v0, ""

    const/high16 v1, -0x80000000

    if-eq p1, v1, :cond_0

    const-string v2, "/"

    .line 4
    invoke-static {p1, v2}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, v0

    .line 5
    :goto_0
    iput-object p1, p0, LUL;->d:Ljava/lang/Object;

    .line 6
    iput p2, p0, LUL;->a:I

    .line 7
    iput p3, p0, LUL;->b:I

    .line 8
    iput v1, p0, LUL;->c:I

    .line 9
    iput-object v0, p0, LUL;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LMK;)V
    .locals 5

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p1, p0, LUL;->d:Ljava/lang/Object;

    .line 17
    iget-object v0, p1, LMK;->a:Ljava/lang/String;

    .line 18
    iget-char v1, p1, LMK;->b:C

    const/4 v2, 0x0

    const/4 v3, 0x6

    .line 19
    invoke-static {v0, v1, v2, v3}, Lx12;->H0(Ljava/lang/CharSequence;CII)I

    move-result v4

    iput v4, p0, LUL;->a:I

    .line 20
    invoke-static {v0, v1, v2, v3}, Lx12;->M0(Ljava/lang/CharSequence;CII)I

    move-result v0

    iput v0, p0, LUL;->b:I

    .line 21
    iget-object p1, p1, LMK;->c:Ljava/lang/String;

    .line 22
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    iput p1, p0, LUL;->c:I

    .line 23
    new-instance p1, Lsr2;

    const/16 v0, 0xc

    invoke-direct {p1, p0, v0}, Lsr2;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LUL;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Lwd;)LMd2;
    .locals 6

    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    iget v1, p0, LUL;->c:I

    const/4 v2, 0x0

    if-le v0, v1, :cond_0

    invoke-static {v2, v1}, Lfk0;->w0(II)LBx0;

    move-result-object v0

    const-string v1, "<this>"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "range"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v1, v0, Lzx0;->a:I

    iget v0, v0, Lzx0;->b:I

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    const-string v0, "substring(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    const-string v0, ""

    move v1, v2

    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v2, v3, :cond_3

    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v3

    add-int/lit8 v4, v1, 0x1

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget v3, p0, LUL;->a:I

    if-eq v4, v3, :cond_1

    add-int/lit8 v1, v1, 0x2

    iget v3, p0, LUL;->b:I

    if-ne v1, v3, :cond_2

    :cond_1
    invoke-static {v0}, Lvk;->p(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, LUL;->d:Ljava/lang/Object;

    check-cast v1, LMK;

    iget-char v1, v1, LMK;->b:C

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_2
    add-int/lit8 v2, v2, 0x1

    move v1, v4

    goto :goto_0

    :cond_3
    new-instance p1, LMd2;

    new-instance v1, Lwd;

    const/4 v2, 0x0

    const/4 v3, 0x6

    invoke-direct {v1, v3, v0, v2}, Lwd;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    iget-object v0, p0, LUL;->e:Ljava/lang/Object;

    check-cast v0, Lsr2;

    invoke-direct {p1, v1, v0}, LMd2;-><init>(Lwd;Lvd1;)V

    return-object p1
.end method

.method public b()V
    .locals 2

    iget v0, p0, LUL;->c:I

    const/high16 v1, -0x80000000

    if-ne v0, v1, :cond_0

    iget v0, p0, LUL;->a:I

    goto :goto_0

    :cond_0
    iget v1, p0, LUL;->b:I

    add-int/2addr v0, v1

    :goto_0
    iput v0, p0, LUL;->c:I

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LUL;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LUL;->c:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LUL;->e:Ljava/lang/Object;

    return-void
.end method

.method public c()V
    .locals 2

    iget v0, p0, LUL;->c:I

    const/high16 v1, -0x80000000

    if-eq v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "generateNewId() must be called before retrieving ids."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
