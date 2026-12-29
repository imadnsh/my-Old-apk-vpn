.class public final LTA1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LsI1;
.implements LIu0;
.implements LKQ1;
.implements LW01;
.implements LGG;
.implements LcF;
.implements Lgy0;
.implements LwH1;
.implements Lt40;
.implements LG50;


# static fields
.field public static final b:LTA1;

.field public static final c:LTA1;

.field public static final d:LTA1;

.field public static final e:LTA1;

.field public static final f:LTA1;

.field public static final g:LTA1;

.field public static final h:LqP1;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LTA1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    sput-object v0, LTA1;->b:LTA1;

    new-instance v0, LTA1;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    sput-object v0, LTA1;->c:LTA1;

    new-instance v0, LTA1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    sput-object v0, LTA1;->d:LTA1;

    new-instance v0, LTA1;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    sput-object v0, LTA1;->e:LTA1;

    new-instance v0, LTA1;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    sput-object v0, LTA1;->f:LTA1;

    new-instance v0, LTA1;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    sput-object v0, LTA1;->g:LTA1;

    new-instance v0, LqP1;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, LqP1;-><init>(I)V

    sput-object v0, LTA1;->h:LqP1;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LTA1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final d(I)Ljava/lang/String;
    .locals 1

    sget-object v0, Lxs;->c:Lv42;

    const v0, 0x7fffffff

    if-ne p0, v0, :cond_0

    const-string p0, ""

    return-object p0

    :cond_0
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static varargs f([Ljava/lang/String;)[Ljava/lang/String;
    .locals 7

    new-instance v0, Ljava/util/ArrayList;

    array-length v1, p0

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    array-length v1, p0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v4, p0, v3

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "<init>("

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ")V"

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    new-array p0, v2, [Ljava/lang/String;

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/lang/String;

    return-object p0
.end method

.method public static g(LAN;)LAN;
    .locals 2

    :try_start_0
    invoke-static {p0}, LAN;->C(LAN;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, LYy;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYy;

    check-cast v0, LBN;

    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v1, v0, LBN;->d:LAN;

    invoke-static {v1}, LAN;->g(LAN;)LAN;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-virtual {p0}, LAN;->close()V

    return-object v1

    :catchall_0
    move-exception v1

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception v0

    goto :goto_0

    :cond_0
    invoke-static {p0}, LAN;->h(LAN;)V

    const/4 p0, 0x0

    return-object p0

    :goto_0
    invoke-static {p0}, LAN;->h(LAN;)V

    throw v0
.end method

.method public static h(Ljava/lang/String;)LKD0;
    .locals 8

    const-string v0, "representation"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v1

    invoke-static {}, LnD0;->values()[LnD0;

    move-result-object v2

    array-length v3, v2

    move v4, v0

    :goto_0
    const/4 v5, 0x0

    if-ge v4, v3, :cond_1

    aget-object v6, v2, v4

    invoke-virtual {v6}, LnD0;->c()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7, v0}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-ne v7, v1, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    move-object v6, v5

    :goto_1
    if-eqz v6, :cond_2

    new-instance p0, LJD0;

    invoke-direct {p0, v6}, LJD0;-><init>(LnD0;)V

    return-object p0

    :cond_2
    const/16 v0, 0x56

    if-eq v1, v0, :cond_5

    const/16 v0, 0x5b

    const-string v2, "substring(...)"

    const/4 v3, 0x1

    if-eq v1, v0, :cond_4

    const/16 v0, 0x4c

    if-ne v1, v0, :cond_3

    const/16 v0, 0x3b

    invoke-static {p0, v0}, Lx12;->D0(Ljava/lang/String;C)Z

    move-result v0

    :cond_3
    new-instance v0, LID0;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    sub-int/2addr v1, v3

    invoke-virtual {p0, v3, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, p0}, LID0;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_4
    new-instance v0, LHD0;

    invoke-virtual {p0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LTA1;->h(Ljava/lang/String;)LKD0;

    move-result-object p0

    invoke-direct {v0, p0}, LHD0;-><init>(LKD0;)V

    return-object v0

    :cond_5
    new-instance p0, LJD0;

    invoke-direct {p0, v5}, LJD0;-><init>(LnD0;)V

    return-object p0
.end method

.method public static i(Ljava/lang/String;)LID0;
    .locals 1

    const-string v0, "internalName"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LID0;

    invoke-direct {v0, p0}, LID0;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public static j(Ljava/lang/String;)Lxs;
    .locals 8

    const-string v0, "get(...)"

    const/4 v1, 0x0

    if-nez p0, :cond_0

    return-object v1

    :cond_0
    const/4 v2, 0x1

    :try_start_0
    sget-object v3, Lxs;->c:Lv42;

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v3

    const-string v4, "getValue(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/util/regex/Pattern;

    invoke-virtual {v3, p0}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;)[Ljava/lang/String;

    move-result-object v3

    array-length v4, v3

    const/4 v5, 0x4

    const/4 v6, 0x0

    if-ne v4, v5, :cond_1

    move v4, v2

    goto :goto_0

    :cond_1
    move v4, v6

    :goto_0
    if-eqz v4, :cond_8

    aget-object v4, v3, v6

    const-string v5, "bytes"

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7

    aget-object v4, v3, v2

    invoke-static {v4, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4

    const/4 v5, 0x2

    aget-object v5, v3, v5

    invoke-static {v5, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v5

    const/4 v7, 0x3

    aget-object v3, v3, v7

    invoke-static {v3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    if-le v5, v4, :cond_2

    move v3, v2

    goto :goto_1

    :cond_2
    move v3, v6

    :goto_1
    if-eqz v3, :cond_6

    if-le v0, v5, :cond_3

    move v6, v2

    :cond_3
    if-eqz v6, :cond_5

    sub-int/2addr v0, v2

    if-ge v5, v0, :cond_4

    new-instance v0, Lxs;

    invoke-direct {v0, v4, v5}, Lxs;-><init>(II)V

    return-object v0

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_4
    new-instance v0, Lxs;

    const v3, 0x7fffffff

    invoke-direct {v0, v4, v3}, Lxs;-><init>(II)V

    return-object v0

    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_2
    new-instance v3, Ljava/lang/IllegalArgumentException;

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    const-string v2, "Invalid Content-Range header value: \"%s\""

    invoke-static {v1, v2, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v3, p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v3
.end method

.method public static varargs k(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/LinkedHashSet;
    .locals 6

    const-string v0, "internalName"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signatures"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, p1, v2

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v5, 0x2e

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public static varargs l(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/LinkedHashSet;
    .locals 1

    const-string v0, "signatures"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "java/lang/"

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    array-length v0, p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    invoke-static {p0, p1}, LTA1;->k(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/LinkedHashSet;

    move-result-object p0

    return-object p0
.end method

.method public static varargs m(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/LinkedHashSet;
    .locals 1

    const-string v0, "java/util/"

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    array-length v0, p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    invoke-static {p0, p1}, LTA1;->k(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/LinkedHashSet;

    move-result-object p0

    return-object p0
.end method

.method public static n(Llk2;Z)LzQ;
    .locals 6

    const-string v0, "type"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, LzQ;

    if-eqz v0, :cond_0

    check-cast p0, LzQ;

    return-object p0

    :cond_0
    invoke-virtual {p0}, LtI0;->r0()Lig2;

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v0, v0, LEg2;

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-nez v0, :cond_1

    instance-of v0, p0, LB81;

    if-nez v0, :cond_1

    move v3, v1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v3, v0, LFg2;

    if-eqz v3, :cond_2

    check-cast v0, LFg2;

    goto :goto_0

    :cond_2
    move-object v0, v2

    :goto_0
    const/4 v3, 0x1

    if-eqz v0, :cond_3

    iget-boolean v0, v0, LFg2;->m:Z

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    if-eqz p1, :cond_4

    invoke-virtual {p0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v0, v0, LEg2;

    if-eqz v0, :cond_4

    invoke-static {p0}, LUg2;->e(LtI0;)Z

    move-result v3

    goto :goto_1

    :cond_4
    sget-object v0, LvU1;->a:LvU1;

    invoke-virtual {v0}, LvU1;->q0()Lgg2;

    move-result-object v0

    invoke-static {p0}, LyB2;->N(LtI0;)LKU1;

    move-result-object v4

    sget-object v5, Lfg2;->g:Lfg2;

    invoke-static {v0, v4, v5}, Lbv2;->x(Lgg2;LaJ1;LFB1;)Z

    move-result v0

    xor-int/2addr v3, v0

    :goto_1
    if-eqz v3, :cond_6

    instance-of v0, p0, LW80;

    if-eqz v0, :cond_5

    move-object v0, p0

    check-cast v0, LW80;

    iget-object v2, v0, LW80;->b:LKU1;

    invoke-virtual {v2}, LtI0;->r0()Lig2;

    move-result-object v2

    iget-object v0, v0, LW80;->c:LKU1;

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-static {v2, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_5
    new-instance v0, LzQ;

    invoke-static {p0}, LyB2;->N(LtI0;)LKU1;

    move-result-object p0

    invoke-virtual {p0, v1}, LKU1;->z0(Z)LKU1;

    move-result-object p0

    invoke-direct {v0, p0, p1}, LzQ;-><init>(LKU1;Z)V

    return-object v0

    :cond_6
    return-object v2
.end method

.method public static p()Ltk1;
    .locals 4

    sget v0, LS72;->b:F

    sget v1, LS72;->d:F

    const/4 v2, 0x0

    int-to-float v2, v2

    new-instance v3, Ltk1;

    invoke-direct {v3, v0, v1, v0, v2}, Ltk1;-><init>(FFFF)V

    return-object v3
.end method

.method public static r(LKD0;)Ljava/lang/String;
    .locals 2

    const-string v0, "type"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, LHD0;

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "["

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast p0, LHD0;

    iget-object p0, p0, LHD0;->i:LKD0;

    invoke-static {p0}, LTA1;->r(LKD0;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    instance-of v0, p0, LJD0;

    if-eqz v0, :cond_3

    check-cast p0, LJD0;

    iget-object p0, p0, LJD0;->i:LnD0;

    if-eqz p0, :cond_2

    invoke-virtual {p0}, LnD0;->c()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    return-object p0

    :cond_2
    :goto_0
    const-string p0, "V"

    return-object p0

    :cond_3
    instance-of v0, p0, LID0;

    if-eqz v0, :cond_4

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "L"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast p0, LID0;

    iget-object p0, p0, LID0;->i:Ljava/lang/String;

    const/16 v1, 0x3b

    invoke-static {v0, p0, v1}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_4
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method


# virtual methods
.method public G(LTs;)LV01;
    .locals 2

    new-instance p1, LVr;

    new-instance v0, LZ81;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, LVr;-><init>(Ljava/lang/Object;I)V

    return-object p1
.end method

.method public a(LwJ0;)V
    .locals 0

    invoke-virtual {p1}, LwJ0;->a()V

    return-void
.end method

.method public b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->clear()V

    return-void
.end method

.method public c(JJ)J
    .locals 6

    const/16 v0, 0x20

    shr-long v1, p3, v0

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    shr-long v2, p1, v0

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    div-float/2addr v1, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p3, v2

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    and-long/2addr p1, v2

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    div-float/2addr p3, p1

    invoke-static {v1, p3}, Ljava/lang/Math;->max(FF)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p2

    int-to-long p2, p2

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v4, p1

    shl-long p1, p2, v0

    and-long p3, v4, v2

    or-long/2addr p1, p3

    sget p3, LQL1;->a:I

    return-wide p1
.end method

.method public convert(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    goto/16 :goto_0

    :pswitch_0
    sget-object p1, LtT;->A:LtT;

    goto :goto_0

    :pswitch_1
    sget-object p1, LtT;->z:LtT;

    goto :goto_0

    :pswitch_2
    sget-object p1, LtT;->y:LtT;

    goto :goto_0

    :pswitch_3
    sget-object p1, LtT;->x:LtT;

    goto :goto_0

    :pswitch_4
    sget-object p1, LtT;->w:LtT;

    goto :goto_0

    :pswitch_5
    sget-object p1, LtT;->v:LtT;

    goto :goto_0

    :pswitch_6
    sget-object p1, LtT;->u:LtT;

    goto :goto_0

    :pswitch_7
    sget-object p1, LtT;->t:LtT;

    goto :goto_0

    :pswitch_8
    sget-object p1, LtT;->s:LtT;

    goto :goto_0

    :pswitch_9
    sget-object p1, LtT;->r:LtT;

    goto :goto_0

    :pswitch_a
    sget-object p1, LtT;->q:LtT;

    goto :goto_0

    :pswitch_b
    sget-object p1, LtT;->p:LtT;

    goto :goto_0

    :pswitch_c
    sget-object p1, LtT;->o:LtT;

    goto :goto_0

    :pswitch_d
    sget-object p1, LtT;->n:LtT;

    goto :goto_0

    :pswitch_e
    sget-object p1, LtT;->m:LtT;

    goto :goto_0

    :pswitch_f
    sget-object p1, LtT;->l:LtT;

    goto :goto_0

    :pswitch_10
    sget-object p1, LtT;->k:LtT;

    goto :goto_0

    :pswitch_11
    sget-object p1, LtT;->j:LtT;

    goto :goto_0

    :pswitch_12
    sget-object p1, LtT;->i:LtT;

    goto :goto_0

    :pswitch_13
    sget-object p1, LtT;->h:LtT;

    goto :goto_0

    :pswitch_14
    sget-object p1, LtT;->g:LtT;

    goto :goto_0

    :pswitch_15
    sget-object p1, LtT;->f:LtT;

    goto :goto_0

    :pswitch_16
    sget-object p1, LtT;->e:LtT;

    goto :goto_0

    :pswitch_17
    sget-object p1, LtT;->d:LtT;

    goto :goto_0

    :pswitch_18
    sget-object p1, LtT;->c:LtT;

    goto :goto_0

    :pswitch_19
    sget-object p1, LtT;->b:LtT;

    :goto_0
    if-nez p1, :cond_0

    sget-object p1, LtT;->B:LtT;

    :cond_0
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public e(Lp7;)Lh11;
    .locals 2

    new-instance v0, LXp;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1}, LXp;-><init>(ZLp7;)V

    return-object v0
.end method

.method public getDefaultValue()Ljava/lang/Object;
    .locals 2

    new-instance v0, LI31;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LI31;-><init>(Z)V

    return-object v0
.end method

.method public o()Lh11;
    .locals 3

    new-instance v0, LXp;

    sget-object v1, LyV0;->f:LDn;

    const/4 v2, 0x1

    invoke-direct {v0, v2, v1}, LXp;-><init>(ZLp7;)V

    return-object v0
.end method

.method public q(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LTA1;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lkotlin/Pair;

    if-eqz p1, :cond_0

    sget-object v0, LX81;->f:LX81;

    invoke-static {p1, v0}, LYI;->P(Lkotlin/Pair;LX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1

    :pswitch_0
    check-cast p1, Landroid/os/Bundle;

    if-eqz p1, :cond_1

    sget-object v0, LX81;->f:LX81;

    invoke-static {p1, v0}, LYI;->W(Landroid/os/Bundle;LX81;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_0
    .end packed-switch
.end method

.method public readFrom(Ljava/io/InputStream;LyF;)Ljava/lang/Object;
    .locals 6

    const-string p2, "input"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-static {p1}, Lgr1;->o(Ljava/io/InputStream;)Lgr1;

    move-result-object p1
    :try_end_0
    .catch Landroidx/datastore/preferences/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p2, 0x0

    new-array v0, p2, [Lar1;

    new-instance v1, LI31;

    invoke-direct {v1, p2}, LI31;-><init>(Z)V

    invoke-static {v0, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lar1;

    const-string v2, "pairs"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, LI31;->e()V

    array-length v2, v0

    const/4 v3, 0x0

    if-gtz v2, :cond_3

    invoke-virtual {p1}, Lgr1;->m()Ljava/util/Map;

    move-result-object p1

    const-string p2, "preferencesProto.preferencesMap"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Map$Entry;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lkr1;

    const-string v2, "name"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "value"

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Lkr1;->C()I

    move-result v2

    if-nez v2, :cond_0

    const/4 v2, -0x1

    goto :goto_1

    :cond_0
    sget-object v4, Lcr1;->a:[I

    invoke-static {v2}, LLz;->A(I)I

    move-result v2

    aget v2, v4, v2

    :goto_1
    packed-switch v2, :pswitch_data_0

    :pswitch_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_1
    new-instance p1, Landroidx/datastore/core/CorruptionException;

    const-string p2, "Value not set."

    invoke-direct {p1, p2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :pswitch_2
    new-instance v2, LZq1;

    invoke-direct {v2, v0}, LZq1;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Lkr1;->u()Lss;

    move-result-object p2

    invoke-virtual {p2}, Lss;->size()I

    move-result v0

    if-nez v0, :cond_1

    sget-object p2, Lpy0;->b:[B

    goto :goto_2

    :cond_1
    new-array v4, v0, [B

    invoke-virtual {p2, v0, v4}, Lss;->f(I[B)V

    move-object p2, v4

    :goto_2
    const-string v0, "value.bytes.toByteArray()"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2, p2}, LI31;->h(LZq1;Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_3
    invoke-static {v0}, Lgw2;->a0(Ljava/lang/String;)LZq1;

    move-result-object v0

    invoke-virtual {p2}, Lkr1;->B()Lir1;

    move-result-object p2

    invoke-virtual {p2}, Lir1;->n()Lly0;

    move-result-object p2

    const-string v2, "value.stringSet.stringsList"

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p2

    invoke-virtual {v1, v0, p2}, LI31;->h(LZq1;Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_4
    invoke-static {v0}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object v0

    invoke-virtual {p2}, Lkr1;->A()Ljava/lang/String;

    move-result-object p2

    const-string v2, "value.string"

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v0, p2}, LI31;->h(LZq1;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_5
    new-instance v2, LZq1;

    invoke-direct {v2, v0}, LZq1;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Lkr1;->z()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-virtual {v1, v2, p2}, LI31;->h(LZq1;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_6
    new-instance v2, LZq1;

    invoke-direct {v2, v0}, LZq1;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Lkr1;->y()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v1, v2, p2}, LI31;->h(LZq1;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_7
    new-instance v2, LZq1;

    invoke-direct {v2, v0}, LZq1;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Lkr1;->w()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    invoke-virtual {v1, v2, p2}, LI31;->h(LZq1;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_8
    new-instance v2, LZq1;

    invoke-direct {v2, v0}, LZq1;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Lkr1;->x()F

    move-result p2

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    invoke-virtual {v1, v2, p2}, LI31;->h(LZq1;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_9
    new-instance v2, LZq1;

    invoke-direct {v2, v0}, LZq1;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Lkr1;->t()Z

    move-result p2

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {v1, v2, p2}, LI31;->h(LZq1;Ljava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_a
    new-instance p1, Landroidx/datastore/core/CorruptionException;

    const-string p2, "Value case is null."

    invoke-direct {p1, p2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :cond_2
    invoke-virtual {v1}, Lbr1;->d()LI31;

    move-result-object p1

    return-object p1

    :cond_3
    aget-object p1, v0, p2

    throw v3

    :catch_0
    move-exception p1

    new-instance p2, Landroidx/datastore/core/CorruptionException;

    const-string v0, "Unable to parse preferences proto."

    invoke-direct {p2, v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_a
        :pswitch_0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LTA1;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    const-string v0, "CompositionErrorContext"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0xf
        :pswitch_0
    .end packed-switch
.end method

.method public writeTo(Ljava/lang/Object;Ljava/io/OutputStream;LyF;)Ljava/lang/Object;
    .locals 5

    check-cast p1, Lbr1;

    invoke-virtual {p1}, Lbr1;->a()Ljava/util/Map;

    move-result-object p1

    invoke-static {}, Lgr1;->n()Ler1;

    move-result-object p3

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LZq1;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, v1, LZq1;->a:Ljava/lang/String;

    instance-of v2, v0, Ljava/lang/Boolean;

    if-eqz v2, :cond_0

    invoke-static {}, Lkr1;->D()Ljr1;

    move-result-object v2

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v2}, LJf0;->c()V

    iget-object v3, v2, LJf0;->b:Landroidx/datastore/preferences/protobuf/e;

    check-cast v3, Lkr1;

    invoke-static {v3, v0}, Lkr1;->q(Lkr1;Z)V

    invoke-virtual {v2}, LJf0;->a()Landroidx/datastore/preferences/protobuf/e;

    move-result-object v0

    check-cast v0, Lkr1;

    goto/16 :goto_1

    :cond_0
    instance-of v2, v0, Ljava/lang/Float;

    if-eqz v2, :cond_1

    invoke-static {}, Lkr1;->D()Ljr1;

    move-result-object v2

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-virtual {v2}, LJf0;->c()V

    iget-object v3, v2, LJf0;->b:Landroidx/datastore/preferences/protobuf/e;

    check-cast v3, Lkr1;

    invoke-static {v3, v0}, Lkr1;->r(Lkr1;F)V

    invoke-virtual {v2}, LJf0;->a()Landroidx/datastore/preferences/protobuf/e;

    move-result-object v0

    check-cast v0, Lkr1;

    goto/16 :goto_1

    :cond_1
    instance-of v2, v0, Ljava/lang/Double;

    if-eqz v2, :cond_2

    invoke-static {}, Lkr1;->D()Ljr1;

    move-result-object v2

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v3

    invoke-virtual {v2}, LJf0;->c()V

    iget-object v0, v2, LJf0;->b:Landroidx/datastore/preferences/protobuf/e;

    check-cast v0, Lkr1;

    invoke-static {v0, v3, v4}, Lkr1;->o(Lkr1;D)V

    invoke-virtual {v2}, LJf0;->a()Landroidx/datastore/preferences/protobuf/e;

    move-result-object v0

    check-cast v0, Lkr1;

    goto/16 :goto_1

    :cond_2
    instance-of v2, v0, Ljava/lang/Integer;

    if-eqz v2, :cond_3

    invoke-static {}, Lkr1;->D()Ljr1;

    move-result-object v2

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-virtual {v2}, LJf0;->c()V

    iget-object v3, v2, LJf0;->b:Landroidx/datastore/preferences/protobuf/e;

    check-cast v3, Lkr1;

    invoke-static {v3, v0}, Lkr1;->s(Lkr1;I)V

    invoke-virtual {v2}, LJf0;->a()Landroidx/datastore/preferences/protobuf/e;

    move-result-object v0

    check-cast v0, Lkr1;

    goto/16 :goto_1

    :cond_3
    instance-of v2, v0, Ljava/lang/Long;

    if-eqz v2, :cond_4

    invoke-static {}, Lkr1;->D()Ljr1;

    move-result-object v2

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    invoke-virtual {v2}, LJf0;->c()V

    iget-object v0, v2, LJf0;->b:Landroidx/datastore/preferences/protobuf/e;

    check-cast v0, Lkr1;

    invoke-static {v0, v3, v4}, Lkr1;->l(Lkr1;J)V

    invoke-virtual {v2}, LJf0;->a()Landroidx/datastore/preferences/protobuf/e;

    move-result-object v0

    check-cast v0, Lkr1;

    goto :goto_1

    :cond_4
    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_5

    invoke-static {}, Lkr1;->D()Ljr1;

    move-result-object v2

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v2}, LJf0;->c()V

    iget-object v3, v2, LJf0;->b:Landroidx/datastore/preferences/protobuf/e;

    check-cast v3, Lkr1;

    invoke-static {v3, v0}, Lkr1;->m(Lkr1;Ljava/lang/String;)V

    invoke-virtual {v2}, LJf0;->a()Landroidx/datastore/preferences/protobuf/e;

    move-result-object v0

    check-cast v0, Lkr1;

    goto :goto_1

    :cond_5
    instance-of v2, v0, Ljava/util/Set;

    if-eqz v2, :cond_6

    invoke-static {}, Lkr1;->D()Ljr1;

    move-result-object v2

    invoke-static {}, Lir1;->o()Lhr1;

    move-result-object v3

    const-string v4, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>"

    invoke-static {v0, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    invoke-virtual {v3}, LJf0;->c()V

    iget-object v4, v3, LJf0;->b:Landroidx/datastore/preferences/protobuf/e;

    check-cast v4, Lir1;

    invoke-static {v4, v0}, Lir1;->l(Lir1;Ljava/lang/Iterable;)V

    invoke-virtual {v2}, LJf0;->c()V

    iget-object v0, v2, LJf0;->b:Landroidx/datastore/preferences/protobuf/e;

    check-cast v0, Lkr1;

    invoke-virtual {v3}, LJf0;->a()Landroidx/datastore/preferences/protobuf/e;

    move-result-object v3

    check-cast v3, Lir1;

    invoke-static {v0, v3}, Lkr1;->n(Lkr1;Lir1;)V

    invoke-virtual {v2}, LJf0;->a()Landroidx/datastore/preferences/protobuf/e;

    move-result-object v0

    check-cast v0, Lkr1;

    goto :goto_1

    :cond_6
    instance-of v2, v0, [B

    if-eqz v2, :cond_7

    invoke-static {}, Lkr1;->D()Ljr1;

    move-result-object v2

    check-cast v0, [B

    sget-object v3, Lss;->c:Lss;

    const/4 v3, 0x0

    array-length v4, v0

    invoke-static {v3, v0, v4}, Lss;->d(I[BI)Lss;

    move-result-object v0

    invoke-virtual {v2}, LJf0;->c()V

    iget-object v3, v2, LJf0;->b:Landroidx/datastore/preferences/protobuf/e;

    check-cast v3, Lkr1;

    invoke-static {v3, v0}, Lkr1;->p(Lkr1;Lss;)V

    invoke-virtual {v2}, LJf0;->a()Landroidx/datastore/preferences/protobuf/e;

    move-result-object v0

    check-cast v0, Lkr1;

    :goto_1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p3}, LJf0;->c()V

    iget-object v2, p3, LJf0;->b:Landroidx/datastore/preferences/protobuf/e;

    check-cast v2, Lgr1;

    invoke-static {v2}, Lgr1;->l(Lgr1;)LRV0;

    move-result-object v2

    invoke-virtual {v2, v1, v0}, LRV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    const-string p3, "PreferencesSerializer does not support type: "

    invoke-virtual {p3, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    invoke-virtual {p3}, LJf0;->a()Landroidx/datastore/preferences/protobuf/e;

    move-result-object p1

    check-cast p1, Lgr1;

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, Landroidx/datastore/preferences/protobuf/e;->a(LpM1;)I

    move-result p3

    sget-object v0, Liz;->n:Ljava/util/logging/Logger;

    const/16 v0, 0x1000

    if-le p3, v0, :cond_9

    move p3, v0

    :cond_9
    new-instance v0, Liz;

    check-cast p2, LHi2;

    invoke-direct {v0, p2, p3}, Liz;-><init>(LHi2;I)V

    invoke-virtual {p1, v0}, Landroidx/datastore/preferences/protobuf/e;->b(Liz;)V

    iget p1, v0, Liz;->l:I

    if-lez p1, :cond_a

    invoke-virtual {v0}, Liz;->C0()V

    :cond_a
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
