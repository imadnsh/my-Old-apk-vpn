.class public final synthetic LkJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LAh0;


# direct methods
.method public synthetic constructor <init>(LAh0;I)V
    .locals 0

    iput p2, p0, LkJ;->a:I

    iput-object p1, p0, LkJ;->b:LAh0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LkJ;->a:I

    check-cast p1, LcA;

    packed-switch v0, :pswitch_data_0

    move-object v4, p2

    check-cast v4, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "$this$Column"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 p1, 0x40

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object v0

    sget-object v2, LUv2;->b:LwB;

    move-object v3, v4

    const/16 v4, 0x180

    const/4 v5, 0x0

    sget-object v1, Lo7;->f:Lo7;

    invoke-static/range {v0 .. v5}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    const/16 p1, 0xa

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object p1

    const/4 p2, 0x0

    invoke-static {p1, v3, p2}, Lbz0;->d(Lfh0;LXB;I)V

    iget-object p1, p0, LkJ;->b:LAh0;

    iget-object p1, p1, LAh0;->a:Ljava/util/Map;

    const-string p3, "unavailable"

    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    if-nez p3, :cond_0

    const-string p3, "Widget unavailable"

    :cond_0
    move-object v0, p3

    new-instance v2, LE92;

    sget-wide v4, Li30;->g:J

    move-wide v6, v4

    new-instance v5, Lu80;

    invoke-direct {v5, v6, v7}, Lu80;-><init>(J)V

    const/16 p3, 0xe

    invoke-static {p3}, LyB2;->E(I)J

    move-result-wide v6

    move-wide v7, v6

    new-instance v6, LM92;

    invoke-direct {v6, v7, v8}, LM92;-><init>(J)V

    new-instance v7, Lnc0;

    const/16 p3, 0x2bc

    invoke-direct {v7, p3}, Lnc0;-><init>(I)V

    new-instance v8, LI62;

    const/4 p3, 0x3

    invoke-direct {v8, p3}, LI62;-><init>(I)V

    const/16 v9, 0x68

    move-object v4, v2

    invoke-direct/range {v4 .. v9}, LE92;-><init>(LIz;LM92;Lnc0;LI62;I)V

    const/4 v5, 0x0

    const/16 v6, 0xa

    const/4 v1, 0x0

    move-object v4, v3

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, LGa2;->e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V

    move-object v3, v4

    const/4 v0, 0x4

    int-to-float v0, v0

    invoke-static {v0}, LsC2;->U(F)Lfh0;

    move-result-object v0

    invoke-static {v0, v3, p2}, Lbz0;->d(Lfh0;LXB;I)V

    const-string p2, "unavailableSubtitle"

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_1

    const-string p1, "Keep playing directly in the app"

    :cond_1
    move-object v0, p1

    sget-wide p1, Li30;->e:J

    new-instance v1, Lu80;

    invoke-direct {v1, p1, p2}, Lu80;-><init>(J)V

    invoke-static {v1, p3}, LHs2;->c(LIz;I)LE92;

    move-result-object v2

    const/4 v5, 0x0

    const/16 v6, 0xa

    const/4 v1, 0x0

    move-object v4, v3

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, LGa2;->e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    move-object v3, p2

    check-cast v3, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "$this$Column"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 p1, 0x40

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object p1

    new-instance p2, LCa;

    const p3, 0x7f080295

    invoke-direct {p2, p3}, LCa;-><init>(I)V

    invoke-static {p1, p2}, LH02;->h(Lfh0;LCa;)Lfh0;

    move-result-object p1

    const/16 p2, 0x20

    int-to-float p2, p2

    invoke-static {p1, p2}, Lbv2;->p(Lfh0;F)Lfh0;

    move-result-object v0

    sget-object v2, Lbv2;->b:LwB;

    const/16 v4, 0x180

    const/4 v5, 0x0

    sget-object v1, Lo7;->f:Lo7;

    invoke-static/range {v0 .. v5}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    const/16 p1, 0xe

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object p1

    const/4 p2, 0x0

    invoke-static {p1, v3, p2}, Lbz0;->d(Lfh0;LXB;I)V

    iget-object p1, p0, LkJ;->b:LAh0;

    iget-object p1, p1, LAh0;->a:Ljava/util/Map;

    const-string p2, "gamesEmpty"

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_2

    const-string p1, "Optimize a game with app to appear here!"

    :cond_2
    move-object v0, p1

    sget-object p1, LLD1;->b:Lu80;

    const/4 p2, 0x3

    invoke-static {p1, p2}, LHs2;->c(LIz;I)LE92;

    move-result-object v2

    const/4 v5, 0x0

    const/16 v6, 0xa

    const/4 v1, 0x0

    move-object v4, v3

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, LGa2;->e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V

    goto :goto_0

    :pswitch_1
    move-object v4, p2

    check-cast v4, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p2, "$this$Column"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LCa;

    const p1, 0x7f0801b2

    invoke-direct {v0, p1}, LCa;-><init>(I)V

    const/16 p1, 0x2c

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object v1

    const/16 v5, 0x30

    const/16 v6, 0x18

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    const/16 p1, 0xc

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object p1

    const/4 p2, 0x0

    invoke-static {p1, v4, p2}, Lbz0;->d(Lfh0;LXB;I)V

    iget-object p1, p0, LkJ;->b:LAh0;

    iget-object p1, p1, LAh0;->a:Ljava/util/Map;

    const-string p2, "dailyGGLocked"

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_3

    const-string p1, "Optimize any game or app during 5 minutes to unlock."

    :cond_3
    move-object v0, p1

    sget-object p1, LrJ;->b:Lu80;

    const/4 p2, 0x3

    invoke-static {p1, p2}, LHs2;->c(LIz;I)LE92;

    move-result-object v2

    const/4 v5, 0x0

    const/16 v6, 0xa

    const/4 v1, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, LGa2;->e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V

    goto/16 :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
