.class public final Lm10;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ln10;


# direct methods
.method public synthetic constructor <init>(Ln10;I)V
    .locals 0

    iput p2, p0, Lm10;->i:I

    iput-object p1, p0, Lm10;->j:Ln10;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lm10;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LXd2;

    sget-object v0, Ld10;->a:Ld10;

    sget-object v1, Ld10;->b:Ld10;

    invoke-interface {p1, v0, v1}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result v0

    iget-object v2, p0, Lm10;->j:Ln10;

    if-eqz v0, :cond_1

    iget-object p1, v2, Ln10;->f:Lo10;

    iget-object p1, p1, Lo10;->a:Lee2;

    iget-object p1, p1, Lee2;->b:LOV1;

    if-eqz p1, :cond_0

    iget-object p1, p1, LOV1;->b:Lf80;

    goto :goto_0

    :cond_0
    sget-object p1, Lj10;->c:LMY1;

    goto :goto_0

    :cond_1
    sget-object v0, Ld10;->c:Ld10;

    invoke-interface {p1, v1, v0}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, v2, Ln10;->g:LP30;

    iget-object p1, p1, LP30;->a:Lee2;

    iget-object p1, p1, Lee2;->b:LOV1;

    if-eqz p1, :cond_2

    iget-object p1, p1, LOV1;->b:Lf80;

    goto :goto_0

    :cond_2
    sget-object p1, Lj10;->c:LMY1;

    goto :goto_0

    :cond_3
    sget-object p1, Lj10;->c:LMY1;

    :goto_0
    return-object p1

    :pswitch_0
    check-cast p1, LXd2;

    sget-object v0, Ld10;->a:Ld10;

    sget-object v1, Ld10;->b:Ld10;

    invoke-interface {p1, v0, v1}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result v0

    const/4 v2, 0x0

    iget-object v3, p0, Lm10;->j:Ln10;

    if-eqz v0, :cond_4

    iget-object p1, v3, Ln10;->f:Lo10;

    iget-object p1, p1, Lo10;->a:Lee2;

    iget-object p1, p1, Lee2;->c:Lrv;

    if-eqz p1, :cond_6

    iget-object v2, p1, Lrv;->c:Lf80;

    goto :goto_1

    :cond_4
    sget-object v0, Ld10;->c:Ld10;

    invoke-interface {p1, v1, v0}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result p1

    if-eqz p1, :cond_5

    iget-object p1, v3, Ln10;->g:LP30;

    iget-object p1, p1, LP30;->a:Lee2;

    iget-object p1, p1, Lee2;->c:Lrv;

    if-eqz p1, :cond_6

    iget-object v2, p1, Lrv;->c:Lf80;

    goto :goto_1

    :cond_5
    sget-object v2, Lj10;->d:LMY1;

    :cond_6
    :goto_1
    if-nez v2, :cond_7

    sget-object v2, Lj10;->d:LMY1;

    :cond_7
    return-object v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
