.class public final Lfn1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Z

.field public final synthetic g:Lcom/onesignal/core/activities/PermissionsActivity;


# direct methods
.method public constructor <init>(Lcom/onesignal/core/activities/PermissionsActivity;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/onesignal/core/activities/PermissionsActivity;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lfn1;->g:Lcom/onesignal/core/activities/PermissionsActivity;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, Lfn1;

    iget-object v1, p0, Lfn1;->g:Lcom/onesignal/core/activities/PermissionsActivity;

    invoke-direct {v0, v1, p2}, Lfn1;-><init>(Lcom/onesignal/core/activities/PermissionsActivity;LyF;)V

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, v0, Lfn1;->f:Z

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lfn1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lfn1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lfn1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p1, p0, Lfn1;->f:Z

    if-eqz p1, :cond_0

    sget p1, Lcom/onesignal/core/activities/PermissionsActivity;->c:I

    iget-object p1, p0, Lfn1;->g:Lcom/onesignal/core/activities/PermissionsActivity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    const v0, 0x7f010043

    const v1, 0x7f010044

    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
