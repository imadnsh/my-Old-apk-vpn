.class public abstract LAX0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/adservices/measurement/MeasurementManager;


# direct methods
.method public constructor <init>(Landroid/adservices/measurement/MeasurementManager;)V
    .locals 1

    const-string v0, "mMeasurementManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LAX0;->a:Landroid/adservices/measurement/MeasurementManager;

    return-void
.end method

.method public static b(LAX0;LYQ;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAX0;",
            "LYQ;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance p1, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v0, 0x1

    invoke-direct {p1, v0, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {p1}, Lnu;->t()V

    iget-object p0, p0, LAX0;->a:Landroid/adservices/measurement/MeasurementManager;

    const/4 p0, 0x0

    throw p0
.end method

.method public static d(LAX0;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAX0;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lnu;

    invoke-static {p1}, Lbv2;->y(LyF;)LyF;

    move-result-object p1

    const/4 v1, 0x1

    invoke-direct {v0, v1, p1}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    iget-object p0, p0, LAX0;->a:Landroid/adservices/measurement/MeasurementManager;

    new-instance p1, LEh;

    const/4 v1, 0x2

    invoke-direct {p1, v1}, LEh;-><init>(I)V

    new-instance v1, LCF;

    invoke-direct {v1, v0}, LCF;-><init>(Lnu;)V

    invoke-static {p0, p1, v1}, Lsj0;->u(Landroid/adservices/measurement/MeasurementManager;LEh;Landroid/os/OutcomeReceiver;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    return-object p0
.end method

.method public static g(LAX0;LMX1;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAX0;",
            "LMX1;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance p1, LzX0;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LzX0;-><init>(LAX0;LyF;)V

    invoke-static {p1, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static h(LAX0;Landroid/net/Uri;Landroid/view/InputEvent;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAX0;",
            "Landroid/net/Uri;",
            "Landroid/view/InputEvent;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lnu;

    invoke-static {p3}, Lbv2;->y(LyF;)LyF;

    move-result-object p3

    const/4 v1, 0x1

    invoke-direct {v0, v1, p3}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    iget-object p0, p0, LAX0;->a:Landroid/adservices/measurement/MeasurementManager;

    new-instance p3, LEh;

    const/4 v1, 0x2

    invoke-direct {p3, v1}, LEh;-><init>(I)V

    new-instance v1, LCF;

    invoke-direct {v1, v0}, LCF;-><init>(Lnu;)V

    invoke-static {p0, p1, p2, p3, v1}, LyX0;->o(Landroid/adservices/measurement/MeasurementManager;Landroid/net/Uri;Landroid/view/InputEvent;LEh;Landroid/os/OutcomeReceiver;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static j(LAX0;Landroid/net/Uri;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAX0;",
            "Landroid/net/Uri;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    iget-object p0, p0, LAX0;->a:Landroid/adservices/measurement/MeasurementManager;

    new-instance p2, LEh;

    const/4 v1, 0x2

    invoke-direct {p2, v1}, LEh;-><init>(I)V

    new-instance v1, LCF;

    invoke-direct {v1, v0}, LCF;-><init>(Lnu;)V

    invoke-static {p0, p1, p2, v1}, Lsj0;->v(Landroid/adservices/measurement/MeasurementManager;Landroid/net/Uri;LEh;Landroid/os/OutcomeReceiver;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static l(LAX0;LAr2;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAX0;",
            "LAr2;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance p1, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v0, 0x1

    invoke-direct {p1, v0, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {p1}, Lnu;->t()V

    iget-object p0, p0, LAX0;->a:Landroid/adservices/measurement/MeasurementManager;

    const/4 p0, 0x0

    throw p0
.end method

.method public static n(LAX0;LBr2;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAX0;",
            "LBr2;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance p1, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v0, 0x1

    invoke-direct {p1, v0, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {p1}, Lnu;->t()V

    iget-object p0, p0, LAX0;->a:Landroid/adservices/measurement/MeasurementManager;

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public a(LYQ;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LYQ;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, LAX0;->b(LAX0;LYQ;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public c(LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p0, p1}, LAX0;->d(LAX0;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public e(LMX1;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LMX1;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, LAX0;->g(LAX0;LMX1;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public f(Landroid/net/Uri;Landroid/view/InputEvent;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Landroid/view/InputEvent;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, LAX0;->h(LAX0;Landroid/net/Uri;Landroid/view/InputEvent;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public i(Landroid/net/Uri;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, LAX0;->j(LAX0;Landroid/net/Uri;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public k(LAr2;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAr2;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, LAX0;->l(LAX0;LAr2;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public m(LBr2;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LBr2;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, LAX0;->n(LAX0;LBr2;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
