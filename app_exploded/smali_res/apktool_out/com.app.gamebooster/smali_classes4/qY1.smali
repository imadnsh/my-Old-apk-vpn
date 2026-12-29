.class public final LqY1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Lexpo/modules/splashscreen/SplashScreenOptions;


# direct methods
.method public constructor <init>(Lexpo/modules/splashscreen/SplashScreenOptions;LyF;)V
    .locals 0

    iput-object p1, p0, LqY1;->f:Lexpo/modules/splashscreen/SplashScreenOptions;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LqY1;

    iget-object v0, p0, LqY1;->f:Lexpo/modules/splashscreen/SplashScreenOptions;

    invoke-direct {p1, v0, p2}, LqY1;-><init>(Lexpo/modules/splashscreen/SplashScreenOptions;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LqY1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LqY1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LqY1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const-string p1, "options"

    iget-object v0, p0, LqY1;->f:Lexpo/modules/splashscreen/SplashScreenOptions;

    invoke-static {v0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LpY1;->c:LGU1;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lexpo/modules/splashscreen/SplashScreenOptions;->getDuration()J

    move-result-wide v0

    sget-object p1, LpY1;->c:LGU1;

    if-eqz p1, :cond_1

    new-instance v2, LqU1;

    invoke-direct {v2, v0, v1}, LqU1;-><init>(J)V

    iget-object p1, p1, LGU1;->a:Ljava/lang/Object;

    check-cast p1, LjG0;

    invoke-virtual {p1, v2}, LjG0;->D(LqU1;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_1
    const-string p1, "splashScreen"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method
