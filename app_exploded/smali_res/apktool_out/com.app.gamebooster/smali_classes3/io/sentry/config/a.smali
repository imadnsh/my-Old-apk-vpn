.class public abstract Lio/sentry/config/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Ljava/lang/Boolean;

.field public static b:Lio/sentry/internal/debugmeta/c;


# direct methods
.method public static final A(Landroid/view/View;)Landroid/view/Window;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lio/sentry/android/replay/F;->a:Ljava/lang/Object;

    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    const-string v0, "getRootView(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lio/sentry/android/replay/F;->a:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Class;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lio/sentry/android/replay/F;->b:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Field;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    const-string v0, "null cannot be cast to non-null type android.view.Window"

    invoke-static {p0, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Landroid/view/Window;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static B(Landroid/view/View;)Ljava/lang/String;
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    const/4 v1, -0x1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_2

    const/high16 v1, -0x1000000

    and-int/2addr v1, v0

    if-nez v1, :cond_0

    const v1, 0xffffff

    and-int/2addr v1, v0

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    if-nez p0, :cond_1

    const-string p0, ""

    return-object p0

    :cond_1
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    :cond_2
    :goto_0
    return-object v2
.end method

.method public static D(Ljava/util/Date;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    invoke-static {v0, v1}, Lio/sentry/config/a;->E(J)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static E(J)Ljava/lang/String;
    .locals 20

    move-wide/from16 v0, p0

    const-wide v2, -0xb1d069b5400L

    cmp-long v2, v0, v2

    const/16 v4, 0x2e

    const/16 v5, 0x54

    const/4 v6, 0x5

    const/16 v7, 0x18

    const/4 v8, 0x3

    const/16 v9, 0x3a

    const/16 v10, 0x2d

    const/4 v11, 0x4

    const/4 v12, 0x1

    const/4 v13, 0x0

    const/4 v14, 0x2

    if-gez v2, :cond_0

    new-instance v2, Ljava/util/GregorianCalendar;

    new-instance v15, Ljava/util/SimpleTimeZone;

    const-string v3, "UTC"

    invoke-direct {v15, v13, v3}, Ljava/util/SimpleTimeZone;-><init>(ILjava/lang/String;)V

    invoke-direct {v2, v15}, Ljava/util/GregorianCalendar;-><init>(Ljava/util/TimeZone;)V

    invoke-virtual {v2, v0, v1}, Ljava/util/Calendar;->setTimeInMillis(J)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v2, v12}, Ljava/util/Calendar;->get(I)I

    move-result v1

    invoke-static {v0, v1, v11}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v14}, Ljava/util/Calendar;->get(I)I

    move-result v1

    add-int/2addr v1, v12

    invoke-static {v0, v1, v14}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/util/Calendar;->get(I)I

    move-result v1

    invoke-static {v0, v1, v14}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/16 v1, 0xb

    invoke-virtual {v2, v1}, Ljava/util/Calendar;->get(I)I

    move-result v1

    invoke-static {v0, v1, v14}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/16 v1, 0xc

    invoke-virtual {v2, v1}, Ljava/util/Calendar;->get(I)I

    move-result v1

    invoke-static {v0, v1, v14}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/16 v1, 0xd

    invoke-virtual {v2, v1}, Ljava/util/Calendar;->get(I)I

    move-result v1

    invoke-static {v0, v1, v14}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/16 v1, 0xe

    invoke-virtual {v2, v1}, Ljava/util/Calendar;->get(I)I

    move-result v1

    invoke-static {v0, v1, v8}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    const/16 v1, 0x5a

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const-wide/32 v2, 0x5265c00

    invoke-static {v0, v1, v2, v3}, Lio/sentry/config/a;->t(JJ)J

    move-result-wide v16

    invoke-static {v0, v1, v2, v3}, Lio/sentry/config/a;->t(JJ)J

    move-result-wide v18

    mul-long v18, v18, v2

    sub-long v0, v0, v18

    long-to-int v0, v0

    const-wide/32 v1, 0xafa6c

    add-long v1, v16, v1

    move v15, v12

    move v3, v13

    const-wide/32 v12, 0x23ab1

    invoke-static {v1, v2, v12, v13}, Lio/sentry/config/a;->t(JJ)J

    move-result-wide v16

    mul-long v12, v12, v16

    sub-long/2addr v1, v12

    long-to-int v1, v1

    div-int/lit16 v2, v1, 0x5b4

    sub-int v2, v1, v2

    const v12, 0x8eac

    div-int v12, v1, v12

    add-int/2addr v12, v2

    const v2, 0x23ab0

    div-int v2, v1, v2

    sub-int/2addr v12, v2

    div-int/lit16 v12, v12, 0x16d

    move/from16 p0, v3

    int-to-long v3, v12

    const-wide/16 v18, 0x190

    mul-long v16, v16, v18

    add-long v3, v16, v3

    long-to-int v3, v3

    mul-int/lit16 v4, v12, 0x16d

    div-int/lit8 v13, v12, 0x4

    add-int/2addr v13, v4

    div-int/lit8 v12, v12, 0x64

    sub-int/2addr v13, v12

    sub-int/2addr v1, v13

    mul-int/lit8 v4, v1, 0x5

    add-int/2addr v4, v14

    div-int/lit16 v4, v4, 0x99

    mul-int/lit16 v12, v4, 0x99

    add-int/2addr v12, v14

    div-int/2addr v12, v6

    sub-int/2addr v1, v12

    add-int/2addr v1, v15

    const/16 v6, 0xa

    if-ge v4, v6, :cond_1

    add-int/2addr v4, v8

    goto :goto_0

    :cond_1
    add-int/lit8 v4, v4, -0x9

    :goto_0
    if-gt v4, v14, :cond_2

    move v6, v15

    goto :goto_1

    :cond_2
    move/from16 v6, p0

    :goto_1
    add-int/2addr v3, v6

    filled-new-array {v3, v4, v1}, [I

    move-result-object v1

    const v3, 0x36ee80

    div-int v4, v0, v3

    mul-int/2addr v3, v4

    sub-int/2addr v0, v3

    const v3, 0xea60

    div-int v6, v0, v3

    mul-int/2addr v3, v6

    sub-int/2addr v0, v3

    div-int/lit16 v3, v0, 0x3e8

    mul-int/lit16 v12, v3, 0x3e8

    sub-int/2addr v0, v12

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12, v7}, Ljava/lang/StringBuilder;-><init>(I)V

    aget v7, v1, p0

    invoke-static {v12, v7, v11}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    aget v7, v1, v15

    invoke-static {v12, v7, v14}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    aget v1, v1, v14

    invoke-static {v12, v1, v14}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {v12, v4, v14}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {v12, v6, v14}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {v12, v3, v14}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    const/16 v2, 0x2e

    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {v12, v0, v8}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    const/16 v1, 0x5a

    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static F(Landroid/content/Context;)Z
    .locals 3

    const-string v0, "The application context is required."

    invoke-static {p0, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v1

    const-string v2, "android.permission.ACCESS_NETWORK_STATE"

    invoke-virtual {p0, v2, v0, v1}, Landroid/content/Context;->checkPermission(Ljava/lang/String;II)I

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final G(Lio/sentry/android/replay/t;Lio/sentry/android/replay/t;)Z
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "newState"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lio/sentry/android/replay/s;->a:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x1

    const/4 v1, 0x0

    packed-switch p0, :pswitch_data_0

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :pswitch_0
    return v1

    :pswitch_1
    sget-object p0, Lio/sentry/android/replay/t;->STARTED:Lio/sentry/android/replay/t;

    if-eq p1, p0, :cond_1

    sget-object p0, Lio/sentry/android/replay/t;->CLOSED:Lio/sentry/android/replay/t;

    if-ne p1, p0, :cond_0

    goto :goto_0

    :cond_0
    return v1

    :cond_1
    :goto_0
    return v0

    :pswitch_2
    sget-object p0, Lio/sentry/android/replay/t;->RESUMED:Lio/sentry/android/replay/t;

    if-eq p1, p0, :cond_3

    sget-object p0, Lio/sentry/android/replay/t;->STOPPED:Lio/sentry/android/replay/t;

    if-eq p1, p0, :cond_3

    sget-object p0, Lio/sentry/android/replay/t;->CLOSED:Lio/sentry/android/replay/t;

    if-ne p1, p0, :cond_2

    goto :goto_1

    :cond_2
    return v1

    :cond_3
    :goto_1
    return v0

    :pswitch_3
    sget-object p0, Lio/sentry/android/replay/t;->PAUSED:Lio/sentry/android/replay/t;

    if-eq p1, p0, :cond_5

    sget-object p0, Lio/sentry/android/replay/t;->STOPPED:Lio/sentry/android/replay/t;

    if-eq p1, p0, :cond_5

    sget-object p0, Lio/sentry/android/replay/t;->CLOSED:Lio/sentry/android/replay/t;

    if-ne p1, p0, :cond_4

    goto :goto_2

    :cond_4
    return v1

    :cond_5
    :goto_2
    return v0

    :pswitch_4
    sget-object p0, Lio/sentry/android/replay/t;->PAUSED:Lio/sentry/android/replay/t;

    if-eq p1, p0, :cond_7

    sget-object p0, Lio/sentry/android/replay/t;->STOPPED:Lio/sentry/android/replay/t;

    if-eq p1, p0, :cond_7

    sget-object p0, Lio/sentry/android/replay/t;->CLOSED:Lio/sentry/android/replay/t;

    if-ne p1, p0, :cond_6

    goto :goto_3

    :cond_6
    return v1

    :cond_7
    :goto_3
    return v0

    :pswitch_5
    sget-object p0, Lio/sentry/android/replay/t;->STARTED:Lio/sentry/android/replay/t;

    if-eq p1, p0, :cond_9

    sget-object p0, Lio/sentry/android/replay/t;->CLOSED:Lio/sentry/android/replay/t;

    if-ne p1, p0, :cond_8

    goto :goto_4

    :cond_8
    return v1

    :cond_9
    :goto_4
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static I(Landroidx/compose/ui/node/LayoutNode;)Z
    .locals 5

    sget-object v0, Lio/sentry/config/a;->a:Ljava/lang/Boolean;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object p0

    invoke-virtual {p0}, Lk91;->c1()Z

    move-result p0

    return p0

    :cond_0
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const-string v3, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator"

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    invoke-static {}, Lio/sentry/config/a;->z()Lio/sentry/internal/debugmeta/c;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/internal/debugmeta/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/reflect/Method;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Lk91;

    invoke-virtual {p0}, Lk91;->c1()Z

    move-result p0

    return p0

    :cond_1
    if-nez v0, :cond_2

    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v0

    invoke-virtual {v0}, Lk91;->c1()Z

    move-result v0

    sput-object v1, Lio/sentry/config/a;->a:Ljava/lang/Boolean;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sput-object v0, Lio/sentry/config/a;->a:Ljava/lang/Boolean;

    invoke-static {}, Lio/sentry/config/a;->z()Lio/sentry/internal/debugmeta/c;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/internal/debugmeta/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/reflect/Method;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p0, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Lk91;

    invoke-virtual {p0}, Lk91;->c1()Z

    move-result p0

    return p0

    :cond_2
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static J(Ljava/lang/StringBuilder;II)V
    .locals 1

    if-gez p1, :cond_0

    const/16 v0, 0x2d

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    neg-int p1, p1

    invoke-static {p0, p1, p2}, Lio/sentry/config/a;->J(Ljava/lang/StringBuilder;II)V

    return-void

    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    sub-int/2addr p2, v0

    :goto_0
    if-lez p2, :cond_1

    const/16 v0, 0x30

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 p2, p2, -0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method

.method public static K(IILjava/lang/String;)I
    .locals 5

    if-ltz p0, :cond_2

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-gt p1, v0, :cond_2

    if-ge p0, p1, :cond_2

    const/4 v0, 0x0

    move v1, p0

    :goto_0
    if-ge v1, p1, :cond_1

    invoke-virtual {p2, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x30

    if-lt v2, v3, :cond_0

    const/16 v4, 0x39

    if-gt v2, v4, :cond_0

    mul-int/lit8 v0, v0, 0xa

    add-int/2addr v0, v2

    sub-int/2addr v0, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/NumberFormatException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Invalid number: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    return v0

    :cond_2
    new-instance p0, Ljava/lang/NumberFormatException;

    invoke-direct {p0, p2}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static L(Ljava/lang/String;)J
    .locals 25

    move-object/from16 v0, p0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x4

    invoke-static {v2, v3, v0}, Lio/sentry/config/a;->K(IILjava/lang/String;)I

    move-result v4

    const/16 v5, 0x2d

    invoke-static {v0, v3, v5}, Lio/sentry/config/a;->d(Ljava/lang/String;IC)Z

    move-result v6

    if-eqz v6, :cond_0

    const/4 v6, 0x5

    goto :goto_0

    :cond_0
    move v6, v3

    :goto_0
    add-int/lit8 v7, v6, 0x2

    invoke-static {v6, v7, v0}, Lio/sentry/config/a;->K(IILjava/lang/String;)I

    move-result v8

    invoke-static {v0, v7, v5}, Lio/sentry/config/a;->d(Ljava/lang/String;IC)Z

    move-result v9

    if-eqz v9, :cond_1

    add-int/lit8 v7, v6, 0x3

    :cond_1
    add-int/lit8 v6, v7, 0x2

    invoke-static {v7, v6, v0}, Lio/sentry/config/a;->K(IILjava/lang/String;)I

    move-result v9

    const/16 v10, 0x54

    invoke-static {v0, v6, v10}, Lio/sentry/config/a;->d(Ljava/lang/String;IC)Z

    move-result v10

    const-string v13, "Invalid time zone"

    const-string v2, "Invalid trailing characters"

    const-wide/32 v17, 0xea60

    const-wide/32 v19, 0x36ee80

    const/16 v21, -0x1

    move/from16 v22, v3

    const-string v3, "Invalid time zone indicator"

    const/16 v14, 0x3a

    const/16 v12, 0x5a

    const/16 v11, 0x2b

    const/4 v15, 0x1

    if-nez v10, :cond_10

    if-ne v6, v1, :cond_2

    new-instance v0, Ljava/util/GregorianCalendar;

    sub-int/2addr v8, v15

    invoke-direct {v0, v4, v8, v9}, Ljava/util/GregorianCalendar;-><init>(III)V

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v0

    return-wide v0

    :cond_2
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-eq v10, v12, :cond_4

    if-eq v10, v11, :cond_4

    if-ne v10, v5, :cond_3

    goto :goto_1

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Invalid date separator"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    :goto_1
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    move-result v6

    if-ne v6, v12, :cond_5

    add-int/lit8 v7, v7, 0x3

    const/4 v11, 0x0

    goto :goto_4

    :cond_5
    if-eq v6, v11, :cond_7

    if-ne v6, v5, :cond_6

    goto :goto_2

    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    :goto_2
    if-ne v6, v11, :cond_8

    move/from16 v21, v15

    :cond_8
    add-int/lit8 v3, v7, 0x3

    add-int/lit8 v5, v7, 0x5

    invoke-static {v3, v5, v0}, Lio/sentry/config/a;->K(IILjava/lang/String;)I

    move-result v3

    invoke-static {v0, v5, v14}, Lio/sentry/config/a;->d(Ljava/lang/String;IC)Z

    move-result v6

    if-eqz v6, :cond_9

    add-int/lit8 v5, v7, 0x6

    :cond_9
    add-int/lit8 v6, v5, 0x2

    if-lt v1, v6, :cond_a

    invoke-static {v5, v6, v0}, Lio/sentry/config/a;->K(IILjava/lang/String;)I

    move-result v0

    move v7, v6

    goto :goto_3

    :cond_a
    move v7, v5

    const/4 v0, 0x0

    :goto_3
    if-ltz v3, :cond_f

    const/16 v5, 0x17

    if-gt v3, v5, :cond_f

    if-ltz v0, :cond_f

    const/16 v5, 0x3b

    if-gt v0, v5, :cond_f

    int-to-long v5, v3

    mul-long v5, v5, v19

    int-to-long v10, v0

    mul-long v10, v10, v17

    add-long/2addr v10, v5

    long-to-int v0, v10

    mul-int v21, v21, v0

    move/from16 v11, v21

    const/4 v15, 0x0

    :goto_4
    if-nez v15, :cond_b

    if-ne v7, v1, :cond_c

    :cond_b
    const/16 v0, 0x62e

    goto :goto_5

    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_5
    if-lt v4, v0, :cond_d

    if-ne v4, v0, :cond_e

    const/16 v0, 0xa

    if-lt v8, v0, :cond_d

    if-ne v8, v0, :cond_e

    const/16 v0, 0xf

    if-ge v9, v0, :cond_e

    :cond_d
    move v5, v8

    move v6, v9

    goto :goto_6

    :cond_e
    invoke-static {v4, v8, v9}, Lio/sentry/config/a;->R(III)V

    move v6, v9

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v7, 0x0

    move v5, v8

    const/4 v8, 0x0

    invoke-static/range {v4 .. v11}, Lio/sentry/config/a;->q(IIIIIIII)J

    move-result-wide v0

    return-wide v0

    :goto_6
    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v4 .. v11}, Lio/sentry/config/a;->r(IIIIIIII)J

    move-result-wide v0

    return-wide v0

    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_10
    move v6, v8

    move v8, v9

    invoke-static {v4, v6, v8}, Lio/sentry/config/a;->R(III)V

    add-int/lit8 v9, v7, 0x3

    add-int/lit8 v10, v7, 0x5

    invoke-static {v9, v10, v0}, Lio/sentry/config/a;->K(IILjava/lang/String;)I

    move-result v9

    invoke-static {v0, v10, v14}, Lio/sentry/config/a;->d(Ljava/lang/String;IC)Z

    move-result v23

    if-eqz v23, :cond_11

    add-int/lit8 v10, v7, 0x6

    :cond_11
    add-int/lit8 v7, v10, 0x2

    invoke-static {v10, v7, v0}, Lio/sentry/config/a;->K(IILjava/lang/String;)I

    move-result v15

    invoke-static {v0, v7, v14}, Lio/sentry/config/a;->d(Ljava/lang/String;IC)Z

    move-result v24

    if-eqz v24, :cond_12

    add-int/lit8 v7, v10, 0x3

    :cond_12
    if-le v1, v7, :cond_1b

    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-eq v10, v12, :cond_1b

    if-eq v10, v11, :cond_1b

    if-eq v10, v5, :cond_1b

    add-int/lit8 v10, v7, 0x2

    invoke-static {v7, v10, v0}, Lio/sentry/config/a;->K(IILjava/lang/String;)I

    move-result v14

    const/16 v5, 0x3b

    if-le v14, v5, :cond_13

    const/16 v5, 0x3f

    if-ge v14, v5, :cond_13

    const/16 v14, 0x3b

    :cond_13
    const/16 v5, 0x2e

    invoke-static {v0, v10, v5}, Lio/sentry/config/a;->d(Ljava/lang/String;IC)Z

    move-result v5

    if-eqz v5, :cond_1a

    add-int/lit8 v5, v7, 0x3

    move v10, v5

    :goto_7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v11

    if-ge v10, v11, :cond_15

    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    move-result v11

    const/16 v12, 0x30

    if-lt v11, v12, :cond_16

    const/16 v12, 0x39

    if-le v11, v12, :cond_14

    goto :goto_8

    :cond_14
    add-int/lit8 v10, v10, 0x1

    const/16 v12, 0x5a

    goto :goto_7

    :cond_15
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v10

    :cond_16
    :goto_8
    if-eq v10, v5, :cond_19

    add-int/lit8 v7, v7, 0x6

    invoke-static {v10, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    invoke-static {v5, v7, v0}, Lio/sentry/config/a;->K(IILjava/lang/String;)I

    move-result v11

    sub-int/2addr v7, v5

    const/4 v5, 0x1

    if-eq v7, v5, :cond_18

    const/4 v5, 0x2

    if-eq v7, v5, :cond_17

    goto :goto_9

    :cond_17
    mul-int/lit8 v11, v11, 0xa

    goto :goto_9

    :cond_18
    mul-int/lit8 v11, v11, 0x64

    :goto_9
    move v7, v10

    move v10, v11

    goto :goto_a

    :cond_19
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Missing millisecond digits"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1a
    move v7, v10

    const/4 v10, 0x0

    goto :goto_a

    :cond_1b
    const/4 v10, 0x0

    const/4 v14, 0x0

    :goto_a
    if-ltz v9, :cond_29

    const/16 v5, 0x17

    if-gt v9, v5, :cond_29

    if-ltz v15, :cond_29

    const/16 v5, 0x3b

    if-gt v15, v5, :cond_29

    if-ltz v14, :cond_29

    if-gt v14, v5, :cond_29

    if-ltz v10, :cond_29

    const/16 v5, 0x3e7

    if-gt v10, v5, :cond_29

    if-le v1, v7, :cond_28

    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v11, 0x5a

    if-ne v5, v11, :cond_1c

    const/16 v23, 0x1

    add-int/lit8 v7, v7, 0x1

    move v3, v9

    move v5, v10

    move/from16 v16, v23

    const/4 v11, 0x0

    goto :goto_d

    :cond_1c
    const/16 v11, 0x2b

    const/16 v23, 0x1

    if-eq v5, v11, :cond_1e

    const/16 v12, 0x2d

    if-ne v5, v12, :cond_1d

    goto :goto_b

    :cond_1d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1e
    :goto_b
    if-ne v5, v11, :cond_1f

    move/from16 v21, v23

    :cond_1f
    add-int/lit8 v3, v7, 0x1

    add-int/lit8 v5, v7, 0x3

    invoke-static {v3, v5, v0}, Lio/sentry/config/a;->K(IILjava/lang/String;)I

    move-result v3

    const/16 v11, 0x3a

    invoke-static {v0, v5, v11}, Lio/sentry/config/a;->d(Ljava/lang/String;IC)Z

    move-result v11

    if-eqz v11, :cond_20

    add-int/lit8 v5, v7, 0x4

    :cond_20
    add-int/lit8 v7, v5, 0x2

    if-lt v1, v7, :cond_21

    invoke-static {v5, v7, v0}, Lio/sentry/config/a;->K(IILjava/lang/String;)I

    move-result v0

    goto :goto_c

    :cond_21
    move v7, v5

    const/4 v0, 0x0

    :goto_c
    if-ltz v3, :cond_27

    const/16 v5, 0x17

    if-gt v3, v5, :cond_27

    if-ltz v0, :cond_27

    const/16 v5, 0x3b

    if-gt v0, v5, :cond_27

    int-to-long v11, v3

    mul-long v11, v11, v19

    move v3, v9

    move v5, v10

    int-to-long v9, v0

    mul-long v9, v9, v17

    add-long/2addr v9, v11

    long-to-int v0, v9

    mul-int v21, v21, v0

    move/from16 v11, v21

    const/16 v16, 0x0

    :goto_d
    if-nez v16, :cond_22

    if-ne v7, v1, :cond_23

    :cond_22
    const/16 v0, 0x62e

    goto :goto_e

    :cond_23
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_e
    if-lt v4, v0, :cond_26

    if-ne v4, v0, :cond_25

    const/16 v0, 0xa

    if-lt v6, v0, :cond_24

    if-ne v6, v0, :cond_25

    const/16 v0, 0xf

    if-ge v8, v0, :cond_25

    :cond_24
    move v7, v3

    move v10, v5

    move v5, v6

    move v6, v8

    :goto_f
    move v9, v14

    move v8, v15

    goto :goto_10

    :cond_25
    move v7, v3

    move v10, v5

    move v5, v6

    move v6, v8

    move v9, v14

    move v8, v15

    invoke-static/range {v4 .. v11}, Lio/sentry/config/a;->q(IIIIIIII)J

    move-result-wide v0

    return-wide v0

    :cond_26
    move v10, v5

    move v5, v6

    move v6, v8

    move v7, v3

    goto :goto_f

    :goto_10
    invoke-static/range {v4 .. v11}, Lio/sentry/config/a;->r(IIIIIIII)J

    move-result-wide v0

    return-wide v0

    :cond_27
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_28
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "No time zone indicator"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_29
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Invalid time"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static M(Ljava/io/InputStream;)[B
    .locals 6

    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    const/16 v1, 0x400

    :try_start_0
    new-array v2, v1, [B

    :goto_0
    const/4 v3, 0x0

    invoke-virtual {p0, v2, v3, v1}, Ljava/io/InputStream;->read([BII)I

    move-result v4

    const/4 v5, -0x1

    if-eq v4, v5, :cond_0

    invoke-virtual {v0, v2, v3, v4}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V

    return-object p0

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p0
.end method

.method public static final N(Landroid/view/View;Lio/sentry/android/replay/C;)V
    .locals 1

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    :goto_0
    return-void
.end method

.method public static O(Lio/sentry/Y1;Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    if-eqz v0, :cond_0

    const-string v0, "event_id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_0
    const-string v0, "contexts"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/Y1;->c:Lio/sentry/protocol/u;

    if-eqz v0, :cond_1

    const-string v0, "sdk"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->c:Lio/sentry/protocol/u;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_1
    iget-object v0, p0, Lio/sentry/Y1;->d:Lio/sentry/protocol/r;

    if-eqz v0, :cond_2

    const-string v0, "request"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->d:Lio/sentry/protocol/r;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_2
    iget-object v0, p0, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    const-string v0, "tags"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_3
    iget-object v0, p0, Lio/sentry/Y1;->f:Ljava/lang/String;

    if-eqz v0, :cond_4

    const-string v0, "release"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->f:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_4
    iget-object v0, p0, Lio/sentry/Y1;->g:Ljava/lang/String;

    if-eqz v0, :cond_5

    const-string v0, "environment"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->g:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_5
    iget-object v0, p0, Lio/sentry/Y1;->h:Ljava/lang/String;

    if-eqz v0, :cond_6

    const-string v0, "platform"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->h:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_6
    iget-object v0, p0, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    if-eqz v0, :cond_7

    const-string v0, "user"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_7
    iget-object v0, p0, Lio/sentry/Y1;->k:Ljava/lang/String;

    if-eqz v0, :cond_8

    const-string v0, "server_name"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->k:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_8
    iget-object v0, p0, Lio/sentry/Y1;->l:Ljava/lang/String;

    if-eqz v0, :cond_9

    const-string v0, "dist"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->l:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_9
    iget-object v0, p0, Lio/sentry/Y1;->m:Ljava/util/List;

    if-eqz v0, :cond_a

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_a

    const-string v0, "breadcrumbs"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->m:Ljava/util/List;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_a
    iget-object v0, p0, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    if-eqz v0, :cond_b

    const-string v0, "debug_meta"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_b
    iget-object v0, p0, Lio/sentry/Y1;->o:Ljava/util/AbstractMap;

    if-eqz v0, :cond_c

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    const-string v0, "extra"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object p1

    iget-object p0, p0, Lio/sentry/Y1;->o:Ljava/util/AbstractMap;

    invoke-interface {p1, p2, p0}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_c
    return-void
.end method

.method public static final P(LiE1;)Landroid/graphics/Rect;
    .locals 6

    new-instance v0, Landroid/graphics/Rect;

    iget v1, p0, LiE1;->a:F

    float-to-double v1, v1

    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    move-result-wide v1

    double-to-float v1, v1

    float-to-int v1, v1

    iget v2, p0, LiE1;->b:F

    float-to-double v2, v2

    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    move-result-wide v2

    double-to-float v2, v2

    float-to-int v2, v2

    iget v3, p0, LiE1;->c:F

    float-to-double v3, v3

    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v3

    double-to-float v3, v3

    float-to-int v3, v3

    iget p0, p0, LiE1;->d:F

    float-to-double v4, p0

    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v4

    double-to-float p0, v4

    float-to-int p0, p0

    invoke-direct {v0, v1, v2, v3, p0}, Landroid/graphics/Rect;-><init>(IIII)V

    return-object v0
.end method

.method public static final Q(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;Lio/sentry/z2;Lio/sentry/ILogger;Ljava/util/List;)V
    .locals 6

    const-string v0, "options"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logger"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Landroid/view/ViewGroup;

    if-nez v0, :cond_0

    goto :goto_3

    :cond_0
    sget-object v0, Lio/sentry/android/replay/viewhierarchy/b;->a:Ljava/lang/Object;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "AndroidComposeView"

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    :try_start_0
    instance-of v0, p0, LJj1;

    if-eqz v0, :cond_2

    move-object v0, p0

    check-cast v0, LJj1;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_4

    invoke-interface {v0}, LJj1;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    const/4 v1, 0x1

    invoke-static {v0, p1, v1, p2, p3}, Lio/sentry/android/replay/viewhierarchy/b;->b(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/g;ZLio/sentry/z2;Lio/sentry/ILogger;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :goto_1
    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Error traversing Compose tree. Most likely you\'re using an unsupported version of\nandroidx.compose.ui:ui. The minimum supported version is 1.5.0. If it\'s a newer\nversion, please open a github issue with the version you\'re using, so we can add\nsupport for it."

    new-array v4, v2, [Ljava/lang/Object;

    invoke-interface {p3, v1, v0, v3, v4}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v1, "io.sentry.replay.compose.fail-fast"

    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "true"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_9

    :cond_4
    :goto_2
    check-cast p0, Landroid/view/ViewGroup;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-nez v0, :cond_5

    :goto_3
    return-void

    :cond_5
    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    :goto_4
    if-ge v2, v1, :cond_8

    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    invoke-static {v3, p1, p2}, Lio/sentry/config/a;->u(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;Lio/sentry/z2;)Lio/sentry/android/replay/viewhierarchy/g;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz p4, :cond_6

    instance-of v5, v4, Lio/sentry/android/replay/viewhierarchy/e;

    if-eqz v5, :cond_6

    iget-boolean v5, v4, Lio/sentry/android/replay/viewhierarchy/g;->e:Z

    if-eqz v5, :cond_6

    invoke-interface {p4, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_6
    invoke-static {v3, v4, p2, p3, p4}, Lio/sentry/config/a;->Q(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;Lio/sentry/z2;Lio/sentry/ILogger;Ljava/util/List;)V

    :cond_7
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_8
    iput-object v0, p1, Lio/sentry/android/replay/viewhierarchy/g;->g:Ljava/util/ArrayList;

    return-void

    :cond_9
    throw v0
.end method

.method public static R(III)V
    .locals 2

    const/4 v0, 0x1

    if-lt p0, v0, :cond_4

    if-lt p1, v0, :cond_4

    const/16 v1, 0xc

    if-gt p1, v1, :cond_4

    if-lt p2, v0, :cond_4

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 p0, 0x4

    if-eq p1, p0, :cond_0

    const/4 p0, 0x6

    if-eq p1, p0, :cond_0

    const/16 p0, 0x9

    if-eq p1, p0, :cond_0

    const/16 p0, 0xb

    if-eq p1, p0, :cond_0

    const/16 p0, 0x1f

    goto :goto_0

    :cond_0
    const/16 p0, 0x1e

    goto :goto_0

    :cond_1
    rem-int/lit8 p1, p0, 0x4

    if-nez p1, :cond_3

    rem-int/lit8 p1, p0, 0x64

    if-nez p1, :cond_2

    rem-int/lit16 p0, p0, 0x190

    if-nez p0, :cond_3

    :cond_2
    const/16 p0, 0x1d

    goto :goto_0

    :cond_3
    const/16 p0, 0x1c

    :goto_0
    if-gt p2, p0, :cond_4

    return-void

    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Invalid date"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final a(Landroid/view/View;Landroid/view/ViewTreeObserver$OnDrawListener;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/view/ViewTreeObserver;->addOnDrawListener(Landroid/view/ViewTreeObserver$OnDrawListener;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    :goto_0
    return-void
.end method

.method public static b(Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    const-string v0, "10"

    :try_start_0
    new-instance v1, Ljava/math/BigInteger;

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/16 v0, 0x10

    invoke-direct {v1, p0, v0}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v1}, Ljava/math/BigInteger;->toByteArray()[B

    move-result-object p0

    invoke-static {p0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object p0

    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->get()B

    const-string v0, "%08x-%04x-%04x-%04x-%04x%08x"

    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v1

    invoke-static {v1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object v3

    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v1

    invoke-static {v1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object v4

    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v1

    invoke-static {v1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object v5

    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v1

    invoke-static {v1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object v6

    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    filled-new-array/range {v2 .. v7}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/nio/BufferUnderflowException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static c(Landroid/app/Activity;Lio/sentry/ILogger;Lio/sentry/android/core/T;)Landroid/graphics/Bitmap;
    .locals 9

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-nez v0, :cond_7

    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-nez v0, :cond_7

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p0

    if-nez p0, :cond_0

    sget-object p0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string p2, "Activity window is null, not taking screenshot."

    new-array v0, v2, [Ljava/lang/Object;

    invoke-interface {p1, p0, p2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v1

    :cond_0
    invoke-virtual {p0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_1

    sget-object p0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string p2, "DecorView is null, not taking screenshot."

    new-array v0, v2, [Ljava/lang/Object;

    invoke-interface {p1, p0, p2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v1

    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_2

    sget-object p0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string p2, "Root view is null, not taking screenshot."

    new-array v0, v2, [Ljava/lang/Object;

    invoke-interface {p1, p0, p2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v1

    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v3

    if-lez v3, :cond_6

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v3

    if-gtz v3, :cond_3

    goto/16 :goto_4

    :cond_3
    :try_start_0
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v3

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    sget-object v4, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    invoke-static {v3, v0, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    new-instance v3, Ljava/util/concurrent/CountDownLatch;

    const/4 v4, 0x1

    invoke-direct {v3, v4}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, Landroid/os/HandlerThread;

    const-string v5, "SentryScreenshot"

    invoke-direct {p2, v5}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    new-instance v5, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v6, -0x1

    invoke-direct {v5, v6}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    new-instance v6, Landroid/os/Handler;

    invoke-virtual {p2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v7

    invoke-direct {v6, v7}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v7, Lio/sentry/android/core/internal/util/j;

    const/4 v8, 0x0

    invoke-direct {v7, v8, v5, v3}, Lio/sentry/android/core/internal/util/j;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p0, v0, v7, v6}, Landroid/view/PixelCopy;->request(Landroid/view/Window;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V

    sget-object p0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v6, 0x3e8

    invoke-virtual {v3, v6, v7, p0}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    move-result p0

    if-eqz p0, :cond_4

    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez p0, :cond_4

    move v2, v4

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_4
    :goto_0
    :try_start_2
    invoke-virtual {p2}, Landroid/os/HandlerThread;->quit()Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p0

    goto :goto_3

    :goto_1
    :try_start_3
    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Taking screenshot using PixelCopy failed."

    invoke-interface {p1, v3, v4, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_0

    :goto_2
    if-nez v2, :cond_5

    :try_start_4
    sget-object p0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p2, "PixelCopy failed for screenshot capture (result=%d)."

    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1, p0, p2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v1

    :cond_5
    return-object v0

    :catchall_2
    move-exception p0

    invoke-virtual {p2}, Landroid/os/HandlerThread;->quit()Z

    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_3
    sget-object p2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v0, "Taking screenshot failed."

    invoke-interface {p1, p2, v0, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v1

    :cond_6
    :goto_4
    sget-object p0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string p2, "View\'s width and height is zeroed, not taking screenshot."

    new-array v0, v2, [Ljava/lang/Object;

    invoke-interface {p1, p0, p2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v1

    :cond_7
    sget-object p0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string p2, "Activity isn\'t valid, not taking screenshot."

    new-array v0, v2, [Ljava/lang/Object;

    invoke-interface {p1, p0, p2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v1
.end method

.method public static d(Ljava/lang/String;IC)Z
    .locals 1

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-ge p1, v0, :cond_0

    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    move-result p0

    if-ne p0, p2, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final e(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Bitmap;IIIIFF)V
    .locals 1

    const-string v0, "destCanvas"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "destPaint"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tmpSrc"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tmpDst"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sourceBitmap"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sub-int/2addr p5, p7

    int-to-float p5, p5

    mul-float/2addr p5, p9

    sub-int/2addr p6, p8

    int-to-float p6, p6

    mul-float/2addr p6, p10

    invoke-virtual {p4}, Landroid/graphics/Bitmap;->getWidth()I

    move-result p7

    invoke-virtual {p4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p8

    const/4 v0, 0x0

    invoke-virtual {p2, v0, v0, p7, p8}, Landroid/graphics/Rect;->set(IIII)V

    invoke-virtual {p4}, Landroid/graphics/Bitmap;->getWidth()I

    move-result p7

    int-to-float p7, p7

    mul-float/2addr p7, p9

    add-float/2addr p7, p5

    invoke-virtual {p4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p8

    int-to-float p8, p8

    mul-float/2addr p8, p10

    add-float/2addr p8, p6

    invoke-virtual {p3, p5, p6, p7, p8}, Landroid/graphics/RectF;->set(FFFF)V

    invoke-virtual {p0, p4, p2, p3, p1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    return-void
.end method

.method public static f(Landroid/graphics/Bitmap;Lio/sentry/ILogger;)[B
    .locals 4

    const/4 v0, 0x0

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_3

    :cond_0
    :try_start_0
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    const/4 v3, 0x0

    invoke-virtual {p0, v2, v3, v1}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result p0

    if-gtz p0, :cond_1

    sget-object p0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v2, "Screenshot is 0 bytes, not attaching the image."

    new-array v3, v3, [Ljava/lang/Object;

    invoke-interface {p1, p0, v2, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-object v0

    :catchall_0
    move-exception p0

    goto :goto_2

    :catchall_1
    move-exception p0

    goto :goto_0

    :cond_1
    :try_start_3
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    return-object p0

    :goto_0
    :try_start_5
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_1

    :catchall_2
    move-exception v1

    :try_start_6
    invoke-virtual {p0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_2
    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v2, "Compressing bitmap failed."

    invoke-interface {p1, v1, v2, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_2
    :goto_3
    return-object v0
.end method

.method public static g(Ljava/io/FileInputStream;Ljava/io/File;)Ljava/io/FileInputStream;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->isTracingEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lio/sentry/instrumentation/file/d;

    invoke-static {p0, p1}, Lio/sentry/instrumentation/file/d;->c(Ljava/io/FileInputStream;Ljava/io/File;)Lio/sentry/instrumentation/file/b;

    move-result-object p0

    invoke-direct {v0, p0}, Lio/sentry/instrumentation/file/d;-><init>(Lio/sentry/instrumentation/file/b;)V

    return-object v0

    :cond_0
    return-object p0
.end method

.method public static h(Ljava/io/FileInputStream;Ljava/io/FileDescriptor;)Ljava/io/FileInputStream;
    .locals 5

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->isTracingEnabled()Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lio/sentry/instrumentation/file/d;

    sget-boolean v1, Lio/sentry/util/k;->a:Z

    if-eqz v1, :cond_0

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/h0;->l()Lio/sentry/r0;

    move-result-object v1

    goto :goto_0

    :cond_0
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/h0;->c()Lio/sentry/p0;

    move-result-object v1

    :goto_0
    const/4 v2, 0x0

    if-eqz v1, :cond_1

    const-string v3, "file.read"

    invoke-interface {v1, v3}, Lio/sentry/p0;->i(Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    new-instance v3, Lio/sentry/instrumentation/file/b;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v4

    invoke-interface {v4}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v4

    invoke-direct {v3, v2, v1, p0, v4}, Lio/sentry/instrumentation/file/b;-><init>(Ljava/io/File;Lio/sentry/p0;Ljava/io/Closeable;Lio/sentry/U2;)V

    invoke-direct {v0, v3, p1}, Lio/sentry/instrumentation/file/d;-><init>(Lio/sentry/instrumentation/file/b;Ljava/io/FileDescriptor;)V

    return-object v0

    :cond_2
    return-object p0
.end method

.method public static i(Ljava/io/FileInputStream;Ljava/lang/String;)Ljava/io/FileInputStream;
    .locals 2

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->isTracingEnabled()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lio/sentry/instrumentation/file/d;

    if-eqz p1, :cond_0

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {p0, v1}, Lio/sentry/instrumentation/file/d;->c(Ljava/io/FileInputStream;Ljava/io/File;)Lio/sentry/instrumentation/file/b;

    move-result-object p0

    invoke-direct {v0, p0}, Lio/sentry/instrumentation/file/d;-><init>(Lio/sentry/instrumentation/file/b;)V

    return-object v0

    :cond_1
    return-object p0
.end method

.method public static j(Ljava/io/File;Ljava/io/FileOutputStream;Z)Ljava/io/FileOutputStream;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->isTracingEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lio/sentry/instrumentation/file/e;

    invoke-static {p0, p1, p2}, Lio/sentry/instrumentation/file/e;->c(Ljava/io/File;Ljava/io/FileOutputStream;Z)Lio/sentry/instrumentation/file/b;

    move-result-object p0

    invoke-direct {v0, p0}, Lio/sentry/instrumentation/file/e;-><init>(Lio/sentry/instrumentation/file/b;)V

    return-object v0

    :cond_0
    return-object p1
.end method

.method public static k(Ljava/io/FileOutputStream;Ljava/io/File;)Ljava/io/FileOutputStream;
    .locals 2

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->isTracingEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lio/sentry/instrumentation/file/e;

    const/4 v1, 0x0

    invoke-static {p1, p0, v1}, Lio/sentry/instrumentation/file/e;->c(Ljava/io/File;Ljava/io/FileOutputStream;Z)Lio/sentry/instrumentation/file/b;

    move-result-object p0

    invoke-direct {v0, p0}, Lio/sentry/instrumentation/file/e;-><init>(Lio/sentry/instrumentation/file/b;)V

    return-object v0

    :cond_0
    return-object p0
.end method

.method public static l(Ljava/io/FileOutputStream;Ljava/lang/String;Z)Ljava/io/FileOutputStream;
    .locals 2

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->isTracingEnabled()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lio/sentry/instrumentation/file/e;

    if-eqz p1, :cond_0

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1, p0, p2}, Lio/sentry/instrumentation/file/e;->c(Ljava/io/File;Ljava/io/FileOutputStream;Z)Lio/sentry/instrumentation/file/b;

    move-result-object p0

    invoke-direct {v0, p0}, Lio/sentry/instrumentation/file/e;-><init>(Lio/sentry/instrumentation/file/b;)V

    return-object v0

    :cond_1
    return-object p0
.end method

.method public static m(Lio/sentry/Y1;Ljava/lang/String;Lio/sentry/o1;Lio/sentry/ILogger;)Z
    .locals 6

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x8

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, -0x1

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "platform"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v5, 0xd

    goto/16 :goto_0

    :sswitch_1
    const-string v0, "request"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v5, 0xc

    goto/16 :goto_0

    :sswitch_2
    const-string v0, "release"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v5, 0xb

    goto/16 :goto_0

    :sswitch_3
    const-string v0, "event_id"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v5, 0xa

    goto/16 :goto_0

    :sswitch_4
    const-string v0, "extra"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v5, 0x9

    goto/16 :goto_0

    :sswitch_5
    const-string v0, "user"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto/16 :goto_0

    :cond_5
    move v5, v1

    goto/16 :goto_0

    :sswitch_6
    const-string v0, "tags"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_0

    :cond_6
    const/4 v5, 0x7

    goto :goto_0

    :sswitch_7
    const-string v0, "dist"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    goto :goto_0

    :cond_7
    const/4 v5, 0x6

    goto :goto_0

    :sswitch_8
    const-string v0, "sdk"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    goto :goto_0

    :cond_8
    const/4 v5, 0x5

    goto :goto_0

    :sswitch_9
    const-string v0, "breadcrumbs"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    goto :goto_0

    :cond_9
    const/4 v5, 0x4

    goto :goto_0

    :sswitch_a
    const-string v0, "environment"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_a

    goto :goto_0

    :cond_a
    const/4 v5, 0x3

    goto :goto_0

    :sswitch_b
    const-string v0, "contexts"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_b

    goto :goto_0

    :cond_b
    move v5, v2

    goto :goto_0

    :sswitch_c
    const-string v0, "server_name"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_c

    goto :goto_0

    :cond_c
    move v5, v4

    goto :goto_0

    :sswitch_d
    const-string v0, "debug_meta"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_d

    goto :goto_0

    :cond_d
    move v5, v3

    :goto_0
    packed-switch v5, :pswitch_data_0

    return v3

    :pswitch_0
    invoke-interface {p2}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/Y1;->h:Ljava/lang/String;

    return v4

    :pswitch_1
    new-instance p1, Lio/sentry/clientreport/a;

    const/16 v0, 0x13

    invoke-direct {p1, v0}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {p2, p3, p1}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/protocol/r;

    iput-object p1, p0, Lio/sentry/Y1;->d:Lio/sentry/protocol/r;

    return v4

    :pswitch_2
    invoke-interface {p2}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/Y1;->f:Ljava/lang/String;

    return v4

    :pswitch_3
    new-instance p1, Lio/sentry/clientreport/a;

    const/16 v0, 0x17

    invoke-direct {p1, v0}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {p2, p3, p1}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/protocol/w;

    iput-object p1, p0, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    return v4

    :pswitch_4
    invoke-interface {p2}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    invoke-static {p1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/Y1;->o:Ljava/util/AbstractMap;

    return v4

    :pswitch_5
    new-instance p1, Lio/sentry/protocol/D;

    invoke-direct {p1, v2}, Lio/sentry/protocol/D;-><init>(I)V

    invoke-interface {p2, p3, p1}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/protocol/I;

    iput-object p1, p0, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    return v4

    :pswitch_6
    invoke-interface {p2}, Lio/sentry/o1;->c0()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    invoke-static {p1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    return v4

    :pswitch_7
    invoke-interface {p2}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/Y1;->l:Ljava/lang/String;

    return v4

    :pswitch_8
    new-instance p1, Lio/sentry/clientreport/a;

    const/16 v0, 0x15

    invoke-direct {p1, v0}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {p2, p3, p1}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/protocol/u;

    iput-object p1, p0, Lio/sentry/Y1;->c:Lio/sentry/protocol/u;

    return v4

    :pswitch_9
    new-instance p1, Lio/sentry/f;

    invoke-direct {p1, v3}, Lio/sentry/f;-><init>(I)V

    invoke-interface {p2, p3, p1}, Lio/sentry/o1;->f0(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/Y1;->m:Ljava/util/List;

    return v4

    :pswitch_a
    invoke-interface {p2}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/Y1;->g:Ljava/lang/String;

    return v4

    :pswitch_b
    invoke-static {p2, p3}, Lio/sentry/clientreport/a;->c(Lio/sentry/o1;Lio/sentry/ILogger;)Lio/sentry/protocol/e;

    move-result-object p1

    iget-object p0, p0, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-virtual {p0, p1}, Lio/sentry/protocol/e;->m(Lio/sentry/protocol/e;)V

    return v4

    :pswitch_c
    invoke-interface {p2}, Lio/sentry/o1;->O()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/Y1;->k:Ljava/lang/String;

    return v4

    :pswitch_d
    new-instance p1, Lio/sentry/clientreport/a;

    invoke-direct {p1, v1}, Lio/sentry/clientreport/a;-><init>(I)V

    invoke-interface {p2, p3, p1}, Lio/sentry/o1;->B(Lio/sentry/ILogger;Lio/sentry/z0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/protocol/f;

    iput-object p1, p0, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    return v4

    :sswitch_data_0
    .sparse-switch
        -0x6db2cb8f -> :sswitch_d
        -0x2d39e9f9 -> :sswitch_c
        -0x21d07f5c -> :sswitch_b
        -0x51ecded -> :sswitch_a
        -0x3112f30 -> :sswitch_9
        0x1bc3a -> :sswitch_8
        0x2f0da6 -> :sswitch_7
        0x363419 -> :sswitch_6
        0x36ebcb -> :sswitch_5
        0x5c79410 -> :sswitch_4
        0x1093c0e0 -> :sswitch_3
        0x41012807 -> :sswitch_2
        0x414ef28f -> :sswitch_1
        0x6fbd6873 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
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

.method public static n(D)Ljava/math/BigDecimal;
    .locals 1

    invoke-static {p0, p1}, Ljava/math/BigDecimal;->valueOf(D)Ljava/math/BigDecimal;

    move-result-object p0

    const/4 p1, 0x6

    sget-object v0, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    invoke-virtual {p0, p1, v0}, Ljava/math/BigDecimal;->setScale(ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    move-result-object p0

    return-object p0
.end method

.method public static o([B)[B
    .locals 12

    array-length v0, p0

    sget-object v1, Lio/sentry/vendor/a;->d:[B

    div-int/lit8 v2, v0, 0x3

    mul-int/lit8 v2, v2, 0x4

    rem-int/lit8 v3, v0, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eq v3, v5, :cond_1

    if-eq v3, v4, :cond_0

    goto :goto_0

    :cond_0
    add-int/lit8 v2, v2, 0x3

    goto :goto_0

    :cond_1
    add-int/lit8 v2, v2, 0x2

    :goto_0
    new-array v2, v2, [B

    const/4 v3, 0x0

    const/4 v5, -0x1

    move v6, v3

    move v7, v5

    :goto_1
    add-int/lit8 v8, v3, 0x3

    const/16 v9, 0xa

    if-gt v8, v0, :cond_3

    aget-byte v10, p0, v3

    and-int/lit16 v10, v10, 0xff

    shl-int/lit8 v10, v10, 0x10

    add-int/lit8 v11, v3, 0x1

    aget-byte v11, p0, v11

    and-int/lit16 v11, v11, 0xff

    shl-int/lit8 v11, v11, 0x8

    or-int/2addr v10, v11

    add-int/lit8 v3, v3, 0x2

    aget-byte v3, p0, v3

    and-int/lit16 v3, v3, 0xff

    or-int/2addr v3, v10

    shr-int/lit8 v10, v3, 0x12

    and-int/lit8 v10, v10, 0x3f

    aget-byte v10, v1, v10

    aput-byte v10, v2, v6

    add-int/lit8 v10, v6, 0x1

    shr-int/lit8 v11, v3, 0xc

    and-int/lit8 v11, v11, 0x3f

    aget-byte v11, v1, v11

    aput-byte v11, v2, v10

    add-int/lit8 v10, v6, 0x2

    shr-int/lit8 v11, v3, 0x6

    and-int/lit8 v11, v11, 0x3f

    aget-byte v11, v1, v11

    aput-byte v11, v2, v10

    add-int/lit8 v10, v6, 0x3

    and-int/lit8 v3, v3, 0x3f

    aget-byte v3, v1, v3

    aput-byte v3, v2, v10

    add-int/lit8 v3, v6, 0x4

    add-int/2addr v7, v5

    if-nez v7, :cond_2

    add-int/lit8 v6, v6, 0x5

    aput-byte v9, v2, v3

    const/16 v7, 0x13

    :goto_2
    move v3, v8

    goto :goto_1

    :cond_2
    move v6, v3

    goto :goto_2

    :cond_3
    add-int/lit8 v5, v0, -0x1

    if-ne v3, v5, :cond_4

    aget-byte p0, p0, v3

    and-int/lit16 p0, p0, 0xff

    shl-int/lit8 p0, p0, 0x4

    add-int/lit8 v0, v6, 0x1

    shr-int/lit8 v3, p0, 0x6

    and-int/lit8 v3, v3, 0x3f

    aget-byte v3, v1, v3

    aput-byte v3, v2, v6

    and-int/lit8 p0, p0, 0x3f

    aget-byte p0, v1, p0

    aput-byte p0, v2, v0

    return-object v2

    :cond_4
    sub-int/2addr v0, v4

    if-ne v3, v0, :cond_5

    add-int/lit8 v0, v3, 0x1

    aget-byte v3, p0, v3

    and-int/lit16 v3, v3, 0xff

    shl-int/2addr v3, v9

    aget-byte p0, p0, v0

    and-int/lit16 p0, p0, 0xff

    shl-int/2addr p0, v4

    or-int/2addr p0, v3

    add-int/lit8 v0, v6, 0x1

    shr-int/lit8 v3, p0, 0xc

    and-int/lit8 v3, v3, 0x3f

    aget-byte v3, v1, v3

    aput-byte v3, v2, v6

    add-int/2addr v6, v4

    shr-int/lit8 v3, p0, 0x6

    and-int/lit8 v3, v3, 0x3f

    aget-byte v3, v1, v3

    aput-byte v3, v2, v0

    and-int/lit8 p0, p0, 0x3f

    aget-byte p0, v1, p0

    aput-byte p0, v2, v6

    :cond_5
    return-object v2
.end method

.method public static p([B)Ljava/lang/String;
    .locals 2

    :try_start_0
    new-instance v0, Ljava/lang/String;

    invoke-static {p0}, Lio/sentry/config/a;->o([B)[B

    move-result-object p0

    const-string v1, "US-ASCII"

    invoke-direct {v0, p0, v1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p0

    new-instance v0, Ljava/lang/AssertionError;

    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0
.end method

.method public static q(IIIIIIII)J
    .locals 8

    const/4 v0, 0x1

    const/4 v1, 0x2

    if-gt p1, v1, :cond_0

    move v2, v0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    sub-int/2addr p0, v2

    int-to-long v2, p0

    const-wide/16 v4, 0x190

    invoke-static {v2, v3, v4, v5}, Lio/sentry/config/a;->t(JJ)J

    move-result-wide v6

    mul-long/2addr v4, v6

    sub-long/2addr v2, v4

    long-to-int p0, v2

    if-le p1, v1, :cond_1

    const/4 v2, -0x3

    goto :goto_1

    :cond_1
    const/16 v2, 0x9

    :goto_1
    add-int/2addr p1, v2

    mul-int/lit16 p1, p1, 0x99

    add-int/2addr p1, v1

    div-int/lit8 p1, p1, 0x5

    add-int/2addr p1, p2

    sub-int/2addr p1, v0

    mul-int/lit16 p2, p0, 0x16d

    div-int/lit8 v0, p0, 0x4

    add-int/2addr v0, p2

    div-int/lit8 p0, p0, 0x64

    sub-int/2addr v0, p0

    add-int/2addr v0, p1

    const-wide/32 p0, 0x23ab1

    mul-long/2addr v6, p0

    int-to-long p0, v0

    add-long/2addr v6, p0

    const-wide/32 p0, 0xafa6c

    sub-long/2addr v6, p0

    const-wide/32 p0, 0x5265c00

    mul-long/2addr v6, p0

    int-to-long p0, p3

    const-wide/32 p2, 0x36ee80

    mul-long/2addr p0, p2

    add-long/2addr p0, v6

    int-to-long p2, p4

    const-wide/32 v0, 0xea60

    mul-long/2addr p2, v0

    add-long/2addr p2, p0

    int-to-long p0, p5

    const-wide/16 p4, 0x3e8

    mul-long/2addr p0, p4

    add-long/2addr p0, p2

    int-to-long p2, p6

    add-long/2addr p0, p2

    int-to-long p2, p7

    sub-long/2addr p0, p2

    return-wide p0
.end method

.method public static r(IIIIIIII)J
    .locals 3

    new-instance v0, Ljava/util/GregorianCalendar;

    new-instance v1, Ljava/util/SimpleTimeZone;

    const-string v2, "GMT"

    invoke-direct {v1, p7, v2}, Ljava/util/SimpleTimeZone;-><init>(ILjava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/util/GregorianCalendar;-><init>(Ljava/util/TimeZone;)V

    const/4 p7, 0x0

    invoke-virtual {v0, p7}, Ljava/util/Calendar;->setLenient(Z)V

    const/4 p7, 0x1

    invoke-virtual {v0, p7, p0}, Ljava/util/Calendar;->set(II)V

    const/4 p0, 0x2

    sub-int/2addr p1, p7

    invoke-virtual {v0, p0, p1}, Ljava/util/Calendar;->set(II)V

    const/4 p0, 0x5

    invoke-virtual {v0, p0, p2}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xb

    invoke-virtual {v0, p0, p3}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xc

    invoke-virtual {v0, p0, p4}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xd

    invoke-virtual {v0, p0, p5}, Ljava/util/Calendar;->set(II)V

    const/16 p0, 0xe

    invoke-virtual {v0, p0, p6}, Ljava/util/Calendar;->set(II)V

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide p0

    return-wide p0
.end method

.method public static s(Lio/sentry/android/core/SentryAndroidOptions;Landroid/view/View;FFLio/sentry/internal/gestures/a;)Lio/sentry/internal/gestures/b;
    .locals 17

    move-object/from16 v0, p4

    invoke-virtual/range {p0 .. p0}, Lio/sentry/U2;->getGestureTargetLocators()Ljava/util/List;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayDeque;

    invoke-direct {v2}, Ljava/util/ArrayDeque;-><init>()V

    new-instance v3, Lio/sentry/android/core/internal/gestures/i;

    move-object/from16 v4, p1

    move/from16 v5, p2

    move/from16 v6, p3

    invoke-direct {v3, v4, v5, v6}, Lio/sentry/android/core/internal/gestures/i;-><init>(Landroid/view/View;FF)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    const/4 v4, 0x0

    :cond_0
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_e

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/android/core/internal/gestures/i;

    iget-object v6, v5, Lio/sentry/android/core/internal/gestures/i;->a:Landroid/view/View;

    iget v7, v5, Lio/sentry/android/core/internal/gestures/i;->c:F

    iget v5, v5, Lio/sentry/android/core/internal/gestures/i;->b:F

    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    move-result v8

    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    move-result v9

    const/4 v10, 0x0

    cmpg-float v11, v5, v10

    if-ltz v11, :cond_0

    int-to-float v8, v8

    cmpl-float v8, v5, v8

    if-gtz v8, :cond_0

    cmpg-float v8, v7, v10

    if-ltz v8, :cond_0

    int-to-float v8, v9

    cmpl-float v8, v7, v8

    if-gtz v8, :cond_0

    instance-of v8, v6, Landroid/view/ViewGroup;

    if-eqz v8, :cond_4

    move-object v8, v6

    check-cast v8, Landroid/view/ViewGroup;

    invoke-virtual {v8}, Landroid/view/View;->getScrollX()I

    move-result v11

    invoke-virtual {v8}, Landroid/view/View;->getScrollY()I

    move-result v12

    const/4 v13, 0x0

    :goto_0
    invoke-virtual {v8}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v14

    if-ge v13, v14, :cond_4

    invoke-virtual {v8, v13}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v14

    if-eqz v14, :cond_3

    int-to-float v15, v11

    add-float/2addr v15, v5

    invoke-virtual {v14}, Landroid/view/View;->getLeft()I

    move-result v3

    int-to-float v3, v3

    sub-float/2addr v15, v3

    int-to-float v3, v12

    add-float/2addr v3, v7

    const/16 p1, 0x1

    invoke-virtual {v14}, Landroid/view/View;->getTop()I

    move-result v9

    int-to-float v9, v9

    sub-float/2addr v3, v9

    invoke-virtual {v14}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object v9

    if-eqz v9, :cond_1

    invoke-virtual {v9}, Landroid/graphics/Matrix;->isIdentity()Z

    move-result v16

    if-nez v16, :cond_1

    const/16 p2, 0x0

    new-instance v10, Landroid/graphics/Matrix;

    invoke-direct {v10}, Landroid/graphics/Matrix;-><init>()V

    invoke-virtual {v9, v10}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    move-result v9

    if-eqz v9, :cond_2

    const/4 v9, 0x2

    new-array v9, v9, [F

    aput v15, v9, p2

    aput v3, v9, p1

    invoke-virtual {v10, v9}, Landroid/graphics/Matrix;->mapPoints([F)V

    aget v15, v9, p2

    aget v3, v9, p1

    goto :goto_1

    :cond_1
    const/16 p2, 0x0

    :cond_2
    :goto_1
    new-instance v9, Lio/sentry/android/core/internal/gestures/i;

    invoke-direct {v9, v14, v15, v3}, Lio/sentry/android/core/internal/gestures/i;-><init>(Landroid/view/View;FF)V

    invoke-virtual {v2, v9}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    const/16 p1, 0x1

    const/16 p2, 0x0

    :goto_2
    add-int/lit8 v13, v13, 0x1

    goto :goto_0

    :cond_4
    const/16 p1, 0x1

    const/16 p2, 0x0

    move/from16 v3, p2

    :goto_3
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    if-ge v3, v5, :cond_0

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/android/core/internal/gestures/a;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lio/sentry/internal/gestures/a;->CLICKABLE:Lio/sentry/internal/gestures/a;

    if-ne v0, v7, :cond_6

    invoke-virtual {v6}, Landroid/view/View;->isClickable()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    move-result v8

    if-nez v8, :cond_6

    invoke-static {v6}, Lio/sentry/config/a;->B(Landroid/view/View;)Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_5

    goto :goto_6

    :cond_5
    invoke-static {v6}, Lio/sentry/config/a;->w(Landroid/view/KeyEvent$Callback;)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Lio/sentry/internal/gestures/b;

    invoke-direct {v9, v6, v8, v5}, Lio/sentry/internal/gestures/b;-><init>(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_7

    :cond_6
    sget-object v8, Lio/sentry/internal/gestures/a;->SCROLLABLE:Lio/sentry/internal/gestures/a;

    if-ne v0, v8, :cond_b

    iget-object v5, v5, Lio/sentry/android/core/internal/gestures/a;->a:Lio/sentry/util/f;

    invoke-virtual {v5}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-nez v5, :cond_7

    move/from16 v5, p2

    goto :goto_4

    :cond_7
    const-class v5, Landroidx/core/view/ScrollingView;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v5

    :goto_4
    if-nez v5, :cond_8

    const-class v5, Landroid/widget/AbsListView;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v5

    if-nez v5, :cond_8

    const-class v5, Landroid/widget/ScrollView;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v5

    if-eqz v5, :cond_9

    :cond_8
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    move-result v5

    if-nez v5, :cond_9

    move/from16 v5, p1

    goto :goto_5

    :cond_9
    move/from16 v5, p2

    :goto_5
    if-eqz v5, :cond_b

    invoke-static {v6}, Lio/sentry/config/a;->B(Landroid/view/View;)Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_a

    goto :goto_6

    :cond_a
    invoke-static {v6}, Lio/sentry/config/a;->w(Landroid/view/KeyEvent$Callback;)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Lio/sentry/internal/gestures/b;

    invoke-direct {v9, v6, v8, v5}, Lio/sentry/internal/gestures/b;-><init>(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_7

    :cond_b
    :goto_6
    const/4 v9, 0x0

    :goto_7
    if-eqz v9, :cond_d

    if-ne v0, v7, :cond_c

    move-object v4, v9

    goto :goto_8

    :cond_c
    sget-object v5, Lio/sentry/internal/gestures/a;->SCROLLABLE:Lio/sentry/internal/gestures/a;

    if-ne v0, v5, :cond_d

    return-object v9

    :cond_d
    :goto_8
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_3

    :cond_e
    return-object v4
.end method

.method public static t(JJ)J
    .locals 6

    div-long v0, p0, p2

    mul-long v2, p2, v0

    sub-long v2, p0, v2

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    xor-long/2addr p0, p2

    const/16 p2, 0x3f

    shr-long/2addr p0, p2

    long-to-int p0, p0

    or-int/lit8 p0, p0, 0x1

    if-gez p0, :cond_1

    int-to-long p0, p0

    add-long/2addr v0, p0

    :cond_1
    :goto_0
    return-wide v0
.end method

.method public static u(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;Lio/sentry/z2;)Lio/sentry/android/replay/viewhierarchy/g;
    .locals 13

    move-object v1, p2

    const-string v2, "options"

    invoke-static {p2, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v5, 0x0

    if-eqz v2, :cond_5

    invoke-virtual {p0}, Landroid/view/View;->getWindowVisibility()I

    move-result v2

    if-eqz v2, :cond_0

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    move-object v2, p0

    :goto_0
    instance-of v6, v2, Landroid/view/View;

    if-eqz v6, :cond_4

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x1d

    if-lt v6, v7, :cond_1

    move-object v6, v2

    check-cast v6, Landroid/view/View;

    invoke-static {v6}, LBB1;->a(Landroid/view/View;)F

    move-result v6

    goto :goto_1

    :cond_1
    const/high16 v6, 0x3f800000    # 1.0f

    :goto_1
    check-cast v2, Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getAlpha()F

    move-result v7

    cmpg-float v7, v7, v3

    if-lez v7, :cond_3

    cmpg-float v6, v6, v3

    if-lez v6, :cond_3

    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    move-result v6

    if-eqz v6, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    goto :goto_0

    :cond_3
    :goto_2
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_3

    :cond_4
    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    new-instance v6, Landroid/graphics/Point;

    invoke-direct {v6}, Landroid/graphics/Point;-><init>()V

    invoke-virtual {p0, v2, v6}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;Landroid/graphics/Point;)Z

    move-result v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    new-instance v7, Lkotlin/Pair;

    invoke-direct {v7, v6, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v6, v7

    goto :goto_3

    :cond_5
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v6, Lkotlin/Pair;

    invoke-direct {v6, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_3
    iget-object v2, v6, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    iget-object v2, v6, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v8, v2

    check-cast v8, Landroid/graphics/Rect;

    const/4 v2, 0x0

    const/4 v6, 0x1

    if-eqz v7, :cond_14

    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v9

    instance-of v10, v9, Ljava/lang/String;

    if-eqz v10, :cond_6

    check-cast v9, Ljava/lang/String;

    goto :goto_4

    :cond_6
    move-object v9, v5

    :goto_4
    const-string v10, "toLowerCase(...)"

    if-eqz v9, :cond_7

    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v9, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "sentry-unmask"

    invoke-static {v9, v11, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v9

    if-ne v9, v6, :cond_7

    goto :goto_5

    :cond_7
    const v9, 0x7f0a02dd

    invoke-virtual {p0, v9}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v11

    const-string v12, "unmask"

    invoke-static {v11, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_9

    :goto_5
    invoke-virtual {p2}, Lio/sentry/z2;->d()V

    :cond_8
    :goto_6
    move v1, v2

    goto/16 :goto_10

    :cond_9
    invoke-virtual {p0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object v11

    instance-of v12, v11, Ljava/lang/String;

    if-eqz v12, :cond_a

    check-cast v11, Ljava/lang/String;

    goto :goto_7

    :cond_a
    move-object v11, v5

    :goto_7
    if-eqz v11, :cond_b

    sget-object v12, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v11, v12}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v11, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "sentry-mask"

    invoke-static {v11, v10, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    if-ne v10, v6, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual {p0, v9}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v9

    const-string v10, "mask"

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_c

    :goto_8
    invoke-virtual {p2}, Lio/sentry/z2;->d()V

    :goto_9
    move v1, v6

    goto/16 :goto_10

    :cond_c
    iget-object v9, v1, Lio/sentry/z2;->c:Ljava/lang/String;

    if-nez v9, :cond_d

    move v9, v2

    goto :goto_a

    :cond_d
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9

    :goto_a
    if-nez v9, :cond_f

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v9

    if-eqz v9, :cond_f

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v9

    const-string v10, "getParent(...)"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v10, v1, Lio/sentry/z2;->d:Ljava/lang/String;

    if-nez v10, :cond_e

    move v9, v2

    goto :goto_b

    :cond_e
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9

    :goto_b
    if-eqz v9, :cond_f

    :goto_c
    goto :goto_6

    :cond_f
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v9

    iget-object v10, v1, Lio/sentry/z2;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    const-string v11, "getUnmaskViewClasses(...)"

    invoke-static {v10, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_d
    if-eqz v9, :cond_11

    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/util/concurrent/CopyOnWriteArraySet;->contains(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_10

    move v9, v6

    goto :goto_e

    :cond_10
    invoke-virtual {v9}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v9

    goto :goto_d

    :cond_11
    move v9, v2

    :goto_e
    if-eqz v9, :cond_12

    goto :goto_c

    :cond_12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v9

    iget-object v1, v1, Lio/sentry/z2;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    const-string v10, "getMaskViewClasses(...)"

    invoke-static {v1, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_f
    if-eqz v9, :cond_8

    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v1, v10}, Ljava/util/concurrent/CopyOnWriteArraySet;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_13

    goto :goto_9

    :cond_13
    invoke-virtual {v9}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v9

    goto :goto_f

    :goto_10
    if-eqz v1, :cond_14

    move v9, v6

    goto :goto_11

    :cond_14
    move v9, v2

    :goto_11
    instance-of v1, p0, Landroid/widget/TextView;

    if-eqz v1, :cond_17

    move-object v0, p0

    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    move-result-object v1

    if-eqz v1, :cond_15

    new-instance v5, Lio/sentry/W1;

    const/4 v2, 0x5

    invoke-direct {v5, v1, v2}, Lio/sentry/W1;-><init>(Ljava/lang/Object;I)V

    :cond_15
    move-object v1, v5

    invoke-virtual {v0}, Landroid/widget/TextView;->getCurrentTextColor()I

    move-result v2

    const/high16 v5, -0x1000000

    or-int/2addr v2, v5

    move v5, v3

    invoke-virtual {v0}, Landroid/widget/TextView;->getTotalPaddingLeft()I

    move-result v3

    :try_start_0
    invoke-virtual {v0}, Landroid/widget/TextView;->getTotalPaddingTop()I

    move-result v6
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_12

    :catch_0
    invoke-virtual {v0}, Landroid/widget/TextView;->getExtendedPaddingTop()I

    move-result v6

    :goto_12
    invoke-virtual {v0}, Landroid/view/View;->getX()F

    invoke-virtual {v0}, Landroid/view/View;->getY()F

    move v10, v5

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v5

    move v11, v6

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v6

    if-eqz p1, :cond_16

    iget v10, p1, Lio/sentry/android/replay/viewhierarchy/g;->c:F

    :cond_16
    invoke-virtual {v0}, Landroid/view/View;->getElevation()F

    move-result v0

    add-float/2addr v0, v10

    move v10, v7

    move v7, v0

    new-instance v0, Lio/sentry/android/replay/viewhierarchy/f;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    move v4, v11

    move-object v11, v8

    move-object v8, p1

    invoke-direct/range {v0 .. v11}, Lio/sentry/android/replay/viewhierarchy/f;-><init>(Lio/sentry/W1;Ljava/lang/Integer;IIIIFLio/sentry/android/replay/viewhierarchy/g;ZZLandroid/graphics/Rect;)V

    return-object v0

    :cond_17
    move v10, v3

    move v5, v9

    instance-of v1, p0, Landroid/widget/ImageView;

    if-eqz v1, :cond_22

    move-object v0, p0

    check-cast v0, Landroid/widget/ImageView;

    invoke-virtual {v0}, Landroid/view/View;->getX()F

    invoke-virtual {v0}, Landroid/view/View;->getY()F

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v1

    move v3, v2

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v2

    if-eqz p1, :cond_18

    iget v9, p1, Lio/sentry/android/replay/viewhierarchy/g;->c:F

    goto :goto_13

    :cond_18
    move v9, v10

    :goto_13
    invoke-virtual {v0}, Landroid/view/View;->getElevation()F

    move-result v10

    add-float/2addr v10, v9

    if-eqz v5, :cond_21

    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_20

    instance-of v5, v0, Landroid/graphics/drawable/InsetDrawable;

    if-eqz v5, :cond_19

    move v5, v6

    goto :goto_14

    :cond_19
    instance-of v5, v0, Landroid/graphics/drawable/ColorDrawable;

    :goto_14
    if-eqz v5, :cond_1a

    move v5, v6

    goto :goto_15

    :cond_1a
    instance-of v5, v0, Landroid/graphics/drawable/VectorDrawable;

    :goto_15
    if-eqz v5, :cond_1b

    move v5, v6

    goto :goto_16

    :cond_1b
    instance-of v5, v0, Landroid/graphics/drawable/GradientDrawable;

    :goto_16
    if-eqz v5, :cond_1d

    :cond_1c
    :goto_17
    move v0, v3

    goto :goto_18

    :cond_1d
    instance-of v5, v0, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v5, :cond_1f

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    if-nez v0, :cond_1e

    goto :goto_17

    :cond_1e
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v5

    if-nez v5, :cond_1c

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v5

    const/16 v9, 0xa

    if-le v5, v9, :cond_1c

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    if-le v0, v9, :cond_1c

    :cond_1f
    move v0, v6

    :goto_18
    if-ne v0, v6, :cond_20

    move v0, v6

    goto :goto_19

    :cond_20
    move v0, v3

    :goto_19
    if-eqz v0, :cond_21

    move v5, v6

    goto :goto_1a

    :cond_21
    move v5, v3

    :goto_1a
    new-instance v0, Lio/sentry/android/replay/viewhierarchy/d;

    move-object v4, p1

    move v6, v7

    move-object v7, v8

    move v3, v10

    invoke-direct/range {v0 .. v7}, Lio/sentry/android/replay/viewhierarchy/g;-><init>(IIFLio/sentry/android/replay/viewhierarchy/g;ZZLandroid/graphics/Rect;)V

    return-object v0

    :cond_22
    move v6, v7

    move-object v7, v8

    instance-of v1, p0, Landroid/view/SurfaceView;

    if-eqz v1, :cond_24

    new-instance v1, Lio/sentry/android/replay/viewhierarchy/e;

    move-object v2, v1

    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    move-object v0, p0

    check-cast v0, Landroid/view/SurfaceView;

    invoke-virtual {v0}, Landroid/view/View;->getX()F

    invoke-virtual {v0}, Landroid/view/View;->getY()F

    move-object v3, v0

    move-object v0, v2

    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v2

    move-object v8, v3

    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    move-result v3

    if-eqz p1, :cond_23

    iget v9, p1, Lio/sentry/android/replay/viewhierarchy/g;->c:F

    goto :goto_1b

    :cond_23
    move v9, v10

    :goto_1b
    invoke-virtual {v8}, Landroid/view/View;->getElevation()F

    move-result v8

    add-float/2addr v8, v9

    move v4, v8

    move-object v8, v7

    move v7, v6

    move v6, v5

    move-object v5, p1

    invoke-direct/range {v0 .. v8}, Lio/sentry/android/replay/viewhierarchy/e;-><init>(Ljava/lang/ref/WeakReference;IIFLio/sentry/android/replay/viewhierarchy/g;ZZLandroid/graphics/Rect;)V

    return-object v0

    :cond_24
    new-instance v0, Lio/sentry/android/replay/viewhierarchy/c;

    invoke-virtual {p0}, Landroid/view/View;->getX()F

    invoke-virtual {p0}, Landroid/view/View;->getY()F

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    if-eqz p1, :cond_25

    iget v3, p1, Lio/sentry/android/replay/viewhierarchy/g;->c:F

    goto :goto_1c

    :cond_25
    move v3, v10

    :goto_1c
    invoke-virtual {p0}, Landroid/view/View;->getElevation()F

    move-result v8

    add-float/2addr v3, v8

    move-object v4, p1

    invoke-direct/range {v0 .. v7}, Lio/sentry/android/replay/viewhierarchy/g;-><init>(IIFLio/sentry/android/replay/viewhierarchy/g;ZZLandroid/graphics/Rect;)V

    return-object v0
.end method

.method public static v()Ljava/lang/String;
    .locals 10

    invoke-static {}, Lio/sentry/util/o;->a()Lio/sentry/util/l;

    move-result-object v0

    const/16 v1, 0x10

    new-array v2, v1, [B

    invoke-virtual {v0, v2}, Lio/sentry/util/l;->b([B)V

    const/4 v0, 0x6

    aget-byte v3, v2, v0

    and-int/lit8 v3, v3, 0xf

    int-to-byte v3, v3

    aput-byte v3, v2, v0

    or-int/lit8 v3, v3, 0x40

    int-to-byte v3, v3

    aput-byte v3, v2, v0

    const/16 v0, 0x8

    aget-byte v3, v2, v0

    and-int/lit8 v3, v3, 0x3f

    int-to-byte v3, v3

    aput-byte v3, v2, v0

    or-int/lit16 v3, v3, 0x80

    int-to-byte v3, v3

    aput-byte v3, v2, v0

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    move-wide v6, v3

    :goto_0
    if-ge v5, v0, :cond_0

    shl-long/2addr v6, v0

    aget-byte v8, v2, v5

    and-int/lit16 v8, v8, 0xff

    int-to-long v8, v8

    or-long/2addr v6, v8

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    move v5, v0

    :goto_1
    if-ge v5, v1, :cond_1

    shl-long/2addr v3, v0

    aget-byte v8, v2, v5

    and-int/lit16 v8, v8, 0xff

    int-to-long v8, v8

    or-long/2addr v3, v8

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/util/UUID;

    invoke-direct {v0, v6, v7, v3, v4}, Ljava/util/UUID;-><init>(JJ)V

    invoke-static {v0}, Lio/sentry/util/r;->b(Ljava/util/UUID;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static w(Landroid/view/KeyEvent$Callback;)Ljava/lang/String;
    .locals 1

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static x(Ljava/lang/String;)Ljava/util/Date;
    .locals 3

    :try_start_0
    invoke-static {p0}, Lio/sentry/config/a;->L(Ljava/lang/String;)J

    move-result-wide v0

    new-instance v2, Ljava/util/Date;

    invoke-direct {v2, v0, v1}, Ljava/util/Date;-><init>(J)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :catch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "timestamp is not ISO format "

    invoke-static {v1, p0}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static y(Ljava/lang/String;)Ljava/util/Date;
    .locals 3

    :try_start_0
    new-instance v0, Ljava/math/BigDecimal;

    invoke-direct {v0, p0}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V

    sget-object v1, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const/4 v2, 0x3

    invoke-virtual {v0, v2, v1}, Ljava/math/BigDecimal;->setScale(ILjava/math/RoundingMode;)Ljava/math/BigDecimal;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/math/BigDecimal;->movePointRight(I)Ljava/math/BigDecimal;

    move-result-object v0

    invoke-virtual {v0}, Ljava/math/BigDecimal;->longValue()J

    move-result-wide v0

    new-instance v2, Ljava/util/Date;

    invoke-direct {v2, v0, v1}, Ljava/util/Date;-><init>(J)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :catch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "timestamp is not millis format "

    invoke-static {v1, p0}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static z()Lio/sentry/internal/debugmeta/c;
    .locals 5

    const-class v0, Landroidx/compose/ui/node/LayoutNode;

    sget-object v1, Lio/sentry/config/a;->b:Lio/sentry/internal/debugmeta/c;

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    const-string v1, "getChildren$ui_release"

    const/4 v2, 0x1

    const/4 v3, 0x0

    :try_start_0
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v1, v3

    :goto_0
    const-string v4, "getOuterCoordinator$ui_release"

    :try_start_1
    invoke-virtual {v0, v4, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1

    move-object v3, v0

    :catch_1
    new-instance v0, Lio/sentry/internal/debugmeta/c;

    invoke-direct {v0, v1, v3}, Lio/sentry/internal/debugmeta/c;-><init>(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V

    sput-object v0, Lio/sentry/config/a;->b:Lio/sentry/internal/debugmeta/c;

    return-object v0
.end method


# virtual methods
.method public abstract C()I
.end method

.method public abstract H()Z
.end method
