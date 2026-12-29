.class public abstract Lvl2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LAd1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LAd1;

    sget-object v1, Lud1;->a:Ltd1;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, LAd1;-><init>(Lvd1;II)V

    sput-object v0, Lvl2;->a:LAd1;

    return-void
.end method

.method public static final a(LPp2;Lwd;)LMd2;
    .locals 8

    invoke-interface {p0, p1}, LPp2;->a(Lwd;)LMd2;

    move-result-object p0

    iget-object v0, p1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    iget-object v1, p0, LMd2;->a:Lwd;

    iget-object p0, p0, LMd2;->b:Lvd1;

    iget-object v2, v1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v3, 0x64

    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    move-result v4

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    if-ge v6, v4, :cond_0

    invoke-interface {p0, v6}, Lvd1;->N(I)I

    move-result v7

    invoke-static {v7, v2, v6}, Lvl2;->b(III)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_0
    invoke-interface {p0, v0}, Lvd1;->N(I)I

    move-result v4

    invoke-static {v4, v2, v0}, Lvl2;->b(III)V

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    :goto_1
    if-ge v5, v3, :cond_1

    invoke-interface {p0, v5}, Lvd1;->A(I)I

    move-result v4

    invoke-static {v4, v0, v5}, Lvl2;->c(III)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_1
    invoke-interface {p0, v2}, Lvd1;->A(I)I

    move-result v3

    invoke-static {v3, v0, v2}, Lvl2;->c(III)V

    new-instance v0, LMd2;

    new-instance v2, LAd1;

    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    iget-object v3, v1, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    invoke-direct {v2, p0, p1, v3}, LAd1;-><init>(Lvd1;II)V

    invoke-direct {v0, v1, v2}, LMd2;-><init>(Lwd;Lvd1;)V

    return-object v0
.end method

.method public static final b(III)V
    .locals 3

    const/4 v0, 0x0

    if-ltz p0, :cond_0

    if-gt p0, p1, :cond_0

    const/4 v0, 0x1

    :cond_0
    if-nez v0, :cond_1

    const-string v0, " -> "

    const-string v1, " is not in range of transformed text [0, "

    const-string v2, "OffsetMapping.originalToTransformed returned invalid mapping: "

    invoke-static {p2, v2, p0, v0, v1}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 p1, 0x5d

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lvw0;->c(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public static final c(III)V
    .locals 3

    const/4 v0, 0x0

    if-ltz p0, :cond_0

    if-gt p0, p1, :cond_0

    const/4 v0, 0x1

    :cond_0
    if-nez v0, :cond_1

    const-string v0, " -> "

    const-string v1, " is not in range of original text [0, "

    const-string v2, "OffsetMapping.transformedToOriginal returned invalid mapping: "

    invoke-static {p2, v2, p0, v0, v1}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 p1, 0x5d

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lvw0;->c(Ljava/lang/String;)V

    :cond_1
    return-void
.end method
