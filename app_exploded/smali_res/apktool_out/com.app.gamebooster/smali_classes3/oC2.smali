.class public final LoC2;
.super LzB2;
.source "SourceFile"


# instance fields
.field public final b:Lsz0;

.field public final c:Lcom/google/android/gms/tasks/TaskCompletionSource;

.field public final synthetic d:LrC2;

.field public final synthetic e:LrC2;


# direct methods
.method public constructor <init>(LrC2;Lcom/google/android/gms/tasks/TaskCompletionSource;Ljava/lang/String;)V
    .locals 2

    iput-object p1, p0, LoC2;->e:LrC2;

    new-instance p3, Lsz0;

    const-string v0, "OnRequestInstallCallback"

    const/4 v1, 0x1

    invoke-direct {p3, v0, v1}, Lsz0;-><init>(Ljava/lang/String;I)V

    iput-object p1, p0, LoC2;->d:LrC2;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LzB2;-><init>(I)V

    const-string p1, "com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback"

    invoke-virtual {p0, p0, p1}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    iput-object p3, p0, LoC2;->b:Lsz0;

    iput-object p2, p0, LoC2;->c:Lcom/google/android/gms/tasks/TaskCompletionSource;

    return-void
.end method
