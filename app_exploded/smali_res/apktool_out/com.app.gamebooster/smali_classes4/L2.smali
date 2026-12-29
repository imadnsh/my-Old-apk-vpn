.class public final LL2;
.super LJ2;
.source "SourceFile"


# static fields
.field public static d:LL2;

.field public static final e:LIH1;

.field public static final f:LIH1;


# instance fields
.field public c:Le92;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LIH1;->b:LIH1;

    sput-object v0, LL2;->e:LIH1;

    sget-object v0, LIH1;->a:LIH1;

    sput-object v0, LL2;->f:LIH1;

    return-void
.end method


# virtual methods
.method public final e(I)[I
    .locals 5

    invoke-virtual {p0}, LJ2;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    if-gtz v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {p0}, LJ2;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lt p1, v0, :cond_1

    return-object v1

    :cond_1
    sget-object v0, LL2;->e:LIH1;

    const-string v2, "layoutResult"

    if-gez p1, :cond_3

    iget-object p1, p0, LL2;->c:Le92;

    if-eqz p1, :cond_2

    const/4 v3, 0x0

    iget-object p1, p1, Le92;->b:LS21;

    invoke-virtual {p1, v3}, LS21;->d(I)I

    move-result p1

    goto :goto_0

    :cond_2
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_3
    iget-object v3, p0, LL2;->c:Le92;

    if-eqz v3, :cond_7

    iget-object v3, v3, Le92;->b:LS21;

    invoke-virtual {v3, p1}, LS21;->d(I)I

    move-result v3

    invoke-virtual {p0, v3, v0}, LL2;->m(ILIH1;)I

    move-result v4

    if-ne v4, p1, :cond_4

    move p1, v3

    goto :goto_0

    :cond_4
    add-int/lit8 p1, v3, 0x1

    :goto_0
    iget-object v3, p0, LL2;->c:Le92;

    if-eqz v3, :cond_6

    iget-object v2, v3, Le92;->b:LS21;

    iget v2, v2, LS21;->f:I

    if-lt p1, v2, :cond_5

    return-object v1

    :cond_5
    invoke-virtual {p0, p1, v0}, LL2;->m(ILIH1;)I

    move-result v0

    sget-object v1, LL2;->f:LIH1;

    invoke-virtual {p0, p1, v1}, LL2;->m(ILIH1;)I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {p0, v0, p1}, LJ2;->h(II)[I

    move-result-object p1

    return-object p1

    :cond_6
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_7
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public final k(I)[I
    .locals 4

    invoke-virtual {p0}, LJ2;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    if-gtz v0, :cond_0

    return-object v1

    :cond_0
    if-gtz p1, :cond_1

    return-object v1

    :cond_1
    invoke-virtual {p0}, LJ2;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    sget-object v2, LL2;->f:LIH1;

    const-string v3, "layoutResult"

    if-le p1, v0, :cond_3

    iget-object p1, p0, LL2;->c:Le92;

    if-eqz p1, :cond_2

    invoke-virtual {p0}, LJ2;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    iget-object p1, p1, Le92;->b:LS21;

    invoke-virtual {p1, v0}, LS21;->d(I)I

    move-result p1

    goto :goto_0

    :cond_2
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_3
    iget-object v0, p0, LL2;->c:Le92;

    if-eqz v0, :cond_6

    iget-object v0, v0, Le92;->b:LS21;

    invoke-virtual {v0, p1}, LS21;->d(I)I

    move-result v0

    invoke-virtual {p0, v0, v2}, LL2;->m(ILIH1;)I

    move-result v3

    add-int/lit8 v3, v3, 0x1

    if-ne v3, p1, :cond_4

    move p1, v0

    goto :goto_0

    :cond_4
    add-int/lit8 p1, v0, -0x1

    :goto_0
    if-gez p1, :cond_5

    return-object v1

    :cond_5
    sget-object v0, LL2;->e:LIH1;

    invoke-virtual {p0, p1, v0}, LL2;->m(ILIH1;)I

    move-result v0

    invoke-virtual {p0, p1, v2}, LL2;->m(ILIH1;)I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {p0, v0, p1}, LJ2;->h(II)[I

    move-result-object p1

    return-object p1

    :cond_6
    invoke-static {v3}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public final m(ILIH1;)I
    .locals 4

    iget-object v0, p0, LL2;->c:Le92;

    const/4 v1, 0x0

    const-string v2, "layoutResult"

    if-eqz v0, :cond_4

    invoke-virtual {v0, p1}, Le92;->g(I)I

    move-result v0

    iget-object v3, p0, LL2;->c:Le92;

    if-eqz v3, :cond_3

    invoke-virtual {v3, v0}, Le92;->h(I)LIH1;

    move-result-object v0

    if-eq p2, v0, :cond_1

    iget-object p2, p0, LL2;->c:Le92;

    if-eqz p2, :cond_0

    invoke-virtual {p2, p1}, Le92;->g(I)I

    move-result p1

    return p1

    :cond_0
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget-object p2, p0, LL2;->c:Le92;

    if-eqz p2, :cond_2

    const/4 v0, 0x0

    iget-object p2, p2, Le92;->b:LS21;

    invoke-virtual {p2, p1, v0}, LS21;->c(IZ)I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    return p1

    :cond_2
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_3
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_4
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method
