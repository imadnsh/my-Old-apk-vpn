.class public final LX3;
.super Ljava/lang/ref/WeakReference;
.source "SourceFile"


# instance fields
.field public final a:LKF0;

.field public final b:Z

.field public c:LJH1;


# direct methods
.method public constructor <init>(LKF0;La10;Ljava/lang/ref/ReferenceQueue;)V
    .locals 0

    invoke-direct {p0, p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    const-string p3, "Argument must not be null"

    invoke-static {p1, p3}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LKF0;

    iput-object p1, p0, LX3;->a:LKF0;

    iget-boolean p1, p2, La10;->a:Z

    const/4 p2, 0x0

    iput-object p2, p0, LX3;->c:LJH1;

    iput-boolean p1, p0, LX3;->b:Z

    return-void
.end method
