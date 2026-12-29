.class public final Len1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lcom/onesignal/core/activities/PermissionsActivity;

.field public g:Ljava/lang/String;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lcom/onesignal/core/activities/PermissionsActivity;

.field public j:I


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

    iput-object p1, p0, Len1;->i:Lcom/onesignal/core/activities/PermissionsActivity;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Len1;->h:Ljava/lang/Object;

    iget p1, p0, Len1;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Len1;->j:I

    iget-object p1, p0, Len1;->i:Lcom/onesignal/core/activities/PermissionsActivity;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, Lcom/onesignal/core/activities/PermissionsActivity;->e(Lcom/onesignal/core/activities/PermissionsActivity;Landroid/os/Bundle;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
