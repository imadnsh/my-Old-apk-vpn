.class public final LrX0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;I)V
    .locals 0

    iput p2, p0, LrX0;->i:I

    iput-object p1, p0, LrX0;->j:Landroid/content/Context;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LrX0;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Landroid/content/Context;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lyc2;

    const-string v0, "context"

    iget-object v1, p0, LrX0;->j:Landroid/content/Context;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LyX0;->e(Landroid/content/Context;)Landroid/adservices/topics/TopicsManager;

    move-result-object v0

    const-string v1, "get(context)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x1

    invoke-direct {p1, v0, v1}, Lyc2;-><init>(Landroid/adservices/topics/TopicsManager;I)V

    return-object p1

    :pswitch_0
    check-cast p1, Landroid/content/Context;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lyc2;

    const-string v0, "context"

    iget-object v1, p0, LrX0;->j:Landroid/content/Context;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LyX0;->e(Landroid/content/Context;)Landroid/adservices/topics/TopicsManager;

    move-result-object v0

    const-string v1, "get(context)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Lyc2;-><init>(Landroid/adservices/topics/TopicsManager;I)V

    return-object p1

    :pswitch_1
    check-cast p1, Landroid/content/Context;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LsX0;

    const-string v0, "context"

    iget-object v1, p0, LrX0;->j:Landroid/content/Context;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lsj0;->c(Landroid/content/Context;)Landroid/adservices/measurement/MeasurementManager;

    move-result-object v0

    const-string v1, "get(context)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, v0}, LAX0;-><init>(Landroid/adservices/measurement/MeasurementManager;)V

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
