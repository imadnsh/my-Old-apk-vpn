.class public final LU01;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LKF0;

.field public final b:Ljava/util/List;

.field public final c:LyJ;


# direct methods
.method public constructor <init>(LKF0;LyJ;)V
    .locals 2

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v1, "Argument must not be null"

    invoke-static {p1, v1}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LKF0;

    iput-object p1, p0, LU01;->a:LKF0;

    invoke-static {v0, v1}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/List;

    iput-object v0, p0, LU01;->b:Ljava/util/List;

    invoke-static {p2, v1}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, LU01;->c:LyJ;

    return-void
.end method
