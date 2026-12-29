.class public abstract LHs2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LAh0;LXB;I)V
    .locals 7

    move-object v4, p1

    check-cast v4, LfC;

    const p1, -0x327758fe    # -2.865808E8f

    invoke-virtual {v4, p1}, LfC;->a0(I)LfC;

    invoke-virtual {v4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x2

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    or-int/2addr p1, p2

    and-int/lit8 v1, p1, 0x3

    const/4 v2, 0x1

    if-eq v1, v0, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    and-int/2addr p1, v2

    invoke-virtual {v4, p1, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_2

    sget-object p1, Ldh0;->a:Ldh0;

    invoke-static {p1}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object p1

    const/16 v0, 0x10

    int-to-float v0, v0

    invoke-static {p1, v0}, Lqh2;->g0(Lfh0;F)Lfh0;

    move-result-object v0

    new-instance p1, LkJ;

    const/4 v1, 0x2

    invoke-direct {p1, p0, v1}, LkJ;-><init>(LAh0;I)V

    const v1, 0x37f442cc

    invoke-static {v1, p1, v4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v3

    const/16 v5, 0xc00

    const/4 v6, 0x0

    const/4 v1, 0x1

    const/4 v2, 0x1

    invoke-static/range {v0 .. v6}, LLV1;->c(Lfh0;IILwB;LXB;II)V

    goto :goto_2

    :cond_2
    invoke-virtual {v4}, LfC;->R()V

    :goto_2
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_3

    new-instance v0, LqJ;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p2, v1}, LqJ;-><init>(LAh0;II)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_3
    return-void
.end method

.method public static b(Landroid/content/Context;)Landroid/app/Notification;
    .locals 4

    new-instance v0, Landroid/app/NotificationChannel;

    const-string v1, "Speedchecker"

    const/4 v2, 0x4

    const-string v3, "SpeedChecker channel"

    invoke-direct {v0, v3, v1, v2}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    const-string v1, "notification"

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationManager;

    invoke-virtual {v1, v0}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    new-instance v0, LV91;

    invoke-direct {v0, p0, v3}, LV91;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const p0, 0x7f08018e

    iget-object v1, v0, LV91;->w:Landroid/app/Notification;

    iput p0, v1, Landroid/app/Notification;->icon:I

    const-string p0, "Data sync"

    invoke-static {p0}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    iput-object p0, v0, LV91;->e:Ljava/lang/CharSequence;

    invoke-virtual {v0}, LV91;->a()Landroid/app/Notification;

    move-result-object p0

    return-object p0
.end method

.method public static final c(LIz;I)LE92;
    .locals 7

    const-string v0, "color"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LE92;

    const/16 v0, 0xc

    invoke-static {v0}, LyB2;->E(I)J

    move-result-wide v2

    move-wide v4, v2

    new-instance v3, LM92;

    invoke-direct {v3, v4, v5}, LM92;-><init>(J)V

    new-instance v4, Lnc0;

    const/16 v0, 0x190

    invoke-direct {v4, v0}, Lnc0;-><init>(I)V

    new-instance v5, LI62;

    invoke-direct {v5, p1}, LI62;-><init>(I)V

    const/16 v6, 0x68

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, LE92;-><init>(LIz;LM92;Lnc0;LI62;I)V

    return-object v1
.end method
