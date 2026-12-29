.class public final LAh;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:LYE1;

.field public final synthetic j:LYE1;

.field public final synthetic k:LYE1;

.field public final synthetic l:Landroid/widget/RemoteViews;

.field public final synthetic m:LOw0;

.field public final synthetic n:LYE1;

.field public final synthetic o:LYE1;

.field public final synthetic p:LYE1;

.field public final synthetic q:LYE1;


# direct methods
.method public constructor <init>(LYE1;LYE1;LYE1;Landroid/content/Context;Landroid/widget/RemoteViews;LOw0;LYE1;LYE1;LYE1;Lpe2;LYE1;LYE1;LYE1;)V
    .locals 0

    iput-object p1, p0, LAh;->i:LYE1;

    iput-object p2, p0, LAh;->j:LYE1;

    iput-object p3, p0, LAh;->k:LYE1;

    iput-object p5, p0, LAh;->l:Landroid/widget/RemoteViews;

    iput-object p6, p0, LAh;->m:LOw0;

    iput-object p7, p0, LAh;->n:LYE1;

    iput-object p9, p0, LAh;->o:LYE1;

    iput-object p12, p0, LAh;->p:LYE1;

    iput-object p13, p0, LAh;->q:LYE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, LTi2;

    check-cast p2, Leh0;

    instance-of p1, p2, LP3;

    const-string v0, "GlanceAppWidget"

    if-eqz p1, :cond_1

    iget-object p1, p0, LAh;->i:LYE1;

    iget-object v1, p1, LYE1;->a:Ljava/lang/Object;

    if-eqz v1, :cond_0

    const-string v1, "More than one clickable defined on the same GlanceModifier, only the last one will be used."

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iput-object p2, p1, LYE1;->a:Ljava/lang/Object;

    goto/16 :goto_1

    :cond_1
    instance-of p1, p2, LXs2;

    if-eqz p1, :cond_2

    iget-object p1, p0, LAh;->j:LYE1;

    iput-object p2, p1, LYE1;->a:Ljava/lang/Object;

    goto/16 :goto_1

    :cond_2
    instance-of p1, p2, LUj0;

    if-eqz p1, :cond_3

    iget-object p1, p0, LAh;->k:LYE1;

    iput-object p2, p1, LYE1;->a:Ljava/lang/Object;

    goto/16 :goto_1

    :cond_3
    instance-of p1, p2, LGl;

    if-eqz p1, :cond_8

    check-cast p2, LGl;

    iget-object p1, p0, LAh;->m:LOw0;

    iget p1, p1, LOw0;->a:I

    instance-of v1, p2, LFl;

    iget-object v2, p0, LAh;->l:Landroid/widget/RemoteViews;

    const-string v3, "setBackgroundResource"

    if-eqz v1, :cond_4

    check-cast p2, LFl;

    iget-object p2, p2, LFl;->a:LCa;

    iget p2, p2, LCa;->a:I

    invoke-virtual {v2, p1, v3, p2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto/16 :goto_1

    :cond_4
    instance-of v1, p2, LEl;

    if-eqz v1, :cond_e

    check-cast p2, LEl;

    iget-object p2, p2, LEl;->a:LIz;

    instance-of v1, p2, Lu80;

    const-string v4, "setBackgroundColor"

    if-eqz v1, :cond_5

    check-cast p2, Lu80;

    iget-wide v0, p2, Lu80;->a:J

    invoke-static {v0, v1}, LyB2;->a0(J)I

    move-result p2

    invoke-virtual {v2, p1, v4, p2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto/16 :goto_1

    :cond_5
    instance-of v1, p2, LMH1;

    if-eqz v1, :cond_7

    check-cast p2, LMH1;

    iget p2, p2, LMH1;->a:I

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_6

    invoke-static {v2, p1, v4, p2}, LHG1;->d(Landroid/widget/RemoteViews;ILjava/lang/String;I)V

    goto/16 :goto_1

    :cond_6
    invoke-virtual {v2, p1, v3, p2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    goto/16 :goto_1

    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "Unexpected background color modifier: "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_1

    :cond_8
    instance-of p1, p2, Lpk1;

    if-eqz p1, :cond_a

    iget-object p1, p0, LAh;->n:LYE1;

    iget-object v0, p1, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Lpk1;

    if-eqz v0, :cond_9

    check-cast p2, Lpk1;

    new-instance v1, Lpk1;

    iget-object v2, v0, Lpk1;->a:Llk1;

    iget-object v3, p2, Lpk1;->a:Llk1;

    invoke-virtual {v2, v3}, Llk1;->a(Llk1;)Llk1;

    move-result-object v2

    iget-object v3, v0, Lpk1;->b:Llk1;

    iget-object v4, p2, Lpk1;->b:Llk1;

    invoke-virtual {v3, v4}, Llk1;->a(Llk1;)Llk1;

    move-result-object v3

    iget-object v4, v0, Lpk1;->c:Llk1;

    iget-object v5, p2, Lpk1;->c:Llk1;

    invoke-virtual {v4, v5}, Llk1;->a(Llk1;)Llk1;

    move-result-object v4

    iget-object v5, v0, Lpk1;->d:Llk1;

    iget-object v6, p2, Lpk1;->d:Llk1;

    invoke-virtual {v5, v6}, Llk1;->a(Llk1;)Llk1;

    move-result-object v5

    iget-object v6, v0, Lpk1;->e:Llk1;

    iget-object v7, p2, Lpk1;->e:Llk1;

    invoke-virtual {v6, v7}, Llk1;->a(Llk1;)Llk1;

    move-result-object v6

    iget-object v0, v0, Lpk1;->f:Llk1;

    iget-object p2, p2, Lpk1;->f:Llk1;

    invoke-virtual {v0, p2}, Llk1;->a(Llk1;)Llk1;

    move-result-object v7

    invoke-direct/range {v1 .. v7}, Lpk1;-><init>(Llk1;Llk1;Llk1;Llk1;Llk1;Llk1;)V

    goto :goto_0

    :cond_9
    move-object v1, p2

    check-cast v1, Lpk1;

    :goto_0
    iput-object v1, p1, LYE1;->a:Ljava/lang/Object;

    goto :goto_1

    :cond_a
    instance-of p1, p2, LBG;

    if-eqz p1, :cond_b

    check-cast p2, LBG;

    iget-object p1, p2, LBG;->a:LJT;

    iget-object p2, p0, LAh;->o:LYE1;

    iput-object p1, p2, LYE1;->a:Ljava/lang/Object;

    goto :goto_1

    :cond_b
    instance-of p1, p2, Lv7;

    if-nez p1, :cond_e

    instance-of p1, p2, LC00;

    if-eqz p1, :cond_c

    iget-object p1, p0, LAh;->p:LYE1;

    iput-object p2, p1, LYE1;->a:Ljava/lang/Object;

    goto :goto_1

    :cond_c
    instance-of p1, p2, LLP1;

    if-eqz p1, :cond_d

    iget-object p1, p0, LAh;->q:LYE1;

    iput-object p2, p1, LYE1;->a:Ljava/lang/Object;

    goto :goto_1

    :cond_d
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "Unknown modifier \'"

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, "\', nothing done."

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_e
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
