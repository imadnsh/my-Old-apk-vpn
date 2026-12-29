.class public final Llq2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lg02;

.field public final b:Lg02;

.field public final c:Lg02;

.field public final d:LuD1;

.field public final e:LuD1;

.field public final f:LuD1;


# direct methods
.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v1

    iput-object v1, p0, Llq2;->a:Lg02;

    invoke-static {v0}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v0

    iput-object v0, p0, Llq2;->b:Lg02;

    sget-object v2, Lkq2;->a:Lkq2;

    invoke-static {v2}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object v2

    iput-object v2, p0, Llq2;->c:Lg02;

    new-instance v3, LuD1;

    invoke-direct {v3, v1}, LuD1;-><init>(Lg02;)V

    iput-object v3, p0, Llq2;->d:LuD1;

    new-instance v1, LuD1;

    invoke-direct {v1, v0}, LuD1;-><init>(Lg02;)V

    iput-object v1, p0, Llq2;->e:LuD1;

    new-instance v0, LuD1;

    invoke-direct {v0, v2}, LuD1;-><init>(Lg02;)V

    iput-object v0, p0, Llq2;->f:LuD1;

    return-void
.end method
