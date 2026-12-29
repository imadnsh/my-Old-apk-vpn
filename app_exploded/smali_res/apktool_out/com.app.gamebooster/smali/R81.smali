.class public abstract LR81;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[Ljava/lang/Object;

.field public static final b:Ljava/lang/Object;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    sput-object v0, LR81;->a:[Ljava/lang/Object;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LR81;->b:Ljava/lang/Object;

    return-void
.end method

.method public static A(Lu01;LbJ0;LF92;LcR;LHb0;)Lu01;
    .locals 2

    if-eqz p0, :cond_0

    iget-object v0, p0, Lu01;->a:LbJ0;

    if-ne p1, v0, :cond_0

    invoke-static {p2, p1}, Lgw2;->S(LF92;LbJ0;)LF92;

    move-result-object v0

    iget-object v1, p0, Lu01;->b:LF92;

    invoke-virtual {v0, v1}, LF92;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p3}, LcR;->getDensity()F

    move-result v0

    iget-object v1, p0, Lu01;->c:LdR;

    iget v1, v1, LdR;->a:F

    cmpg-float v0, v0, v1

    if-nez v0, :cond_0

    iget-object v0, p0, Lu01;->d:LHb0;

    if-ne p4, v0, :cond_0

    return-object p0

    :cond_0
    sget-object p0, Lu01;->h:Lu01;

    if-eqz p0, :cond_1

    iget-object v0, p0, Lu01;->a:LbJ0;

    if-ne p1, v0, :cond_1

    invoke-static {p2, p1}, Lgw2;->S(LF92;LbJ0;)LF92;

    move-result-object v0

    iget-object v1, p0, Lu01;->b:LF92;

    invoke-virtual {v0, v1}, LF92;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p3}, LcR;->getDensity()F

    move-result v0

    iget-object v1, p0, Lu01;->c:LdR;

    iget v1, v1, LdR;->a:F

    cmpg-float v0, v0, v1

    if-nez v0, :cond_1

    iget-object v0, p0, Lu01;->d:LHb0;

    if-ne p4, v0, :cond_1

    return-object p0

    :cond_1
    new-instance p0, Lu01;

    invoke-static {p2, p1}, Lgw2;->S(LF92;LbJ0;)LF92;

    move-result-object p2

    invoke-interface {p3}, LcR;->getDensity()F

    move-result v0

    invoke-interface {p3}, LcR;->d0()F

    move-result p3

    new-instance v1, LdR;

    invoke-direct {v1, v0, p3}, LdR;-><init>(FF)V

    invoke-direct {p0, p1, p2, v1, p4}, Lu01;-><init>(LbJ0;LF92;LdR;LHb0;)V

    sput-object p0, Lu01;->h:Lu01;

    return-object p0
.end method

.method public static B(JJ)J
    .locals 4

    const-string v0, "a"

    invoke-static {v0, p0, p1}, LHP;->l(Ljava/lang/String;J)V

    const-string v0, "b"

    invoke-static {v0, p2, p3}, LHP;->l(Ljava/lang/String;J)V

    const-wide/16 v0, 0x0

    cmp-long v2, p0, v0

    if-nez v2, :cond_0

    return-wide p2

    :cond_0
    cmp-long v0, p2, v0

    if-nez v0, :cond_1

    return-wide p0

    :cond_1
    invoke-static {p0, p1}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v0

    shr-long/2addr p0, v0

    invoke-static {p2, p3}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v1

    shr-long/2addr p2, v1

    :goto_0
    cmp-long v2, p0, p2

    if-eqz v2, :cond_2

    sub-long/2addr p0, p2

    const/16 v2, 0x3f

    shr-long v2, p0, v2

    and-long/2addr v2, p0

    sub-long/2addr p0, v2

    sub-long/2addr p0, v2

    add-long/2addr p2, v2

    invoke-static {p0, p1}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v2

    shr-long/2addr p0, v2

    goto :goto_0

    :cond_2
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result p2

    shl-long/2addr p0, p2

    return-wide p0
.end method

