.class public final Lcom/onesignal/core/activities/PermissionsActivity$c;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/onesignal/core/activities/PermissionsActivity;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic i:Lte0;

.field public final synthetic j:Landroidx/activity/ComponentActivity;


# direct methods
.method public constructor <init>(Lte0;Landroidx/activity/ComponentActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/onesignal/core/activities/PermissionsActivity$c;->i:Lte0;

    iput-object p2, p0, Lcom/onesignal/core/activities/PermissionsActivity$c;->j:Landroidx/activity/ComponentActivity;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/onesignal/core/activities/PermissionsActivity$c;->i:Lte0;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LtH;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/onesignal/core/activities/PermissionsActivity$c;->j:Landroidx/activity/ComponentActivity;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getDefaultViewModelCreationExtras()LtH;

    move-result-object v0

    const-string v1, "this.defaultViewModelCreationExtras"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
