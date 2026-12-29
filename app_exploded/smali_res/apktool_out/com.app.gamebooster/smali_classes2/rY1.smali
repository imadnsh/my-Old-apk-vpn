.class public final LrY1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LsY1;


# direct methods
.method public synthetic constructor <init>(LsY1;I)V
    .locals 0

    iput p2, p0, LrY1;->a:I

    iput-object p1, p0, LrY1;->b:LsY1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LrY1;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object p1, p1, v0

    check-cast p1, Lexpo/modules/splashscreen/SplashScreenOptions;

    iget-object v0, p0, LrY1;->b:LsY1;

    invoke-virtual {v0}, Ln11;->b()Lhg;

    move-result-object v0

    iget-object v0, v0, Lhg;->g:LuF;

    new-instance v1, LqY1;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, LqY1;-><init>(Lexpo/modules/splashscreen/SplashScreenOptions;LyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LrY1;->b:LsY1;

    iget-boolean p1, p1, LsY1;->c:Z

    if-nez p1, :cond_0

    const/4 p1, 0x0

    sput-boolean p1, LpY1;->a:Z

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LrY1;->b:LsY1;

    const/4 v0, 0x1

    iput-boolean v0, p1, LsY1;->c:Z

    sput-boolean v0, LpY1;->b:Z

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