.method public static final C(LAQ1;)LXD0;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, LmF;

    if-eqz v0, :cond_0

    check-cast p0, LmF;

    iget-object p0, p0, LmF;->b:LXD0;

    return-object p0

    :cond_0
    instance-of v0, p0, LBQ1;

    if-eqz v0, :cond_1

    check-cast p0, LBQ1;

    iget-object p0, p0, LBQ1;->a:LAQ1;

    invoke-static {p0}, LR81;->C(LAQ1;)LXD0;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static D(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    const/4 v0, 0x2

    new-array v1, v0, [Ljava/lang/CharSequence;

    const/4 v2, 0x0

    const-string v3, "uuidcreator"

    aput-object v3, v1, v2

    const/4 v4, 0x1

    aput-object p0, v1, v4

    const-string v5, "."

    invoke-static {v5, v1}, Ljava/lang/String;->join(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_0

    :cond_0
    return-object v1

    :cond_1
    :goto_0
    new-array v0, v0, [Ljava/lang/CharSequence;

    aput-object v3, v0, v2

    aput-object p0, v0, v4

    const-string p0, "_"

    invoke-static {p0, v0}, Ljava/lang/String;->join(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v5, p0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/System;->getenv(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_3

    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    return-object p0

    :cond_3
    :goto_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final E(Lsu1;Lq41;LQU1;ZZZ)LcZ0;
    .locals 2

    const-string v0, "proto"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LED0;->d:LRf0;

    const-string v1, "propertySignature"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, v0}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LyD0;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    if-eqz p3, :cond_2

    sget-object p3, LFD0;->a:LX40;

    invoke-static {p0, p1, p2, p5}, LFD0;->b(Lsu1;Lq41;LQU1;Z)LhD0;

    move-result-object p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p0}, LGz0;->K(LFB1;)LcZ0;

    move-result-object p0

    return-object p0

    :cond_2
    if-eqz p4, :cond_3

    iget p0, v0, LyD0;->b:I

    const/4 p2, 0x2

    and-int/2addr p0, p2

    if-ne p0, p2, :cond_3

    iget-object p0, v0, LyD0;->d:LwD0;

    const-string p2, "getSyntheticMethod(...)"

    invoke-static {p0, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget p2, p0, LwD0;->c:I

    invoke-interface {p1, p2}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p2

    iget p0, p0, LwD0;->d:I

    invoke-interface {p1, p0}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p0

    new-instance p1, LcZ0;

    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, LcZ0;-><init>(Ljava/lang/String;)V

    return-object p1

    :cond_3
    :goto_0
    return-object v1
.end method

.method public static synthetic F(Lsu1;Lq41;LQU1;I)LcZ0;
    .locals 9

    and-int/lit8 v0, p3, 0x8

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    move v6, v2

    goto :goto_0

    :cond_0
    move v6, v1

    :goto_0
    and-int/lit8 p3, p3, 0x10

    if-eqz p3, :cond_1

    move v7, v2

    goto :goto_1

    :cond_1
    move v7, v1

    :goto_1
    const/4 v8, 0x1

    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    invoke-static/range {v3 .. v8}, LR81;->E(Lsu1;Lq41;LQU1;ZZZ)LcZ0;

    move-result-object p0

    return-object p0
.end method

.method public static final G(LlX1;)Lo02;
    .locals 2

    iget-object v0, p0, LlX1;->a:Lo02;

    const-string v1, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p0}, LVW1;->t(Lr02;Lp02;)Lr02;

    move-result-object p0

    check-cast p0, Lo02;

    return-object p0
.end method

.method public static final H(LlX1;)I
    .locals 1

    iget-object p0, p0, LlX1;->a:Lo02;

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LVW1;->h(Lr02;)Lr02;

    move-result-object p0

    check-cast p0, Lo02;

    iget p0, p0, Lo02;->e:I

    return p0
.end method

.method public static final I(LB91;LqF0;)Ljava/lang/Object;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "p"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final J([Ljava/lang/StackTraceElement;)Z
    .locals 5

    array-length v0, p0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v3, p0, v2

    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "getClassName(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "com.onesignal"

    invoke-static {v3, v4, v1}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v1
.end method

.method public static K(I)I
    .locals 4

    sget-object v0, Ljava/math/RoundingMode;->UNNECESSARY:Ljava/math/RoundingMode;

    if-lez p0, :cond_3

    sget-object v1, Lvx0;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    packed-switch v0, :pswitch_data_0

    new-instance p0, Ljava/lang/AssertionError;

    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    throw p0

    :pswitch_0
    invoke-static {p0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result v0

    const v1, -0x4afb0ccd

    ushr-int/2addr v1, v0

    rsub-int/lit8 v0, v0, 0x1f

    sub-int/2addr v1, p0

    not-int p0, v1

    not-int p0, p0

    ushr-int/lit8 p0, p0, 0x1f

    add-int/2addr v0, p0

    return v0

    :pswitch_1
    sub-int/2addr p0, v1

    invoke-static {p0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result p0

    rsub-int/lit8 p0, p0, 0x20

    return p0

    :pswitch_2
    const/4 v0, 0x0

    if-lez p0, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    add-int/lit8 v3, p0, -0x1

    and-int/2addr v3, p0

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    move v1, v0

    :goto_1
    and-int v0, v2, v1

    if-eqz v0, :cond_2

    :pswitch_3
    invoke-static {p0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    move-result p0

    rsub-int/lit8 p0, p0, 0x1f

    return p0

    :cond_2
    new-instance p0, Ljava/lang/ArithmeticException;

    const-string v0, "mode was UNNECESSARY, but rounding was necessary"

    invoke-direct {p0, v0}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "x ("

    const-string v2, ") must be > 0"

    invoke-static {p0, v1, v2}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_3
        :pswitch_3
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static final L(LlX1;Lkotlin/jvm/functions/Function1;)Z
    .locals 7

    :cond_0
    sget-object v0, LR81;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LlX1;->a:Lo02;

    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LVW1;->h(Lr02;)Lr02;

    move-result-object v1

    check-cast v1, Lo02;

    iget v2, v1, Lo02;->d:I

    iget-object v1, v1, Lo02;->c:LK1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v0

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, LK1;->f()LEn1;

    move-result-object v0

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v0}, LEn1;->d()LK1;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, LlX1;->a:Lo02;

    const-string v4, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>"

    invoke-static {v1, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v4, LVW1;->c:Ljava/lang/Object;

    monitor-enter v4

    :try_start_1
    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v5

    invoke-static {v1, p0, v5}, LVW1;->w(Lr02;Lp02;LOW1;)Lr02;

    move-result-object v1

    check-cast v1, Lo02;

    const/4 v6, 0x1

    invoke-static {v1, v2, v0, v6}, LR81;->o(Lo02;ILK1;Z)Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v4

    invoke-static {v5, p0}, LVW1;->n(LOW1;Lp02;)V

    if-eqz v0, :cond_0

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v4

    throw p0

    :cond_1
    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0

    :catchall_1
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static final M(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;
    .locals 1

    new-instance v0, LFa0;

    invoke-direct {v0, p1}, LFa0;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final N(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;
    .locals 1

    new-instance v0, Lae1;

    invoke-direct {v0, p1}, Lae1;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V
    .locals 12

    move/from16 v0, p8

    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v5, v2

    goto :goto_0

    :cond_0
    move-object v5, p2

    :goto_0
    and-int/lit8 p2, v0, 0x4

    if-eqz p2, :cond_1

    move-object v6, v2

    goto :goto_1

    :cond_1
    move-object v6, p3

    :goto_1
    and-int/lit8 p2, v0, 0x8

    if-eqz p2, :cond_2

    move-object v7, v2

    goto :goto_2

    :cond_2
    move-object/from16 v7, p4

    :goto_2
    and-int/lit8 p2, v0, 0x40

    if-eqz p2, :cond_3

    move-object v10, v2

    goto :goto_3

    :cond_3
    move-object/from16 v10, p5

    :goto_3
    and-int/lit16 p2, v0, 0x80

    if-eqz p2, :cond_4

    move-object v11, v2

    goto :goto_4

    :cond_4
    move-object/from16 v11, p6

    :goto_4
    sget-object p2, LEc1;->b:Ljava/lang/Object;

    monitor-enter p2

    const/4 v9, 0x0

    const/4 v8, 0x0

    if-nez v11, :cond_5

    :try_start_0
    invoke-virtual {p0}, LEc1;->g()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v3

    move-object v4, p1

    invoke-virtual/range {v3 .. v10}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p0

    const-string p1, "query(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_5

    :catchall_0
    move-exception v0

    move-object p0, v0

    goto :goto_6

    :cond_5
    invoke-virtual {p0}, LEc1;->g()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v3

    move-object v4, p1

    invoke-virtual/range {v3 .. v11}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p0

    const-string p1, "query(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_5
    monitor-exit p2

    :try_start_1
    new-instance p1, LKK;

    invoke-direct {p1, p0}, LKK;-><init>(Landroid/database/Cursor;)V

    move-object/from16 p2, p7

    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    return-void

    :catchall_1
    move-exception v0

    move-object p1, v0

    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :catchall_2
    move-exception v0

    move-object p2, v0

    invoke-static {p0, p1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p2

    :goto_6
    monitor-exit p2

    throw p0
.end method

.method public static P(Ljava/io/InputStream;I[B)I
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-ltz p1, :cond_2

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p1, :cond_1

    sub-int v1, p1, v0

    invoke-virtual {p0, p2, v0, v1}, Ljava/io/InputStream;->read([BII)I

    move-result v1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_0

    goto :goto_1

    :cond_0
    add-int/2addr v0, v1

    goto :goto_0

    :cond_1
    :goto_1
    return v0

    :cond_2
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    const-string p1, "len is negative"

    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static Q(JJ)J
    .locals 9

    invoke-static {p0, p1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v0

    not-long v1, p0

    invoke-static {v1, v2}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v1

    add-int/2addr v1, v0

    invoke-static {p2, p3}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v0

    add-int/2addr v0, v1

    not-long v1, p2

    invoke-static {v1, v2}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v1

    add-int/2addr v1, v0

    const/16 v0, 0x41

    if-le v1, v0, :cond_0

    mul-long/2addr p0, p2

    return-wide p0

    :cond_0
    xor-long v2, p0, p2

    const/16 v0, 0x3f

    ushr-long/2addr v2, v0

    const-wide v4, 0x7fffffffffffffffL

    add-long/2addr v2, v4

    const/16 v0, 0x40

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ge v1, v0, :cond_1

    move v0, v5

    goto :goto_0

    :cond_1
    move v0, v4

    :goto_0
    const-wide/16 v6, 0x0

    cmp-long v1, p0, v6

    if-gez v1, :cond_2

    move v6, v5

    goto :goto_1

    :cond_2
    move v6, v4

    :goto_1
    const-wide/high16 v7, -0x8000000000000000L

    cmp-long v7, p2, v7

    if-nez v7, :cond_3

    move v4, v5

    :cond_3
    and-int/2addr v4, v6

    or-int/2addr v0, v4

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    mul-long v4, p0, p2

    if-eqz v1, :cond_6

    div-long p0, v4, p0

    cmp-long p0, p0, p2

    if-nez p0, :cond_5

    goto :goto_3

    :cond_5
    :goto_2
    return-wide v2

    :cond_6
    :goto_3
    return-wide v4
.end method

.method public static R(Landroid/view/View;IZ)V
    .locals 1

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lxn2;->f(Landroid/view/View;)Landroid/view/View$AccessibilityDelegate;

    move-result-object v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const v0, 0x7f0a0039

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const v0, 0x7f0a003a

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const v0, 0x7f0a0011

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const v0, 0x7f0a029a

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const v0, 0x7f0a0013

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const v0, 0x7f0a0036

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    const v0, 0x7f0a02b2

    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    return-void

    :cond_2
    :goto_0
    new-instance v0, LJC1;

    invoke-direct {v0, p0, p1, p2}, LJC1;-><init>(Landroid/view/View;IZ)V

    invoke-static {p0, v0}, Lxn2;->q(Landroid/view/View;LC2;)V

    return-void
.end method

.method public static S(ILandroid/content/Context;)I
    .locals 1

    const v0, 0x1030001

    filled-new-array {p0}, [I

    move-result-object p0

    invoke-virtual {p1, v0, p0}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p0

    const/4 p1, 0x0

    const/4 v0, -0x1

    invoke-virtual {p0, p1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    return p1
.end method

.method public static final T(Ljava/util/Collection;)[Ljava/lang/Object;
    .locals 4

    const-string v0, "collection"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/util/Collection;->size()I

    move-result v0

    sget-object v1, LR81;->a:[Ljava/lang/Object;

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_1

    return-object v1

    :cond_1
    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    :goto_0
    add-int/lit8 v2, v1, 0x1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    aput-object v3, v0, v1

    array-length v1, v0

    const-string v3, "copyOf(...)"

    if-lt v2, v1, :cond_6

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_2

    return-object v0

    :cond_2
    mul-int/lit8 v1, v2, 0x3

    add-int/lit8 v1, v1, 0x1

    ushr-int/lit8 v1, v1, 0x1

    if-gt v1, v2, :cond_4

    const v1, 0x7ffffffd

    if-ge v2, v1, :cond_3

    goto :goto_1

    :cond_3
    new-instance p0, Ljava/lang/OutOfMemoryError;

    invoke-direct {p0}, Ljava/lang/OutOfMemoryError;-><init>()V

    throw p0

    :cond_4
    :goto_1
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_5
    move v1, v2

    goto :goto_0

    :cond_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_5

    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final U(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 5

    const-string v0, "collection"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p0}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    array-length p0, p1

    if-lez p0, :cond_1

    aput-object v1, p1, v2

    return-object p1

    :cond_0
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_2

    array-length p0, p1

    if-lez p0, :cond_1

    aput-object v1, p1, v2

    :cond_1
    return-object p1

    :cond_2
    array-length v3, p1

    if-gt v0, v3, :cond_3

    move-object v0, p1

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object v3

    invoke-static {v3, v0}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    move-result-object v0

    const-string v3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"

    invoke-static {v0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, [Ljava/lang/Object;

    :goto_0
    add-int/lit8 v3, v2, 0x1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    aput-object v4, v0, v2

    array-length v2, v0

    const-string v4, "copyOf(...)"

    if-lt v3, v2, :cond_8

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_4

    return-object v0

    :cond_4
    mul-int/lit8 v2, v3, 0x3

    add-int/lit8 v2, v2, 0x1

    ushr-int/lit8 v2, v2, 0x1

    if-gt v2, v3, :cond_6

    const v2, 0x7ffffffd

    if-ge v3, v2, :cond_5

    goto :goto_1

    :cond_5
    new-instance p0, Ljava/lang/OutOfMemoryError;

    invoke-direct {p0}, Ljava/lang/OutOfMemoryError;-><init>()V

    throw p0

    :cond_6
    :goto_1
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_7
    move v2, v3

    goto :goto_0

    :cond_8
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_7

    if-ne v0, p1, :cond_9

    aput-object v1, p1, v3

    return-object p1

    :cond_9
    invoke-static {v0, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final V(Z)Ljava/lang/String;
    .locals 0

    if-eqz p0, :cond_0

    const-string p0, "1"

    return-object p0

    :cond_0
    const-string p0, "0"

    return-object p0
.end method

.method public static synthetic a(I)V
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    packed-switch p0, :pswitch_data_0

    :pswitch_0
    const-string v2, "a"

    aput-object v2, v0, v1

    goto :goto_0

    :pswitch_1
    const-string v2, "typeProjection"

    aput-object v2, v0, v1

    goto :goto_0

    :pswitch_2
    const-string v2, "type"

    aput-object v2, v0, v1

    goto :goto_0

    :pswitch_3
    const-string v2, "supertype"

    aput-object v2, v0, v1

    goto :goto_0

    :pswitch_4
    const-string v2, "subtype"

    aput-object v2, v0, v1

    goto :goto_0

    :pswitch_5
    const-string v2, "typeCheckingProcedure"

    aput-object v2, v0, v1

    goto :goto_0

    :pswitch_6
    const-string v2, "b"

    aput-object v2, v0, v1

    :goto_0
    const/4 v1, 0x1

    const-string v2, "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl"

    aput-object v2, v0, v1

    const/4 v1, 0x2

    packed-switch p0, :pswitch_data_1

    const-string p0, "assertEqualTypes"

    aput-object p0, v0, v1

    goto :goto_1

    :pswitch_7
    const-string p0, "noCorrespondingSupertype"

    aput-object p0, v0, v1

    goto :goto_1

    :pswitch_8
    const-string p0, "capture"

    aput-object p0, v0, v1

    goto :goto_1

    :pswitch_9
    const-string p0, "assertSubtype"

    aput-object p0, v0, v1

    goto :goto_1

    :pswitch_a
    const-string p0, "assertEqualTypeConstructors"

    aput-object p0, v0, v1

    :goto_1
    const-string p0, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_6
        :pswitch_4
        :pswitch_3
        :pswitch_5
        :pswitch_2
        :pswitch_1
        :pswitch_4
        :pswitch_3
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x3
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_7
    .end packed-switch
.end method

.method public static final b(Ljava/lang/String;Ljava/lang/String;Lte0;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;LXB;I)V
    .locals 45

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v6, p5

    move/from16 v7, p6

    move-object/from16 v14, p13

    const-string v0, "gameName"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onOpenApp"

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v12, p14

    check-cast v12, LfC;

    const v0, 0x75da7825

    invoke-virtual {v12, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v12, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p15, v0

    invoke-virtual {v12, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    const/16 v10, 0x20

    if-eqz v8, :cond_1

    move v8, v10

    goto :goto_1

    :cond_1
    const/16 v8, 0x10

    :goto_1
    or-int/2addr v0, v8

    invoke-virtual {v12, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v8

    const/16 v11, 0x80

    const/16 v13, 0x100

    if-eqz v8, :cond_2

    move v8, v13

    goto :goto_2

    :cond_2
    move v8, v11

    :goto_2
    or-int/2addr v0, v8

    move-object/from16 v8, p3

    invoke-virtual {v12, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v15

    const/16 v16, 0x400

    const/16 v17, 0x800

    if-eqz v15, :cond_3

    move/from16 v15, v17

    goto :goto_3

    :cond_3
    move/from16 v15, v16

    :goto_3
    or-int/2addr v0, v15

    move-object/from16 v15, p4

    invoke-virtual {v12, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_4

    const/16 v18, 0x4000

    goto :goto_4

    :cond_4
    const/16 v18, 0x2000

    :goto_4
    or-int v0, v0, v18

    invoke-virtual {v12, v6}, LfC;->g(Z)Z

    move-result v18

    if-eqz v18, :cond_5

    const/high16 v18, 0x20000

    goto :goto_5

    :cond_5
    const/high16 v18, 0x10000

    :goto_5
    or-int v0, v0, v18

    invoke-virtual {v12, v7}, LfC;->d(I)Z

    move-result v18

    if-eqz v18, :cond_6

    const/high16 v18, 0x100000

    goto :goto_6

    :cond_6
    const/high16 v18, 0x80000

    :goto_6
    or-int v0, v0, v18

    move/from16 v4, p7

    invoke-virtual {v12, v4}, LfC;->d(I)Z

    move-result v18

    if-eqz v18, :cond_7

    const/high16 v18, 0x800000

    goto :goto_7

    :cond_7
    const/high16 v18, 0x400000

    :goto_7
    or-int v0, v0, v18

    move-object/from16 v5, p8

    invoke-virtual {v12, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_8

    const/high16 v19, 0x4000000

    goto :goto_8

    :cond_8
    const/high16 v19, 0x2000000

    :goto_8
    or-int v0, v0, v19

    move-object/from16 v9, p9

    invoke-virtual {v12, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_9

    const/high16 v20, 0x20000000

    goto :goto_9

    :cond_9
    const/high16 v20, 0x10000000

    :goto_9
    or-int v0, v0, v20

    move-object/from16 v4, p10

    invoke-virtual {v12, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_a

    const/16 v18, 0x4

    :goto_a
    move-object/from16 v4, p11

    goto :goto_b

    :cond_a
    const/16 v18, 0x2

    goto :goto_a

    :goto_b
    invoke-virtual {v12, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_b

    move/from16 v19, v10

    goto :goto_c

    :cond_b
    const/16 v19, 0x10

    :goto_c
    or-int v10, v18, v19

    move-object/from16 v4, p12

    invoke-virtual {v12, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_c

    move v11, v13

    :cond_c
    or-int/2addr v10, v11

    invoke-virtual {v12, v14}, LfC;->h(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_d

    move/from16 v16, v17

    :cond_d
    or-int v10, v10, v16

    const v11, 0x12492493

    and-int/2addr v11, v0

    const v13, 0x12492492

    if-ne v11, v13, :cond_f

    and-int/lit16 v11, v10, 0x493

    const/16 v13, 0x492

    if-eq v11, v13, :cond_e

    goto :goto_d

    :cond_e
    const/4 v11, 0x0

    goto :goto_e

    :cond_f
    :goto_d
    const/4 v11, 0x1

    :goto_e
    and-int/lit8 v13, v0, 0x1

    invoke-virtual {v12, v13, v11}, LfC;->O(IZ)Z

    move-result v11

    if-eqz v11, :cond_1a

    invoke-static {v12}, Lbz0;->V(LXB;)LN30;

    move-result-object v11

    and-int/lit16 v13, v0, 0x3fe

    invoke-static {v1, v2, v3, v12, v13}, LR81;->c(Ljava/lang/String;Ljava/lang/String;Lte0;LXB;I)V

    const/16 v13, 0xa

    int-to-float v13, v13

    invoke-static {v13}, LLh;->g(F)LJh;

    move-result-object v4

    move/from16 v37, v0

    sget-object v0, LyV0;->k:LCn;

    const/4 v1, 0x6

    invoke-static {v4, v0, v12, v1}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v4

    iget-wide v1, v12, LfC;->T:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v2

    move/from16 v16, v1

    sget-object v1, Le11;->a:Le11;

    invoke-static {v12, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    sget-object v17, LUB;->S8:LTB;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LTB;->b:LQC;

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v6, v12, LfC;->S:Z

    if-eqz v6, :cond_10

    invoke-virtual {v12, v5}, LfC;->k(Lte0;)V

    goto :goto_f

    :cond_10
    invoke-virtual {v12}, LfC;->m0()V

    :goto_f
    sget-object v6, LTB;->f:LAb;

    invoke-static {v12, v4, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->e:LAb;

    invoke-static {v12, v2, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v8, LTB;->g:LAb;

    invoke-static {v12, v2, v8}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->h:Li3;

    invoke-static {v12, v2}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v9, LTB;->d:LAb;

    invoke-static {v12, v3, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LmK1;->a:LmK1;

    move/from16 v38, v10

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-virtual {v3, v1, v10}, LmK1;->a(Lh11;F)Lh11;

    move-result-object v15

    const v10, 0x7f130224

    invoke-static {v12, v10}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v16

    if-eqz p5, :cond_11

    const v10, 0x104f6f62

    invoke-virtual {v12, v10}, LfC;->Y(I)V

    const v10, 0x7f130226

    invoke-static {v12, v10}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v10

    move-object/from16 v17, v10

    const/4 v10, 0x0

    invoke-virtual {v12, v10}, LfC;->p(Z)V

    move/from16 v39, v13

    move-object/from16 v21, v17

    goto :goto_10

    :cond_11
    move/from16 v39, v13

    const/4 v10, 0x0

    const v13, -0x660956c

    invoke-virtual {v12, v13}, LfC;->Y(I)V

    invoke-virtual {v12, v10}, LfC;->p(Z)V

    const/4 v10, 0x0

    move-object/from16 v21, v10

    :goto_10
    sget-object v10, Lnj1;->c:Lnj1;

    invoke-interface {v14, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/List;

    sget-object v40, Ls00;->a:Ls00;

    if-nez v10, :cond_12

    move-object/from16 v18, v40

    goto :goto_11

    :cond_12
    move-object/from16 v18, v10

    :goto_11
    if-eqz p5, :cond_13

    sget-wide v19, Li30;->e:J

    goto :goto_12

    :cond_13
    sget-wide v19, Li30;->i:J

    :goto_12
    shr-int/lit8 v10, v37, 0x3

    and-int/lit16 v10, v10, 0x380

    const/16 v24, 0x0

    move-object/from16 v17, p3

    move/from16 v23, v10

    move-object/from16 v22, v12

    invoke-static/range {v15 .. v24}, LR81;->d(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/lang/String;LXB;II)V

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-virtual {v3, v1, v10}, LmK1;->a(Lh11;F)Lh11;

    move-result-object v15

    const v10, 0x7f130225

    invoke-static {v12, v10}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v16

    sget-object v10, Lnj1;->d:Lnj1;

    invoke-interface {v14, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/List;

    if-nez v10, :cond_14

    move-object/from16 v18, v40

    goto :goto_13

    :cond_14
    move-object/from16 v18, v10

    :goto_13
    sget-wide v19, Li30;->i:J

    shr-int/lit8 v10, v37, 0x6

    and-int/lit16 v10, v10, 0x380

    or-int/lit16 v10, v10, 0x6000

    const/16 v24, 0x20

    const/16 v21, 0x0

    move-object/from16 v17, p4

    move/from16 v23, v10

    move-object/from16 v22, v12

    invoke-static/range {v15 .. v24}, LR81;->d(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/lang/String;LXB;II)V

    move-wide/from16 v41, v19

    const/4 v10, 0x1

    invoke-virtual {v12, v10}, LfC;->p(Z)V

    new-instance v10, Lg32;

    const v13, 0x7f130223

    invoke-static {v12, v13}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v13

    const-string v15, "ms"

    invoke-static {v7, v15}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-direct {v10, v13, v15}, Lg32;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v13, Lg32;

    const v15, 0x7f13022a

    invoke-static {v12, v15}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v15

    invoke-static/range {p7 .. p7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v13, v15, v7}, Lg32;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    filled-new-array {v10, v13}, [Lg32;

    move-result-object v7

    invoke-static {v7}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    const/4 v10, 0x0

    invoke-static {v7, v12, v10}, LR81;->e(Ljava/util/List;LXB;I)V

    const v7, 0x7f130222

    invoke-static {v12, v7}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v15

    iget-object v7, v11, LN30;->c:LF92;

    sget-wide v17, Li30;->g:J

    const/16 v35, 0x0

    const v36, 0xfffa

    const/16 v16, 0x0

    const-wide/16 v19, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v34, 0x180

    move-object/from16 v32, v7

    move-object/from16 v33, v12

    invoke-static/range {v15 .. v36}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    invoke-static/range {v39 .. v39}, LLh;->g(F)LJh;

    move-result-object v7

    const/4 v10, 0x6

    invoke-static {v7, v0, v12, v10}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v7

    iget-wide v10, v12, LfC;->T:J

    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v11

    invoke-static {v12, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v13

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v15, v12, LfC;->S:Z

    if-eqz v15, :cond_15

    invoke-virtual {v12, v5}, LfC;->k(Lte0;)V

    goto :goto_14

    :cond_15
    invoke-virtual {v12}, LfC;->m0()V

    :goto_14
    invoke-static {v12, v7, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v11, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v10, v12, v8, v12, v2}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v12, v13, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-virtual {v3, v1, v10}, LmK1;->a(Lh11;F)Lh11;

    move-result-object v7

    const/16 v11, 0x48

    int-to-float v15, v11

    invoke-static {v7, v15}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v7

    const v11, 0x7f13022c

    invoke-static {v12, v11}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v11

    const/16 v13, 0x12

    shr-int/lit8 v10, v37, 0x12

    and-int/lit16 v10, v10, 0x1f80

    move-object v13, v8

    move-object v8, v7

    move-object v7, v13

    move-object/from16 v25, v2

    move-object/from16 v43, v9

    move v13, v10

    move-object v9, v11

    const/high16 v2, 0x3f800000    # 1.0f

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    invoke-static/range {v8 .. v13}, LR81;->f(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LXB;I)V

    invoke-virtual {v3, v1, v2}, LmK1;->a(Lh11;F)Lh11;

    move-result-object v8

    invoke-static {v8, v15}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v8

    const v9, 0x7f130228

    invoke-static {v12, v9}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v16

    sget-object v9, Lnj1;->e:Lnj1;

    invoke-interface {v14, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/List;

    if-nez v9, :cond_16

    move-object/from16 v18, v40

    goto :goto_15

    :cond_16
    move-object/from16 v18, v9

    :goto_15
    shl-int/lit8 v9, v38, 0x6

    and-int/lit16 v9, v9, 0x380

    or-int/lit16 v9, v9, 0x6000

    const/16 v24, 0x20

    const/16 v21, 0x0

    move/from16 v17, v15

    move-object v15, v8

    move/from16 v8, v17

    move-object/from16 v17, p10

    move/from16 v23, v9

    move-object/from16 v22, v12

    move-wide/from16 v19, v41

    invoke-static/range {v15 .. v24}, LR81;->d(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/lang/String;LXB;II)V

    const/4 v10, 0x1

    invoke-virtual {v12, v10}, LfC;->p(Z)V

    invoke-static/range {v39 .. v39}, LLh;->g(F)LJh;

    move-result-object v9

    const/4 v10, 0x6

    invoke-static {v9, v0, v12, v10}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v0

    iget-wide v9, v12, LfC;->T:J

    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v10

    invoke-static {v12, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v11

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v13, v12, LfC;->S:Z

    if-eqz v13, :cond_17

    invoke-virtual {v12, v5}, LfC;->k(Lte0;)V

    goto :goto_16

    :cond_17
    invoke-virtual {v12}, LfC;->m0()V

    :goto_16
    invoke-static {v12, v0, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12, v10, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v0, v25

    invoke-static {v9, v12, v7, v12, v0}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v0, v43

    invoke-static {v12, v11, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v3, v1, v2}, LmK1;->a(Lh11;F)Lh11;

    move-result-object v0

    invoke-static {v0, v8}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v15

    const v0, 0x7f13022b

    invoke-static {v12, v0}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v16

    sget-object v0, Lnj1;->f:Lnj1;

    invoke-interface {v14, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_18

    move-object/from16 v18, v40

    goto :goto_17

    :cond_18
    move-object/from16 v18, v0

    :goto_17
    shl-int/lit8 v0, v38, 0x3

    and-int/lit16 v0, v0, 0x380

    or-int/lit16 v0, v0, 0x6000

    const/16 v24, 0x20

    const/16 v21, 0x0

    move-object/from16 v17, p11

    move/from16 v23, v0

    move-object/from16 v22, v12

    invoke-static/range {v15 .. v24}, LR81;->d(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/lang/String;LXB;II)V

    invoke-virtual {v3, v1, v2}, LmK1;->a(Lh11;F)Lh11;

    move-result-object v0

    invoke-static {v0, v8}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v15

    const v0, 0x7f130221

    invoke-static {v12, v0}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v16

    sget-object v0, Lnj1;->g:Lnj1;

    invoke-interface {v14, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_19

    move-object/from16 v18, v40

    :goto_18
    move/from16 v0, v38

    goto :goto_19

    :cond_19
    move-object/from16 v18, v0

    goto :goto_18

    :goto_19
    and-int/lit16 v0, v0, 0x380

    or-int/lit16 v0, v0, 0x6000

    const/16 v24, 0x20

    const/16 v21, 0x0

    move-object/from16 v17, p12

    move/from16 v23, v0

    move-object/from16 v22, v12

    invoke-static/range {v15 .. v24}, LR81;->d(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/lang/String;LXB;II)V

    const/4 v10, 0x1

    invoke-virtual {v12, v10}, LfC;->p(Z)V

    const/16 v0, 0x12

    int-to-float v0, v0

    invoke-static {v1, v0}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v0

    invoke-static {v12, v0}, LGz0;->q(LXB;Lh11;)V

    goto :goto_1a

    :cond_1a
    invoke-virtual {v12}, LfC;->R()V

    :goto_1a
    invoke-virtual {v12}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_1b

    move-object v1, v0

    new-instance v0, Lhi1;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move/from16 v15, p15

    move-object/from16 v44, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v15}, Lhi1;-><init>(Ljava/lang/String;Ljava/lang/String;Lte0;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;I)V

    move-object/from16 v1, v44

    iput-object v0, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1b
    return-void
.end method

.method public static final c(Ljava/lang/String;Ljava/lang/String;Lte0;LXB;I)V
    .locals 48

    move-object/from16 v5, p2

    move-object/from16 v13, p3

    check-cast v13, LfC;

    const v0, 0x1a5fcf46

    invoke-virtual {v13, v0}, LfC;->a0(I)LfC;

    move-object/from16 v3, p0

    invoke-virtual {v13, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p4, v0

    move-object/from16 v4, p1

    invoke-virtual {v13, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr v0, v1

    invoke-virtual {v13, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x100

    goto :goto_2

    :cond_2
    const/16 v1, 0x80

    :goto_2
    or-int/2addr v0, v1

    and-int/lit16 v1, v0, 0x93

    const/16 v6, 0x92

    if-eq v1, v6, :cond_3

    const/4 v1, 0x1

    goto :goto_3

    :cond_3
    const/4 v1, 0x0

    :goto_3
    and-int/lit8 v6, v0, 0x1

    invoke-virtual {v13, v6, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_a

    invoke-static {v13}, Lbz0;->V(LXB;)LN30;

    move-result-object v1

    const/high16 v6, 0x3f800000    # 1.0f

    sget-object v9, Le11;->a:Le11;

    invoke-static {v9, v6}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v6

    sget-object v10, LLh;->f:LHh;

    sget-object v11, LyV0;->l:LCn;

    const/16 v12, 0x36

    invoke-static {v10, v11, v13, v12}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v14

    iget-wide v7, v13, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v13, v6}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    sget-object v16, LUB;->S8:LTB;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LTB;->b:LQC;

    invoke-virtual {v13}, LfC;->c0()V

    iget-boolean v15, v13, LfC;->S:Z

    if-eqz v15, :cond_4

    invoke-virtual {v13, v2}, LfC;->k(Lte0;)V

    goto :goto_4

    :cond_4
    invoke-virtual {v13}, LfC;->m0()V

    :goto_4
    sget-object v15, LTB;->f:LAb;

    invoke-static {v13, v14, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v14, LTB;->e:LAb;

    invoke-static {v13, v8, v14}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    sget-object v8, LTB;->g:LAb;

    invoke-static {v13, v7, v8}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->h:Li3;

    invoke-static {v13, v7}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v17, v10

    sget-object v10, LTB;->d:LAb;

    invoke-static {v13, v6, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/16 v6, 0x8

    int-to-float v6, v6

    invoke-static {v6}, LLh;->g(F)LJh;

    move-result-object v6

    invoke-static {v6, v11, v13, v12}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v6

    iget-wide v3, v13, LfC;->T:J

    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {v13, v9}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v12

    invoke-virtual {v13}, LfC;->c0()V

    move-object/from16 v19, v9

    iget-boolean v9, v13, LfC;->S:Z

    if-eqz v9, :cond_5

    invoke-virtual {v13, v2}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_5
    invoke-virtual {v13}, LfC;->m0()V

    :goto_5
    invoke-static {v13, v6, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v13, v4, v14}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v3, v13, v8, v13, v7}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v13, v12, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-object v3, v1, LN30;->d:LF92;

    iget-object v1, v1, LN30;->f:LF92;

    const/16 v4, 0x14

    invoke-static {v4}, LyB2;->E(I)J

    move-result-wide v31

    const/16 v41, 0x0

    const v42, 0xfffffd

    const-wide/16 v29, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const-wide/16 v38, 0x0

    const/16 v40, 0x0

    move-object/from16 v28, v3

    invoke-static/range {v28 .. v42}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v23

    move-object v3, v8

    sget-wide v8, Li30;->g:J

    and-int/lit8 v4, v0, 0xe

    or-int/lit16 v4, v4, 0x180

    const/16 v26, 0x0

    const v27, 0xfffa

    move-object v6, v7

    const/4 v7, 0x0

    move-object/from16 v20, v10

    move-object v12, v11

    const-wide/16 v10, 0x0

    move-object/from16 v21, v12

    const/4 v12, 0x0

    move-object/from16 v24, v13

    move-object/from16 v22, v14

    const-wide/16 v13, 0x0

    move-object/from16 v25, v15

    const/4 v15, 0x0

    const/16 v28, 0x1

    const/16 v16, 0x0

    move-object/from16 v29, v17

    const/16 v30, 0x36

    const-wide/16 v17, 0x0

    move-object/from16 v31, v19

    const/16 v19, 0x0

    move-object/from16 v32, v20

    const/16 v20, 0x0

    move-object/from16 v33, v21

    const/16 v21, 0x0

    move-object/from16 v34, v22

    const/16 v22, 0x0

    move/from16 v43, v0

    move-object/from16 v46, v3

    move-object/from16 v44, v6

    move/from16 v0, v28

    move-object/from16 v47, v31

    move-object/from16 v45, v32

    move-object/from16 v3, v33

    move-object/from16 v5, v34

    move-object/from16 v6, p0

    move-object/from16 v28, v1

    move-object/from16 v1, v25

    move/from16 v25, v4

    move-object/from16 v4, v29

    invoke-static/range {v6 .. v27}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    const/16 v6, 0xe

    invoke-static {v6}, LyB2;->E(I)J

    move-result-wide v31

    const-wide/16 v29, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    invoke-static/range {v28 .. v42}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v23

    sget-wide v8, Li30;->e:J

    shr-int/lit8 v7, v43, 0x3

    and-int/2addr v6, v7

    or-int/lit16 v6, v6, 0x180

    const/4 v7, 0x0

    move/from16 v25, v6

    move-object/from16 v6, p1

    invoke-static/range {v6 .. v27}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v13, v24

    invoke-virtual {v13, v0}, LfC;->p(Z)V

    const/16 v6, 0x36

    invoke-static {v4, v3, v13, v6}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v3

    iget-wide v6, v13, LfC;->T:J

    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v6

    move-object/from16 v14, v47

    invoke-static {v13, v14}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    invoke-virtual {v13}, LfC;->c0()V

    iget-boolean v10, v13, LfC;->S:Z

    if-eqz v10, :cond_6

    invoke-virtual {v13, v2}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_6
    invoke-virtual {v13}, LfC;->m0()V

    :goto_6
    invoke-static {v13, v3, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v13, v6, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v6, v44

    move-object/from16 v3, v46

    invoke-static {v4, v13, v3, v13, v6}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v1, v45

    invoke-static {v13, v7, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v1, 0x7f13020b

    invoke-static {v13, v1}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v6

    sget v17, Lv30;->d:F

    const/16 v18, 0x0

    const/16 v19, 0xb

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v14 .. v19}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v20

    move-object v1, v14

    move/from16 v2, v43

    and-int/lit16 v2, v2, 0x380

    const/16 v3, 0x100

    if-ne v2, v3, :cond_7

    move v7, v0

    goto :goto_7

    :cond_7
    const/4 v7, 0x0

    :goto_7
    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v7, :cond_9

    sget-object v3, LWB;->a:LZ81;

    if-ne v2, v3, :cond_8

    goto :goto_8

    :cond_8
    move-object/from16 v5, p2

    goto :goto_9

    :cond_9
    :goto_8
    new-instance v2, Li;

    const/4 v3, 0x4

    move-object/from16 v5, p2

    invoke-direct {v2, v5, v3}, Li;-><init>(Lte0;I)V

    invoke-virtual {v13, v2}, LfC;->j0(Ljava/lang/Object;)V

    :goto_9
    move-object/from16 v24, v2

    check-cast v24, Lte0;

    const/16 v25, 0xf

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    invoke-static/range {v20 .. v25}, Ls81;->r(Lh11;ZLjava/lang/String;LqJ1;Lte0;I)Lh11;

    move-result-object v7

    const/16 v26, 0x0

    const v27, 0xfff8

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    move-object/from16 v24, v13

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x180

    move-object/from16 v23, v28

    invoke-static/range {v6 .. v27}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v13, v24

    const v2, 0x7f080164

    const/4 v3, 0x0

    invoke-static {v2, v13, v3}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v6

    const/16 v2, 0xa

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v8

    const/16 v14, 0x1b8

    const/16 v15, 0x78

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v6 .. v15}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    invoke-virtual {v13, v0}, LfC;->p(Z)V

    invoke-virtual {v13, v0}, LfC;->p(Z)V

    goto :goto_a

    :cond_a
    invoke-virtual {v13}, LfC;->R()V

    :goto_a
    invoke-virtual {v13}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_b

    new-instance v0, Lbb;

    const/4 v2, 0x3

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move/from16 v1, p4

    invoke-direct/range {v0 .. v5}, Lbb;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_b
    return-void
.end method

.method public static final d(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/lang/String;LXB;II)V
    .locals 36

    move-object/from16 v1, p0

    move/from16 v8, p8

    move-object/from16 v6, p7

    check-cast v6, LfC;

    const v0, 0x6a648a37

    invoke-virtual {v6, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v8, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v6, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v8

    goto :goto_1

    :cond_1
    move v0, v8

    :goto_1
    and-int/lit8 v2, v8, 0x30

    move-object/from16 v9, p1

    if-nez v2, :cond_3

    invoke-virtual {v6, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    and-int/lit16 v2, v8, 0x180

    move-object/from16 v3, p2

    if-nez v2, :cond_5

    invoke-virtual {v6, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v0, v2

    :cond_5
    and-int/lit16 v2, v8, 0xc00

    if-nez v2, :cond_7

    move-object/from16 v2, p3

    invoke-virtual {v6, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    const/16 v4, 0x800

    goto :goto_4

    :cond_6
    const/16 v4, 0x400

    :goto_4
    or-int/2addr v0, v4

    goto :goto_5

    :cond_7
    move-object/from16 v2, p3

    :goto_5
    and-int/lit16 v4, v8, 0x6000

    if-nez v4, :cond_9

    move-wide/from16 v4, p4

    invoke-virtual {v6, v4, v5}, LfC;->e(J)Z

    move-result v7

    if-eqz v7, :cond_8

    const/16 v7, 0x4000

    goto :goto_6

    :cond_8
    const/16 v7, 0x2000

    :goto_6
    or-int/2addr v0, v7

    goto :goto_7

    :cond_9
    move-wide/from16 v4, p4

    :goto_7
    and-int/lit8 v7, p9, 0x20

    const/high16 v10, 0x30000

    if-eqz v7, :cond_b

    or-int/2addr v0, v10

    :cond_a
    move-object/from16 v10, p6

    goto :goto_9

    :cond_b
    and-int/2addr v10, v8

    if-nez v10, :cond_a

    move-object/from16 v10, p6

    invoke-virtual {v6, v10}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_c

    const/high16 v11, 0x20000

    goto :goto_8

    :cond_c
    const/high16 v11, 0x10000

    :goto_8
    or-int/2addr v0, v11

    :goto_9
    const v11, 0x12493

    and-int/2addr v11, v0

    const v12, 0x12492

    const/4 v14, 0x1

    if-eq v11, v12, :cond_d

    move v11, v14

    goto :goto_a

    :cond_d
    const/4 v11, 0x0

    :goto_a
    and-int/lit8 v12, v0, 0x1

    invoke-virtual {v6, v12, v11}, LfC;->O(IZ)Z

    move-result v11

    if-eqz v11, :cond_15

    if-eqz v7, :cond_e

    const/4 v7, 0x0

    goto :goto_b

    :cond_e
    move-object v7, v10

    :goto_b
    invoke-static {v6}, Lbz0;->V(LXB;)LN30;

    move-result-object v10

    sget-object v11, Lr30;->d:LSJ1;

    const/16 v12, 0x5a

    int-to-float v12, v12

    invoke-static {v1, v12}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v12

    int-to-float v15, v14

    sget-object v13, Ln30;->a:LxO0;

    invoke-static {v12, v15, v13, v11}, LZI;->i(Lh11;FLRq;LAS1;)Lh11;

    move-result-object v12

    sget-wide v13, Li30;->g:J

    const v15, 0x3da3d70a    # 0.08f

    move/from16 v31, v0

    invoke-static {v15, v13, v14}, Lzz;->b(FJ)J

    move-result-wide v0

    invoke-static {v12, v0, v1, v11}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v0

    sget v1, Lv30;->f:F

    invoke-static {v0, v1}, LH02;->H(Lh11;F)Lh11;

    move-result-object v0

    sget-object v1, LLh;->f:LHh;

    sget-object v11, LyV0;->n:LBn;

    const/4 v12, 0x6

    invoke-static {v1, v11, v6, v12}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v11

    iget-wide v2, v6, LfC;->T:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {v6}, LfC;->l()Lsn1;

    move-result-object v3

    invoke-static {v6, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    sget-object v12, LUB;->S8:LTB;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, LTB;->b:LQC;

    invoke-virtual {v6}, LfC;->c0()V

    iget-boolean v15, v6, LfC;->S:Z

    if-eqz v15, :cond_f

    invoke-virtual {v6, v12}, LfC;->k(Lte0;)V

    goto :goto_c

    :cond_f
    invoke-virtual {v6}, LfC;->m0()V

    :goto_c
    sget-object v15, LTB;->f:LAb;

    invoke-static {v6, v11, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v11, LTB;->e:LAb;

    invoke-static {v6, v3, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v3, LTB;->g:LAb;

    invoke-static {v6, v2, v3}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->h:Li3;

    invoke-static {v6, v2}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    move-wide/from16 v16, v13

    sget-object v13, LTB;->d:LAb;

    invoke-static {v6, v0, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, Le11;->a:Le11;

    const/high16 v14, 0x3f800000    # 1.0f

    invoke-static {v0, v14}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v0

    sget-object v14, LyV0;->m:LCn;

    const/16 v4, 0x36

    invoke-static {v1, v14, v6, v4}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v1

    iget-wide v4, v6, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v6}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v6, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    invoke-virtual {v6}, LfC;->c0()V

    iget-boolean v14, v6, LfC;->S:Z

    if-eqz v14, :cond_10

    invoke-virtual {v6, v12}, LfC;->k(Lte0;)V

    goto :goto_d

    :cond_10
    invoke-virtual {v6}, LfC;->m0()V

    :goto_d
    invoke-static {v6, v1, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v6, v5, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4, v6, v3, v6, v2}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v6, v0, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-object v0, v10, LN30;->f:LF92;

    move-object v4, v11

    move-object v1, v12

    sget-wide v11, Li30;->f:J

    shr-int/lit8 v5, v31, 0x3

    const/16 v32, 0xe

    and-int/lit8 v5, v5, 0xe

    or-int/lit16 v5, v5, 0x180

    const/16 v29, 0x0

    const v30, 0xfffa

    move-object v14, v10

    const/4 v10, 0x0

    move-object/from16 v20, v13

    move-object/from16 v19, v14

    const-wide/16 v13, 0x0

    move-object/from16 v21, v15

    const/4 v15, 0x0

    move-wide/from16 v22, v16

    const-wide/16 v16, 0x0

    const/high16 v24, 0x3f800000    # 1.0f

    const/16 v18, 0x0

    move-object/from16 v25, v19

    const/16 v19, 0x0

    move-object/from16 v27, v20

    move-object/from16 v26, v21

    const-wide/16 v20, 0x0

    move-wide/from16 v33, v22

    const/16 v22, 0x0

    const/16 v23, 0x0

    move/from16 v28, v24

    const/16 v24, 0x0

    move-object/from16 v35, v25

    const/16 v25, 0x0

    move-object/from16 p6, v27

    move-object/from16 v27, v6

    move-object/from16 v6, p6

    move-object/from16 p6, v7

    move/from16 v7, v28

    const/4 v8, 0x1

    move/from16 v28, v5

    move-object v5, v4

    move-object/from16 v4, v26

    move-object/from16 v26, v0

    move-object/from16 v0, v35

    invoke-static/range {v9 .. v30}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v9, v27

    float-to-double v10, v7

    const-wide/16 v12, 0x0

    cmpl-double v10, v10, v12

    if-lez v10, :cond_11

    goto :goto_e

    :cond_11
    const-string v10, "invalid weight; must be greater than zero"

    invoke-static {v10}, Lqw0;->a(Ljava/lang/String;)V

    :goto_e
    new-instance v10, LeK0;

    invoke-direct {v10, v7, v8}, LeK0;-><init>(FZ)V

    invoke-static {v9, v10}, LGz0;->q(LXB;Lh11;)V

    iget-object v11, v0, LN30;->d:LF92;

    invoke-static/range {v32 .. v32}, LyB2;->E(I)J

    move-result-wide v14

    const/16 v24, 0x0

    const v25, 0xfffffd

    const-wide/16 v12, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    invoke-static/range {v11 .. v25}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v26

    shr-int/lit8 v7, v31, 0x6

    and-int/lit8 v7, v7, 0xe

    or-int/lit16 v7, v7, 0x180

    const/16 v29, 0x0

    const v30, 0xfffa

    const/4 v10, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move/from16 v28, v7

    move-object/from16 v27, v9

    move-wide/from16 v11, v33

    move-object/from16 v9, p2

    invoke-static/range {v9 .. v30}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v9, v27

    if-eqz p6, :cond_12

    invoke-static/range {p6 .. p6}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_13

    :cond_12
    move-object/from16 v10, p6

    const/4 v0, 0x0

    goto :goto_10

    :cond_13
    const v7, -0x25874d0d

    invoke-virtual {v9, v7}, LfC;->Y(I)V

    iget-object v10, v0, LN30;->f:LF92;

    invoke-static/range {v32 .. v32}, LyB2;->E(I)J

    move-result-wide v13

    const/16 v23, 0x0

    const v24, 0xfffffd

    const-wide/16 v11, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    invoke-static/range {v10 .. v24}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v26

    sget-wide v11, Li30;->e:J

    shr-int/lit8 v0, v31, 0xf

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0x180

    const/16 v29, 0x0

    const v30, 0xfffa

    const/4 v10, 0x0

    const-wide/16 v13, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move/from16 v28, v0

    move-object/from16 v27, v9

    move-object/from16 v9, p6

    invoke-static/range {v9 .. v30}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object v10, v9

    move-object/from16 v9, v27

    const/4 v0, 0x0

    :goto_f
    invoke-virtual {v9, v0}, LfC;->p(Z)V

    goto :goto_11

    :goto_10
    const v7, -0x2600592f

    invoke-virtual {v9, v7}, LfC;->Y(I)V

    goto :goto_f

    :goto_11
    invoke-virtual {v9, v8}, LfC;->p(Z)V

    sget-object v11, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    sget v13, Lv30;->d:F

    const/4 v15, 0x0

    const/16 v16, 0xd

    const/4 v12, 0x0

    const/4 v14, 0x0

    invoke-static/range {v11 .. v16}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v7

    sget-object v11, LyV0;->b:LDn;

    invoke-static {v0, v11}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    iget-wide v11, v9, LfC;->T:J

    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v11

    invoke-virtual {v9}, LfC;->l()Lsn1;

    move-result-object v12

    invoke-static {v9, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    invoke-virtual {v9}, LfC;->c0()V

    iget-boolean v13, v9, LfC;->S:Z

    if-eqz v13, :cond_14

    invoke-virtual {v9, v1}, LfC;->k(Lte0;)V

    goto :goto_12

    :cond_14
    invoke-virtual {v9}, LfC;->m0()V

    :goto_12
    invoke-static {v9, v0, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v9, v12, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v11, v9, v3, v9, v2}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v9, v7, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v0, v31, 0x9

    and-int/lit8 v7, v0, 0x7e

    const/4 v5, 0x0

    move-object/from16 v2, p3

    move-wide/from16 v3, p4

    move-object v6, v9

    invoke-static/range {v2 .. v7}, La61;->a(Ljava/util/List;JLh11;LXB;I)V

    invoke-virtual {v9, v8}, LfC;->p(Z)V

    invoke-virtual {v9, v8}, LfC;->p(Z)V

    :goto_13
    move-object v7, v10

    goto :goto_14

    :cond_15
    move-object v9, v6

    invoke-virtual {v9}, LfC;->R()V

    goto :goto_13

    :goto_14
    invoke-virtual {v9}, LfC;->r()LND1;

    move-result-object v10

    if-eqz v10, :cond_16

    new-instance v0, Lji1;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-wide/from16 v5, p4

    move/from16 v8, p8

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, Lji1;-><init>(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/lang/String;II)V

    iput-object v0, v10, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_16
    return-void
.end method

.method public static final e(Ljava/util/List;LXB;I)V
    .locals 32

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    check-cast v2, LfC;

    const v3, -0x7ef6d938

    invoke-virtual {v2, v3}, LfC;->a0(I)LfC;

    invoke-virtual {v2, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x2

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    move v3, v4

    :goto_0
    or-int v3, p2, v3

    and-int/lit8 v5, v3, 0x3

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-eq v5, v4, :cond_1

    move v4, v7

    goto :goto_1

    :cond_1
    move v4, v6

    :goto_1
    and-int/2addr v3, v7

    invoke-virtual {v2, v3, v4}, LfC;->O(IZ)Z

    move-result v3

    if-eqz v3, :cond_5

    sget-object v3, Lr30;->d:LSJ1;

    invoke-static {v2}, Lbz0;->V(LXB;)LN30;

    move-result-object v4

    sget-object v5, Le11;->a:Le11;

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v5, v8}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v9

    int-to-float v10, v7

    sget-object v11, Ln30;->a:LxO0;

    invoke-static {v9, v10, v11, v3}, LZI;->i(Lh11;FLRq;LAS1;)Lh11;

    move-result-object v9

    sget-wide v10, Li30;->g:J

    const v12, 0x3da3d70a    # 0.08f

    invoke-static {v12, v10, v11}, Lzz;->b(FJ)J

    move-result-wide v10

    invoke-static {v9, v10, v11, v3}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v3

    sget v9, Lv30;->f:F

    invoke-static {v3, v9}, LH02;->H(Lh11;F)Lh11;

    move-result-object v3

    sget-object v9, LLh;->a:LV81;

    sget v9, Lv30;->d:F

    invoke-static {v9}, LLh;->g(F)LJh;

    move-result-object v9

    sget-object v10, LyV0;->n:LBn;

    const/4 v11, 0x6

    invoke-static {v9, v10, v2, v11}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v9

    iget-wide v12, v2, LfC;->T:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    invoke-virtual {v2}, LfC;->l()Lsn1;

    move-result-object v12

    invoke-static {v2, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    sget-object v13, LUB;->S8:LTB;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, LTB;->b:LQC;

    invoke-virtual {v2}, LfC;->c0()V

    iget-boolean v14, v2, LfC;->S:Z

    if-eqz v14, :cond_2

    invoke-virtual {v2, v13}, LfC;->k(Lte0;)V

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, LfC;->m0()V

    :goto_2
    sget-object v13, LTB;->f:LAb;

    invoke-static {v2, v9, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, LTB;->e:LAb;

    invoke-static {v2, v12, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    sget-object v10, LTB;->g:LAb;

    invoke-static {v2, v9, v10}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, LTB;->h:Li3;

    invoke-static {v2, v9}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v9, LTB;->d:LAb;

    invoke-static {v2, v3, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v3, -0x6559697b

    invoke-virtual {v2, v3}, LfC;->Y(I)V

    move-object v3, v0

    check-cast v3, Ljava/lang/Iterable;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v24

    :goto_3
    invoke-interface/range {v24 .. v24}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface/range {v24 .. v24}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg32;

    invoke-static {v5, v8}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v9

    sget-object v10, LLh;->f:LHh;

    sget-object v12, LyV0;->k:LCn;

    invoke-static {v10, v12, v2, v11}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v10

    iget-wide v12, v2, LfC;->T:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    invoke-virtual {v2}, LfC;->l()Lsn1;

    move-result-object v13

    invoke-static {v2, v9}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v9

    sget-object v14, LUB;->S8:LTB;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, LTB;->b:LQC;

    invoke-virtual {v2}, LfC;->c0()V

    iget-boolean v15, v2, LfC;->S:Z

    if-eqz v15, :cond_3

    invoke-virtual {v2, v14}, LfC;->k(Lte0;)V

    goto :goto_4

    :cond_3
    invoke-virtual {v2}, LfC;->m0()V

    :goto_4
    sget-object v14, LTB;->f:LAb;

    invoke-static {v2, v10, v14}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v10, LTB;->e:LAb;

    invoke-static {v2, v13, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    sget-object v12, LTB;->g:LAb;

    invoke-static {v2, v10, v12}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v10, LTB;->h:Li3;

    invoke-static {v2, v10}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v10, LTB;->d:LAb;

    invoke-static {v2, v9, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v20, v2

    iget-object v2, v3, Lg32;->a:Ljava/lang/String;

    iget-object v9, v4, LN30;->f:LF92;

    move-object v10, v4

    move-object v12, v5

    sget-wide v4, Li30;->f:J

    const/16 v22, 0x0

    const v23, 0xfffa

    move-object v13, v3

    const/4 v3, 0x0

    move v14, v6

    move v15, v7

    const-wide/16 v6, 0x0

    move/from16 v16, v8

    const/4 v8, 0x0

    move-object/from16 v19, v9

    move-object/from16 v17, v10

    const-wide/16 v9, 0x0

    move/from16 v18, v11

    const/4 v11, 0x0

    move-object/from16 v21, v12

    const/4 v12, 0x0

    move-object/from16 v25, v13

    move/from16 v26, v14

    const-wide/16 v13, 0x0

    move/from16 v27, v15

    const/4 v15, 0x0

    move/from16 v28, v16

    const/16 v16, 0x0

    move-object/from16 v29, v17

    const/16 v17, 0x0

    move/from16 v30, v18

    const/16 v18, 0x0

    move-object/from16 v31, v21

    const/16 v21, 0x180

    move-object/from16 v1, v25

    move-object/from16 v0, v29

    invoke-static/range {v2 .. v23}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    iget-object v2, v1, Lg32;->b:Ljava/lang/String;

    iget-object v1, v0, LN30;->h:LF92;

    sget-wide v4, Li30;->g:J

    move-object/from16 v19, v1

    invoke-static/range {v2 .. v23}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v1, v20

    const/4 v15, 0x1

    invoke-virtual {v1, v15}, LfC;->p(Z)V

    move-object v4, v0

    move-object v2, v1

    move v7, v15

    move/from16 v8, v28

    move/from16 v11, v30

    move-object/from16 v5, v31

    const/4 v6, 0x0

    move-object/from16 v0, p0

    goto/16 :goto_3

    :cond_4
    move-object v1, v2

    move v14, v6

    move v15, v7

    invoke-virtual {v1, v14}, LfC;->p(Z)V

    invoke-virtual {v1, v15}, LfC;->p(Z)V

    goto :goto_5

    :cond_5
    move-object v1, v2

    invoke-virtual {v1}, LfC;->R()V

    :goto_5
    invoke-virtual {v1}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v1, Lii1;

    move-object/from16 v2, p0

    move/from16 v3, p2

    invoke-direct {v1, v2, v3}, Lii1;-><init>(Ljava/util/List;I)V

    iput-object v1, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final f(Lh11;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LXB;I)V
    .locals 30

    move-object/from16 v3, p0

    move-object/from16 v6, p3

    move/from16 v1, p5

    move-object/from16 v14, p4

    check-cast v14, LfC;

    const v0, -0xd996c5

    invoke-virtual {v14, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v1, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v14, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v1

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    and-int/lit8 v2, v1, 0x30

    move-object/from16 v4, p1

    if-nez v2, :cond_3

    invoke-virtual {v14, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    and-int/lit16 v2, v1, 0x180

    move-object/from16 v5, p2

    if-nez v2, :cond_5

    invoke-virtual {v14, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v0, v2

    :cond_5
    and-int/lit16 v2, v1, 0xc00

    const/16 v7, 0x800

    if-nez v2, :cond_7

    invoke-virtual {v14, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    move v2, v7

    goto :goto_4

    :cond_6
    const/16 v2, 0x400

    :goto_4
    or-int/2addr v0, v2

    :cond_7
    and-int/lit16 v2, v0, 0x493

    const/16 v8, 0x492

    const/4 v10, 0x1

    if-eq v2, v8, :cond_8

    move v2, v10

    goto :goto_5

    :cond_8
    const/4 v2, 0x0

    :goto_5
    and-int/lit8 v8, v0, 0x1

    invoke-virtual {v14, v8, v2}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_14

    sget-object v2, LP8;->b:LD02;

    invoke-virtual {v14, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    and-int/lit16 v8, v0, 0x1c00

    if-ne v8, v7, :cond_9

    move v7, v10

    goto :goto_6

    :cond_9
    const/4 v7, 0x0

    :goto_6
    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_a

    sget-object v7, LWB;->a:LZ81;

    if-ne v8, v7, :cond_11

    :cond_a
    const v7, 0x7f080183

    if-nez v6, :cond_b

    goto :goto_7

    :cond_b
    const v8, 0x7f13013c

    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_c

    goto :goto_7

    :cond_c
    const v8, 0x7f1300c1

    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_d

    const v7, 0x7f080175

    goto :goto_7

    :cond_d
    const v8, 0x7f130101

    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_e

    const v7, 0x7f080179

    goto :goto_7

    :cond_e
    const v8, 0x7f130113

    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_f

    const v7, 0x7f08017b

    goto :goto_7

    :cond_f
    const v8, 0x7f1300c6

    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v6, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    const v7, 0x7f080177

    :cond_10
    :goto_7
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v14, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_11
    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v2

    sget-object v7, Lr30;->e:LSJ1;

    invoke-static {v14}, Lbz0;->V(LXB;)LN30;

    move-result-object v8

    int-to-float v11, v10

    sget-object v12, Ln30;->a:LxO0;

    invoke-static {v3, v11, v12, v7}, LZI;->i(Lh11;FLRq;LAS1;)Lh11;

    move-result-object v11

    sget-wide v12, Li30;->g:J

    const v15, 0x3da3d70a    # 0.08f

    invoke-static {v15, v12, v13}, Lzz;->b(FJ)J

    move-result-wide v9

    invoke-static {v11, v9, v10, v7}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v7

    sget v9, Lv30;->f:F

    invoke-static {v7, v9}, LH02;->H(Lh11;F)Lh11;

    move-result-object v7

    sget-object v9, LLh;->f:LHh;

    sget-object v10, LyV0;->l:LCn;

    const/16 v11, 0x36

    invoke-static {v9, v10, v14, v11}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v9

    iget-wide v10, v14, LfC;->T:J

    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    invoke-virtual {v14}, LfC;->l()Lsn1;

    move-result-object v11

    invoke-static {v14, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v14}, LfC;->c0()V

    move/from16 v29, v0

    iget-boolean v0, v14, LfC;->S:Z

    if-eqz v0, :cond_12

    invoke-virtual {v14, v15}, LfC;->k(Lte0;)V

    goto :goto_8

    :cond_12
    invoke-virtual {v14}, LfC;->m0()V

    :goto_8
    sget-object v0, LTB;->f:LAb;

    invoke-static {v14, v9, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, LTB;->e:LAb;

    invoke-static {v14, v11, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    sget-object v11, LTB;->g:LAb;

    invoke-static {v14, v10, v11}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v10, LTB;->h:Li3;

    invoke-static {v14, v10}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v1, LTB;->d:LAb;

    invoke-static {v14, v7, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LLh;->c:LW81;

    sget-object v3, LyV0;->n:LBn;

    const/4 v4, 0x0

    invoke-static {v7, v3, v14, v4}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v3

    iget-wide v4, v14, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v14}, LfC;->l()Lsn1;

    move-result-object v5

    sget-object v7, Le11;->a:Le11;

    invoke-static {v14, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    invoke-virtual {v14}, LfC;->c0()V

    move-object/from16 v17, v7

    iget-boolean v7, v14, LfC;->S:Z

    if-eqz v7, :cond_13

    invoke-virtual {v14, v15}, LfC;->k(Lte0;)V

    goto :goto_9

    :cond_13
    invoke-virtual {v14}, LfC;->m0()V

    :goto_9
    invoke-static {v14, v3, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v14, v5, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4, v14, v11, v14, v10}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v14, v6, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-wide v9, Li30;->f:J

    iget-object v0, v8, LN30;->f:LF92;

    shr-int/lit8 v1, v29, 0x3

    and-int/lit8 v1, v1, 0xe

    or-int/lit16 v1, v1, 0x180

    const/16 v27, 0x0

    const v28, 0xfffa

    move-object v3, v8

    const/4 v8, 0x0

    move-wide v4, v12

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    move-object/from16 v25, v14

    const-wide/16 v14, 0x0

    const/4 v6, 0x1

    const/16 v16, 0x0

    move-object/from16 v7, v17

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    move-object/from16 v24, v0

    move/from16 v26, v1

    move-object v1, v7

    const/4 v0, 0x0

    move-object/from16 v7, p1

    invoke-static/range {v7 .. v28}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    iget-object v3, v3, LN30;->f:LF92;

    shr-int/lit8 v7, v29, 0x6

    and-int/lit8 v7, v7, 0xe

    or-int/lit16 v7, v7, 0x180

    move-object/from16 v24, v3

    move-wide v9, v4

    move/from16 v26, v7

    move-object/from16 v7, p2

    invoke-static/range {v7 .. v28}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v14, v25

    invoke-virtual {v14, v6}, LfC;->p(Z)V

    sget v3, Lv30;->d:F

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v3

    invoke-static {v14, v3}, LGz0;->q(LXB;Lh11;)V

    invoke-static {v2, v14, v0}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v7

    const/16 v0, 0x32

    int-to-float v0, v0

    invoke-static {v1, v0}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v9

    const/16 v15, 0x61b8

    const/16 v16, 0x68

    const/4 v10, 0x0

    sget-object v11, LaF;->b:LwN;

    const/4 v12, 0x0

    invoke-static/range {v7 .. v16}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    invoke-virtual {v14, v6}, LfC;->p(Z)V

    goto :goto_a

    :cond_14
    invoke-virtual {v14}, LfC;->R()V

    :goto_a
    invoke-virtual {v14}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_15

    new-instance v0, LuB;

    const/4 v2, 0x2

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    move/from16 v1, p5

    invoke-direct/range {v0 .. v6}, LuB;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_15
    return-void
.end method

.method public static g(Landroid/widget/EdgeEffect;FFLcR;)F
    .locals 8

    sget v0, LSY;->a:F

    const v0, 0x43c10b3d

    invoke-interface {p3}, LcR;->getDensity()F

    move-result p3

    mul-float/2addr p3, v0

    const/high16 v0, 0x43200000    # 160.0f

    mul-float/2addr p3, v0

    const v0, 0x3f570a3d    # 0.84f

    mul-float/2addr p3, v0

    float-to-double v0, p3

    const p3, 0x3eb33333    # 0.35f

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v2

    mul-float/2addr v2, p3

    float-to-double v2, v2

    sget p3, LSY;->a:F

    float-to-double v4, p3

    mul-double/2addr v4, v0

    div-double/2addr v2, v4

    invoke-static {v2, v3}, Ljava/lang/Math;->log(D)D

    move-result-wide v0

    sget-wide v2, LSY;->b:D

    sget-wide v6, LSY;->c:D

    div-double/2addr v2, v6

    mul-double/2addr v2, v0

    invoke-static {v2, v3}, Ljava/lang/Math;->exp(D)D

    move-result-wide v0

    mul-double/2addr v0, v4

    double-to-float p3, v0

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x0

    const/16 v2, 0x1f

    if-lt v0, v2, :cond_0

    invoke-static {p0}, Lwe;->c(Landroid/widget/EdgeEffect;)F

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v1

    :goto_0
    mul-float/2addr v3, p2

    cmpg-float p2, p3, v3

    if-gtz p2, :cond_3

    invoke-static {p1}, Lfk0;->l0(F)I

    move-result p2

    if-lt v0, v2, :cond_1

    invoke-virtual {p0, p2}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    return p1

    :cond_1
    invoke-virtual {p0}, Landroid/widget/EdgeEffect;->isFinished()Z

    move-result p3

    if-eqz p3, :cond_2

    invoke-virtual {p0, p2}, Landroid/widget/EdgeEffect;->onAbsorb(I)V

    :cond_2
    return p1

    :cond_3
    return v1
.end method

.method public static final h(Ldo1;Z[Lal0;F)F
    .locals 6

    array-length v0, p2

    const/high16 v1, 0x7fc00000    # Float.NaN

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v0, :cond_3

    aget-object v4, p2, v3

    invoke-virtual {p0, v4}, Ldo1;->c(Lal0;)F

    move-result v4

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-nez v5, :cond_1

    cmpl-float v5, v4, v1

    if-lez v5, :cond_0

    const/4 v5, 0x1

    goto :goto_1

    :cond_0
    move v5, v2

    :goto_1
    if-ne p1, v5, :cond_2

    :cond_1
    move v1, v4

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result p0

    if-eqz p0, :cond_4

    return p3

    :cond_4
    return v1
.end method

.method public static final i(II)V
    .locals 3

    if-ltz p0, :cond_0

    if-ge p0, p1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "index ("

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, ") is out of bound of [0, "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 p0, 0x29

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static k(Z)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    throw p0
.end method

.method public static l(ZLjava/lang/String;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p0
.end method

.method public static m(Ljava/lang/Object;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    throw p0
.end method

.method public static n(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p0
.end method

.method public static final o(Lo02;ILK1;Z)Z
    .locals 2

    sget-object v0, LR81;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, Lo02;->d:I

    if-ne v1, p1, :cond_1

    iput-object p2, p0, Lo02;->c:LK1;

    const/4 p1, 0x1

    if-eqz p3, :cond_0

    iget p2, p0, Lo02;->e:I

    add-int/2addr p2, p1

    iput p2, p0, Lo02;->e:I

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_2

    :cond_0
    :goto_0
    add-int/2addr v1, p1

    iput v1, p0, Lo02;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    monitor-exit v0

    return p1

    :goto_2
    monitor-exit v0

    throw p0
.end method

.method public static final p(LEL0;LPL0;LxZ1;)Ljava/util/List;
    .locals 10

    iget-object v0, p2, LxZ1;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    iget v1, v0, LX31;->c:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_0

    move v1, v3

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    if-nez v1, :cond_1

    iget-object v1, p1, LPL0;->a:LlX1;

    invoke-virtual {v1}, LlX1;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object p0, Ls00;->a:Ls00;

    return-object p0

    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iget-object p2, p2, LxZ1;->b:Ljava/lang/Object;

    check-cast p2, LX31;

    iget p2, p2, LX31;->c:I

    if-eqz p2, :cond_9

    new-instance p2, LBx0;

    iget v4, v0, LX31;->c:I

    const-string v5, "MutableVector is empty."

    if-eqz v4, :cond_8

    iget-object v6, v0, LX31;->a:[Ljava/lang/Object;

    aget-object v7, v6, v2

    check-cast v7, LrL0;

    iget v7, v7, LrL0;->a:I

    move v8, v2

    :goto_1
    if-ge v8, v4, :cond_3

    aget-object v9, v6, v8

    check-cast v9, LrL0;

    iget v9, v9, LrL0;->a:I

    if-ge v9, v7, :cond_2

    move v7, v9

    :cond_2
    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_3
    if-ltz v7, :cond_4

    goto :goto_2

    :cond_4
    const-string v4, "negative minIndex"

    invoke-static {v4}, Lvw0;->a(Ljava/lang/String;)V

    :goto_2
    iget v4, v0, LX31;->c:I

    if-eqz v4, :cond_7

    iget-object v0, v0, LX31;->a:[Ljava/lang/Object;

    aget-object v5, v0, v2

    check-cast v5, LrL0;

    iget v5, v5, LrL0;->b:I

    move v6, v2

    :goto_3
    if-ge v6, v4, :cond_6

    aget-object v8, v0, v6

    check-cast v8, LrL0;

    iget v8, v8, LrL0;->b:I

    if-le v8, v5, :cond_5

    move v5, v8

    :cond_5
    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    :cond_6
    invoke-interface {p0}, LEL0;->a()I

    move-result v0

    sub-int/2addr v0, v3

    invoke-static {v5, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-direct {p2, v7, v0, v3}, Lzx0;-><init>(III)V

    goto :goto_4

    :cond_7
    new-instance p0, Ljava/util/NoSuchElementException;

    invoke-direct {p0, v5}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    new-instance p0, Ljava/util/NoSuchElementException;

    invoke-direct {p0, v5}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_9
    sget-object p2, LBx0;->d:LBx0;

    :goto_4
    iget-object v0, p1, LPL0;->a:LlX1;

    invoke-virtual {v0}, LlX1;->size()I

    move-result v0

    :goto_5
    if-ge v2, v0, :cond_c

    invoke-virtual {p1, v2}, LPL0;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LOL0;

    iget-object v4, v3, LOL0;->a:Ljava/lang/Object;

    iget v3, v3, LOL0;->c:I

    invoke-static {p0, v4, v3}, LH02;->w(LEL0;Ljava/lang/Object;I)I

    move-result v3

    iget v4, p2, Lzx0;->a:I

    iget v5, p2, Lzx0;->b:I

    if-gt v3, v5, :cond_a

    if-gt v4, v3, :cond_a

    goto :goto_6

    :cond_a
    if-ltz v3, :cond_b

    invoke-interface {p0}, LEL0;->a()I

    move-result v4

    if-ge v3, v4, :cond_b

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_b
    :goto_6
    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :cond_c
    iget p0, p2, Lzx0;->a:I

    iget p1, p2, Lzx0;->b:I

    if-gt p0, p1, :cond_d

    :goto_7
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eq p0, p1, :cond_d

    add-int/lit8 p0, p0, 0x1

    goto :goto_7

    :cond_d
    return-object v1
.end method

.method public static q(II)I
    .locals 5

    int-to-long v0, p0

    int-to-long v2, p1

    add-long/2addr v0, v2

    long-to-int v2, v0

    int-to-long v3, v2

    cmp-long v0, v0, v3

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return v2

    :cond_1
    new-instance v0, Ljava/lang/ArithmeticException;

    const-string v1, ", "

    const-string v2, ")"

    const-string v3, "overflow: checkedAdd("

    invoke-static {p0, v3, p1, v1, v2}, LGD0;->g(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static r(JJ)J
    .locals 9

    add-long v0, p0, p2

    xor-long v2, p0, p2

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    const/4 v3, 0x0

    const/4 v6, 0x1

    if-gez v2, :cond_0

    move v2, v6

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    xor-long v7, p0, v0

    cmp-long v4, v7, v4

    if-ltz v4, :cond_1

    move v3, v6

    :cond_1
    or-int/2addr v2, v3

    if-eqz v2, :cond_2

    return-wide v0

    :cond_2
    new-instance v0, Ljava/lang/ArithmeticException;

    const-string v1, "overflow: checkedAdd("

    const-string v2, ", "

    invoke-static {p0, p1, v1, v2}, LMm1;->v(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string p1, ")"

    invoke-static {p2, p3, p1, p0}, LGD0;->i(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final s(Lh11;LAS1;)Lh11;
    .locals 2

    const/4 v0, 0x0

    const v1, 0x7e7ff

    invoke-static {p0, v0, v0, p1, v1}, LCg2;->Y(Lh11;FFLAS1;I)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final t(Lh11;)Lh11;
    .locals 3

    const/4 v0, 0x0

    const v1, 0x7efff

    const/4 v2, 0x0

    invoke-static {p0, v2, v2, v0, v1}, LCg2;->Y(Lh11;FFLAS1;I)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static u(II)I
    .locals 4

    sget-object v0, Ljava/math/RoundingMode;->CEILING:Ljava/math/RoundingMode;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p1, :cond_4

    div-int v1, p0, p1

    mul-int v2, p1, v1

    sub-int v2, p0, v2

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    xor-int/2addr p0, p1

    shr-int/lit8 p0, p0, 0x1f

    or-int/lit8 p0, p0, 0x1

    sget-object v3, Lvx0;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v3, v0

    packed-switch v0, :pswitch_data_0

    new-instance p0, Ljava/lang/AssertionError;

    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    throw p0

    :pswitch_0
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    move-result v0

    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    sub-int/2addr p1, v0

    sub-int/2addr v0, p1

    if-nez v0, :cond_1

    sget-object p0, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    sget-object p0, Ljava/math/RoundingMode;->HALF_EVEN:Ljava/math/RoundingMode;

    goto :goto_1

    :cond_1
    if-lez v0, :cond_2

    goto :goto_0

    :pswitch_1
    if-lez p0, :cond_2

    goto :goto_0

    :pswitch_2
    if-gez p0, :cond_2

    :goto_0
    :pswitch_3
    add-int/2addr v1, p0

    return v1

    :pswitch_4
    if-nez v2, :cond_3

    :cond_2
    :goto_1
    :pswitch_5
    return v1

    :cond_3
    new-instance p0, Ljava/lang/ArithmeticException;

    const-string p1, "mode was UNNECESSARY, but rounding was necessary"

    invoke-direct {p0, p1}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4
    new-instance p0, Ljava/lang/ArithmeticException;

    const-string p1, "/ by zero"

    invoke-direct {p0, p1}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_5
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static v(JJLjava/math/RoundingMode;)J
    .locals 8

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    div-long v0, p0, p2

    mul-long v2, p2, v0

    sub-long v2, p0, v2

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-nez v6, :cond_0

    goto :goto_1

    :cond_0
    xor-long/2addr p0, p2

    const/16 v7, 0x3f

    shr-long/2addr p0, v7

    long-to-int p0, p0

    or-int/lit8 p0, p0, 0x1

    sget-object p1, LzT0;->a:[I

    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget p1, p1, v7

    packed-switch p1, :pswitch_data_0

    new-instance p0, Ljava/lang/AssertionError;

    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    throw p0

    :pswitch_0
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    move-result-wide v2

    invoke-static {p2, p3}, Ljava/lang/Math;->abs(J)J

    move-result-wide p1

    sub-long/2addr p1, v2

    sub-long/2addr v2, p1

    cmp-long p1, v2, v4

    if-nez p1, :cond_1

    sget-object p1, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    if-eq p4, p1, :cond_2

    sget-object p1, Ljava/math/RoundingMode;->HALF_EVEN:Ljava/math/RoundingMode;

    if-ne p4, p1, :cond_3

    const-wide/16 p1, 0x1

    and-long/2addr p1, v0

    cmp-long p1, p1, v4

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_1
    if-lez p1, :cond_3

    goto :goto_0

    :pswitch_1
    if-lez p0, :cond_3

    goto :goto_0

    :pswitch_2
    if-gez p0, :cond_3

    :cond_2
    :goto_0
    :pswitch_3
    int-to-long p0, p0

    add-long/2addr v0, p0

    return-wide v0

    :pswitch_4
    if-nez v6, :cond_4

    :cond_3
    :goto_1
    :pswitch_5
    return-wide v0

    :cond_4
    new-instance p0, Ljava/lang/ArithmeticException;

    const-string p1, "mode was UNNECESSARY, but rounding was necessary"

    invoke-direct {p0, p1}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_5
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static final w(JJ)Z
    .locals 0

    cmp-long p0, p0, p2

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static x(Lqs;)Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lqs;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p0}, Lqs;->size()I

    move-result v2

    if-ge v1, v2, :cond_4

    invoke-virtual {p0, v1}, Lqs;->a(I)B

    move-result v2

    const/16 v3, 0x22

    if-eq v2, v3, :cond_3

    const/16 v3, 0x27

    if-eq v2, v3, :cond_2

    const/16 v3, 0x5c

    if-eq v2, v3, :cond_1

    packed-switch v2, :pswitch_data_0

    const/16 v4, 0x20

    if-lt v2, v4, :cond_0

    const/16 v4, 0x7e

    if-gt v2, v4, :cond_0

    int-to-char v2, v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    ushr-int/lit8 v3, v2, 0x6

    and-int/lit8 v3, v3, 0x3

    add-int/lit8 v3, v3, 0x30

    int-to-char v3, v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    ushr-int/lit8 v3, v2, 0x3

    and-int/lit8 v3, v3, 0x7

    add-int/lit8 v3, v3, 0x30

    int-to-char v3, v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    and-int/lit8 v2, v2, 0x7

    add-int/lit8 v2, v2, 0x30

    int-to-char v2, v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_0
    const-string v2, "\\r"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_1
    const-string v2, "\\f"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_2
    const-string v2, "\\v"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_3
    const-string v2, "\\n"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_4
    const-string v2, "\\t"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_5
    const-string v2, "\\b"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_6
    const-string v2, "\\a"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    const-string v2, "\\\\"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_2
    const-string v2, "\\\'"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_3
    const-string v2, "\\\""

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_0

    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final y(Lhq1;LkC;Ljava/lang/String;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LkC;->a()Lyj1;

    move-result-object p1

    iget-object p0, p0, Lhq1;->a:LXD0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "baseClass"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x1

    const/4 v0, 0x0

    invoke-static {p1, v0}, LCg2;->a0(ILjava/lang/Object;)Z

    invoke-static {p2, p0}, LUv2;->q0(Ljava/lang/String;LXD0;)V

    throw v0
.end method

.method public static final z(Lhq1;LI00;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LI00;->a()Lyj1;

    move-result-object p1

    iget-object p0, p0, Lhq1;->a:LXD0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "baseClass"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p2}, LXD0;->g(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    invoke-static {p1, v0}, LCg2;->a0(ILjava/lang/Object;)Z

    :goto_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    sget-object p2, LIF1;->a:LJF1;

    invoke-virtual {p2, p1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    invoke-interface {p1}, LXD0;->i()Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    :cond_1
    invoke-static {p2, p0}, LUv2;->q0(Ljava/lang/String;LXD0;)V

    throw v0
.end method


# virtual methods
.method public abstract j()Ljava/lang/String;
.end method
