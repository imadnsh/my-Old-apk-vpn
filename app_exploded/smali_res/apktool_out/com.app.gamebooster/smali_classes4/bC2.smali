.class public final LbC2;
.super LzB2;
.source "SourceFile"


# instance fields
.field public final b:LpB0;

.field public final c:Lcom/google/android/gms/tasks/TaskCompletionSource;

.field public final synthetic d:LfC2;


# direct methods
.method public constructor <init>(LfC2;Lcom/google/android/gms/tasks/TaskCompletionSource;)V
    .locals 3

    new-instance v0, LpB0;

    const-string v1, "OnRequestInstallCallback"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LpB0;-><init>(Ljava/lang/String;I)V

    iput-object p1, p0, LbC2;->d:LfC2;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LzB2;-><init>(I)V

    const-string p1, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback"

    invoke-virtual {p0, p0, p1}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    iput-object v0, p0, LbC2;->b:LpB0;

    iput-object p2, p0, LbC2;->c:Lcom/google/android/gms/tasks/TaskCompletionSource;

    return-void
.end method
