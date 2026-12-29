.class public abstract Llx2;
.super Landroid/os/AsyncTask;


# instance fields
.field public a:LpI1;

.field public final b:LhJ1;


# direct methods
.method public constructor <init>(LhJ1;)V
    .locals 0

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    iput-object p1, p0, Llx2;->b:LhJ1;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 1

    iget-object p1, p0, Llx2;->a:LpI1;

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    iput-object v0, p1, LpI1;->d:Ljava/lang/Object;

    invoke-virtual {p1}, LpI1;->d()V

    :cond_0
    return-void
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Llx2;->a(Ljava/lang/String;)V

    return-void
.end method
